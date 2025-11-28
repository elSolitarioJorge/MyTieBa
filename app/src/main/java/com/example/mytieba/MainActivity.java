package com.example.mytieba;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.splashscreen.SplashScreen;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.mytieba.databinding.ActivityMainBinding;
import com.example.mytieba.forum.view.ForumFragment;
import com.example.mytieba.forumhome.ForumHomeFragment;
import com.example.mytieba.home.HomeFragment;
import com.example.mytieba.message.MessageFragment;
import com.example.mytieba.postdetail.view.PostDetailFragment;
import com.example.mytieba.profile.ProfileFragment;
import com.example.mytieba.utils.StatusBarUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private String currentTag;
    private List<Fragment> navigation;
    private final FragmentManager fragmentManager = getSupportFragmentManager();
    private Animator currentNavAnimator;
    private View lastAnimatedView;

    private final Map<String, Integer> fragmentIndexMap = new HashMap<>() {{
        put(HomeFragment.class.getSimpleName(), 0);
        put(ForumFragment.class.getSimpleName(), 1);
        put(MessageFragment.class.getSimpleName(), 2);
        put(ProfileFragment.class.getSimpleName(), 3);
    }};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        final long startTime = System.currentTimeMillis();
        final long minSplashDuration = 300;

        splashScreen.setKeepOnScreenCondition(() -> {
            long elapsed = System.currentTimeMillis() - startTime;
            return elapsed < minSplashDuration;
        });
        splashScreen.setOnExitAnimationListener(provider -> {
            View splashView = provider.getView();
            splashView.setTranslationY(0f);
            splashView.setAlpha(1f);
            float up = dpToPx(60f);
            ObjectAnimator fade = ObjectAnimator.ofFloat(splashView, View.ALPHA, 1f, 0f);
            fade.setDuration(350);
            fade.setInterpolator(new AccelerateDecelerateInterpolator());
            ObjectAnimator translate = ObjectAnimator.ofFloat(splashView, View.TRANSLATION_Y, 0f, -up);
            translate.setDuration(350);
            translate.setInterpolator(new AccelerateDecelerateInterpolator());
            AnimatorSet set = new AnimatorSet();
            set.playTogether(fade, translate);
            set.addListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    provider.remove();
                }
                @Override
                public void onAnimationCancel(Animator animation) {
                    provider.remove();
                }
            });
            set.start();
        });
        StatusBarUtils.setDefaultStatusBar(this);

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, 0);
            binding.bnvMain.setPadding(0, 0, 0, systemBars.bottom);
            return insets;
        });

        navigation = List.of(
                new HomeFragment(),
                new ForumFragment(),
                new MessageFragment(),
                new ProfileFragment()
        );
        initListeners();
        binding.bnvMain.setSelectedItemId(R.id.menu_home);
    }

    private void initListeners() {
        binding.bnvMain.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            Fragment current = fragmentManager.getPrimaryNavigationFragment();
            String targetTag = null;
            if (id == R.id.menu_home) {
                targetTag = HomeFragment.class.getSimpleName();
                if (current instanceof HomeFragment) return true;
                switchFragment(navigation.get(0), false);
            } else if (id == R.id.menu_forum) {
                targetTag = ForumFragment.class.getSimpleName();
                if (current instanceof ForumFragment) return true;
                switchFragment(navigation.get(1), false);
            } else if (id == R.id.menu_message) {
                targetTag = MessageFragment.class.getSimpleName();
                if (current instanceof MessageFragment) return true;
                switchFragment(navigation.get(2), false);
            } else if (id == R.id.menu_profile) {
                targetTag = ProfileFragment.class.getSimpleName();
                if (current instanceof ProfileFragment) return true;
                switchFragment(navigation.get(3), false);
            }
            animateNavItem(id);
            return true;
        });

        fragmentManager.addOnBackStackChangedListener(() -> {
            Fragment current = fragmentManager.getPrimaryNavigationFragment();
            if (current != null) {
                currentTag = current.getClass().getSimpleName();
                if (current instanceof ForumHomeFragment || current instanceof PostDetailFragment) {
                    binding.bnvMain.setVisibility(View.GONE);
                } else {
                    binding.bnvMain.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    public void switchFragment(Fragment targetFragment, boolean addToBackStack) {
        if (targetFragment == null) {
            return ;
        }
        if (fragmentManager.isStateSaved()) {
            return;
        }
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        String tag = targetFragment.getClass().getSimpleName();
        Fragment existing = fragmentManager.findFragmentByTag(tag);
        Fragment current = fragmentManager.findFragmentByTag(currentTag);

        Integer currentIndexObj = fragmentIndexMap.get(currentTag);
        int currentIndex = (currentIndexObj != null) ? currentIndexObj : 0;

        Integer targetIndexObj = fragmentIndexMap.get(tag);
        int targetIndex = (targetIndexObj != null) ? targetIndexObj : 0;


        if (targetIndex > currentIndex) {
            transaction.setCustomAnimations(
                    R.anim.slide_in_right,
                    R.anim.slide_out_left,
                    R.anim.slide_in_left,
                    R.anim.slide_out_right
            );
        } else if (targetIndex < currentIndex) {
            transaction.setCustomAnimations(
                    R.anim.slide_in_left,
                    R.anim.slide_out_right,
                    R.anim.slide_in_right,
                    R.anim.slide_out_left
            );
        }
        if (existing != null && existing.isVisible() && existing == current) {
            return;
        }

        if (current != null) {
            transaction.hide(current);
        }

        if (existing != null) {
            transaction.show(existing);
        } else {
            transaction.add(R.id.fcv_main, targetFragment, tag);
        }

        if (addToBackStack) {
            transaction.addToBackStack(tag);
        }

        currentTag = tag;
        transaction.setPrimaryNavigationFragment(targetFragment);
        if (targetFragment instanceof ForumHomeFragment || targetFragment instanceof PostDetailFragment) {
            binding.bnvMain.setVisibility(View.GONE);
        } else {
            binding.bnvMain.setVisibility(View.VISIBLE);
        }
        transaction.commit();
    }

    private void animateNavItem(int itemId) {
        View v = binding.bnvMain.findViewById(itemId);
        if (v == null) return;
        if (currentNavAnimator != null) {
            currentNavAnimator.removeAllListeners();
            currentNavAnimator.cancel();
        }
        if (lastAnimatedView != null) {
            lastAnimatedView.setTranslationY(0f);
            lastAnimatedView.setRotation(0f);
        }
        v.setTranslationY(0f);
        v.setRotation(0f);
        float jump = dpToPx(12f);
        ObjectAnimator bounce = ObjectAnimator.ofFloat(v, "translationY", 0f, -jump, 0f);
        bounce.setDuration(350);
        bounce.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator rotate = ObjectAnimator.ofFloat(v, "rotation", 0f, 6f, -6f, 0f);
        rotate.setDuration(450);
        rotate.setInterpolator(new AccelerateDecelerateInterpolator());
        AnimatorSet set = new AnimatorSet();
        set.playTogether(bounce, rotate);
        set.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                v.setTranslationY(0f);
                v.setRotation(0f);
            }
            @Override
            public void onAnimationCancel(Animator animation) {
                v.setTranslationY(0f);
                v.setRotation(0f);
            }
        });
        lastAnimatedView = v;
        currentNavAnimator = set;
        set.start();
    }

    private int dpToPx(float dp) {
        float density = getResources().getDisplayMetrics().density;
        return (int) (dp * density + 0.5f);
    }

}
## 目标

实现 BottomSheet 与 ViewPager2 中的 RecyclerView 的滑动接管与冲突消解：

1. 抽屉未完全展开前禁止内部列表滑动；完全展开后允许。
2. 当 RecyclerView 在顶部继续下滑时，滑动事件由外部抽屉接管；过渡流畅、无冲突。
3. 保持原有交互与数据展示功能稳定。

## 技术方案

### 行为总览

* 以 BottomSheet 的状态为真值源：当 `STATE_EXPANDED` → 子列表可滑；否则不可滑。

* 子列表禁滑使用自定义 `LinearLayoutManager` 的 `canScrollVertically()` 开关，避免拦截手势导致事件丢失。

* 在子列表可滑时，通过 `OnTouchListener` 判断方向与顶部状态，决定是否允许父级拦截以驱动 BottomSheet。

* 在页签切换后，同步当前页 Fragment 的滚动开关，保持一致行为。

### 代码改动

#### 1) ForumHomeFragment.java

文件：`app/src/main/java/com/example/mytieba/forumhome/ForumHomeFragment.java`

* 在 `initBottomSheetAndPager()` 中持有 `BottomSheetBehavior` 引用并在状态变化时通知当前页：

  * 参考位置：`initBottomSheetAndPager` 回调内 `onStateChanged` 与 `onSlide`，现有代码见 `ForumHomeFragment.java:80–103`。

* 新增方法 `updateChildScrollEnabled(boolean enabled)`：定位当前 `ViewPager2` 页并调用子 Fragment 的开关方法。

* 在 `initTabsAndViewPager()` 完成适配器与 `TabLayoutMediator` 后，注册 `ViewPager2.OnPageChangeCallback`，在页切换时根据 BottomSheet 当前状态刷新滚动开关。

示例补丁（核心片段，实际提交将按项目风格与导入补全）：

```java
// 字段新增
private BottomSheetBehavior<View> behavior;

private void initBottomSheetAndPager() {
    binding.getRoot().post(() -> {
        // ...现有计算与 behavior 初始化...
        behavior = BottomSheetBehavior.from(binding.mcvBottomSheet);
        // 现有配置不变
        behavior.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() {
            private final int halfTop = binding.topContent.getHeight();
            private final int expandedTop = binding.toolbarShade.getHeight();
            @Override
            public void onStateChanged(@NonNull View bottomSheet, int newState) {
                if (newState == BottomSheetBehavior.STATE_COLLAPSED) {
                    behavior.setState(BottomSheetBehavior.STATE_HALF_EXPANDED);
                }
                updateChildScrollEnabled(newState == BottomSheetBehavior.STATE_EXPANDED);
            }
            @Override
            public void onSlide(@NonNull View bottomSheet, float slideOffset) {
                int currentTop = binding.mcvBottomSheet.getTop();
                float progress = (float) (halfTop - currentTop) / (halfTop - expandedTop);
                progress = Math.max(0f, Math.min(1f, progress));
                binding.ivAvatar.setAlpha(progress);
                binding.tvNameForum.setAlpha(progress);
                binding.toolbarShade.setAlpha(progress);
            }
        });
    });
}

private void updateChildScrollEnabled(boolean enabled) {
    if (fragments == null || fragments.isEmpty() || binding == null) return;
    int index = binding.vpBottom.getCurrentItem();
    Fragment f = fragments.get(index);
    if (f instanceof ForumHotFragment) {
        ((ForumHotFragment) f).setContentScrollable(enabled);
    }
}

private void initTabsAndViewPager() {
    // ...现有 tabs 与 adapter...
    new TabLayoutMediator(binding.tlBottom, binding.vpBottom, (tab, position) -> { /* 保持原样 */ }).attach();
    binding.vpBottom.setCurrentItem(1, false);

    binding.vpBottom.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
        @Override
        public void onPageSelected(int position) {
            if (behavior != null) {
                updateChildScrollEnabled(behavior.getState() == BottomSheetBehavior.STATE_EXPANDED);
            }
        }
    });
    // 保持现有 Tab 选中样式监听不变
}
```

代码引用定位：

* `initBottomSheetAndPager` 回调所在：`forumhome/ForumHomeFragment.java:80–103`

* `initTabsAndViewPager` 方法所在：`forumhome/ForumHomeFragment.java:106–164`

#### 2) ForumHotFragment.java

文件：`app/src/main/java/com/example/mytieba/forumhome/hot/view/ForumHotFragment.java`

* 新增字段：`boolean scrollEnabled` 与触摸坐标缓存 `float lastY`。

* 新增 API：`public void setContentScrollable(boolean enabled)` 用于外部控制开关，内部同步到 RecyclerView。

* `initRecyclerView()`：

  * 使用自定义 `LinearLayoutManager`，覆盖 `canScrollVertically()`，仅在 `scrollEnabled` 为真时允许垂直滚动。

  * 添加 `OnTouchListener`：当 `scrollEnabled` 为真且列表在顶部，用户向下滑动时允许父级拦截；反之禁止拦截，保证列表自身滚动。

示例补丁（核心片段，导入 `MotionEvent`）：

```java
private boolean scrollEnabled = false;
private float lastY = 0f;

public void setContentScrollable(boolean enabled) {
    scrollEnabled = enabled;
    if (binding != null) {
        binding.rvPosts.stopScroll();
        binding.rvPosts.setNestedScrollingEnabled(enabled);
        binding.rvPosts.invalidate();
    }
}

private void initRecyclerView() {
    RecyclerView recyclerView = binding.rvPosts;
    LinearLayoutManager lm = new LinearLayoutManager(requireContext()) {
        @Override
        public boolean canScrollVertically() {
            return scrollEnabled && super.canScrollVertically();
        }
    };
    adapter = new PostForumAdapter(data -> presenter.onPostClick(data));
    recyclerView.setLayoutManager(lm);
    recyclerView.setAdapter(adapter);

    recyclerView.setOnTouchListener((v, e) -> {
        switch (e.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                lastY = e.getY();
                v.getParent().requestDisallowInterceptTouchEvent(scrollEnabled);
                break;
            case MotionEvent.ACTION_MOVE:
                float dy = e.getY() - lastY; // dy>0 表示向下
                boolean atTop = !recyclerView.canScrollVertically(-1);
                boolean parentShouldHandle = (dy > 0 && atTop) || !scrollEnabled;
                v.getParent().requestDisallowInterceptTouchEvent(!parentShouldHandle);
                break;
            default:
                break;
        }
        return false; // 让事件继续按默认流程分发
    });
}

@Override
public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
    super.onViewCreated(view, savedInstanceState);
    initRecyclerView();
    initPresenter();
    // 初始根据默认的 scrollEnabled 同步一次
    setContentScrollable(scrollEnabled);
}
```

说明：

* 禁滑通过 `LayoutManager.canScrollVertically()` 控制，避免粗暴吞事件导致父容器无法接管。

* 顶部下滑时允许父级拦截，使 BottomSheet 自然接管；其他情况由列表处理，保证流畅度。

* 保留原有 `PostForumAdapter` 与跳转逻辑不变。

## 边界与性能

* 检测使用 `canScrollVertically(-1)` 与简单的坐标差分，时间复杂度 O(1)。

* 在禁滑时 `stopScroll()` 防止残留惯性，避免半禁半滚导致卡顿。

* 空绑定与生命周期安全：在 `setContentScrollable` 与初始化中判空，切页与状态切换均可安全调用。

## 测试验证

* 用例集：

  * 抽屉半展开：尝试滑动列表，应无法滚动；手势推动抽屉上下移动平滑。

  * 抽屉完全展开：列表正常滚动；在列表触顶继续下滑，抽屉接管并向下收起。

  * 快速/慢速滑动、短停顿、方向反转：无卡顿与事件丢失，列表与抽屉切换自然。

  * 页签切换后行为一致：新页受当前抽屉状态控制。

* 验证方法：人测 + 开发日志观察（必要时临时日志开关，不提交至仓库）。

## 代码质量

* 添加必要注释，解释开关与事件接管逻辑；遵循现有命名与导入风格。

* 不改动数据流与导航逻辑，变更仅限于交互处理。

## 风险与回退

* 若某些设备对父级拦截行为表现不一致，可在 `onFling` 场景追加处理（当前方案通常已足够）。

* 所有改动局部且可控，如需回退只


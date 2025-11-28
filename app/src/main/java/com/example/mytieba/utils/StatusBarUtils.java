package com.example.mytieba.utils;

import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;

import androidx.annotation.ColorInt;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class StatusBarUtils {

    public static void setImmersiveStatusBar(Activity activity,
                                             boolean lightStatusBar,
                                             boolean lightNavigationBar) {
        Window window = activity.getWindow();

        // 边到边显示，避免默认 padding
        WindowCompat.setDecorFitsSystemWindows(window, false);

        // 设置状态栏和导航栏颜色
        window.setStatusBarColor(Color.TRANSPARENT);
        window.setNavigationBarColor(Color.TRANSPARENT);

        // Android Q+ 支持控制对比度
        // 自定义状态栏和导航栏的颜色与文字/图标颜色
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.setStatusBarContrastEnforced(false);
            window.setNavigationBarContrastEnforced(false);
        }

        // 获取 WindowInsetsControllerCompat
        View decorView = window.getDecorView();
        WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(window, decorView);

        // 设置状态栏和导航栏文字颜色
        controller.setAppearanceLightStatusBars(lightStatusBar);
        controller.setAppearanceLightNavigationBars(lightNavigationBar);

        // 系统栏行为：可通过手势暂时隐藏
        controller.setSystemBarsBehavior(WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
    }

    public static void setDefaultStatusBar(Activity activity) {
        setImmersiveStatusBar(activity, true, true);
    }

}

## 目标
为启动页 SplashScreen 增加退出动画：向上位移同时淡出，时长约 350ms，API 21+ 兼容。

## 实施方案
- 在 `MainActivity.onCreate` 安装 Splash 后，设置 `setOnExitAnimationListener`。
- 动画组合：
  - `translationY`: 0 → -60dp（向上）
  - `alpha`: 1 → 0（淡出）
  - 插值：`AccelerateDecelerateInterpolator`
  - 时长：350ms
- 在 `onAnimationEnd/onAnimationCancel` 调用 `provider.remove()` 移除开屏视图，避免残留。

## 变更文件
- `app/src/main/java/com/example/mytieba/MainActivity.java`
  - 在 `SplashScreen.installSplashScreen(this)` 之后添加退出动画监听逻辑。

## 验证
- 启动到主页时，Splash 向上淡出收场，动画平滑无卡顿。
- 快速启动路径下动画仍执行一次并移除视图，不会阻塞主界面显示。
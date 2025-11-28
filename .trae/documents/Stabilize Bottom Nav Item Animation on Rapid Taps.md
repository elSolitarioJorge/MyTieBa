## 问题
快速连续点击导致正在进行的属性动画被取消在中间状态，图标停留在非零 `translationY/rotation`，出现“飞在天上”。

## 方案
- 动画防抖与复位：
  - 记录上一次动画的目标视图 `lastAnimatedView`。
  - 在启动新动画前：取消旧动画并将旧视图 `translationY/rotation` 复位为 0。
  - 启动新动画前，将新视图也初始化为 0，避免从异常状态起跳。
- 生命周期监听：
  - 给 `AnimatorSet` 增加 `onEnd/onCancel` 监听，在动画结束或被取消时强制复位目标视图的 `translationY/rotation` 为 0。
- 可选优化：
  - 在相同菜单项且动画仍在运行时直接返回，避免重复触发（如需进一步抑制）。

## 改动点
- 文件：`app/src/main/java/com/example/mytieba/MainActivity.java`
  - 新增字段：`View lastAnimatedView;`
  - `animateNavItem(int itemId)`：按上述逻辑重写，包含取消旧动画、复位旧视图、初始化新视图、注册结束/取消监听。
  - 新增导入：`android.animation.AnimatorListenerAdapter`。

## 验证
- 快速点击不同项：每次动画结束或被取消都能复位，图标不会滞留在上方。
- 快速点击同一项：不会出现卡住状态；颜色与动画正常同步。
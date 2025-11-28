## 问题研判
- 启动阶段同时调用 `setSelectedItemId(R.id.menu_home)` 与 `switchFragment(navigation.get(0))` 可能导致短时间内重复事务、状态未同步，从而引发运行时异常（如事务并发或非法状态）。
- 多次选择同一项会重复执行切换与动画，增加并发风险。

## 修复方案
1. 仅通过 `BottomNavigationView` 的选中事件驱动首帧导航：移除 `onCreate` 中的直接 `switchFragment(...)` 调用。
2. 在 `OnItemSelectedListener` 中增加冗余选择保护：如果目标项与当前可见 Fragment 一致，则直接返回，不进行切换或动画。
3. 安全初始化：在设置监听器后调用 `bnvMain.setSelectedItemId(R.id.menu_home)`，由监听器完成首帧展示。
4. 动画触发保持在选中事件内，但在冗余选择时不触发，避免并发堆积。

## 变更文件
- `app/src/main/java/com/example/mytieba/MainActivity.java`
  - 移除 `switchFragment(navigation.get(0), false)` 的初始直接调用
  - 在 `setOnItemSelectedListener` 内对当前项与目标项进行判等，避免重复切换

## 验证
- 启动不再闪退，默认选中首页并正常显示；快速连续点击不会造成崩溃或状态错乱。
- 编译并构建 Debug 包验证通过。
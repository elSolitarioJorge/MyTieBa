## 目标
- 用标准 `BottomNavigationView` 替换现有自定义底部栏，同时保留四个功能区域与原有导航逻辑。
- 为导航项添加点击动画（Y 轴跳跃 + 轻微旋转，300–500ms），与状态颜色切换同步。
- 兼容 API 21+，在快速连续点击下保证性能与稳定性。

## 现状调研摘要
- 自定义底栏位于 `res/layout/activity_main.xml` 的 `ConstraintLayout(@id/cl_bottom_bar)`，四项通过透明 `View(@id/touch_area_*)` 点击触发，`MainActivity` 切换 Fragment。
- 项目主题基于 `MaterialComponents`（`Theme.MaterialComponents.DayNight.NoActionBar.Bridge`），满足组件使用前提。
- 现有图标：`@drawable/ic_home`、`ic_forum`、`ic_message`、`ic_profile` 可复用；`res/menu` 目录目前不存在。

## 实施方案

### 布局重构
1. 修改 `res/layout/activity_main.xml`：
   - 移除或替换 `cl_bottom_bar` 为 `com.google.android.material.bottomnavigation.BottomNavigationView(@id/bnv_main)`。
   - 约束：底部对齐、宽度 `match`, 高度 `wrap`; 置于 `FragmentContainerView(@id/fcv_main)` 之下，避免遮挡内容。
   - 绑定菜单：`app:menu="@menu/bottom_nav_menu"`；设置色彩：`app:itemIconTint` 与 `app:itemTextColor` 指向 ColorStateList。

2. 在 `MainActivity` 中将对 `clBottomBar` 的显隐控制改为 `bnv_main`，在显示 `ForumHomeFragment` 或 `PostDetailFragment` 时隐藏底栏行为保持不变。

### 资源新增
1. `res/menu/bottom_nav_menu.xml`：四个菜单项，使用现有图标与标题字符串：
   - `home`（首页）、`forum`（进吧/论坛）、`message`（消息）、`profile`（我的）。
2. `res/color/bnv_item_colors.xml`：ColorStateList
   - 选中：紫色（复用项目现有紫色，如 `@color/purple_500`）；未选中：灰色（如 `@color/gray_500`）。
3. 如项目未有 `purple_500/gray_500`，将使用现有近似颜色或在不破坏风格的前提下新增到 `colors.xml`。

### 动画实现
1. 资源动画（属性动画）：
   - `res/animator/bnv_item_bounce_rotate.xml`：`AnimatorSet` 组合
     - `translationY`：0 → -12dp → 0（时长 ~220ms，`accelerateDecelerate`）
     - `rotation`：0 → 6° → -6° → 0（时长 ~350ms，`accelerateDecelerate`）
     - 总时长控制在 300–500ms 范围，组合并行或部分顺序以获得“跳跃+晃动”的观感。
2. 代码触发：
   - 在 `MainActivity` 的 `BottomNavigationView.setOnItemSelectedListener` 中：
     - 获取选中项对应的 `BottomNavigationItemView`（从 `BottomNavigationMenuView` children 获取）。
     - 通过 `AnimatorInflater.loadAnimator(...).setTarget(itemView)` 执行动画；在动画开始时即完成“选中”状态切换，确保颜色同步。
   - 防抖与并发处理：
     - 为当前动画持有 `AnimatorSet` 引用；快速连续点击时 `cancel()` 前一动画并启动新动画，或在动画进行时仅允许切换目标项并取消重复动画。

### 导航与状态颜色管理
- 默认选中“首页”：在 `onCreate` 完成后 `bnv_main.setSelectedItemId(R.id.menu_home)`。
- 颜色通过 `itemIconTint` 和 `itemTextColor` 使用同一 ColorStateList；颜色切换与动画同步（在 `onItemSelected` 触发时即应用）。
- 与 Fragment 切换：沿用现有 `switchFragment(index, addToBackStack)` 逻辑，根据点击项切换至对应 Fragment。

### 代码规范与注释
- 在 `activity_main.xml` 的底栏区域与新添加的资源文件加入必要注释，说明改造原因与使用方式。
- Java 代码（`MainActivity`）中为动画触发与防抖逻辑添加简洁注释，保持与项目风格一致。

### 兼容性与性能
- API 21+：属性动画与 Material 组件均兼容；避免使用需更高 API 的插值器或过渡。
- 性能优化：
  - 复用 `AnimatorInflater` 加载的动画，或缓存到 `SparseArray<Animator>`。
  - 在隐藏底栏页面暂停或取消动画，避免无意义的绘制。
  - 动画幅度与耗时适中，避免频繁分配；对快速点击执行 `cancel()` 降低堆积。

### 测试验证
- 布局适配：多尺寸模拟器/真机，横竖屏与全面屏下视觉正确。
- 交互：
  - 默认选中首页为紫色，其他灰色；点击切换颜色与动画联动。
  - 快速连续点击：不出现抖动与状态错乱；动画可取消并重新开始。
- 业务：
  - 原有 Fragment 切换与 backstack 行为不受影响。
  - 在需要隐藏底栏的页面，`BottomNavigationView` 正确隐藏，返回后恢复。

## 变更文件清单
- 修改：`res/layout/activity_main.xml`（替换底栏容器为 `BottomNavigationView`）
- 修改：`MainActivity.java`（绑定 `BottomNavigationView`、选中监听、动画触发、显隐控制）
- 新增：`res/menu/bottom_nav_menu.xml`
- 新增：`res/color/bnv_item_colors.xml`
- 新增（如缺失）：`res/values/colors.xml` 颜色项
- 新增：`res/animator/bnv_item_bounce_rotate.xml`

如确认，按此方案实施并提交补丁，随后进行交互与适配验证。
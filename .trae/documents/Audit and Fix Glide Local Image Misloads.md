## 问题分析
- 错误图片的常见原因：
  1) 本地文件内容更新但路径不变，Glide 使用旧缓存（内存/磁盘）导致显示过期图；
  2) RecyclerView 复用导致异步请求回调覆盖新绑定视图，未清理旧请求；
  3) `Object` 模型混用（`String`/`File`/`Uri`/`@DrawableRes`）未统一处理，缓存 Key 不稳定；
  4) Fragment/Adapter 生命周期绑定不一致（`with(context)` 而非 `with(fragment)`），在页面切换中出现竞态；

## 修复方案
1. 统一图片加载入口
   - 新增 `com.example.mytieba.utils.ImageLoader`：
     - `static void load(Object model, ImageView view)`
     - 处理类型分支：`File`/`String`(路径) → 使用 `File file = ...`；`Uri` → 查询 `lastModified`；`@DrawableRes` → 直接加载
     - 为本地文件/Uri 添加缓存签名：`signature(new ObjectKey(lastModified))`
     - 可选：`placeholder/error`（按项目已有资源为准）
2. 适配器中使用统一入口并显式清理旧请求
   - 在 `onBindViewHolder` 开始为目标 `ImageView` 调用 `Glide.with(view).clear(view)`，再 `ImageLoader.load(...)`
   - 同步处理单图与多图场景的三个 `ImageView`（帖子/评论）
3. Fragment 内头像与内容图片同样改用统一入口
   - `PostDetailFragment` 替换为 `ImageLoader.load(...)`
   - 将 `Glide.with(requireContext())` 改为通过 `ImageLoader` 的 `Glide.with(view.getContext())`（由工具类内部统一处理）
4. 生命周期与性能
   - 使用 `with(view)` 或 `with(fragment)` 以确保请求随视图/页面销毁自动取消
   - 仅在必要时添加签名，避免禁用磁盘缓存导致性能下降

## 变更文件清单
- 新增：`app/src/main/java/com/example/mytieba/utils/ImageLoader.java`
- 修改：
  - `adapter/PostForumAdapter.java`
  - `adapter/PostRecommendAdapter.java`
  - `adapter/CommentAdapter.java`
  - `postdetail/view/PostDetailFragment.java`

## 验证
- 更新同一路径下的本地图片后再次绑定应显示最新内容（签名包含 `lastModified`）。
- 快速滚动列表、切换页面：不再出现错位或旧图覆盖新图的情况。
- 性能保持稳定，无明显卡顿；内存占用正常。
package com.example.mytieba.data;

import com.example.mytieba.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataRepository implements DataSource {

    private List<Post> posts;
    private List<Forum> forums;
    private List<User> users;
    private List<List<Object>> images;
    private Map<String, List<Comment>> postComments;
    private List<String> postContents;
    private List<String> postTitles;

    public DataRepository() {
        initData();
    }

    private void initData() {
        initForums();
        initUsers();
        initImages();
        initTitles();
        initContents();
        initPosts();
        initComments();
    }

    private void initForums() {
        forums = new ArrayList<>();
        forums.add(new Forum("1", R.drawable.avatar_forum_001, "孙笑川", 7925000, 214000000, 1878000));
        forums.add(new Forum("2", R.drawable.avatar_forum_002, "西安邮电大学", 194000, 7285000, 22000));
        forums.add(new Forum("3", R.drawable.avatar_forum_003, "西安交通大学", 360000, 7091000, 50000));
        forums.add(new Forum("4", R.drawable.avatar_forum_004, "离谱", 55000, 586000, 59000));
        forums.add(new Forum("5", R.drawable.avatar_forum_005, "西安建筑科技大学", 232000, 8090000, 8090000));
        forums.add(new Forum("6", R.drawable.avatar_forum_006, "西安理工大学", 198000, 75520000, 14000));
        forums.add(new Forum("7", R.drawable.avatar_forum_007, "明白人", 7288, 100000, 106000));
        forums.add(new Forum("8", R.drawable.avatar_forum_008, "天堂鸡汤", 484000, 3025000, 66000));
        forums.add(new Forum("9", R.drawable.avatar_forum_009, "西北工业大学", 260000, 71870000, 28000));
        forums.add(new Forum("10", R.drawable.avatar_forum_010, "华中科技大学", 550000, 17000000, 20000));
        forums.add(new Forum("11", R.drawable.avatar_forum_011, "抗压背锅", 5889000, 180000000, 110000000));
        forums.add(new Forum("12", R.drawable.avatar_forum_012, "原神", 2781000, 690000000, 237000));
        forums.add(new Forum("13", R.drawable.avatar_forum_013, "王者荣耀", 140000000, 4440000000L, 861000));
        forums.add(new Forum("14", R.drawable.avatar_forum_014, "耄耋", 62000, 195000, 187000));
    }

    private void initUsers() {
        List<Object> avatars = List.of(R.drawable.avatar_user_001, R.drawable.avatar_user_002,
                R.drawable.avatar_user_003, R.drawable.avatar_user_004, R.drawable.avatar_user_005,
                R.drawable.avatar_user_006, R.drawable.avatar_user_007, R.drawable.avatar_user_008,
                R.drawable.avatar_user_009);
        users = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            users.add(new User(
                    "user_" + i,
                    avatars.get(i % avatars.size()),
                    "贴吧用户^%R!HG" + i,
                    "陕西"
            ));
        }
    }

    private void initImages() {
        images = new ArrayList<>();
        images.add(List.of(R.drawable.img_content_013));
        images.add(List.of(R.drawable.img_content_014));
        images.add(List.of(R.drawable.img_content_015));
        images.add(List.of(R.drawable.img_content_016));
        images.add(List.of(R.drawable.img_content_017, R.drawable.img_content_018, R.drawable.img_content_019));
        images.add(List.of(R.drawable.img_content_020));
    }

    private void initTitles() {
        postTitles = new ArrayList<>();
        postTitles.add("你的小时候会讨厌你吗？");
        postTitles.add("日常生活|冬天冷，但被窝里自然睡醒好舒服啊！");
        postTitles.add("祝我生日快乐呀！也祝所有今天过生日的人生日快乐呀！🎂🎂🎂");
        postTitles.add("12345");
        postTitles.add("记去交大蹭饭");
        postTitles.add("出生中出生");
    }

    private void initContents() {
        postContents = new ArrayList<>();
        postContents.add("如果现在你穿越回来曾经那个小学里面嘻嘻哈哈的自己面前，你认为ta会讨厌你吗。");
        postContents.add("以前都是用家里的床上用品，现在在外地，第一次自己买这些，都是pdd买的，冬天的毛绒枕套我感觉有点贵，灵机一动五块钱买了个小毯子包一下就行，被子买了最大床的白鹅绒，被套买了全棉磨毛被套，（这两个以前完全不懂材质什么的，咨询了一下豆包）夏天的空毯被直接包个床垫用固定器固定，稳稳当当。\n" +
                "昨天都晒了一下，套好，今天上午睡到了自然醒，睁眼的时候超级超级舒服！感觉人生又幸福起来了！\n" +
                "豆包买东西咨询真的挺不多的，刚一个人生活，什么柴米油盐都要从头学起，之前想买什么小红薯广告太多了，其他又没什么地方问，后来发现还是豆包比较靠谱。（写到后面怎么跟牢豆的广似的……");
        postContents.add("你好啊善良的人😄可以送给我一个小小的祝福吗o(*^＠^*)o 真希望以后的我可以开朗一点多交些朋友(*≧ω≦)ﾉ（早起收到妈妈的祝福真的好温暖好开心啊😄）");
        postContents.add("心理委员呢😭😭😭我不得劲了┭┮﹏┭┮");
        postContents.add("去交大蹭饭，未果，故作此篇，兼怀黄焖鸡盖饭。\n" +
                "今天来交大参加英语口语考试，正好碰到了交通大学的梧桐节。去考试的时候，时间有点赶不及，所以匆匆忙忙的。从交通大学的北门进去，要到最西南拐角的外语楼参加考试，属实是很远了。去考试外语楼的路上要经过交大的数学系办公楼、钱学森图书馆、还有机械专业的实验室，算是见了一回自己这个专业的祖师爷吧。\n" +
                "终于考完试能在交大的校园里转一转，来的时候急没有细看。路过食堂的时候，进去看了看，菜品确实多。早上就吃了两个包子，确实对肚子比较诱惑。走着走着发现里边的吃的种类和对面的理工大也差不多。学校的套餐基本都这样，就连价格都类似。也许味道会不一样，待会去尝一尝。\n" +
                "从食堂出来，就走到了学校的小公园。很多人在这里拍照，这里的梧桐树和理工大的梧桐树，好像也都一样。为什么这里会有这么多人呢？为什么我到这里会有想尝一尝他们食堂的想法呢？仅仅隔了一条街，交大的梧桐树就被很多人留到相片里，而理工大的梧桐树就只能在风里等着叶子落干净。也许是因为交大的梧桐树祖上选位置选的好吧。\n" +
                "跟交大的学生走在路上，确实也感觉他们和理工大的精神状态不太一样。也许是我没见到那些特立独行的。不过整体上是要比理工大更有朝气，他们好像没有对未来的担忧，他们不会去想找不到工作没有出路这些东西。他们都在拍照，他们脸上都挂着笑，他们总是在跑。相比他们，理工大的学生会带着一点点淡淡的死感，有些是毫不畏惧的莽撞的死感，有些是刚熬完夜，没有生命活力的死感。也许读到这儿你会觉得我在写意林一样的东西，狂吹交大贬低理工大。\n" +
                "但是我要说的是，为什么我会想去尝交大的食堂？为什么交大来的人就是比理工大的人多呢？为什么交大的梧桐树和理工大的梧桐树都不一样呢？外面预约来交大的人，有的是因为交大的梧桐树秋天好看，有的是因为交大的名气大，也有的是因为觉得泡交大的女学生有成就感。这些事情的共性在哪里？这些事情的共性就在于交大。这些人并不是冲着梧桐树，冲着女学生，冲着食堂而来的。只是冲着自己心里面的交大的形象而来的。交大又因为什么而成为这样的呢？我想是因为钱学森图书馆，是因为从北门进来的数学系教学楼的奠基。\n" +
                "交大之所以是交大，因为有这些牛人，有这些大佬。如果理工大有这些牛人，这些大佬，也许这些人去的就是理工大了。产生这样的现象，是因为人有了分别心，让我写这些东西，本质上还是出于分别心。但是梧桐树还是梧桐树，黄焖鸡还是黄焖鸡，交大食堂里一顿饭14块钱，到理工大也还是14块钱。难道我能说这14块钱不是理工大的14块钱吗？交大的黄焖鸡叫黄焖鸡，理工大的就叫炖烂肉吗？本质还是一样，只不过带上了不同的光环，有了不同的相心里就有了分别。\n" +
                "有了分别心就有了燕肥环瘦，就有了攀比，就有了得不到和舍不得，大概所有的痛苦都来源于此。作为理工大的学生，认清自己的处境当然会很痛苦，看到交大的学生和我们不一样会更痛苦。这份痛苦来源于自我的分别心，也来源于社会的分别心，但这是不可避免的。交大之所以是交大是因为有那些大佬，理工大之所以是理工大是因为没有出这些大佬。除了一些天赋异禀的人，大佬也是由愣头青一步步做起来的。如果是想要让理工大的梧桐树比交大的梧桐树待遇好，那就只有理工大的学生一代一代做好自己，想尽一切办法成为大佬。这样的话，说不定理工大的黄焖鸡会比交大的黄焖鸡贵2块钱。\n" +
                "只是处在这样的相和分别心里，最后的结果不是你痛苦就是我痛苦。倒不如趁着立冬没几天还没下雪，做好手头的工作，出去到处走一走，看一看梧桐落叶，吃一点好吃的，到街边看一看好看的女生。\n" +
                "所有的相来源于本心，一切的痛苦源于着相，一切的美好就在当下，而看我写的东西的你，但少闲人如吾两人耳。\n" +
                "（md 交大食堂不能刷微信，我果然是个臭外校的。）");
        postContents.add("是这样的，\uD83D\uDC2D\uD83D\uDC2D呢，有个漂亮可爱的女朋友，真是恨不得天天和她在一起。可惜的是她在天津，我在江西，平时除了长假和寒暑假只能在微信上视视频，聊聊天#(泪) #(泪) #(泪) 。\uD83D\uDC2D\uD83D\uDC2D女朋友是个爱早睡的人，在现在这个大家都普遍熬夜的社会格格不入，寝室里的室友也因此对\uD83D\uDC2D\uD83D\uDC2D女朋友意见很大，嫌弃她睡太早了，\uD83D\uDC2D\uD83D\uDC2D女朋友属于腼腆大女生，太好说话了，于是我对象也就被迫晚睡，从它们要求的11:00又到11:30，最后更是到了12:30。我觉得太欺负人了，于是建议宝宝换寝室。\uD83D\uDC2D\uD83D\uDC2D对象和它们的矛盾爆发点就在今天凌晨，0:40它们还在说话并且还没把灯关全，我对象实在睡不着了（你们也知道被打扰睡不着觉有多难受吧）我对象就说“你们还要说到什么时候”这时它们闭嘴了，然后在群里群攻我的宝宝，我对象要睡觉嘛，晚上也就没看到。等醒了后呢就看到它们对\uD83D\uDC2D\uD83D\uDC2D对象的一系列抱怨。你说你12:00前说话还有理，那0:40还开灯说着话不出生吗？还说\uD83D\uDC2D\uD83D\uDC2D对象在群里叫它们别说话是命令它们，要\uD83D\uDC2D\uD83D\uDC2D对象给它们道歉。");

    }

    private void initPosts() {
        posts = new ArrayList<>();
        long baseTime = System.currentTimeMillis();
        for (int i = 0; i < 200; i++) {
            Forum forum = forums.get(i % forums.size());
            Post post = new Post(
                    forum.getId() + "_" + i,
                    forum.getId(),
                    users.get(i % users.size()).getId(),
                    postTitles.get(i % postTitles.size()),
                    postContents.get(i % postContents.size()),
                    images.get(i % images.size()),
                    baseTime - (i * 3600000L),
                    33,
                    56,
                    666,
                    false,
                    "陕西"
            );
            posts.add(post);
        }
    }

    private void initComments() {
        postComments = new HashMap<>();
        long baseTime = System.currentTimeMillis();
        for (Post post : posts) {
            List<Comment> comments = new ArrayList<>();
            for (int i = 0; i < post.getCommentCount(); i++) {
                Comment comment = new Comment(
                        post.getId() + "_comment_" + i,
                        users.get(i % users.size()).getId(),
                        "这是第" + (i + 1) + "条评论，楼主说得很有道理！",
                        List.of(),
                        baseTime - (i * 3600000L),
                        "陕西",
                        66,
                        i + 2
                );
                comments.add(comment);
            }
            postComments.put(post.getId(), comments);
        }
    }

    @Override
    public List<Post> getHomePostList() {
        return new ArrayList<>(posts);
    }

    @Override
    public List<Post> getPostsByForum(String forumId) {
        List<Post> result = new ArrayList<>();
        for (Post post : posts) {
            if (post.getForumId().equals(forumId)) {
                result.add(post);
            }
        }
        return result;
    }

    @Override
    public Post getPostById(String postId) {
        for (Post post : posts) {
            if (post.getId().equals(postId)) {
                return post;
            }
        }
        return null;
    }

    @Override
    public List<Comment> getCommentsByPost(String postId) {
        List<Comment> comments = postComments.get(postId);
        return comments != null ? new ArrayList<>(comments) : new ArrayList<>();
    }


    @Override
    public Forum getForumById(String forumId) {
        for (Forum forum : forums) {
            if (forum.getId().equals(forumId)) {
                return forum;
            }
        }
        return null;
    }


    @Override
    public User getUserById(String userId) {
        for (User user : users) {
            if (user.getId().equals(userId)) {
                return user;
            }
        }
        return null;
    }


    @Override
    public List<Forum> getForumList() {
        return new ArrayList<>(forums);
    }
}

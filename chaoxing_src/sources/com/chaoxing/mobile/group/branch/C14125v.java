package com.chaoxing.mobile.group.branch;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.ChapterDiscuss;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicLabelArray;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.GroupResourceActivity;
import com.chaoxing.mobile.group.p230ui.TopicListInFolderActivity;
import com.chaoxing.mobile.group.p230ui.TopicSearchActivity;
import com.chaoxing.mobile.group.p230ui.TopicSubListFragment;
import com.chaoxing.mobile.group.topic.CourseGroupInfo;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.List;
import jm.C35164d;
import p045b9.InterfaceC2922e;
import p045b9.InterfaceC2923f;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.branch.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14125v {

    /* renamed from: a */
    public static final String f48494a = "GroupUtils";

    /* renamed from: j */
    public static void m54295j(Context context, Group group) {
        C35164d.m139658h(0);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        Intent intent = new Intent(context, (Class<?>) TopicListActivity.class);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        GroupManager.m53092I(context).m53154s(group.getId());
    }

    /* renamed from: a */
    public static String m54286a(List<Clazz> clazzes, Course course, int role) {
        if (clazzes == null || clazzes.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Clazz clazz : clazzes) {
            if (clazz != null) {
                CourseGroupClassItem courseGroupClassItem = new CourseGroupClassItem();
                courseGroupClassItem.setClassId(clazz.f23564id);
                courseGroupClassItem.setName(clazz.name);
                courseGroupClassItem.setChatId(clazz.chatid);
                courseGroupClassItem.setClassBbsid(clazz.bbsid);
                courseGroupClassItem.setCourseId(course.f23564id);
                courseGroupClassItem.setRule(role);
                arrayList.add(courseGroupClassItem);
            }
        }
        return C41243d.m166798a().m107913D(arrayList);
    }

    /* renamed from: b */
    public static Resource m54287b(Context context) {
        Resource resource = new Resource();
        resource.setCfid(-1L);
        resource.setOwner(AccountManager.m97946E().m97969F().getUid());
        resource.setCataid("100000017");
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setFolderName(context.getString(C8207R.string.comment_root_folder));
        folderInfo.setUid(AccountManager.m97946E().m97969F().getUid());
        folderInfo.setCfid(-1L);
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        return resource;
    }

    /* renamed from: d */
    public static Intent m54289d(Context context, String id2, String bbsId, String name, Course course, int role, int position, List<Clazz> clazz, ChapterDiscuss chapterDiscuss) {
        Intent intent = new Intent(context, (Class<?>) TopicListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupId", id2);
        bundle.putString("bbsId", bbsId);
        bundle.putString("name", name);
        String strM54286a = m54286a(clazz, course, role);
        CourseGroupInfo courseGroupInfo = new CourseGroupInfo();
        courseGroupInfo.setRole(role);
        courseGroupInfo.setClassInfos(strM54286a);
        courseGroupInfo.setCourseId(course.f23564id);
        courseGroupInfo.setPosition(position);
        Course course2 = new Course();
        course2.f23564id = course.f23564id;
        course2.name = course.name;
        course2.classscore = course.classscore;
        course2.imageurl = course.imageurl;
        course2.teacherfactor = course.teacherfactor;
        courseGroupInfo.setSimpleCourseInfo(course2);
        C12265d.m47318b().m47322e("courseGroupInfo", courseGroupInfo);
        bundle.putParcelable(CreateTopicActivityNew.f51322m1, chapterDiscuss);
        intent.putExtras(bundle);
        return intent;
    }

    /* renamed from: e */
    public static Intent m54290e(Context context, String id2, String bbsId, String name, Course course, int role, int position, List<Clazz> clazz) {
        Intent intent = new Intent(context, (Class<?>) TopicListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupId", id2);
        bundle.putString("bbsId", bbsId);
        bundle.putString("name", name);
        String strM54286a = m54286a(clazz, course, role);
        CourseGroupInfo courseGroupInfo = new CourseGroupInfo();
        courseGroupInfo.setRole(role);
        courseGroupInfo.setClassInfos(strM54286a);
        courseGroupInfo.setCourseId(course.f23564id);
        courseGroupInfo.setPosition(position);
        Course course2 = new Course();
        course2.f23564id = course.f23564id;
        course2.name = course.name;
        course2.classscore = course.classscore;
        course2.imageurl = course.imageurl;
        course2.teacherfactor = course.teacherfactor;
        courseGroupInfo.setSimpleCourseInfo(course2);
        C12265d.m47318b().m47322e("courseGroupInfo", courseGroupInfo);
        intent.putExtras(bundle);
        return intent;
    }

    /* renamed from: f */
    public static Intent m54291f(Context context, String id2, String bbsId, String name, Course course, int role, int position, List<Clazz> clazz, String chapterid) {
        Intent intent = new Intent(context, (Class<?>) TopicListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupId", id2);
        bundle.putString("bbsId", bbsId);
        bundle.putString("name", name);
        bundle.putString(TopicSubListFragment.f55034H2, chapterid);
        String strM54286a = m54286a(clazz, course, role);
        CourseGroupInfo courseGroupInfo = new CourseGroupInfo();
        courseGroupInfo.setRole(role);
        courseGroupInfo.setClassInfos(strM54286a);
        courseGroupInfo.setCourseId(course.f23564id);
        courseGroupInfo.setPosition(position);
        Course course2 = new Course();
        course2.f23564id = course.f23564id;
        course2.name = course.name;
        course2.classscore = course.classscore;
        course2.imageurl = course.imageurl;
        course2.teacherfactor = course.teacherfactor;
        courseGroupInfo.setSimpleCourseInfo(course2);
        C12265d.m47318b().m47322e("courseGroupInfo", courseGroupInfo);
        intent.putExtras(bundle);
        return intent;
    }

    /* renamed from: g */
    public static Intent m54292g(Context context, Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        Intent intent = new Intent(context, (Class<?>) TopicListActivity.class);
        intent.putExtras(bundle);
        return intent;
    }

    /* renamed from: h */
    public static Intent m54293h(Context context, String id2, String bbsId, String name) {
        Intent intent = new Intent(context, (Class<?>) TopicListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupId", id2);
        bundle.putString("bbsId", bbsId);
        bundle.putString("name", name);
        intent.putExtras(bundle);
        return intent;
    }

    /* renamed from: i */
    public static Intent m54294i(Context context, String id2, String bbsId, String name, int webSourceType) {
        Intent intent = new Intent(context, (Class<?>) TopicListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupId", id2);
        bundle.putString("bbsId", bbsId);
        bundle.putString("name", name);
        bundle.putInt("webSourceType", webSourceType);
        intent.putExtras(bundle);
        return intent;
    }

    /* renamed from: k */
    public static void m54296k(Context context, String id2, String bbsId, String name) {
        Intent intent = new Intent(context, (Class<?>) TopicListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupId", id2);
        bundle.putString("bbsId", bbsId);
        bundle.putString("name", name);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if (C26117w.m106865q(id2)) {
            return;
        }
        GroupManager.m53092I(context).m53154s(id2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static void m54298m(Context context, Group folder) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", folder);
        if ((context instanceof InterfaceC2923f) && (context instanceof InterfaceC2922e)) {
            ((InterfaceC2923f) context).mo4108a1().m22179j9(GroupListFragment.m53005vb(bundle));
            return;
        }
        Intent intent = new Intent(context, (Class<?>) GroupListActivity.class);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: n */
    public static void m54299n(Activity activity, String groupId, String bbsId, int from, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) GroupResourceActivity.class);
        Resource resourceM54287b = m54287b(activity);
        Bundle bundle = new Bundle();
        bundle.putString("groupId", groupId);
        bundle.putString("bbsId", bbsId);
        bundle.putParcelable("folder", resourceM54287b);
        bundle.putInt("from", from);
        intent.putExtras(bundle);
        if (requestCode == 0 || !(activity instanceof TopicListActivity)) {
            activity.startActivity(intent);
        } else {
            intent.putExtra("aboutResourceCount", 1);
            activity.startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: o */
    public static void m54300o(Context context, Group group, Resource folder, int from, int requestCode) {
        Intent intent = new Intent(context, (Class<?>) GroupResourceActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        bundle.putParcelable("folder", folder);
        bundle.putInt("from", from);
        intent.putExtras(bundle);
        if (requestCode != 0 && (context instanceof Activity)) {
            intent.putExtra("aboutResourceCount", 1);
            ((Activity) context).startActivityForResult(intent, requestCode);
        } else {
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        }
    }

    /* renamed from: p */
    public static void m54301p(Context context, String groupId, int folderId, String folderName, CourseGroupClassItem courseGroupClassItem) {
        try {
            Group group = new Group();
            TopicFolder topicFolder = new TopicFolder();
            group.setId(groupId);
            topicFolder.setId(folderId);
            topicFolder.setName(folderName);
            Intent intent = new Intent(context, (Class<?>) TopicListInFolderActivity.class);
            intent.putExtra("group", group);
            intent.putExtra("folder", topicFolder);
            intent.putExtra("courseGroupClassInfo", courseGroupClassItem);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: q */
    public static void m54302q(Context context, Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        Intent intent = new Intent(context, (Class<?>) com.chaoxing.mobile.group.p230ui.TopicListActivity.class);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        GroupManager.m53092I(context).m53154s(group.getId());
    }

    /* renamed from: r */
    public static void m54303r(Context context, String groupId, String folderName, TopicLabelArray topicLabelArray) {
        try {
            Group group = new Group();
            TopicFolder topicFolder = new TopicFolder();
            group.setId(groupId);
            topicFolder.setName(folderName);
            Intent intent = new Intent(context, (Class<?>) TopicListInFolderActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("group", group);
            bundle.putParcelable("folder", topicFolder);
            bundle.putParcelable("topicLabelArray", topicLabelArray);
            bundle.putInt("from", 12);
            intent.putExtras(bundle);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s */
    public static void m54304s(Context context, Group group, TopicFolder folder, CourseGroupClassItem info, ChatCourseInfo chatCourseInfo) {
        Intent intent = new Intent(context, (Class<?>) TopicSearchActivity.class);
        Bundle bundle = new Bundle();
        if (chatCourseInfo != null) {
            bundle.putInt(C10883e.f36845b, C10883e.f36854f0);
            bundle.putParcelable("clazzData", chatCourseInfo);
        }
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
        bundle.putParcelable("folder", folder);
        bundle.putParcelable("courseGroupClassInfo", info);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: c */
    public static long m54288c(Group group) {
        if (C26117w.m106865q(group.getId())) {
            return 0L;
        }
        return Long.parseLong(group.getId());
    }

    /* renamed from: l */
    public static void m54297l(Context context, String id2, String bbsId, String name, String msgId) {
        C6335d.m22919d().m23008u().mo22909i(f48494a, "openGroup groupId = " + id2);
        Intent intent = new Intent(context, (Class<?>) TopicListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupId", id2);
        bundle.putString("bbsId", bbsId);
        bundle.putString("name", name);
        bundle.putString("validateMsgId", msgId);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if (!C26117w.m106865q(id2)) {
            GroupManager.m53092I(context).m53154s(id2);
        }
    }
}

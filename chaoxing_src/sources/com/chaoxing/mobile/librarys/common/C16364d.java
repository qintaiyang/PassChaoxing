package com.chaoxing.mobile.librarys.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6930c;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.course.FolderChildListActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.p217ui.CreateRedPacketFragment;
import com.chaoxing.mobile.chat.p217ui.MyLocationMapActivity;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.p229ui.C13188j0;
import com.chaoxing.mobile.fanya.p229ui.ClassTopicDiscussionActivity;
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectorActivity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.p230ui.AlbumActivity;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.p238ui.VideoSelectActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.webapp.C23296s;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import fj.InterfaceC33092e;
import fj.InterfaceC33093f;
import fj.InterfaceC33094g;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p716kf.C35305a;
import p899qv.C39327a;
import p983ub.C40492a;
import p990uj.InterfaceC40521d;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16364d implements InterfaceC40521d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.d$a */
    public class a implements C21592x.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33094g f58442a;

        public a(final InterfaceC33094g val$selectorCallback) {
            this.f58442a = val$selectorCallback;
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            this.f58442a.mo29668a(selectedResource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.d$b */
    public class b implements C14123t.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33093f f58444a;

        public b(final InterfaceC33093f val$selectorCallback) {
            this.f58444a = val$selectorCallback;
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            this.f58444a.mo29684a(selectedGroup);
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            this.f58444a.mo29685b(selectedGroup, selectedTopic, selectedFolder, otherGroup);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.d$c */
    public class c implements C13188j0.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33092e f58446a;

        public c(final InterfaceC33092e val$callback) {
            this.f58446a = val$callback;
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
        /* renamed from: a */
        public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
            this.f58446a.mo29672a(course, chapterList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.d$d */
    public class d implements C6930c.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33094g f58448a;

        public d(final InterfaceC33094g val$callback) {
            this.f58448a = val$callback;
        }

        @Override // com.chaoxing.fanya.aphone.C6930c.a
        /* renamed from: a */
        public void mo25616a(List<Resource> chooseList) {
            this.f58448a.mo29668a(chooseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.d$e */
    public class e implements Observer<Course> {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f58450a;

        public e(final FragmentActivity val$activity) {
            this.f58450a = val$activity;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course == null) {
                C16364d.this.m63237z(this.f58450a, course);
                return;
            }
            ArrayList<Clazz> arrayList = course.clazzList;
            if (arrayList == null || arrayList.isEmpty()) {
                C6518a.m23606k(this.f58450a, "请先新建班级").m23623s();
            } else {
                C16364d.this.m63237z(this.f58450a, course);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.d$f */
    public class f implements Observer<Course> {

        /* renamed from: a */
        public final /* synthetic */ String f58452a;

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f58453b;

        public f(final String val$classId, final FragmentActivity val$activity) {
            this.f58452a = val$classId;
            this.f58453b = val$activity;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                Iterator<Clazz> it = course.clazzList.iterator();
                while (it.hasNext()) {
                    Clazz next = it.next();
                    if (C26117w.m106852d(this.f58452a, next.f23564id)) {
                        Intent intent = new Intent(this.f58453b, (Class<?>) CreateNoticeEditorActivity.class);
                        Bundle bundle = new Bundle();
                        bundle.putInt("mFrom", 1);
                        bundle.putString("clazzId", next.f23564id);
                        ArrayList<Clazz> arrayList = new ArrayList<>();
                        arrayList.add(next);
                        course.clazzList = arrayList;
                        C12265d.m47318b().m47322e("course", course);
                        intent.putExtra("args", bundle);
                        this.f58453b.startActivity(intent);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.librarys.common.d$g */
    public class g implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ Activity f58455a;

        /* renamed from: b */
        public final /* synthetic */ Fragment f58456b;

        /* renamed from: c */
        public final /* synthetic */ int f58457c;

        /* renamed from: d */
        public final /* synthetic */ int f58458d;

        public g(final Activity val$mActivity, final Fragment val$fragment, final int val$request_code_select_sdcard_file, final int val$request_code_yun_pan_pc) {
            this.f58455a = val$mActivity;
            this.f58456b = val$fragment;
            this.f58457c = val$request_code_select_sdcard_file;
            this.f58458d = val$request_code_yun_pan_pc;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, this.f58455a.getResources().getString(C25727R.string.pupop_window_local_file))) {
                C16364d.m63210A(this.f58455a, this.f58456b, this.f58457c);
            } else if (C26117w.m106852d(item, this.f58455a.getResources().getString(C25727R.string.pc_file))) {
                C16364d.m63212y(this.f58455a, this.f58456b, this.f58458d);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: u */
    public void mo63234u(Activity activity, Fragment fragment, String courseId, String classId, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strConcat = String.format(C40492a.m164685M1(), courseId, classId, 1, AccountManager.m97946E().m97969F().getPuid(), "", 1);
        if (args != null) {
            String string = args.getString("url_append");
            if (!C26117w.m106867s(string)) {
                strConcat = strConcat.concat(string);
            }
        }
        webViewerParams.setUrl(strConcat);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(activity, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: w */
    public void mo63236w(Activity activity, Fragment fragment, String courseId, String classId, Bundle args, int requestCode) {
        Intent intent;
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        if (C26117w.m106867s(courseId) && C26117w.m106867s(classId)) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl("https://mobilelearn.chaoxing.com/newGrade/createGrade?&appType=5");
            webViewerParams.setUseClientTool(1);
            intent = new Intent(activity, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
        } else {
            WebViewerParams webViewerParams2 = new WebViewerParams();
            webViewerParams2.setUrl(String.format(C40492a.m164672J0(), courseId, classId, 1, AccountManager.m97946E().m97969F().getPuid(), "", 1).concat("&isTeachingCalendar=1"));
            webViewerParams2.setUseClientTool(1);
            webViewerParams2.setToolbarType(2);
            intent = new Intent(activity, (Class<?>) WebAppCommonViewer.class);
            intent.putExtra("webViewerParams", webViewerParams2);
        }
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: A */
    public static void m63210A(Activity activity, Fragment fragment, int requestCode) {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        if (fragment != null) {
            Intent intent = new Intent(fragment.requireContext(), (Class<?>) FilePickerActivity.class);
            intent.putExtra("options", pickOptionsM22691d);
            fragment.startActivityForResult(intent, requestCode);
        } else {
            Intent intent2 = new Intent(activity, (Class<?>) FilePickerActivity.class);
            intent2.putExtra("options", pickOptionsM22691d);
            activity.startActivityForResult(intent2, requestCode);
        }
    }

    /* renamed from: y */
    public static void m63212y(Activity activity, Fragment fragment, int requestCode) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(activity, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: B */
    public final void m63213B(FragmentActivity activity, String courseId, String classId) {
        C6932e.m25629k(activity, courseId, activity, new f(classId, activity));
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: a */
    public void mo63214a(Activity activity, Fragment fragment, String courseId, String classId, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strConcat = String.format(C40492a.m164714T2(), courseId, classId, AccountManager.m97946E().m97969F().getPuid());
        if (args != null) {
            String string = args.getString("url_append");
            if (!C26117w.m106867s(string)) {
                strConcat = strConcat.concat(string);
            }
        }
        webViewerParams.setUrl(strConcat);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(activity, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: b */
    public Intent mo63215b(Context context, ArrayList<Uri> fileUriList) {
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        return C10363n.m39540a(context, fileUriList, uploadParams);
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: c */
    public void mo63216c(Activity activity, Fragment fragment, String courseId, String classId, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strConcat = String.format(C40492a.m164816p1(), courseId, classId, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 1, 0);
        if (args != null) {
            String string = args.getString("url_append");
            if (!C26117w.m106867s(string)) {
                strConcat = strConcat.concat(string);
            }
        }
        webViewerParams.setUrl(strConcat);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(activity, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: d */
    public void mo63217d(Activity activity, Fragment fragment, View rootView, int request_code_select_sdcard_file, int request_code_yun_pan_pc) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        Activity activity2 = activity;
        if (activity2 == null) {
            return;
        }
        C40279a c40279a = new C40279a();
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(activity2.getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(activity2.getResources().getString(C25727R.string.pupop_window_local_file));
        c40279a.m163559i(activity2, arrayList);
        c40279a.m163576z(rootView);
        c40279a.m163574x(new g(activity2, fragment, request_code_select_sdcard_file, request_code_yun_pan_pc));
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: e */
    public void mo63218e(Activity activity, Fragment fragment, String courseId, String classId, Bundle args, InterfaceC33092e callback) {
        Course course = new Course();
        course.f23564id = courseId;
        CourseChapterSelectorActivity.m49261i5(activity, course);
        C13188j0.m50812b().m50816e(new c(callback));
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: f */
    public void mo63219f(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) MyLocationMapActivity.class);
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: g */
    public void mo63220g(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) NoteLinkerActivity.class);
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: h */
    public void mo63221h(Activity activity, Fragment fragment, String courseId, String classId, Bundle args, InterfaceC33094g callback) {
        C6930c.m25608c(activity, "0", courseId, "", true, "资料", 0, 36865, false, FolderChildListActivity.f22484B, args != null ? args.getInt("isMirror", 0) : 0, new d(callback));
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: i */
    public void mo63222i(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) AlbumActivity.class);
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: j */
    public void mo63223j(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        if (fragment != null) {
            C8107h.m31050e(fragment, CreateRedPacketFragment.class, args, requestCode);
        } else {
            C8107h.m31048c(activity, CreateRedPacketFragment.class, args, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: k */
    public void mo63224k(Activity activity, Fragment fragment, String courseId, String classId, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) ClassTopicDiscussionActivity.class);
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: m */
    public void mo63226m(Fragment fragment, Observer<List<Object>> listObserver) {
        if (fragment != null) {
            CloudSelectRules cloudSelectRules = new CloudSelectRules();
            cloudSelectRules.setMaxCount(20);
            cloudSelectRules.setSupportExp(new ArrayList());
            cloudSelectRules.setChooseResource(1);
            cloudSelectRules.setChooseSuKe(1);
            cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
            cloudSelectRules.setResourceFolderSelectable(true);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(fragment, cloudSelectRules).observe(fragment, listObserver);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: n */
    public void mo63227n(Activity activity, Fragment fragment, String courseId, String classId, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164808n3 = C40492a.m164808n3(courseId, classId);
        if (args != null) {
            String string = args.getString("url_append");
            if (!C26117w.m106867s(string)) {
                strM164808n3 = strM164808n3.concat(string);
                strM164808n3.concat(C23296s.f85914c);
            }
        }
        webViewerParams.setUrl(strM164808n3);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(activity, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: o */
    public void mo63228o(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) VideoSelectActivity.class);
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: p */
    public void mo63229p(Activity activity, Fragment fragment, String courseId, String classId, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strConcat = String.format(C40492a.m164716U0(), courseId, "", 1);
        if (args != null) {
            String string = args.getString("url_append");
            if (!C26117w.m106867s(string)) {
                strConcat = strConcat.concat(string);
            }
        }
        webViewerParams.setUrl(strConcat);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(activity, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: q */
    public void mo63230q(Activity activity, Fragment fragment, int requestCode, InterfaceC33094g selectorCallback) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        if (selectorCallback == null) {
            C21592x.m85366d().m85374i(null);
            return;
        }
        Intent intentM84911qa = ResourceSelectorFragment.m84911qa(activity);
        if (intentM84911qa != null) {
            if (fragment != null) {
                fragment.startActivityForResult(intentM84911qa, requestCode);
            } else {
                activity.startActivityForResult(intentM84911qa, requestCode);
            }
        }
        C21592x.m85366d().m85374i(new a(selectorCallback));
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: r */
    public void mo63231r(Activity activity, InterfaceC33093f selectorCallback) {
        if (activity == null) {
            return;
        }
        if (selectorCallback == null) {
            C14123t.m54263b().m54276n(null);
        } else {
            C14123t.m54263b().m54276n(new b(selectorCallback));
        }
        C14123t.m54264f(activity);
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: s */
    public void mo63232s(Activity activity, Fragment fragment, int note_requestCode, int noteBook_requestCode, ArrayList<Parcelable> listSelected, int from, int selMaxCount) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        C18599q.m73210N(activity, fragment, note_requestCode, noteBook_requestCode, null, 0, 0);
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: t */
    public void mo63233t(Activity activity, Fragment fragment, JCameraConfig cameraConfig, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        if (fragment != null) {
            JCameraActivity.m58701k6(fragment, cameraConfig, requestCode);
        } else {
            JCameraActivity.m58700j6(activity, cameraConfig, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: v */
    public void mo63235v(Activity activity, Fragment fragment, String courseId, String classId, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164749c = C40492a.m164749c(courseId, classId);
        if (args != null) {
            String string = args.getString("url_append");
            if (!C26117w.m106867s(string)) {
                strM164749c = strM164749c.concat(string);
            }
        }
        webViewerParams.setUrl(strM164749c);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(activity, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (args != null) {
            intent.putExtras(args);
        }
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40521d
    /* renamed from: l */
    public void mo63225l(FragmentActivity activity, Fragment fragment, String courseId, String classId) {
        if (!C26117w.m106867s(classId)) {
            m63213B(activity, courseId, classId);
        } else {
            C6932e.m25629k(activity, courseId, activity, new e(activity));
        }
    }

    /* renamed from: z */
    public final void m63237z(FragmentActivity activity, Course course) {
        C6934g.m25647g().m25655H(activity, course.f23564id, course.name, 0, C6932e.m25622d(course));
    }
}

package com.chaoxing.mobile.group.topic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.p230ui.GroupTopicSettingActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.DataLoadThread;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.topic.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14536h {

    /* renamed from: f */
    public static final int f50215f = 1;

    /* renamed from: g */
    public static final int f50216g = 2;

    /* renamed from: h */
    public static final int f50217h = 3;

    /* renamed from: i */
    public static C14536h f50218i;

    /* renamed from: j */
    public static final int f50219j = 0;

    /* renamed from: a */
    public Handler f50220a = new Handler();

    /* renamed from: b */
    public List<h> f50221b = new ArrayList();

    /* renamed from: c */
    public List<g> f50222c = new ArrayList();

    /* renamed from: d */
    public e f50223d;

    /* renamed from: e */
    public f f50224e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.h$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ TopicFolder val$parentFolder;
        final /* synthetic */ Result val$result;

        public a(final Result val$result, final TopicFolder val$parentFolder) {
            this.val$result = val$result;
            this.val$parentFolder = val$parentFolder;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$result.getStatus() == 1) {
                C14536h.this.f50224e.mo54622b(this.val$parentFolder, this.val$result.getMessage());
            } else {
                C14536h.this.f50224e.mo54621a(this.val$result.getMessage());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.h$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ TopicFolder val$folder;
        final /* synthetic */ Result val$result;

        public b(final Result val$result, final TopicFolder val$folder) {
            this.val$result = val$result;
            this.val$folder = val$folder;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$result.getStatus() == 1) {
                C14536h.this.f50224e.mo54622b(this.val$folder, this.val$result.getMessage());
            } else {
                C14536h.this.f50224e.mo54621a(this.val$result.getMessage());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.h$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Result val$result;

        public c(final Result val$result) {
            this.val$result = val$result;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$result.getStatus() == 1) {
                C14536h.this.f50223d.mo54619c((TopicFolder) this.val$result.getData());
            } else {
                C14536h.this.f50223d.mo54620d(C14536h.this.m56052j(), this.val$result.getMessage());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.h$e */
    public interface e {
        /* renamed from: b */
        void mo54618b();

        /* renamed from: c */
        void mo54619c(TopicFolder folder);

        /* renamed from: d */
        void mo54620d(TopicFolder folder, String msg);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.h$f */
    public interface f {
        /* renamed from: a */
        void mo54621a(String str);

        /* renamed from: b */
        void mo54622b(TopicFolder folder, String str);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.h$g */
    public interface g {
        /* renamed from: a */
        void mo53922a(TopicFolder currentOpenFolder);

        /* renamed from: b */
        void mo53923b(TopicFolder beforeFolder, TopicFolder nowFolder, TopicFolder folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.h$h */
    public interface h {
        /* renamed from: a */
        void mo53914a(TopicFolder parentFolder);

        /* renamed from: b */
        void mo53915b(TopicFolder before, TopicFolder folder, Topic topic);
    }

    /* renamed from: i */
    public void m56051i() {
        this.f50223d = null;
        this.f50224e = null;
    }

    /* renamed from: y */
    public final void m56064y(Result result, Context appContext) {
        try {
            TopicFolderListResult topicFolderListResult = (TopicFolderListResult) C41243d.m166798a().m107935r(result.getRawData(), TopicFolderListResult.class);
            if (topicFolderListResult.getResult() != 1) {
                result.setStatus(0);
                result.setMessage(topicFolderListResult.getErrorMsg());
                return;
            }
            result.setStatus(1);
            TopicFolder topicFolderM56052j = m56052j();
            topicFolderM56052j.setFolders(topicFolderListResult.getData());
            m56050h(topicFolderM56052j);
            result.setData(topicFolderM56052j);
            result.setMessage(topicFolderListResult.getMsg());
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            if (appContext == null) {
                return;
            }
            result.setMessage(C26119y.m106895L(appContext, e11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.h$d */
    public class d implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public Group f50225a;

        /* renamed from: b */
        public TopicFolder f50226b;

        public d(TopicFolder folder) {
            this.f50226b = folder;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(Context appContext, boolean loadStatus, int loaderId, final Result result) {
            if (loaderId == 1) {
                C14536h.this.m56064y(result, appContext);
                C14536h.this.m56054l(appContext, result);
            } else if (loaderId == 2) {
                DataParser.parseResultStatus(appContext, result);
                C14536h.this.m56055m(this.f50226b, result);
            } else {
                if (loaderId != 3) {
                    return;
                }
                DataParser.parseResultStatus(appContext, result);
                C14536h.this.m56056n(result, this.f50226b);
            }
        }

        public d() {
        }

        public d(Group group) {
            this.f50225a = group;
        }
    }

    /* renamed from: a */
    public static void m56037a(Context context, TopicFolder folder, Group group) {
        Intent intent = new Intent(context, (Class<?>) GroupTopicSettingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        bundle.putParcelable("folder", folder);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: o */
    public static void m56044o(Activity activity, TopicFolder folder, Group group, ArrayList<TopicFolder> folderList, ArrayList<Topic> selectTopics, CourseGroupClassItem item, int requestCode) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        bundle.putParcelable("mfolder", folder);
        bundle.putParcelable("courseGroupClassInfo", item);
        bundle.putParcelableArrayList("movedFolderList", folderList);
        bundle.putParcelableArrayList(TopicFolderListFragment.f49712H, selectTopics);
        bundle.putInt("option", 2);
        Intent intent = new Intent(activity, (Class<?>) TopicFolderListActivity.class);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: p */
    public static void m56045p(Context context, Group group, TopicFolder parentFolder, TopicFolder moveFolder, CourseGroupClassItem item) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        bundle.putParcelable("mfolder", parentFolder);
        bundle.putParcelable("courseGroupClassInfo", item);
        bundle.putParcelable("folder", moveFolder);
        bundle.putInt("option", 1);
        Intent intent = new Intent(context, (Class<?>) TopicFolderListActivity.class);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: t */
    public static C14536h m56046t() {
        if (f50218i == null) {
            synchronized (C14536h.class) {
                try {
                    if (f50218i == null) {
                        f50218i = new C14536h();
                    }
                } finally {
                }
            }
        }
        return f50218i;
    }

    /* renamed from: A */
    public void m56047A(h listener) {
        if (this.f50221b.contains(listener)) {
            return;
        }
        this.f50221b.add(listener);
    }

    /* renamed from: B */
    public boolean m56048B(g listener) {
        return this.f50222c.remove(listener);
    }

    /* renamed from: C */
    public boolean m56049C(h listener) {
        return this.f50221b.remove(listener);
    }

    /* renamed from: j */
    public TopicFolder m56052j() {
        TopicFolder topicFolder = new TopicFolder();
        topicFolder.setId(0);
        topicFolder.setName(C6759c.m24571b(C8207R.string.comment_root_folder));
        topicFolder.setFolders(new ArrayList());
        return topicFolder;
    }

    /* renamed from: k */
    public void m56053k() {
        this.f50221b.clear();
        this.f50222c.clear();
        this.f50224e = null;
    }

    /* renamed from: l */
    public final void m56054l(final Context context, final Result result) {
        if (this.f50223d == null) {
            return;
        }
        this.f50220a.post(new c(result));
    }

    /* renamed from: m */
    public final void m56055m(final TopicFolder folder, final Result result) {
        if (this.f50224e == null) {
            return;
        }
        this.f50220a.post(new b(result, folder));
    }

    /* renamed from: n */
    public final void m56056n(final Result result, final TopicFolder parentFolder) {
        if (this.f50224e == null) {
            return;
        }
        this.f50220a.post(new a(result, parentFolder));
    }

    /* renamed from: q */
    public void m56057q(Context context, Group group, String tags, e listener) {
        this.f50223d = listener;
        if (group == null || context == null || listener == null) {
            return;
        }
        DataLoadThread dataLoadThread = new DataLoadThread(context.getApplicationContext(), 1, C21883s.m86664E8(group.getId(), tags, AccountManager.m97946E().m97969F().getPuid()));
        dataLoadThread.setOnCompleteListener(new d(group));
        dataLoadThread.loadData();
    }

    /* renamed from: r */
    public void m56058r(Context context, Account info, TopicFolder parentFolder, TopicFolder folder, Group group, f callBack) {
        this.f50224e = callBack;
        if (callBack == null) {
            return;
        }
        callBack.onStart();
        DataLoadThread dataLoadThread = new DataLoadThread(context.getApplicationContext(), 3, C21883s.m86780M5(folder.getFolder_uuid(), parentFolder.getId(), folder.getName(), info.getPuid(), group.getBbsid()));
        dataLoadThread.setOnCompleteListener(new d(parentFolder));
        dataLoadThread.loadData();
    }

    /* renamed from: s */
    public void m56059s(Context context, Account userInfo, TopicFolder folder, Topic topic, f callBack) {
        this.f50224e = callBack;
        if (callBack == null) {
            return;
        }
        callBack.onStart();
        DataLoadThread dataLoadThread = new DataLoadThread(context.getApplicationContext(), 2, C21883s.m87116ja(userInfo.getPuid(), topic.getUuid() + "", folder.getId() + "", folder.getFolder_uuid(), topic.getBbsid()));
        dataLoadThread.setOnCompleteListener(new d(folder));
        dataLoadThread.loadData();
    }

    /* renamed from: u */
    public void m56060u(TopicFolder before, TopicFolder folder, Topic topic) {
        Iterator<h> it = this.f50221b.iterator();
        while (it.hasNext()) {
            it.next().mo53915b(before, folder, topic);
        }
    }

    /* renamed from: v */
    public void m56061v(TopicFolder beforeFolder, TopicFolder nowFolder, TopicFolder folder) {
        Iterator<g> it = this.f50222c.iterator();
        while (it.hasNext()) {
            it.next().mo53923b(beforeFolder, nowFolder, folder);
        }
    }

    /* renamed from: w */
    public void m56062w(TopicFolder folder) {
        Iterator<g> it = this.f50222c.iterator();
        while (it.hasNext()) {
            it.next().mo53922a(folder);
        }
    }

    /* renamed from: x */
    public void m56063x(TopicFolder parentFolder) {
        Iterator<h> it = this.f50221b.iterator();
        while (it.hasNext()) {
            it.next().mo53914a(parentFolder);
        }
    }

    /* renamed from: z */
    public void m56065z(g listener) {
        if (this.f50222c.contains(listener)) {
            return;
        }
        this.f50222c.add(listener);
    }

    /* renamed from: h */
    public final void m56050h(TopicFolder rootFolder) {
        List<TopicFolder> folders = rootFolder.getFolders();
        if (folders == null) {
            folders = new ArrayList<>();
        }
        for (TopicFolder topicFolder : folders) {
            topicFolder.setParentFolder(rootFolder);
            m56050h(topicFolder);
        }
    }
}

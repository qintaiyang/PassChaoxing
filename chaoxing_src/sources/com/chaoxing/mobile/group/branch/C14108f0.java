package com.chaoxing.mobile.group.branch;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicFolderUnreadMessage;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.dao.C14152n;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.LoaderHelper;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import jm.C35164d;
import org.greenrobot.eventbus.EventBus;
import p514df.C32548f;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.branch.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14108f0 {

    /* renamed from: e */
    public static final String f48415e = "topicArgsBean";

    /* renamed from: f */
    public static C14108f0 f48416f = new C14108f0();

    /* renamed from: a */
    public Handler f48417a = new Handler();

    /* renamed from: b */
    public Set<String> f48418b = new HashSet();

    /* renamed from: c */
    public Set<i> f48419c = new HashSet();

    /* renamed from: d */
    public Set<f> f48420d = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.f0$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ int val$isPraise;
        final /* synthetic */ String val$uuid;

        public a(final Context val$appContext, final String val$apiUrl, final int val$isPraise, final String val$uuid) {
            this.val$appContext = val$appContext;
            this.val$apiUrl = val$apiUrl;
            this.val$isPraise = val$isPraise;
            this.val$uuid = val$uuid;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultLoad = new LoaderHelper().load(this.val$appContext, this.val$apiUrl);
            if (!C26117w.m106865q(resultLoad.getRawData())) {
                DataParser.parseResultStatus(this.val$appContext, resultLoad);
            }
            int i11 = this.val$isPraise;
            if (resultLoad.getStatus() == 1) {
                if (this.val$isPraise == 0) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
            } else if (resultLoad.getStatus() == 0) {
                i11 = 3;
            }
            C14108f0.this.m54206F(this.val$uuid, i11, resultLoad.getMessage());
            C14108f0.this.f48418b.remove(this.val$uuid);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.f0$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$errorMsg;
        final /* synthetic */ int val$status;
        final /* synthetic */ String val$uuid;

        public b(final String val$uuid, final int val$status, final String val$errorMsg) {
            this.val$uuid = val$uuid;
            this.val$status = val$status;
            this.val$errorMsg = val$errorMsg;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (i iVar : C14108f0.this.f48419c) {
                if (iVar != null) {
                    iVar.mo53929c(this.val$uuid, this.val$status, this.val$errorMsg);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.f0$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ h val$listener;
        final /* synthetic */ Topic val$topic;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.f0$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                c cVar = c.this;
                h hVar = cVar.val$listener;
                if (hVar != null) {
                    hVar.mo53937b(cVar.val$topic, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(final Context val$appContext, final String val$apiUrl, final h val$listener, final Topic val$topic) {
            this.val$appContext = val$appContext;
            this.val$apiUrl = val$apiUrl;
            this.val$listener = val$listener;
            this.val$topic = val$topic;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultLoad = new LoaderHelper().load(this.val$appContext, this.val$apiUrl);
            if (!C26117w.m106865q(resultLoad.getRawData())) {
                DataParser.parseResultStatus(this.val$appContext, resultLoad);
            }
            C14108f0.this.f48417a.post(new a(resultLoad));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.f0$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ h val$listener;
        final /* synthetic */ Topic val$topic;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.f0$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                d dVar = d.this;
                h hVar = dVar.val$listener;
                if (hVar != null) {
                    hVar.mo53937b(dVar.val$topic, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public d(final Context val$appContext, final String val$apiUrl, final h val$listener, final Topic val$topic) {
            this.val$appContext = val$appContext;
            this.val$apiUrl = val$apiUrl;
            this.val$listener = val$listener;
            this.val$topic = val$topic;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultLoad = new LoaderHelper().load(this.val$appContext, this.val$apiUrl);
            if (!C26117w.m106865q(resultLoad.getRawData())) {
                DataParser.parseResultStatus(this.val$appContext, resultLoad);
            }
            C14108f0.this.f48417a.post(new a(resultLoad));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.f0$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ h val$listener;
        final /* synthetic */ Topic val$topic;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.f0$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                e eVar = e.this;
                h hVar = eVar.val$listener;
                if (hVar != null) {
                    hVar.mo53937b(eVar.val$topic, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public e(final Context val$appContext, final String val$apiUrl, final h val$listener, final Topic val$topic) {
            this.val$appContext = val$appContext;
            this.val$apiUrl = val$apiUrl;
            this.val$listener = val$listener;
            this.val$topic = val$topic;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultLoad = new LoaderHelper().load(this.val$appContext, this.val$apiUrl);
            if (!C26117w.m106865q(resultLoad.getRawData())) {
                DataParser.parseResultStatus(this.val$appContext, resultLoad);
            }
            C14108f0.this.f48417a.post(new a(resultLoad));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.f0$f */
    public interface f {
        /* renamed from: a */
        void mo53583a(String groupId, int status);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.f0$g */
    public interface g {
        /* renamed from: a */
        void m54228a(TopicFolder folder);

        /* renamed from: b */
        void m54229b(TopicFolder folder, Result result);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.f0$h */
    public interface h {
        /* renamed from: a */
        void mo53936a(Topic topic);

        /* renamed from: b */
        void mo53937b(Topic topic, Result result);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.f0$i */
    public interface i {
        /* renamed from: a */
        void mo53927a();

        /* renamed from: b */
        void mo53928b(Topic topic);

        /* renamed from: c */
        void mo53929c(String uuid, int status, String meass);

        /* renamed from: d */
        void mo53930d(Topic topic);

        /* renamed from: e */
        void mo53931e();

        /* renamed from: f */
        void mo53932f(Topic topic);

        /* renamed from: g */
        void mo53933g(Topic topic);

        /* renamed from: h */
        void mo53934h(Topic topic);
    }

    /* renamed from: l */
    public static boolean m54199l(Topic topic) {
        return (topic == null || topic.getUserAuth() == null || topic.getUserAuth().getGroupAuth() == null || topic.getUserAuth().getGroupAuth().getAddMem() != 1) ? false : true;
    }

    /* renamed from: n */
    public final boolean m54215n(Activity mActivity, Topic topic) {
        List<TopicImage> content_imgs;
        return topic != null && (content_imgs = topic.getContent_imgs()) != null && content_imgs.size() >= 9 && !C33960f.m137142r(mActivity) && C33960f.m137136l(mActivity) && C39327a.f143008N;
    }

    /* renamed from: q */
    public void m54218q(Activity activity, Group group, Topic topic, ArrayList<TopicFolder> folderList, int requestCode, boolean needShowDialogFlag, int from, CourseGroupClassItem mCourseGroupInfo) {
        m54219r(activity, group, topic, folderList, requestCode, needShowDialogFlag, from, mCourseGroupInfo, null);
    }

    /* renamed from: s */
    public void m54220s(Activity activity, Group group, Topic topic, ArrayList<TopicFolder> folderList, int requestCode, boolean needShowDialogFlag, int from, CourseGroupClassItem mCourseGroupInfo, ChatCourseInfo chatCourseInfo, String clazzInfo) {
        C35164d.m139658h(3);
        Bundle bundle = new Bundle();
        if (chatCourseInfo != null) {
            bundle.putInt(C10883e.f36845b, C10883e.f36854f0);
            bundle.putParcelable("clazzData", chatCourseInfo);
        }
        bundle.putInt("from", from);
        if (topic != null) {
            C12265d.m47318b().m47322e("topic", topic);
        }
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
        bundle.putParcelable("courseGroupClassInfo", mCourseGroupInfo);
        bundle.putParcelableArrayList("folderlist", folderList);
        bundle.putString("topicClazzInfo", clazzInfo);
        Intent intent = new Intent(activity, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        if (requestCode == 0) {
            activity.startActivity(intent);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: t */
    public void m54221t(Activity activity, Group group, Topic topic, ArrayList<TopicFolder> folderList, CourseGroupClassItem info, int from) {
        m54218q(activity, group, topic, folderList, 0, true, from, info);
    }

    /* renamed from: h */
    public static C14108f0 m54197h() {
        return f48416f;
    }

    /* renamed from: i */
    public static int m54198i(Topic topic) {
        if (topic == null) {
            return 0;
        }
        try {
            return Integer.parseInt(topic.getMyReplysCount());
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: A */
    public void m54201A(i listener) {
        this.f48419c.add(listener);
    }

    /* renamed from: C */
    public void m54203C(Topic topic) {
        for (i iVar : this.f48419c) {
            if (iVar != null) {
                iVar.mo53933g(topic);
            }
        }
    }

    /* renamed from: E */
    public void m54205E(Topic topic) {
        for (i iVar : this.f48419c) {
            if (iVar != null) {
                iVar.mo53932f(topic);
            }
        }
    }

    /* renamed from: F */
    public void m54206F(final String uuid, final int status, String errorMsg) {
        this.f48417a.post(new b(uuid, status, errorMsg));
    }

    /* renamed from: G */
    public boolean m54207G(Context context, String folderid, String groupId, String uid, long time) {
        TopicFolderUnreadMessage topicFolderUnreadMessage = new TopicFolderUnreadMessage();
        topicFolderUnreadMessage.setFolderId(folderid);
        topicFolderUnreadMessage.setGroupId(groupId);
        topicFolderUnreadMessage.setUid(uid);
        topicFolderUnreadMessage.setLastUpdateTime(time);
        topicFolderUnreadMessage.setCancelUnreadMsgRemind(true);
        return C14152n.m54511k(context, "uid").m54518p(topicFolderUnreadMessage);
    }

    /* renamed from: H */
    public void m54208H(Topic topic) {
        for (i iVar : this.f48419c) {
            if (iVar != null) {
                iVar.mo53934h(topic);
            }
        }
    }

    /* renamed from: d */
    public void m54209d(Topic topic) {
        for (i iVar : this.f48419c) {
            if (iVar != null) {
                iVar.mo53928b(topic);
            }
        }
    }

    /* renamed from: e */
    public void m54210e(String groupId, int status) {
        for (f fVar : this.f48420d) {
            if (fVar != null) {
                fVar.mo53583a(groupId, status);
            }
        }
    }

    /* renamed from: g */
    public void m54212g(Topic topic) {
        if (m54214k(topic)) {
            EventBus.getDefault().post(new C32548f(1));
        }
        for (i iVar : this.f48419c) {
            if (iVar != null) {
                iVar.mo53930d(topic);
            }
        }
    }

    /* renamed from: o */
    public void m54216o() {
        for (i iVar : this.f48419c) {
            if (iVar != null) {
                iVar.mo53927a();
            }
        }
    }

    /* renamed from: p */
    public Intent m54217p(Context context, TopicArgsBean topicArgsBean) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(f48415e, topicArgsBean);
        Intent intent = new Intent(context, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        return intent;
    }

    /* renamed from: r */
    public void m54219r(Activity activity, Group group, Topic topic, ArrayList<TopicFolder> folderList, int requestCode, boolean needShowDialogFlag, int from, CourseGroupClassItem mCourseGroupInfo, ChatCourseInfo chatCourseInfo) {
        m54220s(activity, group, topic, folderList, requestCode, needShowDialogFlag, from, mCourseGroupInfo, chatCourseInfo, "");
    }

    /* renamed from: u */
    public void m54222u(Activity activity, TopicArgsBean topicArgsBean, int requestCode) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(f48415e, topicArgsBean);
        new Intent(activity, (Class<?>) TopicBodyActivity.class).putExtra("args", bundle);
    }

    /* renamed from: w */
    public void m54224w() {
        for (i iVar : this.f48419c) {
            if (iVar != null) {
                iVar.mo53931e();
            }
        }
    }

    /* renamed from: x */
    public void m54225x(f listener) {
        this.f48420d.remove(listener);
    }

    /* renamed from: y */
    public void m54226y(i listener) {
        this.f48419c.remove(listener);
    }

    /* renamed from: z */
    public void m54227z(f listener) {
        this.f48420d.add(listener);
    }

    /* renamed from: m */
    public static boolean m54200m(Topic topic) {
        boolean z11;
        if (!m54199l(topic) && topic != null && topic.getQuoteInfo() != null && topic.getQuoteInfo().getReplySetting() != null) {
            int allowViewReply = topic.getQuoteInfo().getReplySetting().getAllowViewReply();
            if (!C26117w.m106867s(topic.getMyReplysCount()) && !C26117w.m106852d("0", topic.getMyReplysCount())) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (allowViewReply == 0 && z11) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B */
    public void m54202B(Context context, final Topic topic, final h listener) {
        String strM87177nb;
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (topic.getChoice() == 0) {
            strM87177nb = C21883s.m87285v(topic.getUuid(), AccountManager.m97946E().m97969F().getPuid(), topic.getBbsid());
        } else {
            strM87177nb = C21883s.m87177nb(topic.getUuid(), AccountManager.m97946E().m97969F().getPuid(), topic.getBbsid());
        }
        String str = strM87177nb;
        if (listener != null) {
            listener.mo53936a(topic);
        }
        new Thread(new e(applicationContext, str, listener, topic)).start();
    }

    /* renamed from: D */
    public void m54204D(Context context, final Topic topic, final h listener) {
        String strM86713Hc;
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (topic.getTop() == 0) {
            strM86713Hc = C21883s.m87088hc(topic.getUuid(), topic.getId());
        } else {
            strM86713Hc = C21883s.m86713Hc(topic.getUuid(), topic.getId());
        }
        String str = strM86713Hc;
        if (listener != null) {
            listener.mo53936a(topic);
        }
        new Thread(new d(applicationContext, str, listener, topic)).start();
    }

    /* renamed from: f */
    public void m54211f(Context context, Group group, final Topic topic, String reason, final h listener) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String strM87242s1 = C21883s.m87242s1(AccountManager.m97946E().m97969F().getPuid(), group.getId(), group.getBbsid(), topic.getUuid(), String.valueOf(topic.getId()), reason);
        if (listener != null) {
            listener.mo53936a(topic);
        }
        new Thread(new c(applicationContext, strM87242s1, listener, topic)).start();
    }

    /* renamed from: j */
    public long m54213j(Context context, String folderid, String uid) {
        TopicFolderUnreadMessage topicFolderUnreadMessageM54516m = C14152n.m54511k(context, uid).m54516m(folderid);
        if (topicFolderUnreadMessageM54516m == null) {
            return 0L;
        }
        return topicFolderUnreadMessageM54516m.getLastUpdateTime();
    }

    /* renamed from: k */
    public final boolean m54214k(Topic topic) {
        if (!C26117w.m106867s(topic.getUuid()) && topic.getUuid().contains("_topicDiscuss")) {
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public void m54223v(Context context, Topic topic) {
        String strM86858S;
        String uuid = topic.getUuid();
        int isPraise = topic.getIsPraise();
        if (AccountManager.m97946E().m98012c0() || this.f48418b.contains(uuid)) {
            return;
        }
        this.f48418b.add(uuid);
        if (isPraise == 0) {
            strM86858S = C21883s.m86883Ta(uuid, AccountManager.m97946E().m97969F().getPuid(), topic.getBbsid());
        } else {
            strM86858S = C21883s.m86858S(uuid, AccountManager.m97946E().m97969F().getPuid(), topic.getBbsid());
        }
        new Thread(new a(context.getApplicationContext(), strM86858S, isPraise, uuid)).start();
    }
}

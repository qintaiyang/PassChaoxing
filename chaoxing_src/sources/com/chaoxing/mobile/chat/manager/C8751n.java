package com.chaoxing.mobile.chat.manager;

import ae.C0133a;
import af.C0139f;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import ax.C2815a;
import cf.InterfaceC3186a;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.PPTActiveController;
import com.chaoxing.fanya.common.model.OpenClassInfo;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.SplashActivity;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttOnlineFileBean;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.PacketReceiveInfo;
import com.chaoxing.mobile.chat.bean.BaseUser;
import com.chaoxing.mobile.chat.bean.MsgReadUserInfo;
import com.chaoxing.mobile.chat.bean.MsgReadUsers;
import com.chaoxing.mobile.chat.dao.cmd.ChatCmdMessageBean;
import com.chaoxing.mobile.chat.dao.cmd.ChatCmdMessageDatabase;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.chat.util.C10006b0;
import com.chaoxing.mobile.chat.util.C10008c0;
import com.chaoxing.mobile.chat.util.C10011e;
import com.chaoxing.mobile.chat.util.C10014f0;
import com.chaoxing.mobile.chat.util.C10030o;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.chat.util.LogcatUtils;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.course.screenRecorder.ScreenCaptureConfig;
import com.chaoxing.mobile.exam.bean.LiveControlConfig;
import com.chaoxing.mobile.intelligentclassroom.C16180z0;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.main.branch.C16961r;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.push.p245po.AppAlert;
import com.chaoxing.mobile.push.p245po.AppAlertData;
import com.chaoxing.mobile.push.p245po.AppAlertInfo;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.C22894j;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.InterfaceC24744a;
import com.coremedia.iso.boxes.TrackReferenceTypeBox;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.google.gson.C26861d;
import com.google.gson.Gson;
import com.google.gson.ToNumberPolicy;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.chat.EMChatManager;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessageBody;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.EasyUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.AnalyticsConfig;
import de.C32535s;
import ga.C33328b;
import ie.C33960f;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import ke.C35304b;
import kh.C35312a;
import kh.C35313b;
import mg.C37746a;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p1063wv.C41243d;
import p514df.C32545d0;
import p514df.C32555i0;
import p514df.C32561l0;
import p514df.C32586y;
import p678j9.C35095f;
import p746lm.InterfaceC37480f;
import p961t9.C40262a;
import p963tb.C40267b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8751n extends C10880b {

    /* renamed from: d */
    public static final String f29035d = "ChatCmdManager";

    /* renamed from: e */
    public static Executor f29036e = C10881c.m41482b(10, 10, 9999);

    /* renamed from: f */
    public static C8751n f29037f;

    /* renamed from: b */
    public long f29038b;

    /* renamed from: c */
    public Handler f29039c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.n$a */
    public class a implements InterfaceC24744a {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f29040a;

        /* renamed from: b */
        public final /* synthetic */ Context f29041b;

        public a(final ClassCastScreenManager val$manager, final Context val$context) {
            this.f29040a = val$manager;
            this.f29041b = val$context;
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: a */
        public void mo33693a(int result) {
            C6335d.m22919d().m23008u().mo22909i(C8751n.f29035d, "updateScreenState = " + result);
            this.f29040a.m101121Z(result);
            String strM101132p = ClassCastScreenManager.m101093h().m101132p(this.f29041b);
            if (!TextUtils.isEmpty(strM101132p)) {
                if (C33328b.m135101a(this.f29041b)) {
                    PPTActiveController.m25585e().m25590i(strM101132p, ClassCastScreenManager.m101093h().m101127k(this.f29041b), 0, 1);
                    return;
                }
                return;
            }
            PPTActiveController.m25585e().m25589h();
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        public void onError(String msg) {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: f */
        public void mo33694f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$b */
    public class b implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f29043a;

        public b(final EMMessage val$message) {
            this.f29043a = val$message;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            EMConversation.EMConversationType eMConversationTypeMsgType2ConversationType;
            NBSRunnableInstrumentation.preRunMethod(this);
            long longAttribute = this.f29043a.getLongAttribute("timestamp", 0L);
            if (longAttribute == 0) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            String stringAttribute = this.f29043a.getStringAttribute("conversationId", null);
            C6335d.m22919d().m23008u().mo22909i(C8751n.f29035d, "msgReadSync..." + stringAttribute);
            if (TextUtils.isEmpty(stringAttribute)) {
                if (this.f29043a.direct() != EMMessage.Direct.SEND) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                stringAttribute = this.f29043a.conversationId();
            }
            int intAttribute = this.f29043a.getIntAttribute("conversationType", -1);
            if (intAttribute != -1) {
                if (intAttribute == 1) {
                    eMConversationTypeMsgType2ConversationType = EMConversation.EMConversationType.GroupChat;
                } else {
                    eMConversationTypeMsgType2ConversationType = EMConversation.EMConversationType.Chat;
                }
            } else {
                eMConversationTypeMsgType2ConversationType = EMConversation.msgType2ConversationType(this.f29043a.getMsgId(), this.f29043a.getChatType());
            }
            C8717g0.m33255T1(stringAttribute, false);
            if (eMConversationTypeMsgType2ConversationType == EMConversation.EMConversationType.Chat) {
                C8717g0.m33249Q1(stringAttribute, false);
            }
            if (eMConversationTypeMsgType2ConversationType == EMConversation.EMConversationType.GroupChat) {
                C8717g0.m33310t0().m33353W(stringAttribute);
                C8717g0.m33310t0().m33350V(stringAttribute);
                C8717g0.m33310t0().m33355X(stringAttribute);
            }
            if (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), this.f29043a.getFrom())) {
                C8705d3.m33038b().m33039c(stringAttribute, eMConversationTypeMsgType2ConversationType, longAttribute);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$c */
    public class c implements InterfaceC40498c<Object> {
        public c() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC3186a interfaceC3186aMo32531h = ChatCmdMessageDatabase.m32530i(C8751n.this.f36805a).mo32531h();
            List<ChatCmdMessageBean> all = interfaceC3186aMo32531h.getAll();
            if (all != null) {
                C6335d.m22919d().m23008u().mo22909i(C8751n.f29035d, "dispatchLocalCMD = " + all.size());
                Gson gsonM107979e = new C26861d().m107972A(ToNumberPolicy.LAZILY_PARSED_NUMBER).m107979e();
                for (ChatCmdMessageBean chatCmdMessageBean : all) {
                    try {
                        EMMessage eMMessageM33646C0 = C8751n.this.m33646C0(gsonM107979e, chatCmdMessageBean);
                        if (eMMessageM33646C0 != null) {
                            C8751n.this.m33664V(eMMessageM33646C0, true);
                        }
                        interfaceC3186aMo32531h.delete(chatCmdMessageBean.getMessageId());
                    } catch (Exception e11) {
                        C6335d.m22919d().m23008u().mo22903b(C8751n.f29035d, "dispatchLocalCMD e", e11);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.n$d */
    public class d extends C2815a<Map<String, Object>> {
        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.n$e */
    public class e extends Thread {
        final /* synthetic */ EMMessage val$message;

        public e(final EMMessage val$message) {
            this.val$message = val$message;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                ChatCmdMessageBean chatCmdMessageBean = new ChatCmdMessageBean();
                chatCmdMessageBean.setMessageId(this.val$message.getMsgId());
                chatCmdMessageBean.setAction(((EMCmdMessageBody) this.val$message.getBody()).action());
                chatCmdMessageBean.setConversationId(this.val$message.conversationId());
                chatCmdMessageBean.setChatType(this.val$message.getChatType() == EMMessage.ChatType.Chat ? 0 : 1);
                chatCmdMessageBean.setFrom(this.val$message.getFrom());
                chatCmdMessageBean.setTo(this.val$message.getTo());
                chatCmdMessageBean.setExtStr(new C26861d().m107972A(ToNumberPolicy.LAZILY_PARSED_NUMBER).m107979e().m107913D(this.val$message.ext()));
                chatCmdMessageBean.setTimestamp(this.val$message.getMsgTime());
                ChatCmdMessageDatabase.m32530i(C8751n.this.f36805a).mo32531h().mo5483c(chatCmdMessageBean);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(C8751n.f29035d, "addCMDMessageToDB", e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.n$f */
    public class f implements InterfaceC40499d<OpenClassInfo> {

        /* renamed from: a */
        public final /* synthetic */ String f29047a;

        /* renamed from: b */
        public final /* synthetic */ ChatCourseInfo f29048b;

        public f(final String val$chatId, final ChatCourseInfo val$chatCourseInfo) {
            this.f29047a = val$chatId;
            this.f29048b = val$chatCourseInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(OpenClassInfo openClassInfo) {
            if (openClassInfo != null) {
                C8751n.this.m33680l0(this.f29047a, this.f29048b);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$g */
    public class g implements InterfaceC40498c<OpenClassInfo> {

        /* renamed from: a */
        public final /* synthetic */ String f29050a;

        public g(final String val$chatId) {
            this.f29050a = val$chatId;
        }

        /* renamed from: a */
        public OpenClassInfo m33696a() throws InterruptedException {
            OpenClassInfo data;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<Result<OpenClassInfo>> c39533e0Execute = ((InterfaceC41629a) C32535s.m132431c(C40267b.f146621k).m160426g(InterfaceC41629a.class)).m168593u("", this.f29050a).execute();
                if (c39533e0Execute != null && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getStatus() == 1 && (data = c39533e0Execute.m160413a().getData()) != null) {
                    for (Activity activityM30980n = C8104e.m30969l().m30980n(); activityM30980n instanceof SplashActivity; activityM30980n = C8104e.m30969l().m30980n()) {
                        Thread.sleep(3000L);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return data;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ OpenClassInfo doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            OpenClassInfo openClassInfoM33696a = m33696a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return openClassInfoM33696a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$h */
    public class h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$chatId;
        final /* synthetic */ ChatCourseInfo val$courseInfo;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.n$h$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                Intent intent;
                if (h.this.val$courseInfo != null) {
                    intent = new Intent(C8751n.this.f36805a, (Class<?>) CourseChatActivity.class);
                    intent.putExtra("chatCourseInfo", h.this.val$courseInfo);
                } else {
                    intent = new Intent(C8751n.this.f36805a, (Class<?>) ChattingActivity.class);
                }
                intent.putExtra("imGroupName", h.this.val$chatId);
                intent.setFlags(268435456);
                Intent intent2 = new Intent(C8751n.this.f36805a, (Class<?>) MainTabActivity.class);
                intent2.setFlags(67108864);
                intent2.addFlags(536870912);
                h hVar = h.this;
                C8751n.this.m33644A0(hVar.val$activity, new Intent[]{intent2, intent});
            }
        }

        public h(final Activity val$activity, final ChatCourseInfo val$courseInfo, final String val$chatId) {
            this.val$activity = val$activity;
            this.val$courseInfo = val$courseInfo;
            this.val$chatId = val$chatId;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CustomerDialog customerDialog = new CustomerDialog(this.val$activity);
            customerDialog.m24858C("《" + this.val$courseInfo.getCoursename() + "》开始上课了，是否进入学习？").m24867L(C25727R.string.dialog_confirm_button, new a()).m24862G(C25727R.string.dialog_cancel_button, null);
            customerDialog.show();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$i */
    public class i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ AppAlert val$appAlert;
        final /* synthetic */ AppAlertData val$appAlertData;
        final /* synthetic */ AppAlertInfo val$appAlertInfo;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.n$i$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.n$i$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.n$i$c */
        public class c implements DialogInterface.OnClickListener {
            public c() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                i iVar = i.this;
                C8751n.this.m33683o0(iVar.val$appAlertData);
            }
        }

        public i(final Activity val$activity, final AppAlertInfo val$appAlertInfo, final AppAlert val$appAlert, final AppAlertData val$appAlertData) {
            this.val$activity = val$activity;
            this.val$appAlertInfo = val$appAlertInfo;
            this.val$appAlert = val$appAlert;
            this.val$appAlertData = val$appAlertData;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CustomerDialog customerDialog = new CustomerDialog(this.val$activity);
            String okTitle = this.val$appAlertInfo.getOkTitle();
            if (TextUtils.isEmpty(okTitle)) {
                okTitle = C8751n.this.f36805a.getString(C8207R.string.ok_button);
            }
            String cancelTitle = this.val$appAlertInfo.getCancelTitle();
            if (TextUtils.isEmpty(cancelTitle)) {
                cancelTitle = C8751n.this.f36805a.getString(C8207R.string.ok_button);
            }
            if (!TextUtils.isEmpty(this.val$appAlertInfo.getTitle())) {
                customerDialog.m24879v(this.val$appAlertInfo.getTitle());
            }
            C8751n.this.m33692y0(this.val$appAlertInfo, 1);
            if (this.val$appAlert.getType() == 1) {
                customerDialog.m24858C(this.val$appAlertInfo.getMsg()).m24866K(okTitle, new a()).show();
            } else {
                customerDialog.m24858C(this.val$appAlertInfo.getMsg()).m24869N(okTitle, new c()).m24864I(cancelTitle, new b()).show();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.n$j */
    public class j implements InterfaceC39534f<String> {
        public j() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$k */
    public class k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$message;

        public k(final EMMessage val$message) {
            this.val$message = val$message;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8751n.this.m33670b0(this.val$message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$l */
    public class l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$fromDB;
        final /* synthetic */ EMMessage val$message;

        public l(final EMMessage val$message, final boolean val$fromDB) {
            this.val$message = val$message;
            this.val$fromDB = val$fromDB;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8751n.this.m33679k0(this.val$message, this.val$fromDB);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$m */
    public class m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$message;

        public m(final EMMessage val$message) {
            this.val$message = val$message;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            String string;
            String string2;
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = "";
            int i11 = 0;
            try {
                JSONObject jSONObjectAttribute = this.val$message.getJSONObjectAttribute("data");
                if (jSONObjectAttribute == null) {
                    string2 = "";
                    string = string2;
                } else {
                    i11 = jSONObjectAttribute.getInt("screenShareType");
                    string = jSONObjectAttribute.getString("classId");
                    try {
                        string2 = jSONObjectAttribute.getString("courseId");
                    } catch (Exception e11) {
                        e = e11;
                        e.printStackTrace();
                        string2 = "";
                        if (string == null) {
                        }
                        if (string2 != null) {
                        }
                        C16180z0.m62533f(C8751n.this.f36805a, i11, string, str);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            } catch (Exception e12) {
                e = e12;
                string = "";
            }
            if (string == null) {
                string = "";
            }
            if (string2 != null) {
                str = string2;
            }
            C16180z0.m62533f(C8751n.this.f36805a, i11, string, str);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$n */
    public class n implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$message;

        public n(final EMMessage val$message) {
            this.val$message = val$message;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8751n.this.m33681m0(this.val$message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$o */
    public class o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$message;

        public o(final EMMessage val$message) {
            this.val$message = val$message;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8751n.this.m33652H(this.val$message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$p */
    public class p implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$message;

        public p(final EMMessage val$message) {
            this.val$message = val$message;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8751n.this.m33645B0(this.val$message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n$q */
    public class q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$message;

        public q(final EMMessage val$message) {
            this.val$message = val$message;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8751n.this.m33684p0(this.val$message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.n$r */
    public class r extends C2815a<List<String>> {
        public r() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.n$s */
    public class s extends C2815a<List<String>> {
        public s() {
        }
    }

    /* renamed from: V */
    public void m33664V(final EMMessage message, final boolean fromDB) {
        ChatCourseInfo chatCourseInfo;
        String strAction = ((EMCmdMessageBody) message.getBody()).action();
        C6335d.m22919d().m23008u().mo22909i(f29035d, "handlerCmdMsg action = " + strAction + " = fromUser = " + message.getFrom() + " = to = " + message.getTo() + " id=" + message.getMsgId());
        if (C8560b.f28096d.equals(strAction)) {
            if (message.getChatType() != EMMessage.ChatType.GroupChat) {
                return;
            }
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.e
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return C8751n.m33616a(message);
                }
            }).execute();
            return;
        }
        if (C8560b.f28098e.equals(strAction)) {
            new Thread(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.f
                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    C8751n.m33620e(this.f28665a, message, fromDB);
                }
            }).start();
            return;
        }
        if (C8560b.f28100f.equals(strAction)) {
            try {
                PacketReceiveInfo packetReceiveInfo = (PacketReceiveInfo) C41243d.m166798a().m107935r(message.getStringAttribute("data"), PacketReceiveInfo.class);
                if (AccountManager.m97946E().m97969F().getPuid().equals(packetReceiveInfo.getCreateId())) {
                    C8717g0.m33237I0(C10014f0.m38224c(message, packetReceiveInfo));
                    return;
                }
                return;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (C8560b.f28102g.equals(strAction)) {
            return;
        }
        if (C8560b.f28104h.equals(strAction)) {
            if (C16961r.f60296a == 0) {
                if (message.getChatType() != EMMessage.ChatType.GroupChat) {
                    C8730i3.m33475c(this.f36805a, message.getFrom(), false, null);
                    return;
                }
                String to2 = message.getTo();
                String stringAttribute = message.getStringAttribute("chatCourseInfo", null);
                if (TextUtils.isEmpty(stringAttribute) || (chatCourseInfo = (ChatCourseInfo) C41243d.m166798a().m107935r(stringAttribute, ChatCourseInfo.class)) == null) {
                    C8730i3.m33475c(this.f36805a, to2, true, null);
                    return;
                } else {
                    m33649E(to2, chatCourseInfo);
                    return;
                }
            }
            return;
        }
        if (C8560b.f28110k.equals(strAction)) {
            try {
                message.getJSONObjectAttribute("data");
                return;
            } catch (HyphenateException e12) {
                e12.printStackTrace();
                return;
            }
        }
        if (C8560b.f28112l.equals(strAction)) {
            try {
                m33665W(message, message.getJSONObjectAttribute("data"));
                return;
            } catch (HyphenateException e13) {
                e13.printStackTrace();
                return;
            }
        }
        if (C8560b.f28114m.equals(strAction)) {
            m33663U(message);
            return;
        }
        if (C8560b.f28120p.equals(strAction)) {
            long j11 = System.currentTimeMillis() - this.f29038b < 15000 ? 800L : 300L;
            if (!C8717g0.m33310t0().f28771p) {
                m33647D(message, fromDB);
            }
            this.f29039c.postDelayed(new k(message), j11);
            return;
        }
        if (C8560b.f28116n.equals(strAction)) {
            Intent intent = new Intent(this.f36805a, (Class<?>) MainTabActivity.class);
            intent.addFlags(32768);
            AccountManager.m97946E().m97966D(new Intent[]{intent, C35304b.m140468a(this.f36805a)});
            return;
        }
        if (C8560b.f28118o.equals(strAction)) {
            this.f29039c.postDelayed(new l(message, fromDB), 500L);
            return;
        }
        if (C8560b.f28126s.equals(strAction)) {
            m33676h0(message);
            return;
        }
        if (C8560b.f28130w.equals(strAction)) {
            m33674f0(message);
            return;
        }
        if (C8560b.f28131x.equals(strAction)) {
            m33675g0(message);
            return;
        }
        if (C8560b.f28064A.equals(strAction)) {
            m33671c0(message);
            return;
        }
        if (C8560b.f28128u.equals(strAction)) {
            this.f29039c.postDelayed(new m(message), 300L);
            return;
        }
        if (C8560b.f28127t.equals(strAction)) {
            try {
                Map<String, Object> mapExt = message.ext();
                long jLongValue = ((Long) mapExt.get("type")).longValue();
                long jLongValue2 = ((Long) mapExt.get("status")).longValue();
                C6335d.m22919d().m23008u().mo22909i(f29035d, "CMD_SCREEN_CAST = " + jLongValue);
                if (jLongValue == 0 || jLongValue == 1) {
                    m33648D0(jLongValue2);
                    return;
                }
                return;
            } catch (Exception e14) {
                e14.printStackTrace();
                return;
            }
        }
        if (C8560b.f28129v.equals(strAction)) {
            return;
        }
        if (C8560b.f28072I.equals(strAction)) {
            m33673e0(message);
            return;
        }
        if (C8560b.f28073J.equals(strAction)) {
            m33677i0(message);
            return;
        }
        if (C8560b.f28074K.equals(strAction)) {
            final String stringAttribute2 = message.getStringAttribute("messageId", "");
            this.f29039c.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28741a.m33672d0(stringAttribute2);
                }
            });
            return;
        }
        if (C8560b.f28132y.equals(strAction)) {
            m33682n0(message);
            return;
        }
        if (C8560b.f28066C.equals(strAction)) {
            if (message.getChatType() != EMMessage.ChatType.GroupChat) {
                return;
            }
            m33658O(message);
            return;
        }
        if (C8560b.f28070G.equals(strAction)) {
            if (message.getChatType() == EMMessage.ChatType.GroupChat) {
                m33656M(message);
                return;
            }
            return;
        }
        if (C8560b.f28071H.equals(strAction)) {
            if (message.getChatType() == EMMessage.ChatType.GroupChat) {
                m33657N(message);
                return;
            }
            return;
        }
        if (C8560b.f28067D.equals(strAction)) {
            this.f29039c.postDelayed(new n(message), 200L);
            return;
        }
        if (C8560b.f28068E.equals(strAction)) {
            this.f29039c.postDelayed(new o(message), 200L);
            return;
        }
        if (C8560b.f28069F.equals(strAction)) {
            this.f29039c.postDelayed(new p(message), 200L);
            return;
        }
        if (C8560b.f28133z.equals(strAction)) {
            this.f29039c.postDelayed(new q(message), 200L);
            return;
        }
        if (C8560b.f28075L.equals(strAction)) {
            new Thread(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28853a.m33651G(message);
                }
            }).start();
            return;
        }
        if (C8560b.f28076M.equals(strAction)) {
            new Thread(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28878a.m33650F(message);
                }
            }).start();
            return;
        }
        if (TextUtils.equals(strAction, C8560b.f28122q)) {
            m33685q0(message);
            return;
        }
        if (TextUtils.equals(strAction, C8560b.f28124r)) {
            m33686r0(message);
            return;
        }
        if (C8560b.f28078O.equals(strAction)) {
            C8779s2.m34025l().m34028m(this.f36805a, message);
            return;
        }
        if (C8560b.f28079P.equals(strAction)) {
            C8779s2.m34025l().m34029n(this.f36805a, message);
            return;
        }
        if (C8560b.f28080Q.equals(strAction)) {
            m33662T(message);
        } else if (C8560b.f28082S.equals(strAction)) {
            try {
                C8713f1.m33124J().m33162P(message);
            } catch (Exception e15) {
                C6335d.m22919d().m23008u().mo22908e(f29035d, " CmdMeetRtcStuScreenManager CMD_MEET_RTC_STU_SCREEN", e15);
            }
        }
    }

    /* renamed from: X */
    public final void m33666X(EMMessage emMessage, String groupId) {
        m33667Y(emMessage, groupId, false);
    }

    /* renamed from: a0 */
    public final boolean m33669a0(ChatMessageTip chatMessageTip) {
        List<BaseUser> listUser;
        if (chatMessageTip != null && (listUser = chatMessageTip.getListUser()) != null) {
            String uid = AccountManager.m97946E().m97969F().getUid();
            Iterator<BaseUser> it = listUser.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getUid(), uid)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: L */
    public static C8751n m33614L(Context mContext) {
        if (f29037f == null) {
            f29037f = new C8751n(mContext.getApplicationContext());
        }
        return f29037f;
    }

    /* renamed from: S */
    public static void m33615S(EMMessage message, String msgId) {
        String str = "";
        try {
            EMChatManager eMChatManagerChatManager = EMClient.getInstance().chatManager();
            EMMessage message2 = eMChatManagerChatManager.getMessage(msgId);
            if (message2 != null) {
                AttOnlineFileBean attOnlineFileBean = (AttOnlineFileBean) C40262a.m163448a(message2.getStringAttribute("onlineFileInfo", ""), AttOnlineFileBean.class);
                if (attOnlineFileBean != null) {
                    str = "\"" + attOnlineFileBean.getName() + "(" + C22784o.m91412l(attOnlineFileBean.getSize()) + ")\"";
                }
                ChatMessageTip chatMessageTip = new ChatMessageTip();
                chatMessageTip.setMsg(str + "已在其他设备处理");
                message2.setAttribute(C8560b.f28090a, new JSONObject(C41243d.m166798a().m107913D(chatMessageTip)));
                eMChatManagerChatManager.updateMessage(message2);
            }
            EventBus.getDefault().post(new C32545d0(message.conversationId()));
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b(f29035d, "handleOnlineFileReject...", e11);
        }
    }

    /* renamed from: w0 */
    public static void m33639w0(String to2) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28116n));
        eMMessageCreateSendMessage.setTo(to2);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: z0 */
    public static void m33643z0(String to2, String shareUid) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28083T));
        eMMessageCreateSendMessage.setTo(to2);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        eMMessageCreateSendMessage.setAttribute("type", C8560b.f28088Y);
        eMMessageCreateSendMessage.setAttribute(C8560b.f28089Z, shareUid);
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: A0 */
    public final void m33644A0(Activity activity, Intent[] intents) {
        if (intents != null) {
            for (Intent intent : intents) {
                activity.startActivity(intent);
            }
        }
    }

    /* renamed from: C0 */
    public final EMMessage m33646C0(Gson gson, ChatCmdMessageBean bean) {
        if (bean == null) {
            return null;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(bean.getAction()));
        eMMessageCreateSendMessage.setMsgId(bean.getMessageId());
        eMMessageCreateSendMessage.setTo(bean.getTo());
        eMMessageCreateSendMessage.setFrom(bean.getFrom());
        eMMessageCreateSendMessage.setMsgTime(bean.getTimestamp());
        eMMessageCreateSendMessage.setChatType(bean.getChatType() == 0 ? EMMessage.ChatType.Chat : EMMessage.ChatType.GroupChat);
        Map map = (Map) gson.m107934q(bean.getExtStr(), new d());
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (obj != null) {
                    if (obj instanceof String) {
                        eMMessageCreateSendMessage.setAttribute(str, (String) obj);
                    } else if (obj instanceof Integer) {
                        eMMessageCreateSendMessage.setAttribute(str, ((Integer) obj).intValue());
                    } else if (obj instanceof Boolean) {
                        eMMessageCreateSendMessage.setAttribute(str, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Long) {
                        eMMessageCreateSendMessage.setAttribute(str, ((Long) obj).longValue());
                    } else if (obj instanceof Double) {
                        eMMessageCreateSendMessage.setAttribute(str, ((Double) obj).doubleValue());
                    } else if (obj instanceof Float) {
                        eMMessageCreateSendMessage.setAttribute(str, ((Float) obj).floatValue());
                    } else if (obj instanceof JSONObject) {
                        eMMessageCreateSendMessage.setAttribute(str, (JSONObject) obj);
                    } else if (obj instanceof JSONArray) {
                        eMMessageCreateSendMessage.setAttribute(str, (JSONArray) obj);
                    }
                }
            }
        }
        return eMMessageCreateSendMessage;
    }

    /* renamed from: D */
    public final void m33647D(EMMessage message, boolean fromDB) {
        if (fromDB || message == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f29035d, "addCMDMessageToDB..." + message.getMsgId());
        new e(message).start();
    }

    /* renamed from: F */
    public final void m33650F(EMMessage message) {
        if (message == null || TextUtils.isEmpty(message.getTo())) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f29035d, "cmdDeletePublic..." + message.getMsgId());
        String stringAttribute = message.getStringAttribute("announceId", "");
        if (TextUtils.isEmpty(stringAttribute)) {
            C6335d.m22919d().m23008u().mo22909i(f29035d, "cmdDeletePublic...announceId null");
            return;
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(message.getTo());
        if (conversation != null) {
            List<EMMessage> listSearchMsgFromDB = conversation.searchMsgFromDB("\"announceId\":" + stringAttribute, message.getMsgTime(), 1, (String) null, EMConversation.EMSearchDirection.UP);
            if (listSearchMsgFromDB == null || listSearchMsgFromDB.size() == 0) {
                C6335d.m22919d().m23008u().mo22909i(f29035d, "cmdDeletePublic...messageList null");
                return;
            }
            for (EMMessage eMMessage : listSearchMsgFromDB) {
                if (eMMessage != null && TextUtils.equals(eMMessage.getStringAttribute("announceId", ""), stringAttribute)) {
                    Attachment attachmentM32617s0 = ChatRecordManager.m32617s0(eMMessage);
                    if (attachmentM32617s0 == null || attachmentM32617s0.getAtt_web() == null) {
                        C6335d.m22919d().m23008u().mo22909i(f29035d, "cmdDeletePublic...updateAttachment null");
                        return;
                    }
                    AttWebPage att_web = attachmentM32617s0.getAtt_web();
                    if (att_web.getType() != 1) {
                        C6335d.m22919d().m23008u().mo22909i(f29035d, "cmdDeletePublic...e type=" + att_web.getType());
                        return;
                    }
                    att_web.setDelete(true);
                    try {
                        eMMessage.setAttribute("attachment", new JSONObject(C41243d.m166798a().m107913D(attachmentM32617s0)));
                        EMClient.getInstance().chatManager().updateMessage(eMMessage);
                        C10006b0.m38164f().m38170g(eMMessage.getMsgId(), attachmentM32617s0);
                        EventBus.getDefault().post(new C32545d0(conversation.conversationId()));
                        C6335d.m22919d().m23008u().mo22909i(f29035d, message.getMsgId() + " =  cmdDeletePublic update setDelete = " + eMMessage.getMsgId());
                        return;
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: G */
    public final void m33651G(EMMessage message) {
        if (message == null || TextUtils.isEmpty(message.getTo())) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f29035d, "cmdUpdatePublic..." + message.getMsgId());
        String stringAttribute = message.getStringAttribute("announceId", "");
        if (TextUtils.isEmpty(stringAttribute)) {
            C6335d.m22919d().m23008u().mo22909i(f29035d, "cmdUpdatePublic...announceId null");
            return;
        }
        Attachment attachmentM32617s0 = ChatRecordManager.m32617s0(message);
        if (attachmentM32617s0 == null || attachmentM32617s0.getAtt_web() == null) {
            C6335d.m22919d().m23008u().mo22909i(f29035d, "cmdUpdatePublic...updateAttachment null");
            return;
        }
        AttWebPage att_web = attachmentM32617s0.getAtt_web();
        if (att_web.getType() != 1) {
            C6335d.m22919d().m23008u().mo22909i(f29035d, "cmdUpdatePublic...e type=" + att_web.getType());
            return;
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(message.getTo());
        if (conversation != null) {
            List<EMMessage> listSearchMsgFromDB = conversation.searchMsgFromDB("\"announceId\":" + stringAttribute, message.getMsgTime(), 1, (String) null, EMConversation.EMSearchDirection.UP);
            if (listSearchMsgFromDB == null || listSearchMsgFromDB.size() == 0) {
                C6335d.m22919d().m23008u().mo22909i(f29035d, "cmdUpdatePublic...messageList null");
                return;
            }
            for (EMMessage eMMessage : listSearchMsgFromDB) {
                if (eMMessage != null && TextUtils.equals(eMMessage.getStringAttribute("announceId", ""), stringAttribute)) {
                    eMMessage.setAttribute("attachment", message.getStringAttribute("attachment", null));
                    EMClient.getInstance().chatManager().updateMessage(eMMessage);
                    C10006b0.m38164f().m38170g(eMMessage.getMsgId(), attachmentM32617s0);
                    EventBus.getDefault().post(new C32545d0(conversation.conversationId()));
                    C6335d.m22919d().m23008u().mo22909i(f29035d, message.getMsgId() + " =  cmdUpdatePublic update = " + eMMessage.getMsgId());
                    return;
                }
            }
        }
    }

    /* renamed from: I */
    public final void m33653I(EMMessage message, String tipMsg) {
        try {
            EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
            EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
            ChatMessageTip chatMessageTip = new ChatMessageTip();
            chatMessageTip.setMsg(tipMsg);
            eMMessageCreateSendMessage.setAttribute(C8560b.f28090a, C41243d.m166798a().m107913D(chatMessageTip));
            eMMessageCreateSendMessage.addBody(eMTextMessageBody);
            eMMessageCreateSendMessage.setFrom(message.getFrom());
            eMMessageCreateSendMessage.setTo(message.getTo());
            eMMessageCreateSendMessage.setChatType(message.getChatType());
            eMMessageCreateSendMessage.setMsgTime(message.getMsgTime());
            eMMessageCreateSendMessage.setLocalTime(message.localTime());
            m33666X(eMMessageCreateSendMessage, message.getTo());
            EventBus.getDefault().post(new C32561l0());
            EventBus.getDefault().post(new C32545d0(message.getTo()));
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22909i(f29035d, "createChatMessageTip. e = " + e11);
        }
    }

    /* renamed from: J */
    public final void m33654J(EMMessage message, String tipMsg) {
        try {
            EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
            EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
            ChatMessageTip chatMessageTip = new ChatMessageTip();
            chatMessageTip.setMsg(tipMsg);
            eMMessageCreateSendMessage.setAttribute(C8560b.f28090a, C41243d.m166798a().m107913D(chatMessageTip));
            eMMessageCreateSendMessage.addBody(eMTextMessageBody);
            eMMessageCreateSendMessage.setFrom(message.getFrom());
            eMMessageCreateSendMessage.setTo(message.getTo());
            eMMessageCreateSendMessage.setChatType(message.getChatType());
            eMMessageCreateSendMessage.setMsgTime(message.getMsgTime());
            eMMessageCreateSendMessage.setLocalTime(message.localTime());
            ChatRecordManager.m32581O0(message.getTo(), chatMessageTip);
            EventBus.getDefault().post(new C32561l0());
            EventBus.getDefault().post(new C32545d0(message.getTo()));
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22909i(f29035d, "createChatMessageTip. e = " + e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m33657N(EMMessage message) {
        boolean z11;
        boolean z12;
        String str = (String) message.ext().get("data");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String uid = AccountManager.m97946E().m97969F().getUid();
            boolean zHas = jSONObject.has("showConversationListUser");
            boolean z13 = true;
            if (zHas) {
                List list = (List) C41243d.m166798a().m107936s(jSONObject.optString("showConversationListUser"), new r().m2969g());
                z11 = !C33960f.m137131g(list) && list.contains(uid);
            }
            boolean z14 = !zHas || z11;
            boolean zHas2 = jSONObject.has("showMessageListUser");
            if (zHas2) {
                List list2 = (List) C41243d.m166798a().m107936s(jSONObject.optString("showMessageListUser"), new s().m2969g());
                z12 = !C33960f.m137131g(list2) && list2.contains(uid);
            }
            if (zHas2 && !z12) {
                z13 = false;
            }
            EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
            ChatMessageTip chatMessageTip = (ChatMessageTip) C41243d.m166798a().m107935r(str, ChatMessageTip.class);
            chatMessageTip.setMsg(null);
            chatMessageTip.setMsgTip(jSONObject.optString("msg"));
            chatMessageTip.setType(10);
            eMMessageCreateSendMessage.setAttribute(C8560b.f28090a, C41243d.m166798a().m107913D(chatMessageTip));
            eMMessageCreateSendMessage.addBody(new EMTextMessageBody(" "));
            eMMessageCreateSendMessage.setFrom(message.getFrom());
            eMMessageCreateSendMessage.setTo(message.getTo());
            eMMessageCreateSendMessage.setChatType(message.getChatType());
            eMMessageCreateSendMessage.setMsgTime(message.getMsgTime());
            eMMessageCreateSendMessage.setLocalTime(message.localTime());
            if (z14) {
                if (z13) {
                    m33668Z(eMMessageCreateSendMessage, message.getTo());
                } else {
                    EMMessage eMMessageM38346a = C10041z.m38346a();
                    eMMessageM38346a.setFrom(uid);
                    eMMessageM38346a.setTo(message.getTo());
                    eMMessageM38346a.setMsgTime(message.getMsgTime());
                    eMMessageM38346a.setLocalTime(message.localTime());
                    C8717g0.m33237I0(eMMessageM38346a);
                }
            } else if (z13) {
                C8717g0.m33237I0(eMMessageCreateSendMessage);
            }
            EventBus.getDefault().post(new C32561l0());
            EventBus.getDefault().post(new C32545d0(message.getTo()));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: O */
    public final void m33658O(EMMessage message) {
        String string;
        try {
            int intAttribute = message.getIntAttribute(NoticeSettingsActivity.f70937C0);
            if (intAttribute == 1) {
                string = this.f36805a.getString(C8207R.string.message_enabled_displaying_read_status);
            } else {
                if (intAttribute != 0) {
                    EMGroup group = EMClient.getInstance().groupManager().getGroup(message.getTo());
                    if (group != null && C8717g0.m33289k0(group) > 200) {
                        C8717g0.m33238I1(f29035d, group);
                        C6335d.m22919d().m23008u().mo22909i(f29035d, message.getFrom() + " = 已关闭显示消息已读功能.本地人数.. = ");
                        string = "群聊人数超过200，已关闭显示消息已读功能";
                    }
                    C6335d.m22919d().m23008u().mo22909i(f29035d, "handleGroupChatShowRead...<= 200");
                    return;
                }
                string = this.f36805a.getString(C8207R.string.message_disabled_displaying_read_status);
            }
            m33654J(message, string);
        } catch (HyphenateException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: P */
    public void m33659P(EMMessage onlineFileMessage, AttOnlineFileBean bean, String from) {
        if (bean == null) {
            return;
        }
        if (onlineFileMessage != null) {
            try {
                String str = "\"" + bean.getName() + "(" + C22784o.m91412l(bean.getSize()) + ")\"";
                ChatMessageTip chatMessageTip = new ChatMessageTip();
                chatMessageTip.setMsg(from + "已将" + str + "转为离线发送");
                onlineFileMessage.setAttribute(C8560b.f28090a, new JSONObject(C41243d.m166798a().m107913D(chatMessageTip)));
                EMClient.getInstance().chatManager().updateMessage(onlineFileMessage);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22903b(f29035d, "handleOnlineFileCancel...", e11);
                return;
            }
        }
        EventBus.getDefault().post(new C32545d0(bean.getConversationId()));
    }

    /* renamed from: R */
    public void m33661R(String conversationId, String msgId) {
        String str = "";
        try {
            EMChatManager eMChatManagerChatManager = EMClient.getInstance().chatManager();
            EMMessage message = eMChatManagerChatManager.getMessage(msgId);
            if (message != null) {
                AttOnlineFileBean attOnlineFileBean = (AttOnlineFileBean) C40262a.m163448a(message.getStringAttribute("onlineFileInfo", ""), AttOnlineFileBean.class);
                if (attOnlineFileBean != null) {
                    str = "\"" + attOnlineFileBean.getName() + "(" + C22784o.m91412l(attOnlineFileBean.getSize()) + ")\"";
                }
                ChatMessageTip chatMessageTip = new ChatMessageTip();
                chatMessageTip.setMsg((message.direct() == EMMessage.Direct.SEND ? "你" : "对方") + "已中止" + str + "的发送");
                message.setAttribute(C8560b.f28090a, new JSONObject(C41243d.m166798a().m107913D(chatMessageTip)));
                eMChatManagerChatManager.updateMessage(message);
            }
            EventBus.getDefault().post(new C32545d0(conversationId));
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b(f29035d, "handleOnlineFileCancel...", e11);
        }
    }

    /* renamed from: T */
    public final void m33662T(EMMessage message) {
        String stringAttribute = message.getStringAttribute("action", "");
        String stringAttribute2 = message.getStringAttribute(RemoteMessageConst.MSGID, "");
        if (TextUtils.isEmpty(stringAttribute2)) {
            C6335d.m22919d().m23008u().mo22909i(f29035d, "handleOnlineFileSend...isEmpty=" + stringAttribute + " = " + stringAttribute2);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f29035d, "handleOnlineFileSend..." + stringAttribute + " = " + stringAttribute2);
        if (TextUtils.equals(stringAttribute, "ONLINE_FILE_CANCEL")) {
            m33661R(message.conversationId(), stringAttribute2);
            return;
        }
        if (TextUtils.equals(stringAttribute, "ONLINE_FILE_REJECT") || TextUtils.equals(stringAttribute, "ONLINE_FILE_RECEIVE")) {
            m33615S(message, stringAttribute2);
        } else if (TextUtils.equals(stringAttribute, C8560b.f28081R)) {
            m33660Q(message, stringAttribute2);
        }
    }

    /* renamed from: U */
    public final void m33663U(EMMessage message) {
        try {
            ChatMessageTip chatMessageTip = (ChatMessageTip) C41243d.m166798a().m107935r(message.getJSONObjectAttribute("data").toString(), ChatMessageTip.class);
            chatMessageTip.setType(23);
            EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
            EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
            eMMessageCreateSendMessage.setAttribute(C8560b.f28090a, C41243d.m166798a().m107913D(chatMessageTip));
            eMMessageCreateSendMessage.addBody(eMTextMessageBody);
            eMMessageCreateSendMessage.setFrom(message.getFrom());
            eMMessageCreateSendMessage.setTo(message.getTo());
            eMMessageCreateSendMessage.setChatType(message.getChatType());
            eMMessageCreateSendMessage.setMsgTime(message.getMsgTime());
            eMMessageCreateSendMessage.setLocalTime(message.localTime());
            C8717g0.m33237I0(eMMessageCreateSendMessage);
            EventBus.getDefault().post(new C32561l0());
            EventBus.getDefault().post(new C32545d0(message.getTo()));
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f29035d, "error", e11);
        }
    }

    /* renamed from: c0 */
    public void m33671c0(EMMessage emMessage) {
        AppAlert appAlert;
        AppAlertInfo alert;
        AppAlertData data;
        String stringAttribute = emMessage.getStringAttribute("alertData", null);
        if (TextUtils.isEmpty(stringAttribute) || (appAlert = (AppAlert) C41243d.m166798a().m107935r(stringAttribute, AppAlert.class)) == null || (alert = appAlert.getAlert()) == null || (data = appAlert.getData()) == null) {
            return;
        }
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (!EasyUtils.isAppRunningForeground(activityM30980n) || activityM30980n == null || activityM30980n.isFinishing()) {
            return;
        }
        this.f29039c.post(new i(activityM30980n, alert, appAlert, data));
    }

    /* renamed from: e0 */
    public final void m33673e0(EMMessage message) {
        if (message == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f29035d, "onCMDUploadLogcat...");
        String stringAttribute = message.getStringAttribute("fid", "");
        final boolean booleanAttribute = message.getBooleanAttribute("im", false);
        final boolean booleanAttribute2 = message.getBooleanAttribute("lesson", false);
        final boolean booleanAttribute3 = message.getBooleanAttribute("curriculum", false);
        final long longAttribute = message.getLongAttribute(AnalyticsConfig.RTD_START_TIME, 0L);
        final long longAttribute2 = message.getLongAttribute("endTime", 0L);
        final boolean booleanAttribute4 = message.getBooleanAttribute("isUploadContactSqlData", false);
        final boolean booleanAttribute5 = message.getBooleanAttribute("isUploadNoticeSqlData", false);
        if (!TextUtils.isEmpty(stringAttribute)) {
            C24169d.m98307S(this.f36805a).m98338D(stringAttribute);
        }
        LogcatUtils.SdkType sdkType = (!booleanAttribute && booleanAttribute2) ? LogcatUtils.SdkType.ALL : LogcatUtils.SdkType.IM;
        final LogcatUtils.SdkType sdkType2 = sdkType;
        this.f29039c.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.l
            @Override // java.lang.Runnable
            public final void run() {
                LogcatUtils.m38119t().m38128k("", sdkType2, false, booleanAttribute, booleanAttribute2, booleanAttribute3, longAttribute, longAttribute2, "", "3", booleanAttribute4, booleanAttribute5);
            }
        });
    }

    /* renamed from: f0 */
    public void m33674f0(EMMessage emMessage) {
        ChatMessageTip chatMessageTip = new ChatMessageTip();
        chatMessageTip.setMsg("对方通话被其他应用中断");
        VoiceCallManager.m32817c0(chatMessageTip, emMessage.getFrom());
    }

    /* renamed from: i0 */
    public final void m33677i0(final EMMessage message) {
        if (message == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f29035d, "onClientPushLog...");
        this.f29039c.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.j
            @Override // java.lang.Runnable
            public final void run() {
                EMMessage eMMessage = message;
                LogcatUtils.m38119t().m38128k(eMMessage.getStringAttribute("feedBackIdStr", ""), LogcatUtils.SdkType.getFrom(eMMessage.getIntAttribute("sdkType", -1)), false, false, false, false, eMMessage.getMsgTime() - 432000000, eMMessage.getMsgTime(), "", "3", false, false);
            }
        });
    }

    /* renamed from: j0 */
    public final void m33678j0(EMMessage emMessage) {
        String stringAttribute = emMessage.getStringAttribute("aid", null);
        int intAttribute = emMessage.getIntAttribute("stuFeedback", 0);
        if (TextUtils.isEmpty(stringAttribute)) {
            return;
        }
        EventBus.getDefault().post(new C32555i0(C8717g0.m33271e0(emMessage), stringAttribute, intAttribute));
    }

    /* renamed from: k0 */
    public final void m33679k0(EMMessage message, boolean fromDB) {
        String stringAttribute = message.getStringAttribute(RemoteMessageConst.MSGID, null);
        EMMessage message2 = EMClient.getInstance().chatManager().getMessage(stringAttribute);
        if (message2 == null) {
            m33647D(message, fromDB);
            return;
        }
        String stringAttribute2 = message.getStringAttribute("groupId", null);
        long longAttribute = message.getLongAttribute("time", 0L);
        String stringAttribute3 = message.getStringAttribute("fromUid", null);
        message.getStringAttribute("fromPuid", null);
        m33688t0(message2, stringAttribute, stringAttribute3, longAttribute, stringAttribute2);
        C8717g0.m33255T1(stringAttribute2, false);
        C8717g0.m33310t0().m33353W(stringAttribute2);
        C8717g0.m33310t0().m33350V(stringAttribute2);
        C8717g0.m33310t0().m33355X(stringAttribute2);
    }

    /* renamed from: n0 */
    public void m33682n0(EMMessage emMessage) throws IllegalArgumentException {
        if (emMessage.getIntAttribute("type", -1) != 0) {
            return;
        }
        String stringAttribute = emMessage.getStringAttribute("content", null);
        if (TextUtils.isEmpty(stringAttribute)) {
            return;
        }
        C10030o.m38296b(this.f36805a).m38313r(false);
        WebViewerParams webViewerParams = (WebViewerParams) C41243d.m166798a().m107935r(stringAttribute, WebViewerParams.class);
        webViewerParams.getUrl();
        Intent intent = new Intent(C6759c.m24570a(), (Class<?>) WebAppViewerActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("webViewerParams", webViewerParams);
        C6759c.m24570a().startActivity(intent);
    }

    /* renamed from: o0 */
    public final void m33683o0(AppAlertData appAlertData) {
        if (appAlertData == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(appAlertData.getUrl());
        webViewerParams.setToolbarType(appAlertData.getToolbarType());
        Intent intent = new Intent(this.f36805a, (Class<?>) WebAppViewerActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(this.f36805a)) {
            intent.addFlags(268435456);
        }
        this.f36805a.startActivity(intent);
    }

    /* renamed from: q0 */
    public final void m33685q0(final EMMessage message) {
        if (message == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.k
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8751n.m33624i(this.f28910a, message);
            }
        }).execute();
    }

    /* renamed from: r0 */
    public final void m33686r0(final EMMessage message) {
        if (message == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.d
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8751n.m33623h(message);
            }
        }).execute();
    }

    /* renamed from: s0 */
    public final void m33687s0(EMMessage message, boolean fromDB) {
        String to2;
        try {
            String stringAttribute = message.getStringAttribute(RemoteMessageConst.MSGID);
            String stringAttribute2 = message.getStringAttribute(C8560b.f28065B, "");
            String strM33271e0 = C8717g0.m33271e0(message);
            EMConversation conversation = EMClient.getInstance().chatManager().getConversation(strM33271e0);
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("revokeMessage = ");
            sb2.append(stringAttribute);
            sb2.append(" = ");
            sb2.append(conversation == null);
            abstractC6346oM23008u.mo22909i(f29035d, sb2.toString());
            if (conversation == null) {
                m33647D(message, fromDB);
                return;
            }
            EMMessage message2 = conversation.getMessage(stringAttribute, true);
            if (message2 != null) {
                C8717g0.f28754y.m38311p(message2);
                String currentUser = EMClient.getInstance().getCurrentUser();
                if (TextUtils.isEmpty(stringAttribute2) || !TextUtils.equals(message2.getFrom(), currentUser)) {
                    conversation.removeMessage(stringAttribute);
                    C6335d.m22919d().m23008u().mo22909i(f29035d, "revokeMessage = removeMessage = " + stringAttribute);
                } else {
                    m33689u0(message2, stringAttribute2);
                    message2.setStatus(EMMessage.Status.FAIL);
                    conversation.updateMessage(message2);
                    C6335d.m22919d().m23008u().mo22909i(f29035d, "revokeMessage = updateMessage = " + stringAttribute);
                }
                if (message.getChatType() == EMMessage.ChatType.GroupChat) {
                    to2 = message.getTo();
                    C8689b.m32916e(this.f36805a).m32921h(to2, stringAttribute);
                    C8745l3.m33538b(this.f36805a).m33543f(to2, stringAttribute);
                    EventBus.getDefault().post(new C32586y(to2));
                } else {
                    to2 = null;
                }
                String stringAttribute3 = message.getStringAttribute("msgId_from", null);
                if (!TextUtils.isEmpty(stringAttribute3) && TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), stringAttribute3) && message.direct() == EMMessage.Direct.RECEIVE && to2 != null) {
                    C0139f c0139fM33295m0 = C8717g0.m33295m0(to2);
                    if (TextUtils.equals(message.getFrom(), c0139fM33295m0.m698j()) || C8717g0.m33264a1(c0139fM33295m0.m692d(), message.getFrom())) {
                        C10011e.m38206j(message2, this.f36805a.getString(C8207R.string.owner_withdrew_a_message), message2.getMsgTime() + 1);
                    }
                }
                EventBus.getDefault().post(new C32545d0(strM33271e0));
                EventBus.getDefault().post(new C32561l0());
            }
        } catch (HyphenateException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: t0 */
    public void m33688t0(final EMMessage emMessage, final String msgId, final String fromUid, final long time, final String chatId) {
        if (emMessage == null) {
            return;
        }
        C40496a.m164887c().m31224b(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.m
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8751n.m33621f(msgId, emMessage, fromUid, time, chatId);
            }
        }, f29036e).execute();
    }

    /* renamed from: x0 */
    public void m33691x0(String chatid, boolean isGroup, ChatCourseInfo chatCourseInfo) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        if (isGroup) {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        } else {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        }
        EMCmdMessageBody eMCmdMessageBody = new EMCmdMessageBody(C8560b.f28104h);
        try {
            eMMessageCreateSendMessage.setAttribute("chatCourseInfo", new JSONObject(C41243d.m166798a().m107913D(chatCourseInfo)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateSendMessage.addBody(eMCmdMessageBody);
        eMMessageCreateSendMessage.setTo(chatid);
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: y0 */
    public final void m33692y0(AppAlertInfo appAlertInfo, int position) {
        String str;
        if (appAlertInfo == null || appAlertInfo.getReceiptConfig() == null || C0117a.m582d(appAlertInfo.getReceiptConfig().getReceiptUrl())) {
            return;
        }
        String receiptUrl = appAlertInfo.getReceiptConfig().getReceiptUrl();
        if (receiptUrl.startsWith("https")) {
            if (receiptUrl.contains("?")) {
                str = receiptUrl + "&opt=" + position;
            } else {
                str = receiptUrl + "?opt=" + position;
            }
            ((InterfaceC37480f) C35095f.m139223e("https://data-xxt.aichaoxing.com/").m140462o(InterfaceC37480f.class)).m154212b(str).mo160392i(new j());
        }
    }

    public C8751n(Context mContext) {
        super(mContext);
        this.f29038b = System.currentTimeMillis();
        this.f29039c = new Handler(Looper.getMainLooper());
    }

    /* renamed from: a */
    public static /* synthetic */ Object m33616a(EMMessage eMMessage) {
        try {
            C8717g0.m33259Y(C8717g0.m33300o0(eMMessage.getTo()));
            return null;
        } catch (HyphenateException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m33620e(C8751n c8751n, EMMessage eMMessage, boolean z11) throws InterruptedException {
        c8751n.getClass();
        try {
            Thread.sleep(600L);
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        if (!C8717g0.m33310t0().f28771p) {
            c8751n.m33647D(eMMessage, z11);
        }
        c8751n.m33687s0(eMMessage, z11);
    }

    /* renamed from: f */
    public static /* synthetic */ Void m33621f(String str, EMMessage eMMessage, String str2, long j11, String str3) {
        MsgReadUserInfo msgReadUserInfo;
        MsgReadUsers msgReadUsersM38189l = C10008c0.m38184i().m38189l(str, eMMessage);
        if (msgReadUsersM38189l == null || msgReadUsersM38189l.isEmpty()) {
            msgReadUsersM38189l = C10008c0.m38184i().m38190m(str, eMMessage);
        }
        if (msgReadUsersM38189l != null) {
            int i11 = 0;
            msgReadUserInfo = null;
            while (true) {
                if (i11 >= msgReadUsersM38189l.size()) {
                    break;
                }
                msgReadUserInfo = msgReadUsersM38189l.get(i11);
                if (TextUtils.equals(msgReadUserInfo.getFromUid(), str2)) {
                    if (msgReadUserInfo.getTime() > 0) {
                        return null;
                    }
                } else {
                    i11++;
                }
            }
        } else {
            msgReadUserInfo = null;
        }
        if (msgReadUserInfo == null) {
            C6335d.m22919d().m23008u().mo22907e("initReadUsers", "saveACK msgReadUserInfoList is null");
            return null;
        }
        msgReadUserInfo.setTime(j11);
        C6335d.m22919d().m23008u().mo22905d("initReadUsers", "saveACK msgReadUserInfoList  = " + str + " = " + msgReadUserInfo.getFromUid() + " = " + j11);
        EventBus.getDefault().post(new C32545d0(str3));
        eMMessage.setAttribute("msgReadUserInfoList", C41243d.m166798a().m107913D(msgReadUsersM38189l));
        EMClient.getInstance().chatManager().updateMessage(eMMessage);
        return null;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m33623h(EMMessage eMMessage) {
        try {
            EMChatManager eMChatManagerChatManager = EMClient.getInstance().chatManager();
            JSONArray jSONArrayAttribute = eMMessage.getJSONArrayAttribute("list");
            C6335d.m22919d().m23008u().mo22909i(f29035d, "receivedCheckMessagesAckReply = " + jSONArrayAttribute);
            for (int i11 = 0; i11 < jSONArrayAttribute.length(); i11++) {
                JSONObject jSONObject = jSONArrayAttribute.getJSONObject(i11);
                EMMessage message = eMChatManagerChatManager.getMessage(jSONObject.optString("messageId", ""));
                if (message != null) {
                    message.setAcked(jSONObject.optBoolean("readAcked", false));
                    message.setAttribute("replyAcked", true);
                    eMChatManagerChatManager.updateMessage(message);
                }
            }
            EventBus.getDefault().post(new C32561l0());
            EventBus.getDefault().post(new C32545d0(eMMessage.getFrom()));
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static /* synthetic */ Object m33624i(C8751n c8751n, EMMessage eMMessage) {
        c8751n.getClass();
        try {
            EMChatManager eMChatManagerChatManager = EMClient.getInstance().chatManager();
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArrayAttribute = eMMessage.getJSONArrayAttribute("list");
            C6335d.m22919d().m23008u().mo22909i(f29035d, " = receivedCheckMessagesAck = " + jSONArrayAttribute);
            for (int i11 = 0; i11 < jSONArrayAttribute.length(); i11++) {
                Object obj = jSONArrayAttribute.get(i11);
                if (obj instanceof String) {
                    JSONObject jSONObject = new JSONObject();
                    String str = (String) obj;
                    EMMessage message = eMChatManagerChatManager.getMessage(str);
                    jSONObject.put("messageId", str);
                    if (message != null) {
                        jSONObject.put("readAcked", message.isAcked());
                    } else {
                        jSONObject.put("readAcked", false);
                    }
                    jSONArray.put(jSONObject);
                }
            }
            c8751n.m33690v0(eMMessage.getFrom(), jSONArray);
            return null;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b(f29035d, " = receivedCheckMessagesAck error ", e11);
            return null;
        }
    }

    /* renamed from: B0 */
    public final void m33645B0(EMMessage emMessage) {
        String str;
        ScreenCaptureConfig screenCaptureConfig;
        Object obj = emMessage.ext().get("captureConfig");
        if (obj != null) {
            str = (String) obj;
        } else {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            screenCaptureConfig = (ScreenCaptureConfig) C0133a.m637b(str, ScreenCaptureConfig.class);
        } else {
            screenCaptureConfig = null;
        }
        if (screenCaptureConfig != null) {
            EventBus.getDefault().post(new C37746a(screenCaptureConfig));
        }
    }

    /* renamed from: D0 */
    public final void m33648D0(long status) {
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        Context contextM24570a = C6759c.m24570a();
        classCastScreenManagerM101093h.m101122a0(contextM24570a, "", true, (int) status, new a(classCastScreenManagerM101093h, contextM24570a));
    }

    /* renamed from: E */
    public final void m33649E(final String chatId, final ChatCourseInfo chatCourseInfo) {
        C40496a.m164887c().mo31222a(new g(chatId)).mo31205b(new f(chatId, chatCourseInfo));
    }

    /* renamed from: H */
    public final void m33652H(EMMessage emMessage) {
        String str;
        LiveControlConfig liveControlConfig;
        Object obj = emMessage.ext().get("controlConfig");
        if (obj != null) {
            str = (String) obj;
        } else {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            liveControlConfig = (LiveControlConfig) C0133a.m637b(str, LiveControlConfig.class);
        } else {
            liveControlConfig = null;
        }
        if (liveControlConfig != null) {
            EventBus.getDefault().post(new C35312a(liveControlConfig));
        }
    }

    /* renamed from: K */
    public void m33655K() {
        C40496a.m164886b().mo31222a(new c()).execute();
    }

    /* renamed from: M */
    public final void m33656M(EMMessage message) {
        String str;
        Object obj = message.ext().get(TrackReferenceTypeBox.TYPE1);
        if (obj != null) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            m33653I(message, str);
        }
    }

    /* renamed from: Q */
    public void m33660Q(EMMessage message, String msgId) {
        try {
            EMMessage message2 = EMClient.getInstance().chatManager().getMessage(msgId);
            if (message2 != null) {
                AttOnlineFileBean attOnlineFileBean = (AttOnlineFileBean) C40262a.m163448a(message2.getStringAttribute("onlineFileInfo", ""), AttOnlineFileBean.class);
                attOnlineFileBean.setConversationId(message.conversationId());
                attOnlineFileBean.setMessageId(msgId);
                String str = "对方";
                if (message.direct() == EMMessage.Direct.SEND) {
                    str = "你";
                }
                m33659P(message2, attOnlineFileBean, str);
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b(f29035d, "handleOnlineFileCancel...", e11);
        }
    }

    /* renamed from: W */
    public final void m33665W(EMMessage message, JSONObject jo2) {
        List<BaseUser> listUser;
        ChatMessageTip chatMessageTip = (ChatMessageTip) C41243d.m166798a().m107935r(jo2.toString(), ChatMessageTip.class);
        if (chatMessageTip == null) {
            return;
        }
        String deptName = chatMessageTip.getDeptName();
        if (TextUtils.isEmpty(deptName)) {
            chatMessageTip.setType(4);
        } else {
            chatMessageTip.setType(5);
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
        eMMessageCreateSendMessage.setAttribute(C8560b.f28090a, C41243d.m166798a().m107913D(chatMessageTip));
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        eMMessageCreateSendMessage.setMsgId(message.getMsgId());
        eMMessageCreateSendMessage.setFrom(message.getFrom());
        eMMessageCreateSendMessage.setTo(message.getTo());
        eMMessageCreateSendMessage.setChatType(message.getChatType());
        eMMessageCreateSendMessage.setMsgTime(message.getMsgTime());
        eMMessageCreateSendMessage.setLocalTime(message.localTime());
        boolean zM33669a0 = m33669a0(chatMessageTip);
        m33667Y(eMMessageCreateSendMessage, message.getTo(), zM33669a0);
        if (zM33669a0) {
            eMMessageCreateSendMessage.setAttribute(C8734j2.f28901b, true);
            C8734j2.m33479e().m33480c(eMMessageCreateSendMessage);
        }
        if (!TextUtils.isEmpty(deptName) && (listUser = chatMessageTip.getListUser()) != null) {
            String uid = AccountManager.m97946E().m97969F().getUid();
            Iterator<BaseUser> it = listUser.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (TextUtils.equals(it.next().getUid(), uid)) {
                    ChatMessageTip chatMessageTip2 = new ChatMessageTip();
                    chatMessageTip2.setMsg(String.format(this.f36805a.getString(C8207R.string.message_welcome_msg), deptName));
                    EMMessage eMMessageCreateSendMessage2 = EMMessage.createSendMessage(EMMessage.Type.TXT);
                    EMTextMessageBody eMTextMessageBody2 = new EMTextMessageBody(" ");
                    eMMessageCreateSendMessage2.setAttribute(C8560b.f28090a, C41243d.m166798a().m107913D(chatMessageTip2));
                    eMMessageCreateSendMessage2.addBody(eMTextMessageBody2);
                    eMMessageCreateSendMessage2.setFrom(message.getFrom());
                    eMMessageCreateSendMessage2.setTo(message.getTo());
                    eMMessageCreateSendMessage2.setChatType(message.getChatType());
                    eMMessageCreateSendMessage2.setMsgTime(message.getMsgTime() + 1);
                    eMMessageCreateSendMessage2.setLocalTime(message.localTime());
                    m33666X(eMMessageCreateSendMessage2, message.getTo());
                    C8773r1.m33936c(this.f36805a).m33937a(message.getTo());
                    break;
                }
            }
        }
        EventBus.getDefault().post(new C32561l0());
        EventBus.getDefault().post(new C32545d0(message.getTo()));
    }

    /* renamed from: Y */
    public final void m33667Y(EMMessage emMessage, String groupId, boolean createConversation) {
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(groupId, EMConversation.EMConversationType.GroupChat, createConversation);
        EMGroup group = EMClient.getInstance().groupManager().getGroup(groupId);
        String currentUser = EMClient.getInstance().getCurrentUser();
        C6335d.m22919d().m23008u().mo22909i(f29035d, " emGroup= " + group + " conversation " + conversation + " = " + createConversation);
        if (conversation == null) {
            if (group != null && TextUtils.equals(currentUser, group.getOwner())) {
                C8717g0.m33237I0(emMessage);
                return;
            } else {
                C8717g0.m33245N0(emMessage, groupId);
                return;
            }
        }
        C8717g0.m33237I0(emMessage);
    }

    /* renamed from: Z */
    public final void m33668Z(EMMessage emMessage, String groupId) {
        EMGroup group = EMClient.getInstance().groupManager().getGroup(groupId);
        String currentUser = EMClient.getInstance().getCurrentUser();
        if (group != null && TextUtils.equals(currentUser, group.getOwner())) {
            C8717g0.m33237I0(emMessage);
        } else {
            C8717g0.m33247O0(emMessage, groupId);
        }
    }

    /* renamed from: b0 */
    public final void m33670b0(EMMessage message) {
        C40496a.m164886b().mo31222a(new b(message)).execute();
    }

    /* renamed from: d0 */
    public final void m33672d0(String messageId) {
        C6335d.m22919d().m23008u().mo22909i(f29035d, "onCMDSearchMessage..." + messageId);
        if (TextUtils.isEmpty(messageId)) {
            return;
        }
        EMMessage message = EMClient.getInstance().chatManager().getMessage(messageId);
        if (message != null) {
            EMMessageBody body = message.getBody();
            C6335d.m22919d().m23008u().mo22909i(f29035d, messageId + "= conID = " + message.conversationId() + " = onCMDSearchMessage = " + body);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(messageId);
            sb2.append(" = onCMDSearchMessage = ");
            sb2.append(body);
            EMLog.m113212i(f29035d, sb2.toString());
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f29035d, "onCMDSearchMessage isnull = " + messageId);
        EMLog.m113212i(f29035d, "onCMDSearchMessage isnull = " + messageId);
    }

    /* renamed from: g0 */
    public void m33675g0(EMMessage emMessage) {
        C6335d.m22919d().m23008u().mo22935D("onCallEndDisconnect..");
        if (!C8717g0.m33275f1(emMessage) && !VoiceCallManager.m32820i0()) {
            VoiceCallManager.m32815Z("对方已取消", emMessage.getFrom(), true);
        }
    }

    /* renamed from: h0 */
    public void m33676h0(EMMessage emMessage) {
        VoiceCallManager.m32815Z("忙线未接听", emMessage.getFrom(), true);
    }

    /* renamed from: l0 */
    public final void m33680l0(final String chatId, final ChatCourseInfo courseInfo) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n == null || !EasyUtils.isAppRunningForeground(activityM30980n)) {
            return;
        }
        if (activityM30980n instanceof SplashActivity) {
            m33649E(chatId, courseInfo);
        } else {
            activityM30980n.runOnUiThread(new h(activityM30980n, courseInfo, chatId));
        }
    }

    /* renamed from: m0 */
    public final void m33681m0(EMMessage emMessage) {
        String str;
        LiveParams liveParams;
        Object obj = emMessage.ext().get("description");
        if (obj != null) {
            str = (String) obj;
        } else {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            liveParams = (LiveParams) C0133a.m637b(str, LiveParams.class);
        } else {
            liveParams = null;
        }
        if (liveParams != null) {
            EventBus.getDefault().post(new C35313b(liveParams));
        }
    }

    /* renamed from: p0 */
    public final void m33684p0(EMMessage emMessage) {
        String str;
        Object obj = emMessage.ext().get("webMsg");
        if (obj != null) {
            str = (String) obj;
        } else {
            str = "";
        }
        if (C33960f.m137137m(str)) {
            EventBus.getDefault().post(new C22894j(str));
        }
    }

    /* renamed from: u0 */
    public final void m33689u0(EMMessage emMessage, String reason) {
        if (!TextUtils.isEmpty(reason)) {
            ChatMessageTip chatMessageTip = new ChatMessageTip();
            chatMessageTip.setType(21);
            chatMessageTip.setReason(reason);
            if (emMessage.getType() == EMMessage.Type.TXT) {
                chatMessageTip.setDescription(((EMTextMessageBody) emMessage.getBody()).getMessage());
            }
            chatMessageTip.setTime(System.currentTimeMillis());
            C10011e.m38204h(emMessage, chatMessageTip, true);
        }
    }

    /* renamed from: v0 */
    public final void m33690v0(String to2, JSONArray messageIDs) {
        if (!TextUtils.isEmpty(to2) && messageIDs != null) {
            C6335d.m22919d().m23008u().mo22909i(f29035d, to2 + " = sendCMDCheckMessagesAckReply = " + messageIDs);
            EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
            eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28124r));
            eMMessageCreateSendMessage.setTo(to2);
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
            eMMessageCreateSendMessage.setAttribute("list", messageIDs);
            EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
        }
    }
}

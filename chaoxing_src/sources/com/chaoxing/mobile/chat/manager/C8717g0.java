package com.chaoxing.mobile.chat.manager;

import ae.C0133a;
import af.C0134a;
import af.C0138e;
import af.C0139f;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import bf.C2955h;
import bf.C2957j;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.DateUtils;
import com.android.common.utils.VersionUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.dao.care.SpecialCareInfo;
import com.chaoxing.libencrypt.Encrypt;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C13476g;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.account.LoginParams;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.C8619e;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatGroupHelp;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.bean.CustomerServiceInfo;
import com.chaoxing.mobile.chat.bean.SenType;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.p217ui.AbstractC9987x2;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchBean;
import com.chaoxing.mobile.chat.rtc.EaseCallKit;
import com.chaoxing.mobile.chat.util.C10009d;
import com.chaoxing.mobile.chat.util.C10011e;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.chat.util.C10019i;
import com.chaoxing.mobile.chat.util.C10030o;
import com.chaoxing.mobile.chat.util.LogcatUtils;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.chaoxing.mobile.course.persistence.p224db.ClazzCacheDatabase;
import com.chaoxing.mobile.courseschedule.C12014c;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.login.util.C16861a;
import com.chaoxing.mobile.main.branch.C16961r;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.mobile.push.C20715g;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.AccountInfo;
import com.chaoxing.study.account.model.ImAccount;
import com.chaoxing.study.common.httpclient.ResponseMsg;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26119y;
import com.google.gson.JsonSyntaxException;
import com.heytap.msp.push.HeytapPushManager;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMConnectionListener;
import com.hyphenate.EMConversationListener;
import com.hyphenate.EMGroupChangeListener;
import com.hyphenate.EMMessageListener;
import com.hyphenate.EMMultiDeviceListener;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMCursorResult;
import com.hyphenate.chat.EMDeviceInfo;
import com.hyphenate.chat.EMFileMessageBody;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMGroupManager;
import com.hyphenate.chat.EMGroupReadAck;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMLoginExtensionInfo;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessagePinInfo;
import com.hyphenate.chat.EMMucSharedFile;
import com.hyphenate.chat.EMOptions;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.EasyUtils;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import jo.C35171a;
import ke.C35304b;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p509d9.C32466b;
import p510da.C32512d;
import p514df.C32545d0;
import p514df.C32550g;
import p514df.C32558k;
import p514df.C32561l0;
import p514df.C32564n;
import p514df.C32568p;
import p514df.C32571q0;
import p514df.C32576t;
import p514df.C32586y;
import p517di.C32600h;
import p544ef.C32810a;
import p579fl.C33098b;
import p624he.C33627c;
import p638hy.C33716a;
import p638hy.C33718c;
import p638hy.C33720e;
import p638hy.C33721f;
import p678j9.C35109t;
import p693js.C35189c;
import p899qv.C39327a;
import p921rh.C39569b;
import p929rq.C39598f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p996uq.C40559g;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8717g0 {

    /* renamed from: A */
    public static C2955h f28743A = null;

    /* renamed from: D */
    public static final String f28746D = "SP_KEY_AUTO_READ_LAST_30_";

    /* renamed from: E */
    public static final String f28747E = "sp_key_add_client_info";

    /* renamed from: G */
    public static final String f28749G = "key_another_logged_in_";

    /* renamed from: H */
    public static final int f28750H = 243;

    /* renamed from: v */
    public static final String f28751v = "ChatManager";

    /* renamed from: w */
    public static final int f28752w = 1;

    /* renamed from: x */
    public static final int f28753x = 206;

    /* renamed from: y */
    public static C10030o f28754y;

    /* renamed from: z */
    public static C8717g0 f28755z;

    /* renamed from: a */
    public Context f28756a;

    /* renamed from: c */
    public C8689b f28758c;

    /* renamed from: d */
    public C8745l3 f28759d;

    /* renamed from: e */
    public C8749m2 f28760e;

    /* renamed from: f */
    public C8751n f28761f;

    /* renamed from: p */
    public boolean f28771p;

    /* renamed from: u */
    public NotificationManager f28776u;

    /* renamed from: B */
    public static Executor f28744B = Executors.newFixedThreadPool(2);

    /* renamed from: C */
    public static long f28745C = System.currentTimeMillis();

    /* renamed from: F */
    public static final ConcurrentHashMap<String, Boolean> f28748F = new ConcurrentHashMap<>();

    /* renamed from: g */
    public int f28762g = 0;

    /* renamed from: h */
    public boolean f28763h = false;

    /* renamed from: i */
    public boolean f28764i = false;

    /* renamed from: j */
    public boolean f28765j = false;

    /* renamed from: k */
    public boolean f28766k = false;

    /* renamed from: l */
    public int f28767l = 0;

    /* renamed from: m */
    public boolean f28768m = false;

    /* renamed from: n */
    public C10030o.b f28769n = new c0();

    /* renamed from: o */
    public EMConnectionListener f28770o = new a();

    /* renamed from: q */
    public EMConversationListener f28772q = new d();

    /* renamed from: r */
    public EMMessageListener f28773r = new e();

    /* renamed from: s */
    public EMMultiDeviceListener f28774s = new f();

    /* renamed from: t */
    public EMGroupChangeListener f28775t = new g();

    /* renamed from: b */
    public Handler f28757b = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$a */
    public class a implements EMConnectionListener {
        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onLogout(int i11) {
            C33718c.m136562a(this, i11);
        }

        public a() {
        }

        /* renamed from: b */
        public static /* synthetic */ void m33378b(a aVar) {
            C8717g0 c8717g0 = C8717g0.this;
            if (c8717g0.f28771p) {
                return;
            }
            C8751n.m33614L(c8717g0.f28756a).m33655K();
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onLogout(int i11, String str) {
            C33718c.m136564c(this, i11, str);
        }

        /* renamed from: a */
        public static /* synthetic */ void m33377a(final a aVar, int i11) {
            aVar.getClass();
            if (i11 == 206) {
                EMClient.getInstance().logout(false);
                C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "onDisconnected:EMError.CONNECTION_CONFLICT");
            } else if (i11 == 216) {
                C6335d.m22919d().m23008u().mo22907e(C8717g0.f28751v, " =onDisconnected logout. = USER_KICKED_BY_CHANGE_PASSWORD");
                EMClient.getInstance().logout(false);
            } else if (i11 == 207) {
                C6335d.m22919d().m23008u().mo22907e(C8717g0.f28751v, " =onDisconnected logout. = USER_REMOVED");
                EMClient.getInstance().logout(true);
                final Activity activityM30980n = C8104e.m30969l().m30980n();
                if (EasyUtils.isAppRunningForeground(C8717g0.this.f28756a) && (activityM30980n instanceof ChattingActivity)) {
                    System.err.println(C8717g0.this.f28757b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.e0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C6518a.m23606k(activityM30980n, C8717g0.this.f28756a.getString(C8207R.string.message_tip_account_banned)).m23618n(17, 0, 0).m23623s();
                        }
                    }));
                }
            } else if (i11 != 102 && i11 != 202) {
                if (i11 != 2 && i11 != 303 && i11 == 217) {
                    EMClient.getInstance().logout(false);
                }
            } else {
                C8717g0.this.m33354W1();
            }
            EventBus.getDefault().post(new C32561l0());
        }

        @Override // com.hyphenate.EMConnectionListener
        public void onConnected() {
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "onConnected");
            if (!C8717g0.m33281h1()) {
                C6335d.m22919d().m23008u().mo22907e(C8717g0.f28751v, "onConnected isSameLoginUser");
            }
            C8717g0.this.m33361n1();
            EMClient.getInstance().groupManager().loadAllGroups();
            EMClient.getInstance().chatManager().loadAllConversations();
            EventBus.getDefault().post(new C32561l0());
            if (!C8717g0.this.f28764i) {
                C8717g0.this.m33332J();
            }
            C8717g0.this.m33328G();
        }

        @Override // com.hyphenate.EMConnectionListener
        public void onDisconnected(final int error) {
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "onDisconnected:EMError. = " + error);
            C8717g0 c8717g0 = C8717g0.this;
            c8717g0.f28771p = false;
            c8717g0.f28757b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.d0
                @Override // java.lang.Runnable
                public final void run() {
                    C8717g0.a.m33377a(this.f28536a, error);
                }
            });
        }

        @Override // com.hyphenate.EMConnectionListener
        public void onLogout(int errorCode, EMLoginExtensionInfo info) {
            C33718c.m136563b(this, errorCode, info);
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "onLogout errorCode = " + errorCode);
            if (errorCode == 206) {
                C8717g0.this.m33320A1(info);
            }
        }

        @Override // com.hyphenate.EMConnectionListener
        public void onOfflineMessageSyncFinish() {
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "onOfflineMessageSyncFinish...");
            C8717g0 c8717g0 = C8717g0.this;
            c8717g0.f28771p = true;
            C8751n.m33614L(c8717g0.f28756a).m33655K();
        }

        @Override // com.hyphenate.EMConnectionListener
        public void onOfflineMessageSyncStart() {
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "onOfflineMessageSyncStart...");
            C8717g0 c8717g0 = C8717g0.this;
            c8717g0.f28771p = false;
            c8717g0.f28757b.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.f0
                @Override // java.lang.Runnable
                public final void run() {
                    C8717g0.a.m33378b(this.f28668a);
                }
            }, 3000L);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onTokenExpired() {
            C33718c.m136567f(this);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onTokenWillExpire() {
            C33718c.m136568g(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$a0 */
    public class a0 implements InterfaceC40499d<TMsg<ImAccount>> {
        public a0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsg<ImAccount> tMsg) {
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "updateImAccount onComplete");
            if (tMsg != null && tMsg.getResult() == 1) {
                ImAccount msg = tMsg.getMsg();
                AccountInfo accountInfo = AccountManager.m97946E().m97969F().getAccountInfo();
                if (accountInfo != null && msg != null && !TextUtils.isEmpty(msg.getPassword())) {
                    accountInfo.setImAccount(msg);
                    C8717g0.this.m33363q1();
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$b */
    public class b implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ int f28779a;

        public b(final int val$apiVersion) {
            this.f28779a = val$apiVersion;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response == null || !response.m160417g() || response.m160413a() == null) {
                C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "addClientInfo error ");
                return;
            }
            String strM160413a = response.m160413a();
            C22775j0.m91369h(C6759c.m24570a(), C8717g0.f28747E, this.f28779a);
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "addClientInfo body = " + strM160413a);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22955z("addClientInfo onFailure = ", t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$b0 */
    public class b0 implements InterfaceC40498c<TMsg<ImAccount>> {

        /* renamed from: a */
        public final /* synthetic */ String f28781a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.g0$b0$a */
        public class a extends C2815a<TMsg<ImAccount>> {
            public a() {
            }
        }

        public b0(final String val$url) {
            this.f28781a = val$url;
        }

        /* renamed from: a */
        public TMsg<ImAccount> m33381a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TMsg<ImAccount> tMsg = (TMsg) C0133a.m638c(C33627c.m135959g(this.f28781a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tMsg;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TMsg<ImAccount> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TMsg<ImAccount> tMsgM33381a = m33381a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgM33381a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$c */
    public class c implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f28784a;

        /* renamed from: b */
        public final /* synthetic */ EMConversation f28785b;

        /* renamed from: c */
        public final /* synthetic */ String f28786c;

        /* renamed from: d */
        public final /* synthetic */ boolean f28787d;

        public c(final ConversationInfo val$conversationInfoCache, final EMConversation val$conversation, final String val$conversationId, final boolean val$isMyCareMessage) {
            this.f28784a = val$conversationInfoCache;
            this.f28785b = val$conversation;
            this.f28786c = val$conversationId;
            this.f28787d = val$isMyCareMessage;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ConversationInfo conversationInfo = this.f28784a;
            if (conversationInfo == null) {
                conversationInfo = ConversationInfo.fromJsonStr(this.f28785b.getExtField());
            }
            if (conversationInfo == null) {
                conversationInfo = new ConversationInfo();
                conversationInfo.setId(this.f28786c);
                conversationInfo.setEmConversation(new C0138e(this.f28785b));
            }
            conversationInfo.setMyCareMessage(this.f28787d);
            C6335d.m22919d().mo22905d(C8717g0.f28751v, this.f28787d + " = setMyCareConversation = " + this.f28786c);
            this.f28785b.setExtField(conversationInfo.toJsonStr());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$c0 */
    public class c0 implements C10030o.b {
        @Override // com.chaoxing.mobile.chat.util.C10030o.b
        /* renamed from: a */
        public String mo33382a(EMMessage message) {
            return null;
        }

        @Override // com.chaoxing.mobile.chat.util.C10030o.b
        /* renamed from: c */
        public int mo33384c(EMMessage message) {
            return 0;
        }

        @Override // com.chaoxing.mobile.chat.util.C10030o.b
        /* renamed from: d */
        public String mo33385d(EMMessage message, int fromUsersNum, int messageNum) {
            return null;
        }

        public c0() {
        }

        @Override // com.chaoxing.mobile.chat.util.C10030o.b
        /* renamed from: b */
        public Intent mo33383b(EMMessage message) {
            Intent intent = new Intent("com.chaoxing.chat.message");
            intent.setPackage(C8717g0.this.f28756a.getPackageName());
            intent.putExtra("emMessageId", message.getMsgId());
            return intent;
        }

        @Override // com.chaoxing.mobile.chat.util.C10030o.b
        /* renamed from: e */
        public String mo33386e(EMMessage message) {
            return "您有一条新消息";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$d */
    public class d implements EMConversationListener {
        public d() {
        }

        @Override // com.hyphenate.EMConversationListener
        public void onConversationRead(String from, String to2) {
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "onConversationRead");
            C8717g0.m33255T1(to2, false);
            C8717g0.m33249Q1(to2, false);
            EventBus.getDefault().post(new C32561l0());
        }

        @Override // com.hyphenate.EMConversationListener
        public void onConversationUpdate() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$e */
    public class e implements EMMessageListener {
        public e() {
        }

        /* renamed from: a */
        public final void m33387a(EMMessage message) {
            if (message == null) {
                return;
            }
            List<SpecialCareInfo> listM98346L = C24169d.m98307S(C6759c.m24570a()).m98346L();
            String from = message.getFrom();
            String from2 = message.getChatType() == EMMessage.ChatType.Chat ? message.getFrom() : message.getTo();
            ConversationInfo conversationInfoM33493c = C8738k1.m33490d().m33493c(from2, false);
            if ((conversationInfoM33493c == null || !conversationInfoM33493c.isMyCareMessage()) && listM98346L != null) {
                for (int i11 = 0; i11 < listM98346L.size(); i11++) {
                    if (TextUtils.equals(from, listM98346L.get(i11).getFtuid())) {
                        C8717g0.m33255T1(from2, true);
                    }
                }
            }
        }

        @Override // com.hyphenate.EMMessageListener
        public void onGroupMessageRead(List<EMGroupReadAck> groupReadAcks) {
            if (groupReadAcks == null) {
                return;
            }
            Iterator<EMGroupReadAck> it = groupReadAcks.iterator();
            while (it.hasNext()) {
                C8717g0.this.m33356Z(it.next());
            }
        }

        @Override // com.hyphenate.EMMessageListener
        public void onCmdMessageReceived(List<EMMessage> list) {
            for (EMMessage eMMessage : list) {
                C8717g0.this.m33325E0(eMMessage);
                EaseCallKit.m34361v().m34386z(eMMessage);
            }
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageContentChanged(EMMessage eMMessage, String str, long j11) {
            C33720e.m136576d(this, eMMessage, str, j11);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessagePinChanged(String str, String str2, EMMessagePinInfo.PinOperation pinOperation, EMMessagePinInfo eMMessagePinInfo) {
            C33720e.m136578f(this, str, str2, pinOperation, eMMessagePinInfo);
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageRead(List<EMMessage> list) {
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "onMessageRead list");
            EventBus.getDefault().post(new C32561l0());
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageRecalledWithExt(List list) {
            C33720e.m136581i(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageReceived(List<EMMessage> messages) {
            if (!C8717g0.m33281h1()) {
                C6335d.m22919d().m23008u().mo22907e(C8717g0.f28751v, "onMessageReceived isSameLoginUser");
            }
            if (C16961r.f60296a == 0 && C33098b.m134477a(C8717g0.this.f28756a) == 1) {
                C8717g0.this.m33370v1(messages);
            }
            for (EMMessage eMMessage : messages) {
                C8717g0.this.m33337M(eMMessage);
                C8717g0.this.m33343Q(eMMessage);
                C8717g0.this.m33327F0(eMMessage);
                C8717g0.this.m33331H0(eMMessage);
                EaseCallKit.m34361v().m34362A(eMMessage);
                m33387a(eMMessage);
                C8717g0.m33236I(eMMessage);
                ChatRecordManager.m32602k1(eMMessage);
            }
            EventBus.getDefault().post(new C32561l0());
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onReactionChanged(List list) {
            C33720e.m136582j(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onReadAckForGroupMessageUpdated() {
            C33720e.m136583k(this);
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageDelivered(List<EMMessage> list) {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageRecalled(List<EMMessage> list) {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageChanged(EMMessage emMessage, Object o11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$f */
    public class f implements EMMultiDeviceListener {
        public f() {
        }

        @Override // com.hyphenate.EMMultiDeviceListener
        public void onConversationEvent(int event, String conversationId, EMConversation.EMConversationType type) {
            if (event == 64) {
                EventBus.getDefault().post(new C32558k(conversationId, type));
            }
        }

        @Override // com.hyphenate.EMMultiDeviceListener
        public void onGroupEvent(int event, String target, List<String> usernames) {
            if (event == 11 || event == 13) {
                EventBus.getDefault().post(new C32561l0());
            }
        }

        @Override // com.hyphenate.EMMultiDeviceListener
        public /* synthetic */ void onChatThreadEvent(int i11, String str, List list) {
            C33721f.m136584a(this, i11, str, list);
        }

        @Override // com.hyphenate.EMMultiDeviceListener
        public /* synthetic */ void onMessageRemoved(String str, String str2) {
            C33721f.m136586c(this, str, str2);
        }

        @Override // com.hyphenate.EMMultiDeviceListener
        public void onContactEvent(int event, String target, String ext) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$g */
    public class g extends AbstractC9987x2 {
        /* renamed from: a */
        public final void m33388a(String s11) {
            C8768q1.m33731N(s11, true);
        }

        public g() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onAdminAdded(String s11, String s12) {
            EventBus.getDefault().post(new C32571q0(s11, s12));
            m33388a(s11);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onAdminRemoved(String s11, String s12) {
            EventBus.getDefault().post(new C32571q0(s11, s12));
            m33388a(s11);
        }

        @Override // com.hyphenate.EMGroupChangeListener
        public void onGroupDestroyed(String s11, String s12) {
            EventBus.getDefault().post(new C32561l0());
            C8717g0.this.m33322C1(s11);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onMemberExited(String s11, String s12) {
            EventBus.getDefault().post(new C32571q0(s11, s12));
            m33388a(s11);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onMemberJoined(String s11, String s12) {
            EventBus.getDefault().post(new C32571q0(s11, s12));
            m33388a(s11);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onOwnerChanged(String s11, String s12, String s22) {
            EventBus.getDefault().post(new C32571q0(s11, s12));
            m33388a(s11);
        }

        @Override // com.hyphenate.EMGroupChangeListener
        public void onUserRemoved(String s11, String s12) {
            EventBus.getDefault().post(new C32561l0());
            EventBus.getDefault().post(new C32571q0(s11, s12));
            m33388a(s11);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onAnnouncementChanged(String s11, String s12) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onMuteListRemoved(String s11, List<String> list) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onSharedFileAdded(String s11, EMMucSharedFile emMucSharedFile) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onSharedFileDeleted(String s11, String s12) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onAutoAcceptInvitationFromGroup(String groupId, String inviter, String inviteMessage) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onInvitationAccepted(String s11, String s12, String s22) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onInvitationDeclined(String s11, String s12, String s22) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onMuteListAdded(String s11, List<String> list, long l11) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onRequestToJoinAccepted(String s11, String s12, String s22) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onInvitationReceived(String s11, String s12, String s22, String s32) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onRequestToJoinDeclined(String s11, String s12, String s22, String s32) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onRequestToJoinReceived(String s11, String s12, String s22, String s32) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$h */
    public class h implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ List f28793a;

        public h(final List val$messages) {
            this.f28793a = val$messages;
        }

        /* renamed from: a */
        public Void m33389a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C8717g0.m33281h1()) {
                C6335d.m22919d().m23008u().mo22907e(C8717g0.f28751v, "notifierNewMsg isSameLoginUser");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            ArrayList arrayList = new ArrayList();
            String currentUser = EMClient.getInstance().getCurrentUser();
            for (EMMessage eMMessage : this.f28793a) {
                boolean zIsOnlineState = eMMessage.isOnlineState();
                if (eMMessage.direct() == EMMessage.Direct.RECEIVE && zIsOnlineState && !eMMessage.getBooleanAttribute("isStuFeedback", false) && !eMMessage.getBooleanAttribute("stuFeedback", false) && !C8717g0.m33253T(eMMessage) && eMMessage.getChatType() != EMMessage.ChatType.ChatRoom && !TextUtils.equals(eMMessage.getFrom(), currentUser)) {
                    arrayList.add(eMMessage);
                }
            }
            C8717g0.f28754y.m38302g(arrayList);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM33389a = m33389a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM33389a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$i */
    public class i extends C2815a<ArrayList<AtToInfo>> {
        public i() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$j */
    public class j extends C2815a<ChatMsgReply> {
        public j() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$k */
    public class k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public k(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8717g0.this.m33344Q0(this.val$context);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$l */
    public class l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$emMessage;
        final /* synthetic */ String val$imagePath;
        final /* synthetic */ EMImageMessageBody val$imgBody;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.g0$l$a */
        public class a implements Observer<File> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable File file) {
                if (file != null) {
                    EventBus.getDefault().post(new C32545d0(l.this.val$emMessage.conversationId()));
                }
            }
        }

        public l(final String val$imagePath, final EMImageMessageBody val$imgBody, final EMMessage val$emMessage) {
            this.val$imagePath = val$imagePath;
            this.val$imgBody = val$imgBody;
            this.val$emMessage = val$emMessage;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveData<File> liveDataM91550o = C22802x.m91550o(C8717g0.this.f28756a, this.val$imagePath, this.val$imgBody.getRemoteUrl());
            if (liveDataM91550o != null) {
                liveDataM91550o.observeForever(new a());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$m */
    public class m implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f28798a;

        public m(final InterfaceC26057a val$listener) {
            this.f28798a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            InterfaceC26057a interfaceC26057a = this.f28798a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(emGroup);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f28798a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$n */
    public class n implements InterfaceC40498c<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String f28799a;

        /* renamed from: b */
        public final /* synthetic */ boolean f28800b;

        public n(final String val$groupId, final boolean val$refresh) {
            this.f28799a = val$groupId;
            this.f28800b = val$refresh;
        }

        /* renamed from: a */
        public EMGroup m33392a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMGroup eMGroupM33303p0 = C8717g0.m33303p0(this.f28799a, this.f28800b);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return eMGroupM33303p0;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM33392a = m33392a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM33392a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$o */
    public class o implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f28801a;

        /* renamed from: b */
        public final /* synthetic */ int f28802b;

        public o(final String val$conversionId, final int val$type) {
            this.f28801a = val$conversionId;
            this.f28802b = val$type;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> tData) {
            if (tData == null || tData.getResult() != 1) {
                return;
            }
            C2957j.m4288l(C6759c.m24570a()).m4304w(this.f28801a, this.f28802b, 0);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$p */
    public class p implements InterfaceC40498c<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f28803a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.g0$p$a */
        public class a extends C2815a<TData<String>> {
            public a() {
            }
        }

        public p(final String val$url) {
            this.f28803a = val$url;
        }

        /* renamed from: a */
        public TData<String> m33394a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<String> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f28803a), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM33394a = m33394a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM33394a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$q */
    public class q implements InterfaceC40499d<String> {
        public q() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            C8717g0.this.m33326E1(s11);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C8717g0.this.m33326E1(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$r */
    public class r implements InterfaceC40498c<String> {
        public r() {
        }

        /* renamed from: a */
        public String m33396a() {
            EMDeviceInfo eMDeviceInfo;
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "getLoggedInDevicesFromServer...");
            String deviceName = null;
            try {
                AccountInfo accountInfo = AccountManager.m97946E().m97969F().getAccountInfo();
                if (accountInfo != null && accountInfo.getImAccount() != null) {
                    ImAccount imAccount = accountInfo.getImAccount();
                    List<EMDeviceInfo> loggedInDevicesFromServer = EMClient.getInstance().getLoggedInDevicesFromServer(imAccount.getUsername(), Encrypt.desDecrypt(1, imAccount.getPassword()));
                    if (loggedInDevicesFromServer != null && loggedInDevicesFromServer.size() > 0 && (eMDeviceInfo = loggedInDevicesFromServer.get(loggedInDevicesFromServer.size() - 1)) != null) {
                        deviceName = eMDeviceInfo.getDeviceName();
                    }
                }
            } catch (HyphenateException e11) {
                C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "getLoggedInDevicesFromServer...e = " + e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return deviceName;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM33396a = m33396a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM33396a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$s */
    public class s implements DialogInterface.OnClickListener {
        public s() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C8717g0.this.m33363q1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$t */
    public class t extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                C8724h2.m33450d().m33454f();
                if (C8717g0.this.m33360c1()) {
                    C8717g0.this.f28764i = true;
                    C8717g0.this.f28763h = false;
                } else {
                    C8717g0.this.f28764i = false;
                    C8717g0.this.f28763h = false;
                }
            } catch (Exception unused) {
                C8717g0.this.f28764i = false;
                C8717g0.this.f28763h = false;
            }
        }

        public t() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$u */
    public class u implements EMCallBack {
        public u() {
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C8717g0.this.m33352V1("重连失败，" + error);
        }

        @Override // com.hyphenate.EMCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33716a.m136556a(this, i11, str);
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            EventBus.getDefault().post(new C32568p(false));
            C8717g0.this.m33352V1("重连成功");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$v */
    public class v implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ EMCallBack f28809a;

        /* renamed from: b */
        public final /* synthetic */ boolean f28810b;

        public v(final EMCallBack val$emCallBack, final boolean val$isInLogoPage) {
            this.f28809a = val$emCallBack;
            this.f28810b = val$isInLogoPage;
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C8717g0.this.f28767l = 0;
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "hxId logout onSuccess...");
            C8717g0.this.m33366s1(this.f28809a, this.f28810b);
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int errCode, String s11) {
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "hxId logout onError..." + errCode + "; msg = " + s11);
            C8717g0 c8717g0 = C8717g0.this;
            int i11 = c8717g0.f28767l;
            if (i11 >= 2) {
                EMClient.getInstance().logout(false);
                C8717g0.this.f28767l = 0;
            } else {
                c8717g0.f28767l = i11 + 1;
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int i11, String s11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$w */
    public class w implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ boolean f28812a;

        /* renamed from: b */
        public final /* synthetic */ EMCallBack f28813b;

        /* renamed from: c */
        public final /* synthetic */ String f28814c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.g0$w$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMCallBack eMCallBack = w.this.f28813b;
                if (eMCallBack != null) {
                    eMCallBack.onSuccess();
                }
                C20715g.m81927b().m81928a(C8717g0.this.f28756a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.g0$w$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C24169d.m98307S(C6759c.m24570a()).m98364g0(true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.g0$w$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$progress;
            final /* synthetic */ String val$status;

            public c(final int val$progress, final String val$status) {
                this.val$progress = val$progress;
                this.val$status = val$status;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMCallBack eMCallBack = w.this.f28813b;
                if (eMCallBack != null) {
                    eMCallBack.onProgress(this.val$progress, this.val$status);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.g0$w$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$code;
            final /* synthetic */ String val$message;

            public d(final int val$code, final String val$message) {
                this.val$code = val$code;
                this.val$message = val$message;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = this.val$code;
                if (i11 != 102 && i11 != 202) {
                    if (i11 == 305) {
                        C8717g0.this.f28766k = true;
                    }
                } else {
                    C8717g0.this.m33354W1();
                }
                EMCallBack eMCallBack = w.this.f28813b;
                if (eMCallBack != null) {
                    eMCallBack.onError(this.val$code, this.val$message);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public w(final boolean val$isInLogoPage, final EMCallBack val$emCallBack, final String val$finalHxId) {
            this.f28812a = val$isInLogoPage;
            this.f28813b = val$emCallBack;
            this.f28814c = val$finalHxId;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(final int code, final String message) {
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "登录聊天服务器失败！" + message);
            C8717g0.this.f28757b.post(new d(code, message));
            C8717g0.this.f28765j = false;
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(final int progress, final String status) {
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "onProgress。。。" + progress + " ; " + status);
            C8717g0.this.f28757b.post(new c(progress, status));
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() throws PackageManager.NameNotFoundException {
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "登录聊天服务器成功！" + this.f28812a);
            C8717g0.this.f28757b.post(new a());
            C20714f.m81886n().m81892A();
            if (!this.f28812a) {
                C20714f.m81886n().m81908U(false);
                C8717g0.this.f28757b.post(new b());
                C8717g0.this.m33362p1(this.f28814c);
            }
            C12014c.m46298l(C8104e.m30969l().m30979m()).m46303d(1000L);
            C8717g0.this.f28765j = false;
            C6335d.m22919d().m23008u().mo22935D("loginImUser onLogin");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$x */
    public class x implements InterfaceC40498c<Object> {
        public x() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            EMMessage lastMessage;
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(C8717g0.f28751v, "readMessageLast30Day...");
            EMClient.getInstance().chatManager().loadAllConversations();
            boolean z11 = false;
            for (EMConversation eMConversation : EMClient.getInstance().chatManager().getAllConversations().values()) {
                if (eMConversation != null && eMConversation.getUnreadMsgCount() != 0 && (lastMessage = eMConversation.getLastMessage()) != null && lastMessage.getMsgTime() > 0 && System.currentTimeMillis() - lastMessage.getMsgTime() > 2592000000L) {
                    eMConversation.markAllMessagesAsRead();
                    z11 = true;
                }
            }
            if (z11) {
                EventBus.getDefault().post(new C32561l0());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$y */
    public class y implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24169d.m98307S(C6759c.m24570a()).m98364g0(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.g0$z */
    public class z implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMCallBack val$emCallBack;

        public z(final EMCallBack val$emCallBack) {
            this.val$emCallBack = val$emCallBack;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C10019i.m38250j(null);
            C8738k1.m33490d().m33492b();
            try {
                C20714f.m81886n().m81894C();
                if (this.val$emCallBack == null) {
                    EMClient.getInstance().logout(true);
                } else {
                    EMClient.getInstance().logout(true, this.val$emCallBack);
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(C8717g0.f28751v, "logout error", e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: C0 */
    public static int m33229C0(EMGroup emGroup) {
        if (emGroup == null) {
            return 0;
        }
        String description = emGroup.getDescription();
        if (TextUtils.isEmpty(description)) {
            return 0;
        }
        try {
            return new JSONObject(description).optInt(NoticeSettingsActivity.f70937C0);
        } catch (JSONException unused) {
            return 0;
        }
    }

    /* renamed from: N0 */
    public static void m33245N0(EMMessage emMessage, String conversationId) {
        m33248P0(emMessage, false);
    }

    /* renamed from: N1 */
    public static boolean m33246N1(EMMessage message) {
        return (message == null || TextUtils.isEmpty(message.getStringAttribute("selfMessageLocalId", "")) || !m33284i1(message)) ? false : true;
    }

    /* renamed from: X0 */
    public static boolean m33258X0(C0139f emGroup) {
        if (emGroup != null && !"".equals(emGroup.m694f())) {
            if (!emGroup.m694f().endsWith("_" + emGroup.m693e())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: Y0 */
    public static boolean m33260Y0(EMGroup emGroup) {
        if (emGroup != null && !"".equals(emGroup.getGroupName())) {
            if (!emGroup.getGroupName().endsWith("_" + emGroup.getGroupId())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: Z0 */
    public static boolean m33261Z0(EMGroup emGroup, String uid) {
        if (emGroup != null && !TextUtils.isEmpty(uid)) {
            List<String> adminList = emGroup.getAdminList();
            if (C33960f.m137131g(adminList)) {
                return false;
            }
            Iterator<String> it = adminList.iterator();
            while (it.hasNext()) {
                if (uid.equals(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a1 */
    public static boolean m33264a1(EMGroup emGroup, String uid) {
        if (emGroup != null && !TextUtils.isEmpty(uid)) {
            if (TextUtils.equals(emGroup.getOwner(), uid)) {
                return true;
            }
            List<String> adminList = emGroup.getAdminList();
            if (C33960f.m137131g(adminList)) {
                return false;
            }
            Iterator<String> it = adminList.iterator();
            while (it.hasNext()) {
                if (uid.equals(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d0 */
    public static Intent m33268d0(Intent intent) {
        if (intent == null || AccountManager.m97946E().m98012c0()) {
            return null;
        }
        String stringExtra = intent.getStringExtra(NBSSpanMetricUnit.Minute);
        String stringExtra2 = intent.getStringExtra("t");
        String stringExtra3 = intent.getStringExtra(C39598f.f143720f);
        String stringExtra4 = intent.getStringExtra(C40559g.f147957g);
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return C8768q1.m33732N0().m33865a2(stringExtra, stringExtra2, stringExtra3, stringExtra4);
    }

    /* renamed from: d1 */
    public static boolean m33269d1(EMGroup emGroup, String uid) {
        if (emGroup != null && !TextUtils.isEmpty(uid)) {
            List<String> muteList = emGroup.getMuteList();
            if (C33960f.m137131g(muteList)) {
                return false;
            }
            Iterator<String> it = muteList.iterator();
            while (it.hasNext()) {
                if (uid.equals(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: e1 */
    public static boolean m33272e1(EMGroup emGroup) {
        if (emGroup == null) {
            return false;
        }
        String description = emGroup.getDescription();
        if (TextUtils.isEmpty(description)) {
            return false;
        }
        return new JSONObject(description).optInt("needVerify") == 1;
    }

    /* renamed from: i1 */
    public static boolean m33284i1(EMMessage message) {
        if (message == null) {
            return false;
        }
        String currentUser = EMClient.getInstance().getCurrentUser();
        return TextUtils.equals(currentUser, message.getTo()) && TextUtils.equals(currentUser, message.getFrom());
    }

    /* renamed from: k0 */
    public static int m33289k0(EMGroup emGroup) {
        if (emGroup == null) {
            return 0;
        }
        int size = emGroup.getAdminList() != null ? emGroup.getAdminList().size() : 0;
        if (emGroup.getMembers() == null) {
            return size;
        }
        int size2 = size + emGroup.getMembers().size();
        String owner = emGroup.getOwner();
        return (TextUtils.isEmpty(owner) || emGroup.getMembers().contains(owner)) ? size2 : size2 + 1;
    }

    /* renamed from: m1 */
    public static boolean m33296m1(EMMessage message) {
        if (message != null && message.getChatType() == EMMessage.ChatType.Chat) {
            return message.getBooleanAttribute(C8560b.f28123q0, false);
        }
        return false;
    }

    /* renamed from: o0 */
    public static EMGroup m33300o0(String groupId) throws HyphenateException {
        return m33303p0(groupId, false);
    }

    /* renamed from: r0 */
    public static void m33307r0(String groupId) {
        int i11 = 50;
        boolean z11 = true;
        while (z11) {
            try {
            } catch (HyphenateException e11) {
                e11.printStackTrace();
            }
            if (EMClient.getInstance().groupManager().fetchGroupMuteList(groupId, 1, i11).size() < i11) {
                z11 = false;
            } else {
                i11 += 50;
            }
        }
    }

    /* renamed from: J */
    public synchronized void m33332J() {
        if (this.f28763h) {
            return;
        }
        this.f28763h = true;
        new t().start();
    }

    /* renamed from: Q0 */
    public synchronized void m33344Q0(final Context context) {
        if (C26119y.m106923g0(context)) {
            m33346R0();
            C6335d.m22919d().m23008u().mo22909i(f28751v, "init()");
            f28743A = C2955h.m4263j(context.getApplicationContext());
            this.f28758c = C8689b.m32916e(context);
            this.f28759d = C8745l3.m33538b(context);
            this.f28760e = C8749m2.m33550c(context);
            this.f28761f = C8751n.m33614L(context);
            C10030o c10030oM38296b = C10030o.m38296b(context);
            f28754y = c10030oM38296b;
            c10030oM38296b.m38309n(this.f28769n);
            EMClient.getInstance().addConnectionListener(this.f28770o);
            EMClient.getInstance().chatManager().addMessageListener(this.f28773r);
            EMClient.getInstance().chatManager().addConversationListener(this.f28772q);
            EMClient.getInstance().addMultiDeviceListener(this.f28774s);
            EMClient.getInstance().groupManager().addGroupChangeListener(this.f28775t);
            m33372x0();
            LogcatUtils.m38119t().m38137u();
            m33235H1();
        }
    }

    /* renamed from: s1 */
    public synchronized void m33366s1(final EMCallBack emCallBack, final boolean isInLogoPage) {
        try {
            if (m33351V0()) {
                if (emCallBack != null) {
                    emCallBack.onError(206, "");
                }
                C6335d.m22919d().m23008u().mo22909i(f28751v, "isAnotherLoggedIn return");
                return;
            }
            if (this.f28765j) {
                return;
            }
            if (!EMClient.getInstance().isSdkInited()) {
                C6335d.m22919d().m23008u().mo22909i(f28751v, "loginImUser isSdkInited");
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f28751v, EMClient.getInstance().isLoggedIn() + " = loginImUser... = " + isInLogoPage);
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            String currentUser = EMClient.getInstance().isLoggedInBefore() ? EMClient.getInstance().getCurrentUser() : null;
            String uid = AccountManager.m97946E().m97969F().getUid();
            if (TextUtils.isEmpty(uid)) {
                if (!TextUtils.isEmpty(currentUser)) {
                    C6335d.m22919d().m23008u().mo22909i(f28751v, "hxId exit..." + currentUser);
                    m33368u1("hxId exit", null);
                }
                return;
            }
            if (!TextUtils.isEmpty(currentUser) && EMClient.getInstance().isLoggedInBefore() && EMClient.getInstance().isLoggedIn()) {
                if (TextUtils.equals(currentUser, uid)) {
                    C20714f.m81886n().m81908U(true);
                    C6335d.m22919d().m23008u().mo22909i(f28751v, "hxId autoLogin...");
                    this.f28767l = 0;
                    m33333K(currentUser);
                } else {
                    C6335d.m22919d().m23008u().mo22909i(f28751v, currentUser + " = logout. = " + uid);
                    m33368u1("logout.change", new v(emCallBack, isInLogoPage));
                }
                return;
            }
            this.f28767l = 0;
            if (!C33960f.m137136l(this.f28756a)) {
                C6335d.m22919d().m23008u().mo22907e(f28751v, "网络异常，无法登录聊天服务");
                return;
            }
            AccountInfo accountInfo = AccountManager.m97946E().m97969F().getAccountInfo();
            ImAccount imAccount = accountInfo != null ? accountInfo.getImAccount() : null;
            if (imAccount == null) {
                imAccount = new ImAccount();
                imAccount.setUsername(uid);
                imAccount.setPassword("U2356SDGS");
            }
            C6335d.m22919d().m23008u().mo22909i(f28751v, "准备登录聊天服务器！");
            if (EMClient.getInstance().isConnected() && EMClient.getInstance().isLoggedInBefore() && !TextUtils.isEmpty(currentUser)) {
                C6335d.m22919d().m23008u().mo22935D("loginImUser isConnected");
            } else {
                C6335d.m22919d().m23008u().mo22909i(f28751v, "开始登录聊天服务器！");
                String password = imAccount.getPassword();
                String strDesDecrypt = Encrypt.desDecrypt(1, imAccount.getPassword());
                if (TextUtils.isEmpty(strDesDecrypt)) {
                    return;
                }
                if (TextUtils.equals(password, strDesDecrypt)) {
                    C6335d.m22919d().m23008u().mo22909i(f28751v, "loginImUser error = pwd, pwd2");
                } else {
                    this.f28765j = true;
                    this.f28766k = false;
                    EMClient.getInstance().login(imAccount.getUsername(), strDesDecrypt, new w(isInLogoPage, emCallBack, currentUser));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: w1 */
    public void m33371w1() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m33336L1(false);
        m33364r1(new u());
    }

    /* renamed from: y1 */
    public final void m33374y1() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m33336L1(true);
        EventBus.getDefault().post(new C32568p(true));
    }

    /* renamed from: A0 */
    public static String m33225A0(List<CustomerServiceInfo> robotLists) {
        StringBuilder sb2 = new StringBuilder();
        if (robotLists != null) {
            for (CustomerServiceInfo customerServiceInfo : robotLists) {
                String strM33318y0 = m33318y0(customerServiceInfo.getRobotId());
                String strM33318y02 = m33318y0(customerServiceInfo.getRobotUid());
                sb2.append(strM33318y0);
                sb2.append("_");
                sb2.append(strM33318y02);
                sb2.append(",");
            }
        }
        String string = sb2.toString();
        return string.endsWith(",") ? string.substring(0, string.length() - 1) : string;
    }

    /* renamed from: F1 */
    public static void m33233F1(Context context, String cgid, String cgname, List<String> logos) {
        if (context == null || TextUtils.isEmpty(cgid)) {
            return;
        }
        if (logos == null) {
            logos = new ArrayList<>();
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setUrl(C21883s.m87318x2(cgid, cgname, logos));
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: I0 */
    public static void m33237I0(EMMessage emMessage) {
        if (emMessage == null) {
            return;
        }
        m33239J0(emMessage, false);
    }

    /* renamed from: I1 */
    public static void m33238I1(String tag, EMGroup emGroup) {
        if (emGroup == null) {
            return;
        }
        int size = emGroup.getMembers() != null ? emGroup.getMembers().size() : 0;
        int size2 = emGroup.getAdminList() != null ? emGroup.getAdminList().size() : 0;
        C6335d.m22919d().m23008u().mo22909i(tag, emGroup.getGroupId() + " = owner = " + emGroup.getOwner() + "= getAdminList = " + size2 + " = getMembers = " + size);
        EMLog.m113212i(tag, emGroup.getGroupId() + " = owner = " + emGroup.getOwner() + "= getAdminList = " + size2 + " = getMembers = " + size);
    }

    /* renamed from: J0 */
    public static void m33239J0(EMMessage emMessage, boolean unread) {
        if (emMessage == null) {
            return;
        }
        emMessage.setUnread(unread);
        emMessage.setStatus(EMMessage.Status.SUCCESS);
        try {
            EMClient.getInstance().chatManager().saveMessage(emMessage);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z("saveMessage error = ", e11);
        }
    }

    /* renamed from: K0 */
    public static void m33241K0(ChatMessageTip chatMessageTip, String to2, EMMessage.ChatType chatType) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
        try {
            eMMessageCreateSendMessage.setAttribute(C8560b.f28090a, new JSONObject(C41243d.m166798a().m107913D(chatMessageTip)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        eMMessageCreateSendMessage.setTo(to2);
        eMMessageCreateSendMessage.setChatType(chatType);
        eMMessageCreateSendMessage.setMsgTime(System.currentTimeMillis());
        m33237I0(eMMessageCreateSendMessage);
    }

    /* renamed from: L0 */
    public static void m33242L0(EMMessage emMessage) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(emMessage);
        m33243M0(arrayList);
    }

    /* renamed from: M1 */
    public static void m33244M1(final boolean status, final String ftuid) {
        new Thread(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.x
            @Override // java.lang.Runnable
            public final void run() {
                C8717g0.m33262a(ftuid, status);
            }
        }).start();
    }

    /* renamed from: P0 */
    public static void m33248P0(EMMessage emMessage, boolean unread) {
        if (emMessage == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        emMessage.setUnread(unread);
        emMessage.setStatus(EMMessage.Status.SUCCESS);
        arrayList.add(emMessage);
        try {
            EMClient.getInstance().chatManager().importMessages(arrayList);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z("importMessageWithoutUpdateLatestMessage error = ", e11);
        }
    }

    /* renamed from: Q1 */
    public static void m33249Q1(final String conversationId, final boolean isShake) {
        Boolean bool = f28748F.get(conversationId);
        if (bool == null || bool.booleanValue() != isShake) {
            C40496a.m164887c().m31224b(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.w
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return C8717g0.m33276g(conversationId, isShake);
                }
            }, f28744B).execute();
        }
    }

    /* renamed from: R1 */
    public static void m33250R1(EMMessage emMessage, EMCallBack emCallBack) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = EMMessage.class.getDeclaredField("messageStatusCallBack");
            declaredField.setAccessible(true);
            if (declaredField.get(emMessage) == null) {
                emMessage.setMessageStatusCallback(emCallBack);
            }
            declaredField.setAccessible(false);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: S0 */
    public static boolean m33251S0(EMConversation conversation) {
        return conversation != null && TextUtils.equals(conversation.conversationId(), C8683a.f28432e);
    }

    /* renamed from: S1 */
    public static void m33252S1(EMConversation conversation, boolean isMyCareMessage) {
        if (conversation == null) {
            return;
        }
        String strConversationId = conversation.conversationId();
        ConversationInfo conversationInfoM33493c = C8738k1.m33490d().m33493c(conversation.conversationId(), false);
        if (conversationInfoM33493c == null || isMyCareMessage != conversationInfoM33493c.isMyCareMessage()) {
            C40496a.m164887c().m31224b(new c(conversationInfoM33493c, conversation, strConversationId, isMyCareMessage), f28744B).execute();
            return;
        }
        C6335d.m22919d().mo22905d(f28751v, isMyCareMessage + " = setMyCareConversation return= " + strConversationId);
    }

    /* renamed from: T0 */
    public static boolean m33254T0(EMMessage message) {
        return message != null && TextUtils.equals(message.conversationId(), C8683a.f28432e);
    }

    /* renamed from: U0 */
    public static boolean m33256U0(String conversationId) {
        return TextUtils.equals(conversationId, C8683a.f28432e);
    }

    /* renamed from: W0 */
    public static LiveData<Boolean> m33257W0(final String conversationId) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        C40496a.m164887c().m31224b(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.c0
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8717g0.m33291l(conversationId, mutableLiveData);
            }
        }, f28744B).execute();
        return mutableLiveData;
    }

    /* renamed from: Y */
    public static void m33259Y(EMGroup emGroup) {
        if (emGroup == null) {
            return;
        }
        C8724h2.m33450d().m33457i(emGroup);
        C10009d.m38194h().m38196i(emGroup);
        if (f28743A != null) {
            ChatGroupHelp chatGroupHelp = new ChatGroupHelp();
            chatGroupHelp.setId(emGroup.getGroupId());
            ArrayList arrayList = new ArrayList(emGroup.getAdminList());
            arrayList.addAll(emGroup.getMembers());
            chatGroupHelp.setListMember(arrayList);
            chatGroupHelp.setMembersSize(emGroup.getMemberCount());
            f28743A.m4270n(chatGroupHelp);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m33262a(String str, boolean z11) {
        SpecialCareInfo specialCareInfo = new SpecialCareInfo();
        specialCareInfo.setFtuid(str);
        specialCareInfo.setTuid(AccountManager.m97946E().m97969F().getUid());
        C6335d.m22919d().m23008u().mo22909i(f28751v, z11 + "= addOrRemoveToCareList =" + str);
        C24169d.m98307S(C6759c.m24570a()).m98379z(z11, specialCareInfo);
    }

    /* renamed from: f0 */
    public static List<CustomerServiceInfo> m33274f0(EMGroup emGroup) {
        if (emGroup == null) {
            return null;
        }
        String description = emGroup.getDescription();
        if (TextUtils.isEmpty(description)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(description).optJSONArray("robotList");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                try {
                    JSONObject jSONObject = new JSONObject(jSONArrayOptJSONArray.get(i11).toString());
                    String strOptString = jSONObject.optString("robotUid", "");
                    String strOptString2 = jSONObject.optString("robotId", "");
                    CustomerServiceInfo customerServiceInfo = new CustomerServiceInfo();
                    customerServiceInfo.setRobotId(strOptString2);
                    customerServiceInfo.setRobotUid(strOptString);
                    arrayList.add(customerServiceInfo);
                } catch (JSONException unused) {
                }
            }
            return arrayList;
        } catch (JSONException unused2) {
            return null;
        }
    }

    /* renamed from: f1 */
    public static boolean m33275f1(EMMessage emMessage) {
        if (emMessage == null) {
            return false;
        }
        return m33278g1(emMessage.getFrom(), emMessage.getStringAttribute("callSessionId", ""));
    }

    /* renamed from: g0 */
    public static int m33277g0(C0139f emGroup) {
        if (emGroup == null) {
            return 0;
        }
        return emGroup.m692d() != null ? m33280h0(emGroup.m692d()) : emGroup.m696h();
    }

    /* renamed from: g1 */
    public static boolean m33278g1(String fromUser, String callSessionID) {
        if (!TextUtils.isEmpty(fromUser) && !TextUtils.isEmpty(fromUser)) {
            try {
                EMConversation conversation = EMClient.getInstance().chatManager().getConversation(fromUser, EMConversation.EMConversationType.Chat, true);
                EMLog.m113212i(f28751v, "createIfNotExists isRepeatCallMessage = " + fromUser);
                if (conversation != null) {
                    List<EMMessage> listSearchMsgFromDB = conversation.searchMsgFromDB(callSessionID, System.currentTimeMillis(), 30, conversation.getLastMessage().getFrom(), EMConversation.EMSearchDirection.UP);
                    if (!TextUtils.isEmpty(callSessionID) && listSearchMsgFromDB != null && listSearchMsgFromDB.size() > 0) {
                        C6335d.m22919d().m23008u().mo22909i(f28751v, "onCallEndDisconnect repeat");
                        return true;
                    }
                    C6335d.m22919d().m23008u().mo22909i(f28751v, "onCallEndDisconnect callSessionId = " + callSessionID);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: h0 */
    public static int m33280h0(EMGroup emGroup) {
        if (emGroup == null) {
            return 0;
        }
        return emGroup.getMemberCount();
    }

    /* renamed from: i */
    public static /* synthetic */ Object m33282i(List list, EMGroup eMGroup, MutableLiveData mutableLiveData) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        List<CustomerServiceInfo> listM33274f0 = m33274f0(eMGroup);
        if (listM33274f0 != null) {
            arrayList.addAll(listM33274f0);
        }
        ArrayList<CustomerServiceInfo> arrayList2 = new ArrayList(new HashSet(arrayList));
        List<ContactPersonInfo> listM139879V = C35189c.m139842N(null).m139879V(m33292l0(eMGroup));
        ArrayList arrayList3 = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : listM139879V) {
            if (contactPersonInfo != null && contactPersonInfo.isSmartService()) {
                CustomerServiceInfo customerServiceInfo = new CustomerServiceInfo();
                String puid = contactPersonInfo.getPuid();
                customerServiceInfo.setRobotUid(puid);
                customerServiceInfo.setRobotName(contactPersonInfo.getName());
                for (CustomerServiceInfo customerServiceInfo2 : arrayList2) {
                    if (customerServiceInfo2 != null && TextUtils.equals(puid, customerServiceInfo2.getRobotUid())) {
                        customerServiceInfo.setRobotId(customerServiceInfo2.getRobotId());
                    }
                }
                arrayList3.add(customerServiceInfo);
            }
        }
        mutableLiveData.postValue(arrayList3);
        return null;
    }

    /* renamed from: i0 */
    public static LiveData<List<CustomerServiceInfo>> m33283i0(final EMGroup emGroup, final List<CustomerServiceInfo> robotList) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        if (emGroup == null) {
            return mutableLiveData;
        }
        C6335d.m22919d().mo22909i(f28751v, "getEMGroupRobotList");
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.t
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8717g0.m33282i(robotList, emGroup, mutableLiveData);
            }
        }).execute();
        return mutableLiveData;
    }

    /* renamed from: j0 */
    public static int m33286j0(C0139f emGroup) {
        if (emGroup == null) {
            return 0;
        }
        return emGroup.m692d() == null ? emGroup.m696h() : m33289k0(emGroup.m692d());
    }

    /* renamed from: j1 */
    public static boolean m33287j1(EMGroup emGroup) {
        JSONObject jSONObject;
        if (emGroup == null) {
            return false;
        }
        String description = emGroup.getDescription();
        if (TextUtils.isEmpty(description)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(description);
        } catch (JSONException unused) {
        }
        if (jSONObject.optInt("showQRCode") == 1) {
            return true;
        }
        return jSONObject.optBoolean("showQRCode");
    }

    /* renamed from: k1 */
    public static boolean m33290k1(EMGroup eMGroup) {
        int iOptBoolean;
        if (eMGroup == null) {
            return false;
        }
        String description = eMGroup.getDescription();
        if (TextUtils.isEmpty(description)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(description);
            int iOptInt = jSONObject.optInt(NotificationCompat.GROUP_KEY_SILENT, -1);
            iOptBoolean = iOptInt;
            if (iOptInt == -1) {
                iOptBoolean = jSONObject.optBoolean(NotificationCompat.GROUP_KEY_SILENT, false);
            }
        } catch (JSONException unused) {
        }
        return iOptBoolean == 1;
    }

    /* renamed from: l0 */
    public static List<String> m33292l0(EMGroup emGroup) {
        ArrayList arrayList = new ArrayList();
        if (emGroup != null) {
            List<String> members = emGroup.getMembers();
            if (members != null) {
                arrayList.addAll(members);
            }
            List<String> adminList = emGroup.getAdminList();
            if (adminList != null) {
                arrayList.addAll(adminList);
            }
            String owner = emGroup.getOwner();
            if (!TextUtils.isEmpty(owner)) {
                arrayList.add(owner);
            }
        }
        return arrayList;
    }

    /* renamed from: l1 */
    public static boolean m33293l1() {
        return C39327a.f143015U == 0 && C35171a.m139766f() == 0;
    }

    /* renamed from: u0 */
    public static C8717g0 m33312u0(Context context) {
        if (f28755z == null) {
            f28755z = new C8717g0(context.getApplicationContext());
        }
        return f28755z;
    }

    /* renamed from: w0 */
    public static HashMap<String, String> m33315w0(C0139f imGroup, EMMessage emMessage, String url) {
        HashMap<String, String> map = new HashMap<>();
        if (emMessage == null) {
            return map;
        }
        C35189c c35189cM139842N = C35189c.m139842N(C6759c.m24570a());
        ContactPersonInfo contactPersonInfoM139874Q = c35189cM139842N.m139874Q(emMessage.getFrom());
        if (contactPersonInfoM139874Q != null) {
            map.put("bePuid", contactPersonInfoM139874Q.getPuid());
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String strConversationId = emMessage.conversationId();
            boolean z11 = imGroup != null;
            jSONObject2.put("chatId", strConversationId);
            jSONObject2.put("originalUrl", url);
            jSONObject2.put("messageId", emMessage.getMsgId());
            if (z11) {
                jSONObject2.put("chatName", m33258X0(imGroup) ? "" : imGroup.m694f());
                ContactPersonInfo contactPersonInfoM139874Q2 = c35189cM139842N.m139874Q(imGroup.m698j());
                if (contactPersonInfoM139874Q2 != null) {
                    jSONObject2.put("groupOwner", contactPersonInfoM139874Q2.getName());
                    jSONObject2.put("groupOwnerPuid", contactPersonInfoM139874Q2.getPuid());
                }
            } else {
                ContactPersonInfo contactPersonInfoM139874Q3 = c35189cM139842N.m139874Q(strConversationId);
                if (contactPersonInfoM139874Q3 != null) {
                    jSONObject2.put("chatName", contactPersonInfoM139874Q3.getName());
                }
            }
            jSONObject.put("name", ChatSearchBean.SOURCE_NAME_MESSAGE);
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_SL_OBJ, jSONObject2.toString());
            map.put("reportModule", jSONObject.toString());
            return map;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b(f28751v, "getMessageRepotData..e= ", e11);
            return map;
        }
    }

    /* renamed from: y0 */
    public static String m33318y0(String s11) {
        return s11 == null ? "" : s11;
    }

    /* renamed from: A1 */
    public final void m33320A1(EMLoginExtensionInfo info) {
        final String deviceInfo = info == null ? "" : info.getDeviceInfo();
        final String deviceExt = info != null ? info.getDeviceExt() : "";
        this.f28757b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.b0
            @Override // java.lang.Runnable
            public final void run() {
                C8717g0.m33285j(this.f28456a, deviceExt, deviceInfo);
            }
        });
    }

    /* renamed from: E0 */
    public final void m33325E0(EMMessage message) {
        this.f28761f.m33664V(message, false);
    }

    /* renamed from: G0 */
    public final void m33329G0(EMMessage emMessage) {
        File fileM132353c = ((C8619e) C32512d.m132358b(C8619e.class)).m132348b().m132353c("log", emMessage.getFrom());
        if (!fileM132353c.exists()) {
            fileM132353c.mkdirs();
        }
        new File(fileM132353c, ((EMFileMessageBody) emMessage.getBody()).getFileName()).getPath();
        EMClient.getInstance().chatManager().downloadAttachment(emMessage);
    }

    /* renamed from: K */
    public final void m33333K(final String hxId) {
        if (this.f28768m) {
            return;
        }
        this.f28768m = true;
        m33334K1(hxId);
    }

    /* renamed from: L */
    public final void m33335L() {
        NotificationManager notificationManager = this.f28776u;
        if (notificationManager != null) {
            notificationManager.cancel(243);
        }
    }

    /* renamed from: O1 */
    public void m33340O1(final EMMessage emMessage) {
        if (emMessage == null || !m33254T0(emMessage)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f28751v, "sendToAIService... = ");
        final JSONObject jSONObject = new JSONObject();
        final JSONObject jSONObject2 = new JSONObject();
        try {
            if (emMessage.getBody() instanceof EMImageMessageBody) {
                jSONObject2.put(C39569b.a.f143593f, ((EMImageMessageBody) emMessage.getBody()).getRemoteUrl());
            } else if (emMessage.getBody() instanceof EMTextMessageBody) {
                String stringAttribute = emMessage.getStringAttribute("replyInfo", "");
                if (!TextUtils.isEmpty(stringAttribute)) {
                    ChatMsgReply chatMsgReplyM153793e = C8727i0.m33466g().m153793e(emMessage.getMsgId());
                    if (chatMsgReplyM153793e == null) {
                        chatMsgReplyM153793e = (ChatMsgReply) C41243d.m166798a().m107935r(stringAttribute, ChatMsgReply.class);
                    }
                    if (chatMsgReplyM153793e != null && chatMsgReplyM153793e.getBody() != null && !TextUtils.isEmpty(chatMsgReplyM153793e.getBody().getRemotePath())) {
                        jSONObject2.put(C39569b.a.f143593f, chatMsgReplyM153793e.getBody().getRemotePath());
                        jSONObject2.put("image_text", chatMsgReplyM153793e.getBody().getContent());
                    }
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("role", "user");
            if (emMessage.getBody() instanceof EMTextMessageBody) {
                jSONObject3.put("content", ((EMTextMessageBody) emMessage.getBody()).getMessage());
            }
            jSONObject3.put("name", AccountManager.m97946E().m97969F().getUname());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject3);
            jSONObject.put("messages", jSONArray);
            jSONObject.put(Constants.KEY_MODEL, "gpt-3.5-turbo");
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22908e(f28751v, "sendToAIService..JSONException. e= ", e11);
        }
        this.f28757b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.r
            @Override // java.lang.Runnable
            public final void run() {
                JSONObject jSONObject4 = jSONObject;
                EMMessage eMMessage = emMessage;
                C32810a.m133397e().m133399b(jSONObject4.toString(), AccountManager.m97946E().m97969F().getUid(), eMMessage.conversationId(), eMMessage.getChatType().ordinal() + "", eMMessage.getMsgId(), eMMessage.getType().ordinal() + "", jSONObject2.toString()).observeForever(new Observer() { // from class: com.chaoxing.mobile.chat.manager.z
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C8717g0.m33288k(eMMessage, (C32518b) obj);
                    }
                });
            }
        });
    }

    /* renamed from: R */
    public final void m33345R(EMMessage emMessage) {
        try {
            String stringAttribute = emMessage.getStringAttribute("atToInfo");
            if (TextUtils.isEmpty(stringAttribute)) {
                return;
            }
            String to2 = emMessage.getTo();
            ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(stringAttribute, new i().m2969g());
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            String currentUser = EMClient.getInstance().getCurrentUser();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AtToInfo atToInfo = (AtToInfo) it.next();
                if ("all".equals(atToInfo.getUid()) || currentUser.equals(atToInfo.getUid())) {
                    this.f28758c.m32923j(to2, emMessage.getMsgId());
                    return;
                }
            }
        } catch (HyphenateException unused) {
        }
    }

    /* renamed from: R0 */
    public void m33346R0() throws Throwable {
        if (C26119y.m106923g0(this.f28756a)) {
            EMOptions eMOptions = new EMOptions();
            eMOptions.setRequireDeliveryAck(false);
            eMOptions.setRequireAck(true);
            eMOptions.setLoginCustomExt(C32600h.m132535b());
            if (C32466b.m132285f(this.f28756a)) {
                eMOptions.setCustomOSPlatform(1);
                C6335d.m22919d().m23008u().mo22905d(f28751v, "setCustomOSPlatform CUSTOM_OS_PAD");
            }
            EMPushConfig.Builder builder = new EMPushConfig.Builder(this.f28756a);
            try {
                builder.enableHWPush();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            builder.enableMeiZuPush(C13476g.f46374p, C13476g.f46375q);
            builder.enableMiPush(C13476g.f46372n, C13476g.f46373o);
            builder.enableVivoPush(true);
            builder.enableHonorPush();
            eMOptions.setPushConfig(builder.build());
            eMOptions.setAutoDownloadThumbnail(false);
            eMOptions.setDeleteMessagesAsExitGroup(true);
            EMClient.getInstance().init(this.f28756a, eMOptions);
            EMClient.getInstance().setDebugMode(true);
            HeytapPushManager.init(this.f28756a, true);
            C20715g.m81927b().m81928a(this.f28756a);
            C10019i.m38249i();
        }
    }

    /* renamed from: S */
    public final void m33347S(EMMessage emMessage) {
        try {
            String stringAttribute = emMessage.getStringAttribute("replyInfo");
            if (TextUtils.isEmpty(stringAttribute)) {
                return;
            }
            ChatMsgReply chatMsgReply = (ChatMsgReply) C41243d.m166798a().m107936s(stringAttribute, new j().m2969g());
            if (chatMsgReply != null && EMClient.getInstance().getCurrentUser().equals(chatMsgReply.getUid())) {
                this.f28759d.m33545h(emMessage.conversationId(), emMessage.getMsgId());
            }
        } catch (HyphenateException unused) {
        }
    }

    /* renamed from: U */
    public final void m33348U(EMMessage emMessage) {
        if (C8768q1.m33733O0(this.f28756a).m33917z1(emMessage)) {
            this.f28760e.m33557h(emMessage.conversationId(), emMessage.getMsgId());
            EventBus.getDefault().post(new C32576t(emMessage.conversationId()));
        }
    }

    /* renamed from: U1 */
    public void m33349U1(final Activity activity) {
        if (activity == null) {
            return;
        }
        this.f28757b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.s
            @Override // java.lang.Runnable
            public final void run() {
                C8717g0.m33266c(this.f29301a, activity);
            }
        });
    }

    /* renamed from: V */
    public void m33350V(String groupId) {
        C8689b c8689b = this.f28758c;
        if (c8689b == null) {
            return;
        }
        c8689b.m32917c(groupId);
    }

    /* renamed from: V1 */
    public void m33352V1(final String msg) {
        this.f28757b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.y
            @Override // java.lang.Runnable
            public final void run() {
                C6518a.m23606k(this.f29509a.f28756a, msg).m23623s();
            }
        });
    }

    /* renamed from: W */
    public void m33353W(String groupId) {
        C8749m2 c8749m2 = this.f28760e;
        if (c8749m2 == null) {
            return;
        }
        c8749m2.m33552a(groupId);
    }

    /* renamed from: W1 */
    public void m33354W1() {
        if (this.f28762g > 1) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f28751v, "updateImAccount...");
        this.f28762g++;
        if (TextUtils.isEmpty(AccountManager.m97946E().m97969F().getUid())) {
            return;
        }
        C40496a.m164887c().mo31222a(new b0(C21883s.m87224qd(this.f28756a))).mo31205b(new a0());
    }

    /* renamed from: X */
    public void m33355X(String groupId) {
        C8745l3 c8745l3 = this.f28759d;
        if (c8745l3 == null) {
            return;
        }
        c8745l3.m33540a(groupId);
    }

    /* renamed from: Z */
    public final void m33356Z(EMGroupReadAck ack) {
        C8751n c8751n;
        if (ack != null) {
            EMMessage message = EMClient.getInstance().chatManager().getMessage(ack.getMsgId());
            if (message == null || (c8751n = this.f28761f) == null) {
                return;
            }
            c8751n.m33688t0(message, message.getMsgId(), ack.getFrom(), ack.getTimestamp(), message.conversationId());
        }
    }

    /* renamed from: b0 */
    public List<String> m33357b0(String groupId) {
        C8689b c8689b = this.f28758c;
        if (c8689b == null) {
            return null;
        }
        return c8689b.m32918d(groupId);
    }

    /* renamed from: n1 */
    public final void m33361n1() {
        this.f28757b.post(new y());
    }

    /* renamed from: s0 */
    public List<String> m33365s0(String groupId) {
        return this.f28760e.m33553b(groupId);
    }

    /* renamed from: z0 */
    public List<String> m33375z0(String groupId) {
        return this.f28759d.m33542d(groupId);
    }

    /* renamed from: z1 */
    public final void m33376z1() {
        Intent intent = new Intent(this.f28756a, (Class<?>) MainTabActivity.class);
        intent.putExtra(MainTabActivity.f60733R, true);
        Notification notificationBuild = new NotificationCompat.Builder(this.f28756a, NotificationChannelInfo.CHANNEL_VOICE_CALL.getChannelId()).setSmallIcon(this.f28756a.getApplicationInfo().icon).setContentTitle("当前账号已在其它设备登录，消息功能暂不可用").setContentIntent(PendingIntent.getActivity(this.f28756a, 243, intent, 134217728)).setWhen(System.currentTimeMillis()).setAutoCancel(true).build();
        notificationBuild.flags = 32;
        if (this.f28776u == null) {
            this.f28776u = (NotificationManager) this.f28756a.getSystemService("notification");
        }
        NotificationManager notificationManager = this.f28776u;
        if (notificationManager != null) {
            notificationManager.notify(243, notificationBuild);
        }
    }

    public C8717g0(final Context context) {
        this.f28756a = context;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            m33344Q0(context);
        } else {
            this.f28757b.post(new k(context));
        }
    }

    /* renamed from: B0 */
    public static CustomerServiceInfo m33227B0(EMGroup emGroup, String puid) {
        List<CustomerServiceInfo> listM33274f0;
        CustomerServiceInfo customerServiceInfo;
        if (!TextUtils.isEmpty(puid) && (listM33274f0 = m33274f0(emGroup)) != null && listM33274f0.size() > 0) {
            for (int i11 = 0; i11 < listM33274f0.size(); i11++) {
                try {
                    customerServiceInfo = listM33274f0.get(i11);
                } catch (Exception unused) {
                }
                if (TextUtils.equals(puid, customerServiceInfo.getRobotUid())) {
                    return customerServiceInfo;
                }
            }
        }
        return null;
    }

    /* renamed from: G1 */
    public static void m33234G1(Context context, String groupId, String robots, String robotName, String robotIds) {
        C6335d.m22919d().mo22935D("openCustomerService...");
        C22799v0.m91521c(context, context.getString(C8207R.string.pcenter_wechat_select_customer_service), "https://im.chaoxing.com/res/robot/index.html?uid=" + AccountManager.m97946E().m97969F().getPuid() + "&robotIds=" + robotIds + "&groupId=" + groupId + "&robots=" + robots + "&name=" + AccountManager.m97946E().m97969F().getName() + "&robotName=" + robotName, 0);
    }

    /* renamed from: H1 */
    public static void m33235H1() {
        if (!EMClient.getInstance().isSdkInited() || EMClient.getInstance().isLoggedInBefore()) {
            C6335d.m22919d().m23008u().mo22909i(f28751v, "preLoadMessage return");
        }
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.u
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8717g0.m33270e();
            }
        }).execute();
    }

    /* renamed from: I */
    public static void m33236I(EMMessage message) {
        if (!m33296m1(message) || !C16961r.f60299d) {
            return;
        }
        m33249Q1(message.getFrom(), true);
    }

    /* renamed from: J1 */
    public static String m33240J1(EMConversation conversation, int unreadMsgCount, String startMsgId) {
        List<EMMessage> listLoadMoreMsgFromDB = conversation.loadMoreMsgFromDB(startMsgId, unreadMsgCount);
        if (listLoadMoreMsgFromDB == null || listLoadMoreMsgFromDB.isEmpty()) {
            return "-1";
        }
        for (EMMessage eMMessage : listLoadMoreMsgFromDB) {
            if (eMMessage.direct() == EMMessage.Direct.RECEIVE && eMMessage.isUnread()) {
                unreadMsgCount--;
                if (eMMessage.getMsgTime() < System.currentTimeMillis() - 2592000000L) {
                    conversation.markMessageAsRead(eMMessage.getMsgId());
                }
            }
            startMsgId = eMMessage.getMsgId();
        }
        if (unreadMsgCount <= 0) {
            return "-1";
        }
        return startMsgId;
    }

    /* renamed from: M0 */
    public static void m33243M0(List<EMMessage> emMessages) {
        EMClient.getInstance().chatManager().importMessages(emMessages);
    }

    /* renamed from: O0 */
    public static void m33247O0(EMMessage emMessage, String conversationId) {
        EMClient.getInstance().chatManager().getConversation(conversationId);
        m33237I0(emMessage);
    }

    /* renamed from: T */
    public static boolean m33253T(EMMessage emMessage) {
        if (emMessage.getChatType() != EMMessage.ChatType.GroupChat) {
            return false;
        }
        if (emMessage.getBooleanAttribute("isOnlineLesson", false)) {
            return true;
        }
        C0134a c0134aM38195g = C10009d.m38194h().m38195g(emMessage.getTo());
        if (c0134aM38195g == null) {
            return false;
        }
        return c0134aM38195g.m651i();
    }

    /* renamed from: T1 */
    public static void m33255T1(String conversationId, boolean isMyCareMessage) {
        m33252S1(EMClient.getInstance().chatManager().getConversation(conversationId), isMyCareMessage);
    }

    /* renamed from: a0 */
    public static void m33263a0(Context context, final String conversionId) {
        int i11;
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(conversionId);
        if (conversation != null) {
            EMClient.getInstance().chatManager().deleteConversation(conversionId, true);
            if (conversation.isGroup()) {
                i11 = 1002;
            } else {
                i11 = 1001;
            }
            C40496a.m164887c().m31224b(new p(C21883s.m86815Oc(context, i11, conversionId, 0)), f28744B).mo31205b(new o(conversionId, i11));
            EventBus.getDefault().post(new C32564n(conversionId));
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m33265b(C8717g0 c8717g0, String str, C35109t c35109t) {
        String errorMsg;
        c8717g0.getClass();
        if (c35109t.isSuccessful()) {
            ResponseMsg responseMsg = (ResponseMsg) c35109t.m139286g();
            if (responseMsg != null && responseMsg.getResult() == 1) {
                String str2 = (String) responseMsg.getMsg();
                C6335d.m22919d().m23008u().mo22909i(f28751v, "onLogoutCheckProduct= " + str2);
                try {
                    if (new JSONObject(str2).optInt("isIgnoreLogin", 0) != 1) {
                        c8717g0.m33326E1(str);
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    c8717g0.m33326E1(str);
                    return;
                }
            }
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onLogoutCheckProduct= ");
            if (responseMsg == null) {
                errorMsg = "";
            } else {
                errorMsg = responseMsg.getErrorMsg();
            }
            sb2.append(errorMsg);
            abstractC6346oM23008u.mo22907e(f28751v, sb2.toString());
            c8717g0.m33326E1(str);
            return;
        }
        c8717g0.m33326E1(str);
        C6335d.m22919d().m23008u().mo22907e(f28751v, "onLogoutCheckProduct error= " + c35109t.m139289q());
    }

    /* renamed from: c */
    public static /* synthetic */ void m33266c(final C8717g0 c8717g0, Activity activity) {
        c8717g0.getClass();
        CustomerDialog customerDialog = new CustomerDialog(activity);
        customerDialog.m24858C("当前账号已在其它设备登录，消息功能暂不可用，是否重新连接？");
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.manager.v
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                this.f29411a.m33371w1();
            }
        });
        customerDialog.show();
    }

    /* renamed from: e */
    public static /* synthetic */ Object m33270e() {
        C8768q1.m33732N0().m33794C1();
        return null;
    }

    /* renamed from: e0 */
    public static String m33271e0(EMMessage emMessage) {
        if (emMessage.getChatType() != EMMessage.ChatType.GroupChat && emMessage.getChatType() != EMMessage.ChatType.ChatRoom) {
            if (emMessage.direct() == EMMessage.Direct.SEND) {
                return emMessage.getTo();
            }
            return emMessage.getFrom();
        }
        return emMessage.getTo();
    }

    /* renamed from: g */
    public static /* synthetic */ Object m33276g(String str, boolean z11) {
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(str, EMConversation.EMConversationType.Chat);
        if (conversation == null) {
            return null;
        }
        ConversationInfo conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(conversation.getExtField());
        if (conversationInfoFromJsonStr == null) {
            conversationInfoFromJsonStr = new ConversationInfo();
            conversationInfoFromJsonStr.setId(str);
            conversationInfoFromJsonStr.setEmConversation(new C0138e(conversation));
        }
        conversationInfoFromJsonStr.setShake(z11);
        f28748F.put(str, Boolean.valueOf(z11));
        conversation.setExtField(conversationInfoFromJsonStr.toJsonStr());
        C6335d.m22919d().m23008u().mo22905d(f28751v, z11 + " = setConversationShake = " + str);
        return null;
    }

    /* renamed from: h1 */
    public static boolean m33281h1() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        String currentUser = EMClient.getInstance().getCurrentUser();
        boolean zEquals = TextUtils.equals(uid, currentUser);
        if (!zEquals) {
            C6335d.m22919d().m23008u().mo22907e(f28751v, uid + " = isSameLoginUser = " + currentUser);
        }
        return zEquals;
    }

    /* renamed from: j */
    public static /* synthetic */ void m33285j(final C8717g0 c8717g0, String str, final String str2) {
        c8717g0.getClass();
        C32810a.m133397e().m133403g(C32600h.m132535b(), str).observeForever(new Observer() { // from class: com.chaoxing.mobile.chat.manager.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C8717g0.m33265b(this.f28436a, str2, (C35109t) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public static /* synthetic */ void m33288k(EMMessage eMMessage, C32518b c32518b) {
        if (c32518b.m132376g() && c32518b.f125855c != 0) {
            try {
                JSONObject jSONObject = new JSONObject((String) c32518b.f125855c);
                int iOptInt = jSONObject.optInt("status", 0);
                String strOptString = jSONObject.optString("message", "");
                if (iOptInt == 0 && !TextUtils.isEmpty(strOptString)) {
                    C6518a.m23606k(C6759c.m24570a(), strOptString).m23623s();
                }
                eMMessage.setUnread(false);
                C6335d.m22919d().m23008u().mo22909i(f28751v, " sendToAIService... finish");
                EMClient.getInstance().chatManager().updateMessage(eMMessage);
                EventBus.getDefault().post(new C32545d0(eMMessage.conversationId()));
                return;
            } catch (JSONException e11) {
                e11.printStackTrace();
                C6335d.m22919d().m23008u().mo22903b(f28751v, " sendToAIService... Exception= ", e11);
                return;
            }
        }
        if (c32518b.m132373d()) {
            C6335d.m22919d().m23008u().mo22903b(f28751v, "sendToAIService... isError= ", c32518b.f125856d);
        }
    }

    /* renamed from: l */
    public static /* synthetic */ Object m33291l(String str, MutableLiveData mutableLiveData) {
        ConversationInfo conversationInfoFromJsonStr;
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(str);
        if (conversation != null && conversation.getType() == EMConversation.EMConversationType.Chat && (conversationInfoFromJsonStr = ConversationInfo.fromJsonStr(conversation.getExtField())) != null) {
            C6335d.m22919d().m23008u().mo22905d(f28751v, "  isConversationShake = " + conversationInfoFromJsonStr.isShake());
            mutableLiveData.postValue(Boolean.valueOf(conversationInfoFromJsonStr.isShake()));
            return null;
        }
        return null;
    }

    /* renamed from: m0 */
    public static C0139f m33295m0(String groupId) {
        if (TextUtils.isEmpty(groupId)) {
            return null;
        }
        return C8724h2.m33450d().m33452c(groupId);
    }

    /* renamed from: n0 */
    public static EMGroup m33298n0(String groupId) {
        if (!EMClient.getInstance().isSdkInited()) {
            return null;
        }
        EMGroup group = EMClient.getInstance().groupManager().getGroup(groupId);
        C8724h2.m33450d().m33457i(group);
        return group;
    }

    /* renamed from: o1 */
    public static void m33301o1(final String groupId, final boolean refresh, final InterfaceC26057a listener) {
        C40496a.m164887c().m31224b(new n(groupId, refresh), f28744B).mo31205b(new m(listener));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EMGroup m33303p0(String groupId, boolean refresh) throws HyphenateException {
        EMGroup groupFromServer;
        if (!EMClient.getInstance().isSdkInited() || !EMClient.getInstance().isLoggedInBefore()) {
            return null;
        }
        C6335d.m22919d().m23008u().mo22909i(f28751v, refresh + " = getGroupFromServer:" + groupId);
        try {
            groupFromServer = EMClient.getInstance().groupManager().getGroupFromServer(groupId, false);
        } catch (HyphenateException e11) {
            e = e11;
            groupFromServer = null;
        }
        try {
            C8768q1.m33730M(groupFromServer, false);
        } catch (HyphenateException e12) {
            e = e12;
            C6335d.m22919d().m23008u().mo22908e(f28751v, "getGroupFromServer e:", e);
            if (e.getMessage() != null && e.getMessage().contains("do not find this group")) {
                EMClient.getInstance().chatManager().deleteConversation(groupId, true);
            }
            if (groupFromServer != null) {
            }
        }
        if (groupFromServer != null) {
            return null;
        }
        int iM33289k0 = m33289k0(EMClient.getInstance().groupManager().getGroup(groupId));
        int iM33289k02 = m33289k0(groupFromServer);
        if (refresh || iM33289k02 != iM33289k0 || iM33289k02 != groupFromServer.getMemberCount()) {
            m33305q0(groupId);
            C6335d.m22919d().m23008u().mo22909i(f28751v, groupFromServer.getGroupId() + " ;fetch count..." + groupFromServer.getMemberCount() + " = " + m33289k0(groupFromServer));
        }
        return groupFromServer;
    }

    /* renamed from: q0 */
    public static void m33305q0(String groupId) throws HyphenateException {
        String cursor;
        C6335d.m22919d().m23008u().mo22909i(f28751v, "fetchGroupMembers...");
        EMCursorResult<String> eMCursorResultFetchGroupMembers = null;
        do {
            EMGroupManager eMGroupManagerGroupManager = EMClient.getInstance().groupManager();
            if (eMCursorResultFetchGroupMembers != null) {
                cursor = eMCursorResultFetchGroupMembers.getCursor();
            } else {
                cursor = "";
            }
            eMCursorResultFetchGroupMembers = eMGroupManagerGroupManager.fetchGroupMembers(groupId, cursor, 1000);
            if (TextUtils.isEmpty(eMCursorResultFetchGroupMembers.getCursor())) {
                return;
            }
        } while (((List) eMCursorResultFetchGroupMembers.getData()).size() == 1000);
    }

    /* renamed from: t0 */
    public static C8717g0 m33310t0() {
        return m33312u0(C6759c.m24570a());
    }

    /* renamed from: B1 */
    public final void m33321B1(String info) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C6335d.m22919d().m23008u().mo22909i(f28751v, "onLogoutForAnotherDevice..." + info);
        try {
            String[] strArrSplit = info.split("_");
            if (strArrSplit != null && strArrSplit.length > 1) {
                String str = strArrSplit[strArrSplit.length - 1];
                String strSubstring = info.substring(0, (info.length() - 1) - str.length());
                if (!TextUtils.isEmpty(str) && TextUtils.equals(str, String.valueOf(C26108n.f100227a))) {
                    m33326E1(strSubstring);
                    return;
                } else {
                    m33374y1();
                    return;
                }
            }
            m33374y1();
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b(f28751v, "onLogoutForAnotherDevice...e", e11);
            m33374y1();
        }
    }

    /* renamed from: C1 */
    public final void m33322C1(String groupId) {
        C0139f c0139fM33452c = C8724h2.m33450d().m33452c(groupId);
        if (c0139fM33452c != null) {
            boolean zM33773s1 = C8768q1.m33773s1(c0139fM33452c);
            C6335d.m22919d().m23008u().mo22905d(f28751v, "onMeetChatDestroy meetingGroup = " + zM33773s1);
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (zM33773s1 && !TextUtils.isEmpty(puid)) {
                int iMo44418d = ClazzCacheDatabase.m44398i(this.f28756a).mo44399h().mo44418d(puid, groupId);
                C6335d.m22919d().m23008u().mo22905d(f28751v, puid + " = onMeetChatDestroy meetingGroup = " + iMo44418d);
            }
        }
    }

    /* renamed from: D0 */
    public final void m33323D0(EMMessage emMessage) {
        if (emMessage.getType() == EMMessage.Type.TXT) {
            String message = ((EMTextMessageBody) emMessage.getBody()).getMessage();
            System.currentTimeMillis();
            SenType senTypeM33578D = C8750m3.m33574y(this.f28756a).m33578D(message);
            if (senTypeM33578D != null && !TextUtils.isEmpty(senTypeM33578D.getMsg())) {
                ChatMessageTip chatMessageTip = new ChatMessageTip();
                chatMessageTip.setSenType(senTypeM33578D);
                chatMessageTip.setType(9);
                C10011e.m38204h(emMessage, chatMessageTip, true);
                EventBus.getDefault().post(new C32545d0(emMessage.conversationId()));
            }
        }
    }

    /* renamed from: D1 */
    public final void m33324D1() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (EasyUtils.isAppRunningForeground(this.f28756a) && activityM30980n != null && !activityM30980n.isFinishing() && (activityM30980n instanceof ChattingActivity)) {
            new CustomerDialog(activityM30980n).m24883z(C8207R.string.im_already_logout).m24867L(C8207R.string.log_in_again, new s()).m24862G(C8207R.string.f26860no, null);
        }
    }

    /* renamed from: E1 */
    public final void m33326E1(String deviceName) {
        String str;
        C6335d.m22919d().m23008u().mo22909i(f28751v, "onUserLoginAnotherDeviceWithDeviceName = " + deviceName);
        if (this.f28756a == null) {
            this.f28756a = C6759c.m24570a();
        }
        Intent intent = new Intent(this.f28756a, (Class<?>) MainTabActivity.class);
        intent.addFlags(32768);
        String str2 = new SimpleDateFormat(DateUtils.dateFormat_HHmm).format(new Date());
        if (TextUtils.isEmpty(deviceName)) {
            str = "另一台";
        } else {
            str = "【" + deviceName + "】";
        }
        AccountManager.m97946E().m97966D(new Intent[]{intent, C35304b.m140469b(this.f28756a, LoginParams.create(LoginParams.Params2.create(String.format("你的学习通账号于%s在%s设备上登录。若非本人操作，则密码可能已经泄露，请尽快登录学习通修改密码。", str2, str))))});
        C16861a.m65272a(this.f28756a);
    }

    /* renamed from: F0 */
    public final void m33327F0(EMMessage emMessage) {
        if (emMessage.getChatType() == EMMessage.ChatType.GroupChat) {
            String stringAttribute = emMessage.getStringAttribute("attachment", null);
            if (TextUtils.isEmpty(stringAttribute)) {
                return;
            }
            EventBus.getDefault().post(new C32550g(stringAttribute, emMessage.getTo()));
        }
    }

    /* renamed from: G */
    public void m33328G() {
        int iM91364c = C22775j0.m91364c(C6759c.m24570a(), f28747E, 0);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (iM91364c == 314) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f28751v, "addClientInfo...314");
        ((InterfaceC41629a) C32535s.m132434f("https://im.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168566b(puid, "Android", VersionUtil.getAppVersionName(this.f28756a), 314).mo160392i(new b(314));
    }

    /* renamed from: H0 */
    public final void m33331H0(EMMessage emMessage) {
        if (emMessage.getType() == EMMessage.Type.FILE && emMessage.getBooleanAttribute("isLog", false)) {
            m33329G0(emMessage);
        }
    }

    /* renamed from: K1 */
    public void m33334K1(final String hxId) {
        boolean zIsLoggedInBefore = EMClient.getInstance().isLoggedInBefore();
        boolean zIsSdkInited = EMClient.getInstance().isSdkInited();
        boolean zM33359c0 = m33359c0();
        if (zIsSdkInited && zIsLoggedInBefore && zM33359c0) {
            C40496a.m164887c().mo31222a(new x()).execute();
        }
    }

    /* renamed from: L1 */
    public void m33336L1(boolean anotherLoggedIn) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String uid = AccountManager.m97946E().m97969F().getUid();
        C6335d.m22919d().m23008u().mo22909i(f28751v, uid + " =saveAnotherLoggedIn..." + anotherLoggedIn);
        m33335L();
        if (anotherLoggedIn) {
            C22775j0.m91370i(this.f28756a, f28749G + uid, Boolean.TRUE);
            if (C8104e.m30969l().m30985s()) {
                m33376z1();
                return;
            }
            return;
        }
        C22775j0.m91372k(this.f28756a, f28749G + uid);
    }

    /* renamed from: M */
    public final void m33337M(EMMessage message) {
        if (m33246N1(message)) {
            String from = message.getFrom();
            String stringAttribute = message.getStringAttribute("selfMessageLocalId", "");
            EMMessage message2 = EMClient.getInstance().chatManager().getMessage(stringAttribute);
            if (message2 != null && message2.getBody() != null) {
                if ((message2.getBody() instanceof EMImageMessageBody) & (message.getBody() instanceof EMImageMessageBody)) {
                    ((EMImageMessageBody) message.getBody()).setLocalUrl(((EMImageMessageBody) message2.getBody()).getLocalUrl());
                } else {
                    message.setBody(message2.getBody());
                }
                message.setLocalTime(message2.localTime());
                message.setAttribute("selfMessageLocalTime", message2.localTime());
                EMClient.getInstance().chatManager().getConversation(from, EMConversation.EMConversationType.Chat, true).removeMessage(stringAttribute);
                EMLog.m113212i(f28751v, "createIfNotExists changeSelfLocalMessage = " + from);
                C6335d.m22919d().m23008u().mo22909i(f28751v, "changeSelfLocalMessage selfMessageLocalId = " + stringAttribute);
            }
        }
    }

    /* renamed from: N */
    public void m33338N() {
        if (!CommonUtils.isFastClick(String.valueOf(hashCode()), 1000L) && this.f28766k) {
            Context context = this.f28756a;
            C6518a.m23606k(context, context.getString(C8207R.string.message_tip_account_banned)).m23618n(17, 0, 0).m23623s();
        }
    }

    /* renamed from: O */
    public final void m33339O(EMMessage emMessage) {
        ChatCourseInfo chatCourseInfo;
        if (emMessage.getChatType() == EMMessage.ChatType.Chat) {
            String stringAttribute = null;
            String stringAttribute2 = emMessage.getStringAttribute("classInfo", null);
            if (!TextUtils.isEmpty(stringAttribute2)) {
                try {
                    chatCourseInfo = (ChatCourseInfo) C41243d.m166798a().m107935r(stringAttribute2, ChatCourseInfo.class);
                } catch (JsonSyntaxException e11) {
                    e11.printStackTrace();
                    chatCourseInfo = null;
                }
                if (chatCourseInfo != null) {
                    String from = emMessage.getFrom();
                    if (emMessage.direct() == EMMessage.Direct.SEND) {
                        from = emMessage.getTo();
                    } else {
                        stringAttribute = emMessage.getStringAttribute("fromPuid", null);
                    }
                    C8761p.m33716b(this.f28756a).m33718c(from, stringAttribute, chatCourseInfo);
                }
            }
        }
    }

    /* renamed from: P */
    public final void m33341P(EMMessage emMessage) {
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            long longAttribute = emMessage.getLongAttribute("gifFileSize", 0L);
            if (longAttribute > 0 && longAttribute < 1048576) {
                EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) emMessage.getBody();
                this.f28757b.post(new l(C10013f.m38218b(EMClient.getInstance().chatManager().getConversation(emMessage.getTo()), eMImageMessageBody.getRemoteUrl()), eMImageMessageBody, emMessage));
            }
        }
    }

    /* renamed from: P1 */
    public void m33342P1(final boolean open) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String currentUser = EMClient.getInstance().getCurrentUser();
        C22775j0.m91370i(this.f28756a, f28746D + currentUser, Boolean.valueOf(open));
    }

    /* renamed from: Q */
    public final void m33343Q(EMMessage emMessage) {
        m33339O(emMessage);
        m33341P(emMessage);
        if (emMessage.direct() == EMMessage.Direct.SEND) {
            return;
        }
        if (emMessage.getBooleanAttribute("isStuFeedback", false) || emMessage.getBooleanAttribute("stuFeedback", false)) {
            emMessage.setUnread(false);
            EMClient.getInstance().chatManager().updateMessage(emMessage);
        }
        if (emMessage.getChatType() == EMMessage.ChatType.GroupChat) {
            EventBus.getDefault().post(new C32586y(emMessage.getTo()));
        }
        m33323D0(emMessage);
        m33347S(emMessage);
        m33345R(emMessage);
        m33348U(emMessage);
    }

    /* renamed from: V0 */
    public boolean m33351V0() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        ((Boolean) C22775j0.m91366e(this.f28756a, f28749G + uid, Boolean.FALSE)).getClass();
        return false;
    }

    /* renamed from: b1 */
    public boolean m33358b1(String groupId) {
        EMGroup eMGroupM33298n0;
        try {
            C0139f c0139fM33452c = C8724h2.m33450d().m33452c(groupId);
            if (c0139fM33452c != null) {
                eMGroupM33298n0 = c0139fM33452c.m692d();
            } else {
                eMGroupM33298n0 = null;
            }
            if (eMGroupM33298n0 == null) {
                eMGroupM33298n0 = m33300o0(groupId);
            }
            if (eMGroupM33298n0 != null) {
                eMGroupM33298n0 = m33298n0(groupId);
            }
            if (eMGroupM33298n0 != null) {
                return true;
            }
            return false;
        } catch (HyphenateException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: c0 */
    public boolean m33359c0() {
        String currentUser = EMClient.getInstance().getCurrentUser();
        return ((Boolean) C22775j0.m91366e(this.f28756a, f28746D + currentUser, Boolean.TRUE)).booleanValue();
    }

    /* renamed from: c1 */
    public boolean m33360c1() {
        return EMClient.getInstance().isLoggedInBefore();
    }

    /* renamed from: p1 */
    public final void m33362p1(final String hxId) {
        m33334K1(hxId);
    }

    /* renamed from: q1 */
    public void m33363q1() {
        C6335d.m22919d().m23008u().mo22909i(f28751v, "loginImUser...");
        m33364r1(null);
    }

    /* renamed from: r1 */
    public void m33364r1(final EMCallBack emCallBack) {
        C6335d.m22919d().m23008u().mo22909i(f28751v, "loginImUser... emCallBack");
        m33366s1(emCallBack, false);
    }

    /* renamed from: t1 */
    public void m33367t1(String from) {
        C6335d.m22919d().m23008u().mo22909i(f28751v, from + "= logout.null..");
        m33368u1(from, null);
    }

    /* renamed from: u1 */
    public void m33368u1(String from, final EMCallBack emCallBack) {
        boolean z11;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(from);
        sb2.append("= logout... = ");
        if (emCallBack == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        sb2.append(z11);
        abstractC6346oM23008u.mo22909i(f28751v, sb2.toString());
        this.f28765j = false;
        this.f28768m = false;
        this.f28763h = false;
        this.f28764i = false;
        f28748F.clear();
        new Thread(new z(emCallBack)).start();
    }

    /* renamed from: v0 */
    public final void m33369v0() {
        C40496a.m164886b().mo31222a(new r()).mo31205b(new q());
    }

    /* renamed from: v1 */
    public final void m33370v1(final List<EMMessage> messages) {
        C40496a.m164887c().m31224b(new h(messages), f28744B).execute();
    }

    /* renamed from: x0 */
    public final void m33372x0() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        int iM65660c = C16961r.m65660c(this.f28756a, C16961r.f60303h + uid, 0);
        boolean z11 = true;
        int iM65660c2 = C16961r.m65660c(this.f28756a, C16961r.f60301f + uid, 1);
        int iM65660c3 = C16961r.m65660c(this.f28756a, C16961r.f60302g + uid, 0);
        if (C33098b.m134477a(this.f28756a) != 1) {
            z11 = false;
        }
        int iM91364c = C22775j0.m91364c(this.f28756a, "notice_floationg_window" + AccountManager.m97946E().m97969F().getUid(), 0);
        C6335d.m22919d().m23008u().mo22909i(f28751v, "pushOpen = " + z11 + " ; state_noDisturb = " + iM65660c + " ; state_noticeDetail = " + iM65660c2 + " ; state_noticeDialog = " + iM65660c3 + " ; floationg_window_state = " + iM91364c);
        EMLog.m113212i(f28751v, "pushOpen = " + z11 + " ; state_noDisturb = " + iM65660c + " ; state_noticeDetail = " + iM65660c2 + " ; state_noticeDialog = " + iM65660c3 + " ; floationg_window_state = " + iM91364c);
    }

    /* renamed from: x1 */
    public final void m33373x1() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            if (activityM30980n instanceof MainTabActivity) {
                if (TextUtils.equals(((MainTabActivity) activityM30980n).m66065R5(), MainTabActivity.f60736U)) {
                    return;
                }
            } else if (activityM30980n instanceof ChattingActivity) {
                return;
            }
            m33349U1(activityM30980n);
        }
    }

    /* renamed from: H */
    public final void m33330H(List<ConversationInfo> list, ConversationInfo conversationInfo) {
    }
}

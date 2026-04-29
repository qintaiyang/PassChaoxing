package com.chaoxing.mobile.push;

import android.app.Application;
import android.app.Notification;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C13476g;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.push.service.UmengNotificationService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26108n;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.PushAgent;
import com.umeng.message.UTrack;
import com.umeng.message.UmengMessageHandler;
import com.umeng.message.UmengNotificationClickHandler;
import com.umeng.message.api.UPushRegisterCallback;
import com.umeng.message.common.inter.ITagManager;
import com.umeng.message.entity.UMessage;
import com.umeng.message.tag.TagManager;
import com.umeng.socialize.PlatformConfig;
import gl.C33366a;
import ie.C33955a;
import java.util.HashMap;
import java.util.Objects;
import org.android.agoo.honor.HonorRegister;
import org.android.agoo.huawei.HuaWeiRegister;
import org.android.agoo.mezu.MeizuRegister;
import org.android.agoo.vivo.VivoRegister;
import org.android.agoo.xiaomi.MiPushRegistar;
import p010a9.C0112b;
import p1126yl.C41667w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.push.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20731s implements InterfaceC20718j {

    /* renamed from: f */
    public static C20731s f76152f = null;

    /* renamed from: g */
    public static final String f76153g = "UmengHelper";

    /* renamed from: h */
    public static final String f76154h = "com.umeng.message.example.action.UPDATE_STATUS";

    /* renamed from: a */
    public PushAgent f76155a;

    /* renamed from: b */
    public Context f76156b;

    /* renamed from: c */
    public Handler f76157c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public InterfaceC20716h f76158d;

    /* renamed from: e */
    public i f76159e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.s$a */
    public class a implements UPushRegisterCallback {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.push.s$a$a, reason: collision with other inner class name */
        public class RunnableC42126a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$deviceToken;

            public RunnableC42126a(final String val$deviceToken) {
                this.val$deviceToken = val$deviceToken;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                String strM82011d = C20730r.m82011d(C20731s.this.f76156b, "token");
                if (TextUtils.isEmpty(strM82011d) || !strM82011d.equals(this.val$deviceToken)) {
                    C20730r.m82008a(C20731s.this.f76156b);
                }
                C20723o.m81969b().m81973e(C20731s.this.f76156b, this.val$deviceToken);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.push.s$a$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C20723o.m81969b().m81972d(C20731s.this.f76156b, 1);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a() {
        }

        @Override // com.umeng.message.api.UPushRegisterCallback
        public void onFailure(String s11, String s12) {
            C6335d.m22919d().m23008u().mo22907e(C20731s.f76153g, "注册失败：-------->  s:" + s11 + ",s1:" + s12);
            C20731s.this.f76157c.post(new b());
        }

        @Override // com.umeng.message.api.UPushRegisterCallback
        public void onSuccess(String deviceToken) {
            C6335d.m22919d().m23008u().mo22909i(C20731s.f76153g, "友盟推送注册成功：deviceToken：-------->  " + deviceToken);
            if (!TextUtils.isEmpty(deviceToken)) {
                C20731s.this.f76157c.post(new RunnableC42126a(deviceToken));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.s$b */
    public class b implements UTrack.ICallBack {
        public b() {
        }

        @Override // com.umeng.message.api.UPushAliasCallback
        public void onMessage(boolean isSuccess, String message) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.s$c */
    public class c implements UTrack.ICallBack {
        public c() {
        }

        @Override // com.umeng.message.api.UPushAliasCallback
        public void onMessage(boolean isSuccess, String message) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.s$d */
    public class d implements TagManager.TCallBack {
        public d() {
        }

        @Override // com.umeng.message.api.UPushTagCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onMessage(final boolean isSuccess, final ITagManager.Result result) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.s$e */
    public class e extends UmengMessageHandler {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.push.s$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Context val$context;
            final /* synthetic */ UMessage val$msg;

            public a(final UMessage val$msg, final Context val$context) {
                this.val$msg = val$msg;
                this.val$context = val$context;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                UTrack.getInstance(C20731s.this.f76156b).trackMsgClick(this.val$msg);
                C6518a.m23606k(this.val$context, this.val$msg.custom).m23617m(1).m23623s();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public e() {
        }

        @Override // com.umeng.message.UmengMessageHandler
        public void dealWithCustomMessage(final Context context, final UMessage msg) {
            new Handler().post(new a(msg, context));
        }

        @Override // com.umeng.message.UmengMessageHandler
        public void dealWithNotificationMessage(Context context, UMessage uMessage) {
            super.dealWithNotificationMessage(context, uMessage);
        }

        @Override // com.umeng.message.UmengMessageHandler
        public Notification getNotification(Context context, UMessage msg) {
            C6335d.m22919d().mo22905d(C20731s.f76153g, "getNotification 111 msg=" + msg + ", msg.builder_id=" + msg.builder_id);
            if (msg.builder_id != 1) {
                return super.getNotification(context, msg);
            }
            return super.getNotification(context, msg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.s$f */
    public class f extends UmengNotificationClickHandler {
        public f() {
        }

        @Override // com.umeng.message.UmengNotificationClickHandler
        public void dealWithCustomAction(Context context, UMessage msg) {
            new HashMap().put("msg_id", msg.msg_id);
            C6335d.m22919d().mo22905d(C20731s.f76153g, "dealWithCustomAction msg=" + msg.toString() + ", msg.custom=" + msg.custom);
        }

        @Override // com.umeng.message.UmengNotificationClickHandler
        public void launchApp(Context context, UMessage msg) {
            C6335d.m22919d().mo22905d(C20731s.f76153g, "launchApp msg=" + msg.toString() + ", msg.custom=" + msg.custom);
            super.launchApp(context, msg);
        }

        @Override // com.umeng.message.UmengNotificationClickHandler
        public void openActivity(Context context, UMessage msg) {
            super.openActivity(context, msg);
            C6335d.m22919d().mo22905d(C20731s.f76153g, "openActivity msg=" + msg.toString() + ", msg.custom=" + msg.custom);
            super.openActivity(context, msg);
        }

        @Override // com.umeng.message.UmengNotificationClickHandler
        public void openUrl(Context context, UMessage msg) {
            super.openUrl(context, msg);
            C6335d.m22919d().mo22905d(C20731s.f76153g, "openUrl msg=" + msg.toString() + ", msg.custom=" + msg.custom);
            super.openUrl(context, msg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.s$g */
    public class g extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ Context f76166a;

        public g(final Context val$context) {
            this.f76166a = val$context;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C20730r.m82017j(this.f76166a, C20730r.f76148d, ((Integer) obj).intValue());
            C20730r.m82015h(this.f76166a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.s$h */
    public class h extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ Context f76168a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f76169b;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C20730r.m82017j(this.f76168a, C20730r.f76149e, ((Integer) obj).intValue());
            C20730r.m82008a(this.f76168a);
            InterfaceC26057a interfaceC26057a = this.f76169b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(obj);
            }
        }

        public h(final Context val$context, final InterfaceC26057a val$listener) {
            this.f76168a = val$context;
            this.f76169b = val$listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.s$i */
    public static class i {

        /* renamed from: a */
        public String f76171a;

        /* renamed from: b */
        public String f76172b = AccountManager.m97946E().m97969F().getPuid();

        public boolean equals(Object o11) {
            if (this == o11) {
                return true;
            }
            if (o11 != null && getClass() == o11.getClass()) {
                i iVar = (i) o11;
                if (Objects.equals(this.f76171a, iVar.f76171a) && Objects.equals(this.f76172b, iVar.f76172b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f76171a, this.f76172b);
        }

        public i(String token) {
            this.f76171a = token;
        }
    }

    /* renamed from: i */
    public void m82023i(final Context context, final InterfaceC26057a listener) {
        this.f76159e = null;
        C41667w c41667w = new C41667w();
        c41667w.mo890t(new h(context, listener));
        String strM82011d = C20730r.m82011d(context, "token");
        String fid = AccountManager.m97946E().m97969F().getFid();
        c41667w.m106456f(C21883s.m86978a7(AccountManager.m97946E().m97969F().getPuid(), fid, C26108n.f100227a + "", strM82011d));
    }

    /* renamed from: k */
    public static C20731s m82020k() {
        if (f76152f == null) {
            synchronized (C20731s.class) {
                try {
                    if (f76152f == null) {
                        f76152f = new C20731s();
                    }
                } finally {
                }
            }
        }
        return f76152f;
    }

    @Override // com.chaoxing.mobile.push.InterfaceC20718j
    /* renamed from: a */
    public void mo81931a(Context context, String message) {
        InterfaceC20716h interfaceC20716h = this.f76158d;
        if (interfaceC20716h != null) {
            interfaceC20716h.mo81929a(context, message);
        }
    }

    @Override // com.chaoxing.mobile.push.InterfaceC20718j
    /* renamed from: b */
    public void mo81932b(Context context, String token) {
        if (C20730r.m82011d(context, "token").equals(token)) {
            String strM82011d = C20730r.m82011d(context, C20730r.f76147c);
            try {
                if (!TextUtils.isEmpty(strM82011d)) {
                    if (C20730r.m82013f(strM82011d, 24)) {
                        return;
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        C20730r.m82016i(context, token);
        m82021g(context);
    }

    /* renamed from: g */
    public void m82021g(final Context context) {
        m82022h(context, C20730r.m82011d(context, "token"));
    }

    /* renamed from: j */
    public final void m82024j() {
        String packageName = this.f76156b.getPackageName();
        String str = String.format("DeviceToken:%s\nSdkVersion:%s\nAppVersionCode:%s\nAppVersionName:%s", PushAgent.getInstance(this.f76156b).getRegistrationId(), "6.7.5", Integer.valueOf(C13476g.f46363e), "6.7.5");
        C6335d.m22919d().mo22905d(f76153g, "应用包名:" + packageName + "\n" + str);
    }

    /* renamed from: l */
    public void m82025l(Context pContext) {
        this.f76156b = pContext;
        this.f76158d = C20722n.m81950q();
        C20723o.m81969b().m81976h(this);
        PushAgent pushAgent = PushAgent.getInstance(this.f76156b);
        this.f76155a = pushAgent;
        pushAgent.setResourcePackageName("com.chaoxing.mobile");
        this.f76155a.setNotificationChannelName("离线推送");
        this.f76155a.register(new a());
        this.f76155a.setPushIntentServiceClass(UmengNotificationService.class);
        m82024j();
        m82027n();
        m82028o();
    }

    /* renamed from: n */
    public void m82027n() {
        PushAgent.getInstance(this.f76156b).setMessageHandler(new e());
    }

    /* renamed from: o */
    public void m82028o() {
        PushAgent.getInstance(this.f76156b).setNotificationClickHandler(new f());
    }

    /* renamed from: p */
    public final void m82029p() {
        this.f76155a.addAlias("xxxx", "aaaa", new b());
        this.f76155a.setAlias("xxxx", "aaaa", new c());
    }

    /* renamed from: q */
    public final void m82030q() {
        this.f76155a.getTagManager().addTags(new d(), "movie", "sport");
    }

    /* renamed from: h */
    public void m82022h(final Context context, String token) {
        if (!TextUtils.isEmpty(token) && !TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPuid())) {
            i iVar = new i(token);
            i iVar2 = this.f76159e;
            if (iVar2 == null || !iVar2.equals(iVar)) {
                this.f76159e = iVar;
                C41667w c41667w = new C41667w();
                c41667w.mo890t(new g(context));
                String fid = AccountManager.m97946E().m97969F().getFid();
                c41667w.m106456f(C21883s.m86949Y6(AccountManager.m97946E().m97969F().getPuid(), fid, C26108n.f100227a + "", token));
            }
        }
    }

    /* renamed from: m */
    public void m82026m(Context pContext) {
        if (C33955a.m137112b(pContext)) {
            PlatformConfig.setWXFileProvider(C0112b.m560a() + ".appFileProvider");
            PlatformConfig.setQQFileProvider(C0112b.m560a() + ".appFileProvider");
            MiPushRegistar.register(pContext, C13476g.f46372n, C13476g.f46373o);
            HuaWeiRegister.register((Application) pContext);
            MeizuRegister.register(pContext, C13476g.f46374p, C13476g.f46375q);
            C33366a.m135231b(pContext, C13476g.f46377s, C13476g.f46378t);
            VivoRegister.register(pContext);
            HonorRegister.register(pContext);
        }
    }

    @Override // com.chaoxing.mobile.push.InterfaceC20718j
    /* renamed from: d */
    public void mo81934d(Context context, int errorCode) {
    }

    @Override // com.chaoxing.mobile.push.InterfaceC20718j
    /* renamed from: c */
    public void mo81933c(Context context, String title, String message, String customerMessage) {
    }
}

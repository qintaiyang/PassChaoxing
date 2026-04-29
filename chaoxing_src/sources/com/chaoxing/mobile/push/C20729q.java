package com.chaoxing.mobile.push;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.chaoxing.libraryscreencast.C8175R;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.chaoxing.mobile.messagecenter.MessageProfile;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Objects;
import p010a9.C0112b;
import p1126yl.C41667w;
import p579fl.C33098b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.push.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20729q implements InterfaceC20718j {

    /* renamed from: d */
    public static final String f76130d = "customPushMsg";

    /* renamed from: e */
    public static final String f76131e = "customPushMsgType";

    /* renamed from: f */
    public static final int f76132f = 1;

    /* renamed from: g */
    public static final int f76133g = 2;

    /* renamed from: h */
    public static C20729q f76134h = new C20729q();

    /* renamed from: c */
    public d f76137c;

    /* renamed from: b */
    public boolean f76136b = false;

    /* renamed from: a */
    public InterfaceC20716h f76135a = C20722n.m81950q();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.push.q$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public a(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C20729q.this.m82001q(this.val$context);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.q$b */
    public class b extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ Context f76138a;

        public b(final Context val$context) {
            this.f76138a = val$context;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C20730r.m82017j(this.f76138a, C20730r.f76148d, ((Integer) obj).intValue());
            C20730r.m82015h(this.f76138a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.q$c */
    public class c extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ Context f76140a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f76141b;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C20730r.m82017j(this.f76140a, C20730r.f76149e, ((Integer) obj).intValue());
            C20730r.m82008a(this.f76140a);
            InterfaceC26057a interfaceC26057a = this.f76141b;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(obj);
            }
        }

        public c(final Context val$context, final InterfaceC26057a val$listener) {
            this.f76140a = val$context;
            this.f76141b = val$listener;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.q$d */
    public static class d {

        /* renamed from: a */
        public String f76143a;

        /* renamed from: b */
        public String f76144b = AccountManager.m97946E().m97969F().getPuid();

        public boolean equals(Object o11) {
            if (this == o11) {
                return true;
            }
            if (o11 != null && getClass() == o11.getClass()) {
                d dVar = (d) o11;
                if (Objects.equals(this.f76143a, dVar.f76143a) && Objects.equals(this.f76144b, dVar.f76144b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f76143a, this.f76144b);
        }

        public d(String token) {
            this.f76143a = token;
        }
    }

    /* renamed from: j */
    public void m81995j(final Context context, final InterfaceC26057a listener) {
        this.f76137c = null;
        C41667w c41667w = new C41667w();
        c41667w.mo890t(new c(context, listener));
        String strM82011d = C20730r.m82011d(context, "token");
        String fid = AccountManager.m97946E().m97969F().getFid();
        c41667w.m106456f(C21883s.m86978a7(AccountManager.m97946E().m97969F().getPuid(), fid, C26108n.f100227a + "", strM82011d));
    }

    /* renamed from: m */
    public static C20729q m81990m() {
        return f76134h;
    }

    @Override // com.chaoxing.mobile.push.InterfaceC20718j
    /* renamed from: a */
    public void mo81931a(Context context, String message) {
        InterfaceC20716h interfaceC20716h = this.f76135a;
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
        m81991f(context);
    }

    /* renamed from: f */
    public void m81991f(final Context context) {
        m81992g(context, C20730r.m82011d(context, "token"));
    }

    /* renamed from: k */
    public boolean m81996k(Context context) {
        return C20730r.m82010c(context, C20730r.f76148d) == 1;
    }

    /* renamed from: l */
    public boolean m81997l(Context context) {
        return C20730r.m82010c(context, C20730r.f76149e) == 1;
    }

    /* renamed from: q */
    public final void m82001q(Context context) {
        String strM82011d = C20730r.m82011d(context, C20730r.f76147c);
        if (TextUtils.isEmpty(strM82011d)) {
            m81991f(context);
            return;
        }
        try {
            if (C20730r.m82013f(strM82011d, 24)) {
                return;
            }
            m81991f(context);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s */
    public final void m82003s(Context context, String title, String message, String customMessage) {
        InterfaceC20716h interfaceC20716h = this.f76135a;
        if (interfaceC20716h != null) {
            interfaceC20716h.mo81930b(context, title, message, customMessage);
        }
    }

    /* renamed from: v */
    public void m82006v(Context context, Intent[] intents) {
        if (intents != null) {
            for (Intent intent : intents) {
                if (!Activity.class.isInstance(context)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
            }
        }
    }

    @Override // com.chaoxing.mobile.push.InterfaceC20718j
    /* renamed from: c */
    public void mo81933c(Context context, String title, String message, String customerMessage) {
        if (TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPuid())) {
            return;
        }
        if (!TextUtils.isEmpty(customerMessage)) {
            try {
                if (C20724p.m81978a()) {
                    m82003s(context, title, message, customerMessage);
                    return;
                } else {
                    m82003s(context, title, message, customerMessage);
                    return;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        m82004t(context, title, message);
    }

    /* renamed from: g */
    public void m81992g(final Context context, String token) {
        if (!TextUtils.isEmpty(token) && !TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPuid())) {
            d dVar = new d(token);
            d dVar2 = this.f76137c;
            if (dVar2 == null || !dVar2.equals(dVar)) {
                this.f76137c = dVar;
                C41667w c41667w = new C41667w();
                c41667w.mo890t(new b(context));
                String fid = AccountManager.m97946E().m97969F().getFid();
                c41667w.m106456f(C21883s.m86949Y6(AccountManager.m97946E().m97969F().getPuid(), fid, C26108n.f100227a + "", token));
            }
        }
    }

    /* renamed from: h */
    public void m81993h(Context context, String title, String content, String customMessage) {
        if (TextUtils.isEmpty(customMessage)) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) NotificationClickService.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("customMessage", customMessage);
        intent.putExtras(bundle);
        PendingIntent service = PendingIntent.getService(context, 2, intent, 134217728);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId());
        builder.setContentTitle(title);
        builder.setContentText(content);
        builder.setContentIntent(service);
        builder.setDefaults(-1);
        builder.setAutoCancel(true);
        builder.setShowWhen(true);
        builder.setSmallIcon(C8175R.drawable.study_screencast_ic_launcher);
        NotificationManagerCompat.from(context).notify(4097, builder.build());
    }

    /* renamed from: i */
    public void m81994i(Context context) {
        C20723o.m81969b().m81970a(context);
    }

    /* renamed from: n */
    public final Intent[] m81998n(Context context, String customMessage) {
        if (TextUtils.isEmpty(customMessage)) {
            return null;
        }
        if (!C26119y.m106913b0(context, C0112b.m560a())) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(C0112b.m560a());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268435456);
            }
            return new Intent[]{launchIntentForPackage};
        }
        MessageProfile messageProfileM81979b = C20724p.m81979b(customMessage, true);
        if (messageProfileM81979b == null) {
            return null;
        }
        messageProfileM81979b.setUid(AccountManager.m97946E().m97969F().getUid());
        Intent intentM81951r = C20722n.m81951r(context, messageProfileM81979b);
        ((NotificationManager) context.getSystemService("notification")).cancelAll();
        return new Intent[]{intentM81951r};
    }

    /* renamed from: o */
    public Intent[] m81999o(Context context, Intent intent) {
        if (TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPuid()) || intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra(RemoteMessageConst.MSGBODY);
        if (!TextUtils.isEmpty(stringExtra)) {
            try {
                return m81998n(context, stringExtra);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return m82000p(context, null, null);
    }

    /* renamed from: p */
    public final Intent[] m82000p(Context context, String title, String message) {
        ActivityManager.RunningTaskInfo runningTaskInfoM106889F = C26119y.m106889F(context, C0112b.m560a());
        Intent intent = new Intent();
        if (runningTaskInfoM106889F != null && runningTaskInfoM106889F.topActivity != null && runningTaskInfoM106889F.baseActivity.getClassName().equals(C20720l.f76082b)) {
            intent.setAction("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setPackage(C0112b.m560a());
            intent.setComponent(runningTaskInfoM106889F.topActivity);
            intent.addFlags(270663680);
            if (TextUtils.isEmpty(title) && TextUtils.isEmpty(message)) {
                context.startActivity(intent);
                return new Intent[]{intent};
            }
            Intent intent2 = new Intent(context, (Class<?>) PushNotificationActivity.class);
            intent2.addFlags(268435456);
            intent2.putExtra("title", title);
            intent2.putExtra("message", message);
            return new Intent[]{intent, intent2};
        }
        intent.addFlags(268435456);
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(C0112b.m560a());
        intent.putExtra("isFromPush", true);
        intent.putExtra("title", title);
        intent.putExtra("message", message);
        return new Intent[]{intent};
    }

    /* renamed from: r */
    public void m82002r(final Context context) {
        if (C33098b.m134477a(context) == 1) {
            if (C20720l.f76081a && !this.f76136b) {
                C20723o.m81969b().m81976h(this);
                this.f76136b = true;
            }
            new Handler(Looper.getMainLooper()).post(new a(context));
        }
    }

    /* renamed from: t */
    public final void m82004t(Context context, String title, String message) {
        ActivityManager.RunningTaskInfo runningTaskInfoM106889F = C26119y.m106889F(context, C0112b.m560a());
        Intent intent = new Intent();
        if (runningTaskInfoM106889F != null && runningTaskInfoM106889F.topActivity != null && runningTaskInfoM106889F.baseActivity.getClassName().equals(C20720l.f76082b)) {
            intent.setAction("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setPackage(C0112b.m560a());
            intent.setComponent(runningTaskInfoM106889F.topActivity);
            intent.addFlags(270663680);
            if (TextUtils.isEmpty(title) && TextUtils.isEmpty(message)) {
                context.startActivity(intent);
                return;
            }
            Intent intent2 = new Intent(context, (Class<?>) PushNotificationActivity.class);
            intent2.addFlags(268435456);
            intent2.putExtra("title", title);
            intent2.putExtra("message", message);
            m82006v(context, new Intent[]{intent, intent2});
            return;
        }
        intent.addFlags(268435456);
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(C0112b.m560a());
        intent.putExtra("isFromPush", true);
        intent.putExtra("title", title);
        intent.putExtra("message", message);
        context.startActivity(intent);
    }

    /* renamed from: u */
    public void m82005u(Context context, String title, String content, String customMessage) {
        m81993h(context, title, content, customMessage);
    }

    /* renamed from: w */
    public void m82007w(Context context) {
        C20723o.m81969b().m81977i(context);
    }

    @Override // com.chaoxing.mobile.push.InterfaceC20718j
    /* renamed from: d */
    public void mo81934d(Context context, int errorCode) {
    }
}

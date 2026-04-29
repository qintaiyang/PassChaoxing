package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.chaoxing.mobile.resource.p246ui.CreateSubjectActivity;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32040gj;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.service.C32156aj;
import com.xiaomi.push.service.C32172az;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MiTinyDataClient {
    public static final String PENDING_REASON_APPID = "com.xiaomi.xmpushsdk.tinydataPending.appId";
    public static final String PENDING_REASON_CHANNEL = "com.xiaomi.xmpushsdk.tinydataPending.channel";
    public static final String PENDING_REASON_INIT = "com.xiaomi.xmpushsdk.tinydataPending.init";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.MiTinyDataClient$a */
    public static class C31837a {

        /* renamed from: a */
        private static volatile C31837a f121774a;

        /* renamed from: a */
        private Context f121775a;

        /* renamed from: a */
        private Boolean f121777a;

        /* renamed from: a */
        private String f121778a;

        /* renamed from: a */
        private a f121776a = new a();

        /* renamed from: a */
        private final ArrayList<C32040gj> f121779a = new ArrayList<>();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.xiaomi.mipush.sdk.MiTinyDataClient$a$a */
        public class a {

            /* renamed from: a */
            private ScheduledFuture<?> f121783a;

            /* renamed from: a */
            private ScheduledThreadPoolExecutor f121784a = new ScheduledThreadPoolExecutor(1);

            /* renamed from: a */
            public final ArrayList<C32040gj> f121782a = new ArrayList<>();

            /* renamed from: a */
            private final Runnable f121781a = new Runnable() { // from class: com.xiaomi.mipush.sdk.MiTinyDataClient.a.a.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (a.this.f121782a.size() != 0) {
                        a.this.m128330b();
                    } else if (a.this.f121783a != null) {
                        a.this.f121783a.cancel(false);
                        a.this.f121783a = null;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            };

            public a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: b */
            public void m128330b() {
                C32040gj c32040gjRemove = this.f121782a.remove(0);
                for (C32062he c32062he : C32172az.m130923a(Arrays.asList(c32040gjRemove), C31837a.this.f121775a.getPackageName(), C31844b.m128356a(C31837a.this.f121775a).m128360a(), CreateSubjectActivity.f78502A)) {
                    AbstractC31818b.m128239c("MiTinyDataClient Send item by PushServiceClient.sendMessage(XmActionNotification)." + c32040gjRemove.m129882d());
                    C31863u.m128507a(C31837a.this.f121775a).m128541a((C31863u) c32062he, EnumC32036gf.Notification, true, (C32049gs) null);
                }
            }

            /* renamed from: a */
            public void m128332a(final C32040gj c32040gj) {
                this.f121784a.execute(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiTinyDataClient.a.a.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        a.this.f121782a.add(c32040gj);
                        a.this.m128328a();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public void m128328a() {
                if (this.f121783a == null) {
                    this.f121783a = this.f121784a.scheduleAtFixedRate(this.f121781a, 1000L, 1000L, TimeUnit.MILLISECONDS);
                }
            }
        }

        /* renamed from: b */
        public void m128325b(String str) {
            AbstractC31818b.m128239c("MiTinyDataClient.processPendingList(" + str + ")");
            ArrayList arrayList = new ArrayList();
            synchronized (this.f121779a) {
                arrayList.addAll(this.f121779a);
                this.f121779a.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m128324a((C32040gj) it.next());
            }
        }

        /* renamed from: a */
        public static C31837a m128316a() {
            if (f121774a == null) {
                synchronized (C31837a.class) {
                    try {
                        if (f121774a == null) {
                            f121774a = new C31837a();
                        }
                    } finally {
                    }
                }
            }
            return f121774a;
        }

        /* renamed from: a */
        public void m128321a(Context context) {
            if (context == null) {
                AbstractC31818b.m128227a("context is null, MiTinyDataClientImp.init() failed.");
                return;
            }
            this.f121775a = context;
            this.f121777a = Boolean.valueOf(m128318a(context));
            m128325b(MiTinyDataClient.PENDING_REASON_INIT);
        }

        /* renamed from: b */
        private boolean m128319b(Context context) {
            return C31844b.m128356a(context).m128360a() == null && !m128318a(this.f121775a);
        }

        /* renamed from: b */
        private boolean m128320b(C32040gj c32040gj) {
            if (C32172az.m130925a(c32040gj, false)) {
                return false;
            }
            if (this.f121777a.booleanValue()) {
                AbstractC31818b.m128239c("MiTinyDataClient Send item by PushServiceClient.sendTinyData(ClientUploadDataItem)." + c32040gj.m129882d());
                C31863u.m128507a(this.f121775a).m128536a(c32040gj);
                return true;
            }
            this.f121776a.m128332a(c32040gj);
            return true;
        }

        /* renamed from: a */
        public synchronized void m128322a(String str) {
            if (TextUtils.isEmpty(str)) {
                AbstractC31818b.m128227a("channel is null, MiTinyDataClientImp.setChannel(String) failed.");
            } else {
                this.f121778a = str;
                m128325b(MiTinyDataClient.PENDING_REASON_CHANNEL);
            }
        }

        /* renamed from: a */
        private boolean m128318a(Context context) throws PackageManager.NameNotFoundException {
            if (!C31863u.m128507a(context).m128551a()) {
                return true;
            }
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
                if (packageInfo == null) {
                    return false;
                }
                return packageInfo.versionCode >= 108;
            } catch (Exception unused) {
                return false;
            }
        }

        /* renamed from: a */
        public boolean m128323a() {
            return this.f121775a != null;
        }

        /* renamed from: a */
        public synchronized boolean m128324a(C32040gj c32040gj) {
            if (c32040gj == null) {
                return false;
            }
            try {
                if (C32172az.m130925a(c32040gj, true)) {
                    return false;
                }
                boolean z11 = TextUtils.isEmpty(c32040gj.m129865a()) && TextUtils.isEmpty(this.f121778a);
                boolean zM128323a = m128323a();
                Context context = this.f121775a;
                boolean z12 = context == null || m128319b(context);
                if (zM128323a && !z11 && !z12) {
                    AbstractC31818b.m128239c("MiTinyDataClient Send item immediately." + c32040gj.m129882d());
                    if (TextUtils.isEmpty(c32040gj.m129882d())) {
                        c32040gj.m129887f(C32156aj.m130823a());
                    }
                    if (TextUtils.isEmpty(c32040gj.m129865a())) {
                        c32040gj.m129862a(this.f121778a);
                    }
                    if (TextUtils.isEmpty(c32040gj.m129878c())) {
                        c32040gj.m129884e(this.f121775a.getPackageName());
                    }
                    if (c32040gj.m129860a() <= 0) {
                        c32040gj.m129872b(System.currentTimeMillis());
                    }
                    return m128320b(c32040gj);
                }
                if (z11) {
                    AbstractC31818b.m128239c("MiTinyDataClient Pending " + c32040gj.m129874b() + " reason is " + MiTinyDataClient.PENDING_REASON_CHANNEL);
                } else if (!zM128323a) {
                    AbstractC31818b.m128239c("MiTinyDataClient Pending " + c32040gj.m129874b() + " reason is " + MiTinyDataClient.PENDING_REASON_INIT);
                } else if (z12) {
                    AbstractC31818b.m128239c("MiTinyDataClient Pending " + c32040gj.m129874b() + " reason is " + MiTinyDataClient.PENDING_REASON_APPID);
                }
                m128317a(c32040gj);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* renamed from: a */
        private void m128317a(C32040gj c32040gj) {
            synchronized (this.f121779a) {
                try {
                    if (!this.f121779a.contains(c32040gj)) {
                        this.f121779a.add(c32040gj);
                        if (this.f121779a.size() > 100) {
                            this.f121779a.remove(0);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static boolean upload(String str, String str2, long j11, String str3) {
        C32040gj c32040gj = new C32040gj();
        c32040gj.m129881d(str);
        c32040gj.m129877c(str2);
        c32040gj.m129861a(j11);
        c32040gj.m129873b(str3);
        return C31837a.m128316a().m128324a(c32040gj);
    }

    public static void init(Context context, String str) {
        if (context == null) {
            AbstractC31818b.m128227a("context is null, MiTinyDataClient.init(Context, String) failed.");
            return;
        }
        C31837a.m128316a().m128321a(context);
        if (TextUtils.isEmpty(str)) {
            AbstractC31818b.m128227a("channel is null or empty, MiTinyDataClient.init(Context, String) failed.");
        } else {
            C31837a.m128316a().m128322a(str);
        }
    }

    public static boolean upload(Context context, String str, String str2, long j11, String str3) {
        C32040gj c32040gj = new C32040gj();
        c32040gj.m129881d(str);
        c32040gj.m129877c(str2);
        c32040gj.m129861a(j11);
        c32040gj.m129873b(str3);
        c32040gj.m129864a(true);
        c32040gj.m129862a("push_sdk_channel");
        return upload(context, c32040gj);
    }

    public static boolean upload(Context context, C32040gj c32040gj) {
        AbstractC31818b.m128239c("MiTinyDataClient.upload " + c32040gj.m129882d());
        if (!C31837a.m128316a().m128323a()) {
            C31837a.m128316a().m128321a(context);
        }
        return C31837a.m128316a().m128324a(c32040gj);
    }
}

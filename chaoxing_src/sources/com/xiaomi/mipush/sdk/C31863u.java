package com.xiaomi.mipush.sdk;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31889au;
import com.xiaomi.push.C31891aw;
import com.xiaomi.push.C31896ba;
import com.xiaomi.push.C31941cs;
import com.xiaomi.push.C31969dt;
import com.xiaomi.push.C32040gj;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32063hf;
import com.xiaomi.push.C32069hl;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32037gg;
import com.xiaomi.push.EnumC32041gk;
import com.xiaomi.push.EnumC32046gp;
import com.xiaomi.push.InterfaceC32074hq;
import com.xiaomi.push.service.AbstractC32160an;
import com.xiaomi.push.service.C32154ah;
import com.xiaomi.push.service.C32156aj;
import com.xiaomi.push.service.C32162ap;
import com.xiaomi.push.service.C32187g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31863u {

    /* renamed from: a */
    private static C31863u f121865a;

    /* renamed from: a */
    private static final ArrayList<a> f121866a = new ArrayList<>();

    /* renamed from: b */
    private static boolean f121867b;

    /* renamed from: a */
    private long f121868a;

    /* renamed from: a */
    private Context f121869a;

    /* renamed from: a */
    private Handler f121871a;

    /* renamed from: a */
    private Messenger f121872a;

    /* renamed from: a */
    private boolean f121876a;

    /* renamed from: a */
    private List<Message> f121875a = new ArrayList();

    /* renamed from: c */
    private boolean f121878c = false;

    /* renamed from: b */
    private String f121877b = null;

    /* renamed from: a */
    private Intent f121870a = null;

    /* renamed from: a */
    private Integer f121873a = null;

    /* renamed from: a */
    private String f121874a = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.u$a */
    public static class a<T extends InterfaceC32074hq<T, ?>> {

        /* renamed from: a */
        EnumC32036gf f121884a;

        /* renamed from: a */
        T f121885a;

        /* renamed from: a */
        boolean f121886a;
    }

    /* renamed from: c */
    private synchronized void m128518c(int i11) {
        this.f121869a.getSharedPreferences("mipush_extra", 0).edit().putInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, i11).commit();
    }

    /* renamed from: d */
    private Intent m128521d() {
        Intent intent = new Intent();
        String packageName = this.f121869a.getPackageName();
        intent.setPackage("com.xiaomi.xmsf");
        intent.setClassName("com.xiaomi.xmsf", m128510a());
        intent.putExtra("mipush_app_package", packageName);
        m128527h();
        return intent;
    }

    /* renamed from: e */
    private Intent m128524e() {
        Intent intent = new Intent();
        String packageName = this.f121869a.getPackageName();
        m128528i();
        intent.setComponent(new ComponentName(this.f121869a, "com.xiaomi.push.service.XMPushService"));
        intent.putExtra("mipush_app_package", packageName);
        return intent;
    }

    /* renamed from: b */
    public final void m128553b() {
        Intent intentM128503a = m128503a();
        intentM128503a.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        m128519c(intentM128503a);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.u$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a */
        static final /* synthetic */ int[] f121883a;

        static {
            int[] iArr = new int[EnumC31864v.values().length];
            f121883a = iArr;
            try {
                iArr[EnumC31864v.DISABLE_PUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f121883a[EnumC31864v.ENABLE_PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f121883a[EnumC31864v.UPLOAD_HUAWEI_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f121883a[EnumC31864v.UPLOAD_FCM_TOKEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f121883a[EnumC31864v.UPLOAD_COS_TOKEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f121883a[EnumC31864v.UPLOAD_FTOS_TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: h */
    private void m128527h() {
        try {
            PackageManager packageManager = this.f121869a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f121869a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 2) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: i */
    private void m128528i() {
        try {
            PackageManager packageManager = this.f121869a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f121869a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 1) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        } catch (Throwable unused) {
        }
    }

    private C31863u(Context context) {
        this.f121876a = false;
        this.f121871a = null;
        this.f121869a = context.getApplicationContext();
        this.f121876a = m128520c();
        f121867b = m128523d();
        this.f121871a = new Handler(Looper.getMainLooper()) { // from class: com.xiaomi.mipush.sdk.u.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                if (message.what != 19) {
                    return;
                }
                String str = (String) message.obj;
                int i11 = message.arg1;
                synchronized (C31858p.class) {
                    try {
                        if (C31858p.m128467a(C31863u.this.f121869a).m128472a(str)) {
                            if (C31858p.m128467a(C31863u.this.f121869a).m128468a(str) < 10) {
                                String string = message.getData() != null ? message.getData().getString("third_sync_reason") : "";
                                EnumC31864v enumC31864v = EnumC31864v.DISABLE_PUSH;
                                if (enumC31864v.ordinal() == i11 && "syncing".equals(C31858p.m128467a(C31863u.this.f121869a).m128469a(enumC31864v))) {
                                    C31863u.this.m128513a(str, enumC31864v, true, (HashMap<String, String>) null);
                                } else {
                                    EnumC31864v enumC31864v2 = EnumC31864v.ENABLE_PUSH;
                                    if (enumC31864v2.ordinal() == i11 && "syncing".equals(C31858p.m128467a(C31863u.this.f121869a).m128469a(enumC31864v2))) {
                                        C31863u.this.m128513a(str, enumC31864v2, true, (HashMap<String, String>) null);
                                    } else {
                                        EnumC31864v enumC31864v3 = EnumC31864v.UPLOAD_HUAWEI_TOKEN;
                                        if (enumC31864v3.ordinal() == i11 && "syncing".equals(C31858p.m128467a(C31863u.this.f121869a).m128469a(enumC31864v3))) {
                                            HashMap<String, String> mapM128415a = C31848f.m128415a(C31863u.this.f121869a, EnumC31846d.ASSEMBLE_PUSH_HUAWEI);
                                            mapM128415a.put("third_sync_reason", string);
                                            C31863u.this.m128513a(str, enumC31864v3, false, mapM128415a);
                                        } else {
                                            EnumC31864v enumC31864v4 = EnumC31864v.UPLOAD_FCM_TOKEN;
                                            if (enumC31864v4.ordinal() == i11 && "syncing".equals(C31858p.m128467a(C31863u.this.f121869a).m128469a(enumC31864v4))) {
                                                C31863u c31863u = C31863u.this;
                                                c31863u.m128513a(str, enumC31864v4, false, C31848f.m128415a(c31863u.f121869a, EnumC31846d.ASSEMBLE_PUSH_FCM));
                                            } else {
                                                EnumC31864v enumC31864v5 = EnumC31864v.UPLOAD_COS_TOKEN;
                                                if (enumC31864v5.ordinal() == i11 && "syncing".equals(C31858p.m128467a(C31863u.this.f121869a).m128469a(enumC31864v5))) {
                                                    HashMap<String, String> mapM128415a2 = C31848f.m128415a(C31863u.this.f121869a, EnumC31846d.ASSEMBLE_PUSH_COS);
                                                    mapM128415a2.put("third_sync_reason", string);
                                                    C31863u.this.m128513a(str, enumC31864v5, false, mapM128415a2);
                                                } else {
                                                    EnumC31864v enumC31864v6 = EnumC31864v.UPLOAD_FTOS_TOKEN;
                                                    if (enumC31864v6.ordinal() == i11 && "syncing".equals(C31858p.m128467a(C31863u.this.f121869a).m128469a(enumC31864v6))) {
                                                        HashMap<String, String> mapM128415a3 = C31848f.m128415a(C31863u.this.f121869a, EnumC31846d.ASSEMBLE_PUSH_FTOS);
                                                        mapM128415a3.put("third_sync_reason", string);
                                                        C31863u.this.m128513a(str, enumC31864v6, false, mapM128415a3);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C31858p.m128467a(C31863u.this.f121869a).m128473b(str);
                            } else {
                                C31858p.m128467a(C31863u.this.f121869a).m128474c(str);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        };
        if (C32097j.m130562a(context)) {
            C32187g.m130982a(new C32187g.b() { // from class: com.xiaomi.mipush.sdk.u.2
            });
        }
        Intent intentM128515b = m128515b();
        if (intentM128515b != null) {
            m128516b(intentM128515b);
        }
    }

    /* renamed from: g */
    private void m128526g() {
        this.f121868a = SystemClock.elapsedRealtime();
    }

    /* renamed from: f */
    public void m128559f() {
        Intent intentM128503a = m128503a();
        intentM128503a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM128503a.putExtra(AbstractC32160an.f124009F, this.f121869a.getPackageName());
        intentM128503a.putExtra(AbstractC32160an.f124014K, C31896ba.m128758b(this.f121869a.getPackageName()));
        m128519c(intentM128503a);
    }

    /* renamed from: b */
    private Intent m128515b() {
        if (!"com.xiaomi.xmsf".equals(this.f121869a.getPackageName())) {
            return m128517c();
        }
        AbstractC31818b.m128239c("pushChannel xmsf create own channel");
        return m128524e();
    }

    /* renamed from: c */
    private boolean m128520c() {
        try {
            PackageInfo packageInfo = this.f121869a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 105;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: e */
    public void m128558e() {
        Intent intentM128503a = m128503a();
        intentM128503a.setAction("com.xiaomi.mipush.CLEAR_HEADSUPNOTIFICATION");
        Application application = (Application) C31891aw.m128705a("android.app.ActivityThread", "currentApplication", new Object[0]);
        String packageName = (application == null || application.getApplicationContext() == null) ? null : application.getApplicationContext().getPackageName();
        String packageName2 = this.f121869a.getPackageName();
        if (TextUtils.isEmpty(packageName) || packageName.equals(packageName2)) {
            packageName = packageName2;
        } else {
            AbstractC31818b.m128227a("application package name: " + packageName + ", not equals context package name: " + packageName2);
        }
        intentM128503a.putExtra(AbstractC32160an.f124009F, packageName);
        m128519c(intentM128503a);
    }

    /* renamed from: c */
    private Intent m128517c() {
        if (m128551a()) {
            AbstractC31818b.m128239c("pushChannel app start miui china channel");
            return m128521d();
        }
        AbstractC31818b.m128239c("pushChannel app start  own channel");
        return m128524e();
    }

    /* renamed from: d */
    public void m128557d() {
        ArrayList<a> arrayList = f121866a;
        synchronized (arrayList) {
            boolean z11 = Thread.currentThread() == Looper.getMainLooper().getThread();
            Iterator<a> it = arrayList.iterator();
            while (it.hasNext()) {
                a next = it.next();
                m128543a(next.f121885a, next.f121884a, next.f121886a, false, null, true);
                if (!z11) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            f121866a.clear();
        }
    }

    /* renamed from: b */
    public void m128554b(int i11) {
        Intent intentM128503a = m128503a();
        intentM128503a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM128503a.putExtra(AbstractC32160an.f124009F, this.f121869a.getPackageName());
        intentM128503a.putExtra(AbstractC32160an.f124012I, i11);
        intentM128503a.putExtra(AbstractC32160an.f124014K, C31896ba.m128758b(this.f121869a.getPackageName() + i11));
        m128519c(intentM128503a);
    }

    /* renamed from: a */
    public static synchronized C31863u m128507a(Context context) {
        try {
            if (f121865a == null) {
                f121865a = new C31863u(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f121865a;
    }

    /* renamed from: a */
    private synchronized int m128501a() {
        return this.f121869a.getSharedPreferences("mipush_extra", 0).getInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, -1);
    }

    /* renamed from: c */
    public void m128556c() {
        if (this.f121870a != null) {
            m128526g();
            m128519c(this.f121870a);
            this.f121870a = null;
        }
    }

    /* renamed from: d */
    private boolean m128523d() {
        if (m128551a()) {
            try {
                return this.f121869a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 108;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    /* renamed from: b */
    public boolean m128555b() {
        if (!m128551a() || !m128525e()) {
            return true;
        }
        if (this.f121873a == null) {
            Integer numValueOf = Integer.valueOf(C32162ap.m130867a(this.f121869a).m130868a());
            this.f121873a = numValueOf;
            if (numValueOf.intValue() == 0) {
                this.f121869a.getContentResolver().registerContentObserver(C32162ap.m130867a(this.f121869a).m130869a(), false, new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.xiaomi.mipush.sdk.u.3
                    @Override // android.database.ContentObserver
                    public void onChange(boolean z11) {
                        C31863u c31863u = C31863u.this;
                        c31863u.f121873a = Integer.valueOf(C32162ap.m130867a(c31863u.f121869a).m130868a());
                        if (C31863u.this.f121873a.intValue() != 0) {
                            C31863u.this.f121869a.getContentResolver().unregisterContentObserver(this);
                            if (C31889au.m128680a(C31863u.this.f121869a)) {
                                C31863u.this.m128556c();
                            }
                        }
                    }
                });
            }
        }
        return this.f121873a.intValue() != 0;
    }

    /* renamed from: a */
    public long m128529a() {
        return this.f121868a;
    }

    /* renamed from: c */
    private void m128519c(Intent intent) {
        C32154ah c32154ahM130805a = C32154ah.m130805a(this.f121869a);
        int iM129895a = EnumC32041gk.ServiceBootMode.m129895a();
        EnumC32037gg enumC32037gg = EnumC32037gg.START;
        int iM130809a = c32154ahM130805a.m130809a(iM129895a, enumC32037gg.m129850a());
        int iM128501a = m128501a();
        EnumC32037gg enumC32037gg2 = EnumC32037gg.BIND;
        boolean z11 = iM130809a == enumC32037gg2.m129850a() && f121867b;
        int iM129850a = z11 ? enumC32037gg2.m129850a() : enumC32037gg.m129850a();
        if (iM129850a != iM128501a) {
            m128552a(iM129850a);
        }
        if (z11) {
            m128522d(intent);
        } else {
            m128516b(intent);
        }
    }

    /* renamed from: e */
    private boolean m128525e() {
        String packageName = this.f121869a.getPackageName();
        return packageName.contains("miui") || packageName.contains("xiaomi") || (this.f121869a.getApplicationInfo().flags & 1) != 0;
    }

    /* renamed from: a */
    public final void m128537a(C32063hf c32063hf, boolean z11) {
        C31969dt.m129410a(this.f121869a.getApplicationContext()).m129416a(this.f121869a.getPackageName(), "E100003", c32063hf.m130224a(), 6001, null);
        this.f121870a = null;
        C31844b.m128356a(this.f121869a).f121801a = c32063hf.m130224a();
        Intent intentM128503a = m128503a();
        byte[] bArrM130448a = C32073hp.m130448a(C31860r.m128475a(this.f121869a, c32063hf, EnumC32036gf.Registration));
        if (bArrM130448a == null) {
            AbstractC31818b.m128227a("register fail, because msgBytes is null.");
            return;
        }
        intentM128503a.setAction("com.xiaomi.mipush.REGISTER_APP");
        intentM128503a.putExtra("mipush_app_id", C31844b.m128356a(this.f121869a).m128360a());
        intentM128503a.putExtra("mipush_payload", bArrM130448a);
        intentM128503a.putExtra("mipush_session", this.f121874a);
        intentM128503a.putExtra("mipush_env_chanage", z11);
        intentM128503a.putExtra("mipush_env_type", C31844b.m128356a(this.f121869a).m128358a());
        if (C31889au.m128680a(this.f121869a) && m128555b()) {
            m128526g();
            m128519c(intentM128503a);
        } else {
            this.f121870a = intentM128503a;
        }
    }

    /* renamed from: d */
    private synchronized void m128522d(Intent intent) {
        try {
            if (this.f121878c) {
                Message messageM128504a = m128504a(intent);
                if (this.f121875a.size() >= 50) {
                    this.f121875a.remove(0);
                }
                this.f121875a.add(messageM128504a);
                return;
            }
            if (this.f121872a == null) {
                this.f121869a.bindService(intent, new ServiceConnection() { // from class: com.xiaomi.mipush.sdk.u.4
                    @Override // android.content.ServiceConnection
                    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        synchronized (C31863u.this) {
                            C31863u.this.f121872a = new Messenger(iBinder);
                            C31863u.this.f121878c = false;
                            Iterator it = C31863u.this.f121875a.iterator();
                            while (it.hasNext()) {
                                try {
                                    C31863u.this.f121872a.send((Message) it.next());
                                } catch (RemoteException e11) {
                                    AbstractC31818b.m128231a(e11);
                                }
                            }
                            C31863u.this.f121875a.clear();
                        }
                    }

                    @Override // android.content.ServiceConnection
                    public void onServiceDisconnected(ComponentName componentName) {
                        C31863u.this.f121872a = null;
                        C31863u.this.f121878c = false;
                    }
                }, 1);
                this.f121878c = true;
                this.f121875a.clear();
                this.f121875a.add(m128504a(intent));
            } else {
                try {
                    this.f121872a.send(m128504a(intent));
                } catch (RemoteException unused) {
                    this.f121872a = null;
                    this.f121878c = false;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    private void m128516b(Intent intent) {
        try {
            if (!C32097j.m130561a() && Build.VERSION.SDK_INT >= 26) {
                m128522d(intent);
            } else {
                this.f121869a.startService(intent);
            }
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
        }
    }

    /* renamed from: a */
    public void m128530a() {
        m128516b(m128503a());
    }

    /* renamed from: a */
    public final void m128538a(C32069hl c32069hl) {
        byte[] bArrM130448a = C32073hp.m130448a(C31860r.m128475a(this.f121869a, c32069hl, EnumC32036gf.UnRegistration));
        if (bArrM130448a == null) {
            AbstractC31818b.m128227a("unregister fail, because msgBytes is null.");
            return;
        }
        Intent intentM128503a = m128503a();
        intentM128503a.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        intentM128503a.putExtra("mipush_app_id", C31844b.m128356a(this.f121869a).m128360a());
        intentM128503a.putExtra("mipush_payload", bArrM130448a);
        m128519c(intentM128503a);
    }

    /* renamed from: a */
    public final void m128549a(boolean z11) {
        m128550a(z11, (String) null);
    }

    /* renamed from: a */
    public final void m128550a(boolean z11, String str) {
        if (z11) {
            C31858p c31858pM128467a = C31858p.m128467a(this.f121869a);
            EnumC31864v enumC31864v = EnumC31864v.DISABLE_PUSH;
            c31858pM128467a.m128470a(enumC31864v, "syncing");
            C31858p.m128467a(this.f121869a).m128470a(EnumC31864v.ENABLE_PUSH, "");
            m128513a(str, enumC31864v, true, (HashMap<String, String>) null);
            return;
        }
        C31858p c31858pM128467a2 = C31858p.m128467a(this.f121869a);
        EnumC31864v enumC31864v2 = EnumC31864v.ENABLE_PUSH;
        c31858pM128467a2.m128470a(enumC31864v2, "syncing");
        C31858p.m128467a(this.f121869a).m128470a(EnumC31864v.DISABLE_PUSH, "");
        m128513a(str, enumC31864v2, true, (HashMap<String, String>) null);
    }

    /* renamed from: a */
    public void m128534a(Context context) {
        if (C32097j.m130561a()) {
            return;
        }
        EnumC31859q enumC31859qM128438a = C31850h.m128438a(context);
        if (EnumC31859q.HUAWEI.equals(enumC31859qM128438a)) {
            m128547a((String) null, EnumC31864v.UPLOAD_HUAWEI_TOKEN, EnumC31846d.ASSEMBLE_PUSH_HUAWEI, "update");
        }
        if (EnumC31859q.OPPO.equals(enumC31859qM128438a)) {
            m128547a((String) null, EnumC31864v.UPLOAD_COS_TOKEN, EnumC31846d.ASSEMBLE_PUSH_COS, "update");
        }
        if (EnumC31859q.VIVO.equals(enumC31859qM128438a)) {
            m128547a((String) null, EnumC31864v.UPLOAD_FTOS_TOKEN, EnumC31846d.ASSEMBLE_PUSH_FTOS, "update");
        }
    }

    /* renamed from: a */
    public final void m128547a(String str, EnumC31864v enumC31864v, EnumC31846d enumC31846d, String str2) {
        C31858p.m128467a(this.f121869a).m128470a(enumC31864v, "syncing");
        HashMap<String, String> mapM128415a = C31848f.m128415a(this.f121869a, enumC31846d);
        mapM128415a.put("third_sync_reason", str2);
        m128513a(str, enumC31864v, false, mapM128415a);
    }

    /* renamed from: a */
    public void m128533a(int i11, String str) {
        Intent intentM128503a = m128503a();
        intentM128503a.setAction("com.xiaomi.mipush.thirdparty");
        intentM128503a.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", i11);
        intentM128503a.putExtra("com.xiaomi.mipush.thirdparty_DESC", str);
        m128516b(intentM128503a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m128513a(String str, EnumC31864v enumC31864v, boolean z11, HashMap<String, String> map) {
        C32062he c32062he;
        C32062he c32062he2;
        Message messageObtain;
        if (C31844b.m128356a(this.f121869a).m128374b() && C31889au.m128680a(this.f121869a)) {
            C32062he c32062he3 = new C32062he();
            c32062he3.m130185a(true);
            Intent intentM128503a = m128503a();
            if (TextUtils.isEmpty(str)) {
                str = C32156aj.m130823a();
                c32062he3.m130182a(str);
                c32062he2 = z11 ? new C32062he(str, true) : null;
                synchronized (C31858p.class) {
                    C31858p.m128467a(this.f121869a).m128471a(str);
                }
            } else {
                c32062he3.m130182a(str);
                if (z11) {
                    c32062he2 = new C32062he(str, true);
                } else {
                    c32062he = null;
                    switch (AnonymousClass5.f121883a[enumC31864v.ordinal()]) {
                        case 1:
                            EnumC32046gp enumC32046gp = EnumC32046gp.DisablePushMessage;
                            c32062he3.m130199c(enumC32046gp.f123192a);
                            c32062he.m130199c(enumC32046gp.f123192a);
                            if (map != null) {
                                c32062he3.m130184a(map);
                                c32062he.m130184a(map);
                            }
                            intentM128503a.setAction("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE");
                            break;
                        case 2:
                            EnumC32046gp enumC32046gp2 = EnumC32046gp.EnablePushMessage;
                            c32062he3.m130199c(enumC32046gp2.f123192a);
                            c32062he.m130199c(enumC32046gp2.f123192a);
                            if (map != null) {
                                c32062he3.m130184a(map);
                                c32062he.m130184a(map);
                            }
                            intentM128503a.setAction("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE");
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            c32062he3.m130199c(EnumC32046gp.ThirdPartyRegUpdate.f123192a);
                            if (map != null) {
                                c32062he3.m130184a(map);
                                break;
                            }
                            break;
                    }
                    AbstractC31818b.m128243e("type:" + enumC31864v + ", " + str);
                    c32062he3.m130195b(C31844b.m128356a(this.f121869a).m128360a());
                    c32062he3.m130203d(this.f121869a.getPackageName());
                    EnumC32036gf enumC32036gf = EnumC32036gf.Notification;
                    m128541a((C31863u) c32062he3, enumC32036gf, false, (C32049gs) null);
                    if (z11) {
                        c32062he.m130195b(C31844b.m128356a(this.f121869a).m128360a());
                        c32062he.m130203d(this.f121869a.getPackageName());
                        Context context = this.f121869a;
                        byte[] bArrM130448a = C32073hp.m130448a(C31860r.m128476a(context, c32062he, enumC32036gf, false, context.getPackageName(), C31844b.m128356a(this.f121869a).m128360a()));
                        if (bArrM130448a != null) {
                            C31941cs.m129063a(this.f121869a.getPackageName(), this.f121869a, c32062he, enumC32036gf, bArrM130448a.length);
                            intentM128503a.putExtra("mipush_payload", bArrM130448a);
                            intentM128503a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                            intentM128503a.putExtra("mipush_app_id", C31844b.m128356a(this.f121869a).m128360a());
                            intentM128503a.putExtra("mipush_app_token", C31844b.m128356a(this.f121869a).m128370b());
                            m128519c(intentM128503a);
                        }
                    }
                    messageObtain = Message.obtain();
                    messageObtain.what = 19;
                    int iOrdinal = enumC31864v.ordinal();
                    messageObtain.obj = str;
                    messageObtain.arg1 = iOrdinal;
                    if (map != null && map.get("third_sync_reason") != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("third_sync_reason", map.get("third_sync_reason"));
                        messageObtain.setData(bundle);
                    }
                    this.f121871a.sendMessageDelayed(messageObtain, 5000L);
                }
            }
            c32062he = c32062he2;
            switch (AnonymousClass5.f121883a[enumC31864v.ordinal()]) {
            }
            AbstractC31818b.m128243e("type:" + enumC31864v + ", " + str);
            c32062he3.m130195b(C31844b.m128356a(this.f121869a).m128360a());
            c32062he3.m130203d(this.f121869a.getPackageName());
            EnumC32036gf enumC32036gf2 = EnumC32036gf.Notification;
            m128541a((C31863u) c32062he3, enumC32036gf2, false, (C32049gs) null);
            if (z11) {
            }
            messageObtain = Message.obtain();
            messageObtain.what = 19;
            int iOrdinal2 = enumC31864v.ordinal();
            messageObtain.obj = str;
            messageObtain.arg1 = iOrdinal2;
            if (map != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("third_sync_reason", map.get("third_sync_reason"));
                messageObtain.setData(bundle2);
            }
            this.f121871a.sendMessageDelayed(messageObtain, 5000L);
        }
    }

    /* renamed from: a */
    public final <T extends InterfaceC32074hq<T, ?>> void m128539a(T t11, EnumC32036gf enumC32036gf, C32049gs c32049gs) {
        m128541a((C31863u) t11, enumC32036gf, !enumC32036gf.equals(EnumC32036gf.Registration), c32049gs);
    }

    /* renamed from: a */
    public final <T extends InterfaceC32074hq<T, ?>> void m128542a(T t11, EnumC32036gf enumC32036gf, boolean z11, C32049gs c32049gs, boolean z12) {
        m128543a(t11, enumC32036gf, z11, true, c32049gs, z12);
    }

    /* renamed from: a */
    public final <T extends InterfaceC32074hq<T, ?>> void m128541a(T t11, EnumC32036gf enumC32036gf, boolean z11, C32049gs c32049gs) {
        m128543a(t11, enumC32036gf, z11, true, c32049gs, true);
    }

    /* renamed from: a */
    public final <T extends InterfaceC32074hq<T, ?>> void m128543a(T t11, EnumC32036gf enumC32036gf, boolean z11, boolean z12, C32049gs c32049gs, boolean z13) {
        m128544a(t11, enumC32036gf, z11, z12, c32049gs, z13, this.f121869a.getPackageName(), C31844b.m128356a(this.f121869a).m128360a());
    }

    /* renamed from: a */
    public final <T extends InterfaceC32074hq<T, ?>> void m128544a(T t11, EnumC32036gf enumC32036gf, boolean z11, boolean z12, C32049gs c32049gs, boolean z13, String str, String str2) {
        m128545a(t11, enumC32036gf, z11, z12, c32049gs, z13, str, str2, true);
    }

    /* renamed from: a */
    public final <T extends InterfaceC32074hq<T, ?>> void m128545a(T t11, EnumC32036gf enumC32036gf, boolean z11, boolean z12, C32049gs c32049gs, boolean z13, String str, String str2, boolean z14) {
        m128546a(t11, enumC32036gf, z11, z12, c32049gs, z13, str, str2, z14, true);
    }

    /* renamed from: a */
    public final <T extends InterfaceC32074hq<T, ?>> void m128546a(T t11, EnumC32036gf enumC32036gf, boolean z11, boolean z12, C32049gs c32049gs, boolean z13, String str, String str2, boolean z14, boolean z15) {
        C32059hb c32059hbM128480b;
        if (z15 && !C31844b.m128356a(this.f121869a).m128376c()) {
            if (z12) {
                m128540a((C31863u) t11, enumC32036gf, z11);
                return;
            } else {
                AbstractC31818b.m128227a("drop the message before initialization.");
                return;
            }
        }
        if (z14) {
            c32059hbM128480b = C31860r.m128476a(this.f121869a, t11, enumC32036gf, z11, str, str2);
        } else {
            c32059hbM128480b = C31860r.m128480b(this.f121869a, t11, enumC32036gf, z11, str, str2);
        }
        if (c32049gs != null) {
            c32059hbM128480b.m130147a(c32049gs);
        }
        byte[] bArrM130448a = C32073hp.m130448a(c32059hbM128480b);
        if (bArrM130448a == null) {
            AbstractC31818b.m128227a("send message fail, because msgBytes is null.");
            return;
        }
        C31941cs.m129063a(this.f121869a.getPackageName(), this.f121869a, t11, enumC32036gf, bArrM130448a.length);
        Intent intentM128503a = m128503a();
        intentM128503a.setAction("com.xiaomi.mipush.SEND_MESSAGE");
        intentM128503a.putExtra("mipush_payload", bArrM130448a);
        intentM128503a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", z13);
        m128519c(intentM128503a);
    }

    /* renamed from: a */
    public final void m128536a(C32040gj c32040gj) {
        Intent intentM128503a = m128503a();
        byte[] bArrM130448a = C32073hp.m130448a(c32040gj);
        if (bArrM130448a == null) {
            AbstractC31818b.m128227a("send TinyData failed, because tinyDataBytes is null.");
            return;
        }
        intentM128503a.setAction("com.xiaomi.mipush.SEND_TINYDATA");
        intentM128503a.putExtra("mipush_payload", bArrM130448a);
        m128516b(intentM128503a);
    }

    /* renamed from: a */
    private Intent m128503a() {
        if (m128551a() && !"com.xiaomi.xmsf".equals(this.f121869a.getPackageName())) {
            return m128521d();
        }
        return m128524e();
    }

    /* renamed from: a */
    private String m128510a() {
        String str = this.f121877b;
        if (str != null) {
            return str;
        }
        try {
            if (this.f121869a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106) {
                this.f121877b = "com.xiaomi.push.service.XMPushService";
                return "com.xiaomi.push.service.XMPushService";
            }
        } catch (Exception unused) {
        }
        this.f121877b = "com.xiaomi.xmsf.push.service.XMPushService";
        return "com.xiaomi.xmsf.push.service.XMPushService";
    }

    /* renamed from: a */
    public boolean m128551a() {
        return this.f121876a && 1 == C31844b.m128356a(this.f121869a).m128358a();
    }

    /* renamed from: a */
    public <T extends InterfaceC32074hq<T, ?>> void m128540a(T t11, EnumC32036gf enumC32036gf, boolean z11) {
        a aVar = new a();
        aVar.f121885a = t11;
        aVar.f121884a = enumC32036gf;
        aVar.f121886a = z11;
        ArrayList<a> arrayList = f121866a;
        synchronized (arrayList) {
            try {
                arrayList.add(aVar);
                if (arrayList.size() > 10) {
                    arrayList.remove(0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m128531a(int i11) {
        m128532a(i11, 0);
    }

    /* renamed from: a */
    public void m128532a(int i11, int i12) {
        Intent intentM128503a = m128503a();
        intentM128503a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM128503a.putExtra(AbstractC32160an.f124009F, this.f121869a.getPackageName());
        intentM128503a.putExtra(AbstractC32160an.f124010G, i11);
        intentM128503a.putExtra(AbstractC32160an.f124011H, i12);
        m128519c(intentM128503a);
    }

    /* renamed from: a */
    public void m128548a(String str, String str2) {
        Intent intentM128503a = m128503a();
        intentM128503a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM128503a.putExtra(AbstractC32160an.f124009F, this.f121869a.getPackageName());
        intentM128503a.putExtra(AbstractC32160an.f124015L, str);
        intentM128503a.putExtra(AbstractC32160an.f124016M, str2);
        m128519c(intentM128503a);
    }

    /* renamed from: a */
    public void m128535a(Intent intent) {
        intent.fillIn(m128503a(), 24);
        m128519c(intent);
    }

    /* renamed from: a */
    private Message m128504a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    /* renamed from: a */
    public boolean m128552a(int i11) {
        if (!C31844b.m128356a(this.f121869a).m128374b()) {
            return false;
        }
        m128518c(i11);
        C32062he c32062he = new C32062he();
        c32062he.m130182a(C32156aj.m130823a());
        c32062he.m130195b(C31844b.m128356a(this.f121869a).m128360a());
        c32062he.m130203d(this.f121869a.getPackageName());
        c32062he.m130199c(EnumC32046gp.ClientABTest.f123192a);
        HashMap map = new HashMap();
        c32062he.f123457a = map;
        map.put("boot_mode", i11 + "");
        m128507a(this.f121869a).m128541a((C31863u) c32062he, EnumC32036gf.Notification, false, (C32049gs) null);
        return true;
    }
}

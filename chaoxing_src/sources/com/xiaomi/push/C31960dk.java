package com.xiaomi.push;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.service.C32154ah;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.dk */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31960dk {

    /* renamed from: a */
    private static volatile C31960dk f122313a;

    /* renamed from: a */
    private Context f122314a;

    /* renamed from: a */
    private a f122315a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.dk$a */
    public interface a {
        /* renamed from: a */
        void m129177a();
    }

    /* renamed from: a */
    public static C31960dk m129171a(Context context) {
        if (f122313a == null) {
            synchronized (C31960dk.class) {
                try {
                    if (f122313a == null) {
                        f122313a = new C31960dk(context);
                    }
                } finally {
                }
            }
        }
        return f122313a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m129175b() {
        a aVar;
        C31873ae c31873aeM128579a = C31873ae.m128579a(this.f122314a);
        C32154ah c32154ahM130805a = C32154ah.m130805a(this.f122314a);
        SharedPreferences sharedPreferences = this.f122314a.getSharedPreferences("mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = sharedPreferences.getLong("first_try_ts", jCurrentTimeMillis);
        if (j11 == jCurrentTimeMillis) {
            sharedPreferences.edit().putLong("first_try_ts", jCurrentTimeMillis).commit();
        }
        if (Math.abs(jCurrentTimeMillis - j11) < 172800000) {
            return;
        }
        m129173a(c32154ahM130805a, c31873aeM128579a, false);
        if (c32154ahM130805a.m130817a(EnumC32041gk.StorageCollectionSwitch.m129895a(), true)) {
            int iM129170a = m129170a(c32154ahM130805a.m130809a(EnumC32041gk.StorageCollectionFrequency.m129895a(), 86400));
            c31873aeM128579a.m128588a(new C31962dm(this.f122314a, iM129170a), iM129170a, 0);
        }
        if (C32097j.m130562a(this.f122314a) && (aVar = this.f122315a) != null) {
            aVar.m129177a();
        }
        if (c32154ahM130805a.m130817a(EnumC32041gk.ActivityTSSwitch.m129895a(), false)) {
            m129174a();
        }
        m129173a(c32154ahM130805a, c31873aeM128579a, true);
    }

    private C31960dk(Context context) {
        this.f122314a = context;
    }

    /* renamed from: a */
    public void m129176a() {
        C31873ae.m128579a(this.f122314a).m128584a(new Runnable() { // from class: com.xiaomi.push.dk.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C31960dk.this.m129175b();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    private void m129173a(C32154ah c32154ah, C31873ae c31873ae, boolean z11) {
        if (c32154ah.m130817a(EnumC32041gk.UploadSwitch.m129895a(), true)) {
            C31963dn c31963dn = new C31963dn(this.f122314a);
            if (z11) {
                c31873ae.m128587a((C31873ae.a) c31963dn, m129170a(c32154ah.m130809a(EnumC32041gk.UploadFrequency.m129895a(), 86400)));
            } else {
                c31873ae.m128586a((C31873ae.a) c31963dn);
            }
        }
    }

    /* renamed from: a */
    public static int m129170a(int i11) {
        return Math.max(60, i11);
    }

    /* renamed from: a */
    private boolean m129174a() {
        Application application;
        try {
            Context context = this.f122314a;
            if (context instanceof Application) {
                application = (Application) context;
            } else {
                application = (Application) context.getApplicationContext();
            }
            application.registerActivityLifecycleCallbacks(new C31954de(this.f122314a, String.valueOf(System.currentTimeMillis() / 1000)));
            return true;
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
            return false;
        }
    }
}

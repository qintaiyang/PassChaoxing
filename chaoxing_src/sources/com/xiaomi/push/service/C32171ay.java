package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.C31870ab;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C31889au;
import com.xiaomi.push.C32103p;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.ay */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C32171ay implements InterfaceC32147aa {

    /* renamed from: a */
    private static volatile C32171ay f124083a;

    /* renamed from: a */
    private long f124084a;

    /* renamed from: a */
    Context f124085a;

    /* renamed from: a */
    private SharedPreferences f124086a;

    /* renamed from: a */
    private volatile boolean f124088a = false;

    /* renamed from: a */
    private ConcurrentHashMap<String, a> f124087a = new ConcurrentHashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.push.service.ay$a */
    public static abstract class a implements Runnable {

        /* renamed from: a */
        long f124090a;

        /* renamed from: a */
        String f124091a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        public abstract void mo130920a(C32171ay c32171ay);

        public a(String str, long j11) {
            this.f124091a = str;
            this.f124090a = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C32171ay.f124083a != null) {
                Context context = C32171ay.f124083a.f124085a;
                if (!C31889au.m128683c(context)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (System.currentTimeMillis() - C32171ay.f124083a.f124086a.getLong(":ts-" + this.f124091a, 0L) > this.f124090a || C31870ab.m128573a(context)) {
                    C32103p.m130592a(C32171ay.f124083a.f124086a.edit().putLong(":ts-" + this.f124091a, System.currentTimeMillis()));
                    mo130920a(C32171ay.f124083a);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private C32171ay(Context context) {
        this.f124085a = context.getApplicationContext();
        this.f124086a = context.getSharedPreferences("sync", 0);
    }

    /* renamed from: a */
    public static C32171ay m130914a(Context context) {
        if (f124083a == null) {
            synchronized (C32171ay.class) {
                try {
                    if (f124083a == null) {
                        f124083a = new C32171ay(context);
                    }
                } finally {
                }
            }
        }
        return f124083a;
    }

    @Override // com.xiaomi.push.service.InterfaceC32147aa
    /* renamed from: a */
    public void mo130704a() {
        if (this.f124088a) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f124084a < 3600000) {
            return;
        }
        this.f124084a = jCurrentTimeMillis;
        this.f124088a = true;
        C31873ae.m128579a(this.f124085a).m128585a(new Runnable() { // from class: com.xiaomi.push.service.ay.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Iterator it = C32171ay.this.f124087a.values().iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).run();
                    }
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("Sync job exception :" + e11.getMessage());
                }
                C32171ay.this.f124088a = false;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, (int) (Math.random() * 10.0d));
    }

    /* renamed from: a */
    public String m130917a(String str, String str2) {
        return this.f124086a.getString(str + Constants.COLON_SEPARATOR + str2, "");
    }

    /* renamed from: a */
    public void m130919a(String str, String str2, String str3) {
        C32103p.m130592a(f124083a.f124086a.edit().putString(str + Constants.COLON_SEPARATOR + str2, str3));
    }

    /* renamed from: a */
    public void m130918a(a aVar) {
        if (this.f124087a.putIfAbsent(aVar.f124091a, aVar) == null) {
            C31873ae.m128579a(this.f124085a).m128585a(aVar, ((int) (Math.random() * 30.0d)) + 10);
        }
    }
}

package com.baidu.mshield.p148x6.p152e;

import android.content.Context;
import com.baidu.mshield.p122b.p123a.C4505d;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.mshield.p148x6.p153f.HandlerThreadC4596c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4591f {

    /* renamed from: a */
    public static volatile C4591f f12772a;

    /* renamed from: b */
    public final Context f12773b;

    /* renamed from: c */
    public final Runnable f12774c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.x6.e.f$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C4591f c4591f = C4591f.this;
                c4591f.m12634a(c4591f.f12773b);
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static C4591f m12632b(Context context) {
        if (f12772a == null) {
            synchronized (C4591f.class) {
                try {
                    if (f12772a == null) {
                        f12772a = new C4591f(context);
                    }
                } finally {
                }
            }
        }
        return f12772a;
    }

    public C4591f(Context context) {
        this.f12773b = context;
    }

    /* renamed from: a */
    public synchronized void m12633a(long j9) {
        try {
            C4510a.m12008a("startCheckDelayTime=" + j9);
            HandlerThreadC4596c.m12663b().postDelayed(this.f12774c, j9);
        } finally {
        }
    }

    /* renamed from: a */
    public final void m12634a(Context context) {
        try {
            if (C4505d.m11989b(context)) {
                C4510a.m12008a(" doDelayWork ");
                C4580b c4580b = new C4580b(context);
                if (!C4599f.m12687c().equals(c4580b.m12509c())) {
                    C4593h.m12640a(context).m12644a(1, true);
                }
                if (c4580b.m12550n() || C4593h.f12778b) {
                    return;
                }
                C4593h.m12640a(context).m12642a(4);
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }
}

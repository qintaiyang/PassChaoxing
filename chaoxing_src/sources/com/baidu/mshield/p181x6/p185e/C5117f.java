package com.baidu.mshield.p181x6.p185e;

import android.content.Context;
import com.baidu.mshield.p155b.p156a.C5031d;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.mshield.p181x6.p186f.HandlerThreadC5122c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5117f {

    /* renamed from: a */
    public static volatile C5117f f14499a;

    /* renamed from: b */
    public final Context f14500b;

    /* renamed from: c */
    public final Runnable f14501c = new a();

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
                C5117f c5117f = C5117f.this;
                c5117f.m15915a(c5117f.f14500b);
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static C5117f m15913b(Context context) {
        if (f14499a == null) {
            synchronized (C5117f.class) {
                try {
                    if (f14499a == null) {
                        f14499a = new C5117f(context);
                    }
                } finally {
                }
            }
        }
        return f14499a;
    }

    public C5117f(Context context) {
        this.f14500b = context;
    }

    /* renamed from: a */
    public synchronized void m15914a(long j11) {
        try {
            C5036a.m15289a("startCheckDelayTime=" + j11);
            HandlerThreadC5122c.m15944b().postDelayed(this.f14501c, j11);
        } finally {
        }
    }

    /* renamed from: a */
    public final void m15915a(Context context) {
        try {
            if (C5031d.m15270b(context)) {
                C5036a.m15289a(" doDelayWork ");
                C5106b c5106b = new C5106b(context);
                if (!C5125f.m15968c().equals(c5106b.m15790c())) {
                    C5119h.m15921a(context).m15925a(1, true);
                }
                if (c5106b.m15831n() || C5119h.f14505b) {
                    return;
                }
                C5119h.m15921a(context).m15923a(4);
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }
}

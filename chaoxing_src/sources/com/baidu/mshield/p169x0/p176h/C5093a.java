package com.baidu.mshield.p169x0.p176h;

import android.content.Context;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.baidu.mshield.p169x0.p171d.p172h.AbstractC5086b;
import com.baidu.mshield.p169x0.p171d.p172h.C5088d;
import com.baidu.mshield.p181x6.EngineImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.h.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5093a {

    /* renamed from: a */
    public static volatile long f14428a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.h.a$a */
    public class a extends AbstractC5086b {

        /* renamed from: b */
        public final /* synthetic */ int f14429b;

        /* renamed from: c */
        public final /* synthetic */ long f14430c;

        /* renamed from: d */
        public final /* synthetic */ Context f14431d;

        /* renamed from: e */
        public final /* synthetic */ int f14432e;

        public a(C5093a c5093a, int i11, long j11, Context context, int i12) {
            this.f14429b = i11;
            this.f14430c = j11;
            this.f14431d = context;
            this.f14432e = i12;
        }

        @Override // com.baidu.mshield.p169x0.p171d.p172h.AbstractC5086b
        /* renamed from: a */
        public void mo15562a() {
            try {
                if (this.f14429b != 1) {
                    EngineImpl.getInstance(this.f14431d).uccs(this.f14432e, this.f14429b);
                    return;
                }
                synchronized (C5093a.class) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (C5093a.f14428a == 0 || jCurrentTimeMillis - C5093a.f14428a >= this.f14430c) {
                            long unused = C5093a.f14428a = jCurrentTimeMillis;
                            EngineImpl.getInstance(this.f14431d).uccs(this.f14432e, this.f14429b);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C5081d.m15594a(th3);
            }
        }
    }

    /* renamed from: a */
    public void m15670a(Context context, int i11, int i12, long j11) {
        C5088d.m15641b().m15643a(new a(this, i12, j11, context, i11));
    }
}

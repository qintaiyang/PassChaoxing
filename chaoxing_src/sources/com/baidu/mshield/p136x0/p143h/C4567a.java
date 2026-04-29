package com.baidu.mshield.p136x0.p143h;

import android.content.Context;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.baidu.mshield.p136x0.p138d.p139h.AbstractC4560b;
import com.baidu.mshield.p136x0.p138d.p139h.C4562d;
import com.baidu.mshield.p148x6.EngineImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.h.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4567a {

    /* renamed from: a */
    public static volatile long f12701a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.h.a$a */
    public class a extends AbstractC4560b {

        /* renamed from: b */
        public final /* synthetic */ int f12702b;

        /* renamed from: c */
        public final /* synthetic */ long f12703c;

        /* renamed from: d */
        public final /* synthetic */ Context f12704d;

        /* renamed from: e */
        public final /* synthetic */ int f12705e;

        public a(C4567a c4567a, int i9, long j9, Context context, int i10) {
            this.f12702b = i9;
            this.f12703c = j9;
            this.f12704d = context;
            this.f12705e = i10;
        }

        @Override // com.baidu.mshield.p136x0.p138d.p139h.AbstractC4560b
        /* renamed from: a */
        public void mo12281a() {
            try {
                if (this.f12702b != 1) {
                    EngineImpl.getInstance(this.f12704d).uccs(this.f12705e, this.f12702b);
                    return;
                }
                synchronized (C4567a.class) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (C4567a.f12701a == 0 || jCurrentTimeMillis - C4567a.f12701a >= this.f12703c) {
                            long unused = C4567a.f12701a = jCurrentTimeMillis;
                            EngineImpl.getInstance(this.f12704d).uccs(this.f12705e, this.f12702b);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                C4555d.m12313a(th2);
            }
        }
    }

    /* renamed from: a */
    public void m12389a(Context context, int i9, int i10, long j9) {
        C4562d.m12360b().m12362a(new a(this, i10, j9, context, i9));
    }
}

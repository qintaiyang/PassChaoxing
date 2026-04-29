package com.networkbench.agent.impl.p377b;

import android.os.Handler;
import android.os.HandlerThread;
import com.networkbench.agent.impl.data.type.C29297f;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.p430b.C29688c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29134d {

    /* renamed from: c */
    private static final int f109883c = 5;

    /* renamed from: d */
    private static InterfaceC29242e f109884d = C29243f.m117462a();

    /* renamed from: a */
    private final Handler f109885a;

    /* renamed from: b */
    private final long f109886b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.b.d$a */
    public class a implements Runnable {

        /* renamed from: b */
        private long f109888b;

        public a(long j11) {
            this.f109888b = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C29297f.f110663a.m117913a() != C29297f.a.BACKGROUND.m117920a()) {
                    C29688c.m119730a().m119733a(new RunnableC29145o(new C29141k(this.f109888b)));
                }
            } catch (C29693d e11) {
                C29134d.f109884d.mo117454a("warning the blockinfo:" + e11.getMessage());
            } catch (Throwable th2) {
                C29134d.f109884d.mo117455a("error notifyBlockEvent", th2);
            }
        }
    }

    /* renamed from: a */
    public void m116959a(long j11) {
        try {
            if (this.f109885a != null) {
                m116958a();
                Thread thread = this.f109885a.getLooper().getThread();
                if (thread == null || thread.isInterrupted()) {
                    return;
                }
                this.f109885a.postDelayed(new a(j11), this.f109886b);
            }
        } catch (Throwable th2) {
            C29245h.m117478e("BlockProbe setUp error : " + th2.getMessage());
        }
    }

    /* renamed from: c */
    private long m116957c() {
        return this.f109886b / 5;
    }

    public C29134d(HandlerThread handlerThread, long j11) {
        this.f109885a = new Handler(handlerThread.getLooper());
        this.f109886b = j11;
    }

    /* renamed from: a */
    public void m116958a() {
        Handler handler = this.f109885a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}

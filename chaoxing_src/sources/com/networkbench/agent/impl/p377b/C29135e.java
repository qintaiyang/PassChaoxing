package com.networkbench.agent.impl.p377b;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29135e {

    /* renamed from: a */
    private static C29135e f109889a;

    /* renamed from: c */
    private static InterfaceC29242e f109890c = C29243f.m117462a();

    /* renamed from: b */
    private boolean f109891b = true;

    /* renamed from: f */
    private long f109894f = 0;

    /* renamed from: d */
    private a f109892d = new a();

    /* renamed from: e */
    private InterfaceC29136f f109893e = new C29133c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(api = 16)
    /* renamed from: com.networkbench.agent.impl.b.e$a */
    public class a implements Choreographer.FrameCallback {
        private a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j11) {
            try {
                try {
                    if (C29705p.f112228q == 0) {
                        if (C29135e.this.f109894f > 0) {
                            C29135e.this.f109893e.mo116953a(System.currentTimeMillis());
                        }
                        C29135e.this.f109894f = j11;
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable th2) {
                try {
                    C29135e.f109890c.mo117460d("error happened in doFrame:" + th2.getMessage());
                    Choreographer.getInstance().postFrameCallback(this);
                } finally {
                    try {
                        Choreographer.getInstance().postFrameCallback(this);
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    /* renamed from: i */
    private void m116969i() {
        this.f109891b = false;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.networkbench.agent.impl.b.e.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Choreographer.getInstance().removeFrameCallback(C29135e.this.f109892d);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* renamed from: b */
    public static C29135e m116964b() {
        if (f109889a == null) {
            synchronized (C29135e.class) {
                try {
                    if (f109889a == null) {
                        f109889a = new C29135e();
                    }
                } finally {
                }
            }
        }
        return f109889a;
    }

    /* renamed from: c */
    public static boolean m116966c() {
        return f109889a == null;
    }

    /* renamed from: h */
    private void m116968h() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.networkbench.agent.impl.b.e.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C29135e.this.f109891b = true;
                    Choreographer.getInstance().postFrameCallback(C29135e.this.f109892d);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* renamed from: d */
    public void m116971d() {
        try {
            InterfaceC29136f interfaceC29136f = this.f109893e;
            if (interfaceC29136f != null) {
                interfaceC29136f.mo116955c();
            }
        } catch (Throwable unused) {
        }
    }

    private C29135e() {
    }

    /* renamed from: e */
    public void m116972e() {
        try {
            if (C29705p.m119822v().m119848Z()) {
                m116968h();
            }
        } catch (Throwable th2) {
            f109890c.mo117460d("error happened in start:" + th2.getMessage());
        }
    }

    /* renamed from: f */
    public void m116973f() {
        try {
            if (C29705p.m119822v().m119848Z()) {
                this.f109894f = 0L;
                m116969i();
            }
        } catch (Throwable th2) {
            f109890c.mo117460d("error happened in stop:" + th2.getMessage());
        }
    }

    /* renamed from: a */
    public boolean m116970a() {
        return this.f109891b;
    }
}

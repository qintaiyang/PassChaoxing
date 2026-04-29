package com.networkbench.agent.impl.p377b;

import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import android.util.Printer;
import com.networkbench.agent.impl.p377b.p378a.C29130a;
import com.networkbench.agent.impl.p377b.p378a.C29131b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29715z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29137g implements MessageQueue.IdleHandler {

    /* renamed from: a */
    private static final C29137g f109898a = new C29137g();

    /* renamed from: b */
    private static final InterfaceC29242e f109899b = C29243f.m117462a();

    /* renamed from: c */
    private static C29130a f109900c = null;

    /* renamed from: d */
    private static final Set<a> f109901d = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: e */
    private static Printer f109902e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.b.g$a */
    public static abstract class a {

        /* renamed from: a */
        boolean f109906a = false;

        /* renamed from: c */
        public boolean mo116949c() {
            return false;
        }

        /* renamed from: d */
        public void mo116950d() {
            this.f109906a = true;
        }

        /* renamed from: e */
        public void mo116951e() {
            this.f109906a = false;
        }
    }

    /* renamed from: b */
    private static void m116979b() {
        try {
            final Printer printer = (Printer) C29715z.m120090a(Looper.getMainLooper(), "mLogging");
            Printer printer2 = f109902e;
            if (printer != printer2 || printer2 == null) {
                if (printer2 != null) {
                    f109899b.mo117461e("maybe looper printer was replace other!");
                }
                Looper mainLooper = Looper.getMainLooper();
                Printer printer3 = new Printer() { // from class: com.networkbench.agent.impl.b.g.1

                    /* renamed from: a */
                    boolean f109903a = false;

                    /* renamed from: b */
                    boolean f109904b = false;

                    @Override // android.util.Printer
                    public void println(String str) {
                        try {
                            if (printer != null && C29137g.m116978a(3)) {
                                C29137g.f109899b.mo117454a("isNetworkbenchPrintlnCrycle(3) return true");
                                return;
                            }
                            Printer printer4 = printer;
                            if (printer4 != null) {
                                printer4.println(str);
                            }
                            boolean z11 = true;
                            if (!this.f109903a) {
                                boolean z12 = str.charAt(0) == '>' || str.charAt(0) == '<';
                                this.f109904b = z12;
                                this.f109903a = true;
                                if (!z12) {
                                    C29137g.f109899b.mo117461e("Printer is inValid! x:" + str);
                                }
                            }
                            if (this.f109904b) {
                                if (str.charAt(0) != '>') {
                                    z11 = false;
                                }
                                C29137g.m116977a(z11);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                };
                f109902e = printer3;
                mainLooper.setMessageLogging(printer3);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static boolean m116978a(int i11) {
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace == null || stackTrace.length <= i11 || !stackTrace[i11].getClassName().contains("networkbench") || !stackTrace[i11].getMethodName().equals("println")) {
                return false;
            }
            f109899b.mo117454a("isNetworkbenchPrintlnCrycle cycle stackElement:" + stackTrace[i11]);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private C29137g() {
        m116979b();
        if (Build.VERSION.SDK_INT >= 23) {
            Looper.getMainLooper().getQueue().addIdleHandler(this);
            return;
        }
        try {
            ((MessageQueue) C29715z.m120090a(Looper.getMainLooper(), "mQueue")).addIdleHandler(this);
        } catch (Exception e11) {
            f109899b.mo117461e("LooperMonitor get mQueue failed e:" + e11.getMessage());
        }
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        m116979b();
        return true;
    }

    /* renamed from: b */
    public static void m116980b(a aVar) {
        Set<a> set = f109901d;
        synchronized (set) {
            try {
                set.remove(aVar);
                C29130a c29130a = f109900c;
                if (c29130a != null) {
                    c29130a.m116944b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m116977a(boolean z11) {
        for (a aVar : f109901d) {
            if (aVar.mo116949c()) {
                if (z11) {
                    if (!aVar.f109906a) {
                        aVar.mo116950d();
                    }
                } else if (aVar.f109906a) {
                    aVar.mo116951e();
                }
            } else if (!z11 && aVar.f109906a) {
                aVar.mo116951e();
            }
        }
    }

    /* renamed from: a */
    public static void m116976a(a aVar) {
        Set<a> set = f109901d;
        synchronized (set) {
            if (!set.contains(aVar)) {
                set.add(aVar);
            }
            try {
                f109900c = new C29130a(C29705p.m119822v().m119866aC(), Looper.getMainLooper().getThread());
            } catch (Exception unused) {
                f109900c = null;
            }
            C29130a c29130a = f109900c;
            if (c29130a != null) {
                c29130a.m116943a();
            }
        }
    }

    /* renamed from: a */
    public static List<C29131b> m116975a(long j11, long j12) {
        C29130a c29130a = f109900c;
        if (c29130a != null) {
            return c29130a.m116942a(j11, j12);
        }
        return new ArrayList();
    }
}

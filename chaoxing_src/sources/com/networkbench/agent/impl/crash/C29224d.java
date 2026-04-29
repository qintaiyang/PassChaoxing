package com.networkbench.agent.impl.crash;

import android.os.Process;
import com.networkbench.agent.impl.background.NBSApplicationStateMonitor;
import com.networkbench.agent.impl.harvest.p408b.C29430b;
import com.networkbench.agent.impl.p377b.C29132b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29682ag;
import java.lang.Thread;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29224d {

    /* renamed from: a */
    public static ConcurrentLinkedQueue<InterfaceC29226f> f110239a = new ConcurrentLinkedQueue<>();

    /* renamed from: c */
    private static Thread.UncaughtExceptionHandler f110241c = null;

    /* renamed from: d */
    private static final InterfaceC29242e f110242d = C29243f.m117462a();

    /* renamed from: b */
    public static volatile boolean f110240b = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.crash.d$a */
    public static class a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a */
        private static a f110243a = new a();

        /* renamed from: a */
        public static a m117353a() {
            return f110243a;
        }

        /* renamed from: a */
        private void m117354a(Thread thread, Throwable th2) {
            if (C29224d.f110241c != null) {
                C29224d.f110242d.mo117461e("execute user UncaughtExceptionHandler,handler class is " + C29224d.f110241c.getClass().getName());
                C29224d.f110241c.uncaughtException(thread, th2);
            }
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th2) {
            if (C29224d.f110240b) {
                C29224d.f110242d.mo117461e("crash is reporting,stop report new crash");
                return;
            }
            try {
                if (!m117355b()) {
                    C29224d.f110242d.mo117454a("init failed ,set feature 0");
                    C29682ag.m119621b(0);
                }
            } catch (Throwable unused) {
                C29224d.f110242d.mo117461e("process error");
            }
            try {
                if (!C29430b.m118455a().m118468h()) {
                    m117354a(thread, th2);
                    return;
                }
            } catch (Throwable th3) {
                C29224d.f110242d.mo117461e("checkSwitchOfCrash error" + th3.getMessage());
            }
            C29223c.f110219a = C29229i.m117383a();
            C29224d.f110240b = true;
            try {
                C29132b.m116947a().m116948b().mo116955c();
                if (!C29224d.f110239a.isEmpty()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    synchronized (C29224d.f110239a) {
                        try {
                            Iterator<InterfaceC29226f> it = C29224d.f110239a.iterator();
                            while (it.hasNext()) {
                                try {
                                    it.next().notifyCrash(thread, th2, TimeUnit.SECONDS.convert(jCurrentTimeMillis, TimeUnit.MILLISECONDS));
                                } finally {
                                }
                            }
                        } finally {
                        }
                    }
                }
                try {
                    NBSApplicationStateMonitor.getInstance().saveSDKData();
                    Thread.sleep(500L);
                } catch (Throwable th4) {
                    th = th4;
                    C29224d.f110242d.mo117455a("Failed to saving a crash.", th);
                    m117354a(thread, th2);
                }
            } catch (Throwable th5) {
                try {
                    C29224d.f110242d.mo117455a("Failed to process a crash.", th5);
                    try {
                        NBSApplicationStateMonitor.getInstance().saveSDKData();
                        Thread.sleep(500L);
                    } catch (Throwable th6) {
                        th = th6;
                        C29224d.f110242d.mo117455a("Failed to saving a crash.", th);
                        m117354a(thread, th2);
                    }
                } catch (Throwable th7) {
                    try {
                        NBSApplicationStateMonitor.getInstance().saveSDKData();
                        Thread.sleep(500L);
                    } catch (Throwable th8) {
                        C29224d.f110242d.mo117455a("Failed to saving a crash.", th8);
                    }
                    m117354a(thread, th2);
                    throw th7;
                }
            }
            m117354a(thread, th2);
        }

        private a() {
        }

        /* renamed from: b */
        private boolean m117355b() {
            if (C29682ag.m119656g() == 1) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: a */
    public static void m117350a(InterfaceC29226f interfaceC29226f) {
        m117352c();
        if (interfaceC29226f != null) {
            f110239a.add(interfaceC29226f);
        }
    }

    /* renamed from: c */
    private static void m117352c() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null && (defaultUncaughtExceptionHandler instanceof a)) {
            return;
        }
        f110241c = defaultUncaughtExceptionHandler;
        Thread.setDefaultUncaughtExceptionHandler(a.m117353a());
        f110242d.mo117454a("Registered tingyun crash handler");
    }

    /* renamed from: a */
    private static String m117349a(Thread thread) {
        return thread.getClass().getName() + "[name=" + thread.getName() + ", id=" + thread.getId() + ", pid=" + Process.myPid() + "]";
    }
}

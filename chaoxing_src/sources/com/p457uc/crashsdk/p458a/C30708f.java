package com.p457uc.crashsdk.p458a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30708f {

    /* renamed from: a */
    static final /* synthetic */ boolean f117429a = true;

    /* renamed from: b */
    private static volatile HandlerThread f117430b;

    /* renamed from: c */
    private static volatile HandlerThread f117431c;

    /* renamed from: d */
    private static volatile HandlerThread f117432d;

    /* renamed from: e */
    private static Handler f117433e;

    /* renamed from: f */
    private static Handler f117434f;

    /* renamed from: g */
    private static Handler f117435g;

    /* renamed from: h */
    private static Handler f117436h;

    /* renamed from: i */
    private static final HashMap<Object, Object[]> f117437i = new HashMap<>();

    /* renamed from: a */
    public static Handler m124579a(int i11) {
        if (i11 == 0) {
            if (f117430b == null) {
                m124580a();
            }
            return f117433e;
        }
        if (i11 == 1) {
            if (f117431c == null) {
                m124585b();
            }
            return f117434f;
        }
        if (i11 == 2) {
            if (f117435g == null) {
                f117435g = new Handler(Looper.getMainLooper());
            }
            return f117435g;
        }
        if (i11 == 3) {
            if (f117436h == null) {
                m124587c();
            }
            return f117436h;
        }
        throw new RuntimeException("unknown thread type: " + i11);
    }

    /* renamed from: b */
    public static boolean m124586b(Runnable runnable) {
        Object[] objArr;
        if (runnable == null) {
            return false;
        }
        HashMap<Object, Object[]> map = f117437i;
        synchronized (map) {
            objArr = map.get(runnable);
        }
        return objArr != null;
    }

    /* renamed from: c */
    private static synchronized void m124587c() {
        if (f117432d == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKAnrHandler", 0);
            f117432d = handlerThread;
            handlerThread.start();
            f117436h = new Handler(f117432d.getLooper());
        }
    }

    /* renamed from: b */
    private static synchronized void m124585b() {
        if (f117431c == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKNormalHandler", 0);
            f117431c = handlerThread;
            handlerThread.start();
            f117434f = new Handler(f117431c.getLooper());
        }
    }

    /* renamed from: a */
    public static boolean m124584a(int i11, Runnable runnable, long j11) {
        Handler handlerM124579a;
        if (runnable == null || (handlerM124579a = m124579a(i11)) == null) {
            return false;
        }
        RunnableC30707e runnableC30707e = new RunnableC30707e(10, new Object[]{runnable});
        HashMap<Object, Object[]> map = f117437i;
        synchronized (map) {
            map.put(runnable, new Object[]{runnableC30707e, Integer.valueOf(i11)});
        }
        return handlerM124579a.postDelayed(runnableC30707e, j11);
    }

    /* renamed from: a */
    public static void m124581a(int i11, Object[] objArr) {
        if (i11 != 10) {
            if (!f117429a) {
                throw new AssertionError();
            }
            return;
        }
        if (!f117429a && objArr == null) {
            throw new AssertionError();
        }
        Runnable runnable = (Runnable) objArr[0];
        HashMap<Object, Object[]> map = f117437i;
        synchronized (map) {
            try {
                if (map.get(runnable) != null) {
                    map.remove(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        runnable.run();
    }

    /* renamed from: a */
    public static boolean m124583a(int i11, Runnable runnable) {
        return m124584a(i11, runnable, 0L);
    }

    /* renamed from: a */
    public static void m124582a(Runnable runnable) {
        Object[] objArr;
        Handler handler;
        if (runnable == null) {
            return;
        }
        HashMap<Object, Object[]> map = f117437i;
        synchronized (map) {
            objArr = map.get(runnable);
        }
        if (objArr == null) {
            return;
        }
        int iIntValue = ((Integer) objArr[1]).intValue();
        if (iIntValue == 0) {
            handler = f117433e;
        } else if (iIntValue != 1) {
            handler = iIntValue != 2 ? null : f117435g;
        } else {
            handler = f117434f;
        }
        if (handler != null) {
            handler.removeCallbacks((Runnable) objArr[0]);
        }
        synchronized (map) {
            try {
                if (map.get(runnable) != null) {
                    map.remove(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private static synchronized void m124580a() {
        if (f117430b == null) {
            HandlerThread handlerThread = new HandlerThread("CrashSDKBkgdHandler", 10);
            f117430b = handlerThread;
            handlerThread.start();
            f117433e = new Handler(f117430b.getLooper());
        }
    }
}

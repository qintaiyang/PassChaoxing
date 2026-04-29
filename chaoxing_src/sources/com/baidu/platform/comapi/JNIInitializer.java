package com.baidu.platform.comapi;

import android.app.Application;
import android.content.Context;
import com.baidu.p201vi.VIContext;
import com.baidu.platform.comapi.resource.C5230b;
import com.baidu.platform.comapi.resource.ResourceList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JNIInitializer {

    /* renamed from: d */
    private static Context f14588d;

    /* renamed from: e */
    private static C5140a f14589e;

    /* renamed from: g */
    private static boolean f14591g;

    /* renamed from: h */
    private static boolean f14592h;

    /* renamed from: i */
    private static boolean f14593i;

    /* renamed from: j */
    private static boolean f14594j;

    /* renamed from: a */
    private static final AtomicBoolean f14585a = new AtomicBoolean(false);

    /* renamed from: b */
    private static final AtomicBoolean f14586b = new AtomicBoolean(false);

    /* renamed from: c */
    private static final AtomicBoolean f14587c = new AtomicBoolean(false);

    /* renamed from: f */
    private static final CountDownLatch f14590f = new CountDownLatch(1);

    public static void attach(Application application, boolean z11, boolean z12, boolean z13, boolean z14) {
        if (application == null) {
            throw new RuntimeException("BDMapSDKException: Application Context is null");
        }
        f14591g = z11;
        f14592h = z12;
        f14593i = z13;
        f14594j = z14;
        if (f14588d == null) {
            f14588d = application;
        }
        VIContext.init(application);
    }

    public static void destroy() {
        f14589e.m16031a();
        f14585a.set(false);
    }

    public static Context getCachedContext() {
        return f14588d;
    }

    public static CountDownLatch getResourceDoneLatch() {
        return f14590f;
    }

    public static void initEngine() {
        while (true) {
            AtomicBoolean atomicBoolean = f14585a;
            boolean z11 = atomicBoolean.get();
            if (z11) {
                return;
            }
            if (atomicBoolean.compareAndSet(z11, true)) {
                C5140a c5140a = new C5140a();
                f14589e = c5140a;
                if (!c5140a.m16032a(f14588d)) {
                    throw new RuntimeException("BDMapSDKException: engine init failed");
                }
            }
        }
    }

    public static void initEngineResource(ResourceList resourceList) {
        while (true) {
            AtomicBoolean atomicBoolean = f14587c;
            boolean z11 = atomicBoolean.get();
            if (z11) {
                return;
            }
            if (atomicBoolean.compareAndSet(z11, true)) {
                if (resourceList != null) {
                    try {
                        C5230b.f15218a.m16536a(resourceList);
                    } finally {
                        f14590f.countDown();
                    }
                }
            }
        }
    }

    public static void initLongLink() {
        while (true) {
            AtomicBoolean atomicBoolean = f14586b;
            boolean z11 = atomicBoolean.get();
            if (z11) {
                return;
            }
            if (atomicBoolean.compareAndSet(z11, true)) {
                C5140a c5140a = f14589e;
                if (c5140a == null) {
                    throw new RuntimeException("engine must init first");
                }
                if (!c5140a.m16034b(f14588d)) {
                    throw new RuntimeException("longlink init failed");
                }
            }
        }
    }

    public static boolean isBaseLineRelease() {
        return f14594j;
    }

    public static boolean isDebug() {
        return f14592h;
    }

    public static boolean isInited() {
        return f14585a.get();
    }

    public static boolean isMainProcess() {
        return f14591g;
    }

    public static boolean isResourceInited() {
        return f14587c.get();
    }

    public static boolean isUserTest() {
        return f14593i;
    }
}

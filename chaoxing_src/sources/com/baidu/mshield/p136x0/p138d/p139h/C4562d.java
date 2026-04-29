package com.baidu.mshield.p136x0.p138d.p139h;

import com.baidu.mshield.p136x0.EngineImpl;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.bumptech.glide.load.engine.executor.C4938b;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.h.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4562d {

    /* renamed from: a */
    public static C4562d f12679a = null;

    /* renamed from: b */
    public static int f12680b = Integer.MAX_VALUE;

    /* renamed from: c */
    public static long f12681c = 120;

    /* renamed from: d */
    public ThreadPoolExecutor f12682d;

    /* renamed from: a */
    public void m12362a(InterfaceRunnableC4559a interfaceRunnableC4559a) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            this.f12682d.execute(interfaceRunnableC4559a);
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.d.h.d$a */
    public class a implements FileFilter {
        public a(C4562d c4562d) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            if (Pattern.matches("cpu[0-9]", file.getName())) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: b */
    public static C4562d m12360b() {
        synchronized (C4562d.class) {
            try {
                if (f12679a == null) {
                    f12679a = new C4562d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f12679a;
    }

    /* renamed from: c */
    public void m12363c() {
        try {
            this.f12682d.shutdownNow();
            f12679a = null;
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    public C4562d() {
        int i9;
        int iM12361a = (m12361a() / 2) + 2;
        if (iM12361a > 5) {
            i9 = 5;
        } else {
            i9 = iM12361a;
        }
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i9, f12680b, f12681c, TimeUnit.SECONDS, new PriorityBlockingQueue());
        this.f12682d = threadPoolExecutor;
        threadPoolExecutor.setThreadFactory(new ThreadFactoryC4561c());
    }

    /* renamed from: a */
    public int m12361a() {
        try {
            return new File(C4938b.f14248c).listFiles(new a(this)).length;
        } catch (Throwable unused) {
            return 2;
        }
    }
}

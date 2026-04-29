package com.baidu.mshield.p148x6.p153f.p154m;

import com.baidu.mshield.p148x6.EngineImpl;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.bumptech.glide.load.engine.executor.C4938b;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.m.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4608c {

    /* renamed from: a */
    public static C4608c f12810a = null;

    /* renamed from: b */
    public static int f12811b = Integer.MAX_VALUE;

    /* renamed from: c */
    public static long f12812c = 120;

    /* renamed from: d */
    public ThreadPoolExecutor f12813d;

    /* renamed from: a */
    public void m12717a(InterfaceRunnableC4609d interfaceRunnableC4609d) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            this.f12813d.execute(interfaceRunnableC4609d);
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.f.m.c$a */
    public class a implements FileFilter {
        public a(C4608c c4608c) {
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
    public static C4608c m12715b() {
        synchronized (C4608c.class) {
            try {
                if (f12810a == null) {
                    f12810a = new C4608c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f12810a;
    }

    /* renamed from: c */
    public void m12718c() {
        try {
            this.f12813d.shutdownNow();
            f12810a = null;
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    public C4608c() {
        int i9;
        int iM12716a = (m12716a() / 2) + 2;
        if (iM12716a > 5) {
            i9 = 5;
        } else {
            i9 = iM12716a;
        }
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i9, f12811b, f12812c, TimeUnit.SECONDS, new PriorityBlockingQueue());
        this.f12813d = threadPoolExecutor;
        threadPoolExecutor.setThreadFactory(new ThreadFactoryC4607b());
    }

    /* renamed from: a */
    public int m12716a() {
        try {
            return new File(C4938b.f14248c).listFiles(new a(this)).length;
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return 2;
        }
    }
}

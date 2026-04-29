package com.baidu.mshield.p169x0.p171d.p172h;

import com.baidu.mshield.p169x0.EngineImpl;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.bumptech.glide.load.engine.executor.C5464b;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.h.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5088d {

    /* renamed from: a */
    public static C5088d f14406a = null;

    /* renamed from: b */
    public static int f14407b = Integer.MAX_VALUE;

    /* renamed from: c */
    public static long f14408c = 120;

    /* renamed from: d */
    public ThreadPoolExecutor f14409d;

    /* renamed from: a */
    public void m15643a(InterfaceRunnableC5085a interfaceRunnableC5085a) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            this.f14409d.execute(interfaceRunnableC5085a);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.d.h.d$a */
    public class a implements FileFilter {
        public a(C5088d c5088d) {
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
    public static C5088d m15641b() {
        synchronized (C5088d.class) {
            try {
                if (f14406a == null) {
                    f14406a = new C5088d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f14406a;
    }

    /* renamed from: c */
    public void m15644c() {
        try {
            this.f14409d.shutdownNow();
            f14406a = null;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    public C5088d() {
        int i11;
        int iM15642a = (m15642a() / 2) + 2;
        if (iM15642a > 5) {
            i11 = 5;
        } else {
            i11 = iM15642a;
        }
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i11, f14407b, f14408c, TimeUnit.SECONDS, new PriorityBlockingQueue());
        this.f14409d = threadPoolExecutor;
        threadPoolExecutor.setThreadFactory(new ThreadFactoryC5087c());
    }

    /* renamed from: a */
    public int m15642a() {
        try {
            return new File(C5464b.f15975c).listFiles(new a(this)).length;
        } catch (Throwable unused) {
            return 2;
        }
    }
}

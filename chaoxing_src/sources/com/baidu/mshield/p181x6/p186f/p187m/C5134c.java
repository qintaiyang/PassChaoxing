package com.baidu.mshield.p181x6.p186f.p187m;

import com.baidu.mshield.p181x6.EngineImpl;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.bumptech.glide.load.engine.executor.C5464b;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.m.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5134c {

    /* renamed from: a */
    public static C5134c f14537a = null;

    /* renamed from: b */
    public static int f14538b = Integer.MAX_VALUE;

    /* renamed from: c */
    public static long f14539c = 120;

    /* renamed from: d */
    public ThreadPoolExecutor f14540d;

    /* renamed from: a */
    public void m15998a(InterfaceRunnableC5135d interfaceRunnableC5135d) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            this.f14540d.execute(interfaceRunnableC5135d);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.f.m.c$a */
    public class a implements FileFilter {
        public a(C5134c c5134c) {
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
    public static C5134c m15996b() {
        synchronized (C5134c.class) {
            try {
                if (f14537a == null) {
                    f14537a = new C5134c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f14537a;
    }

    /* renamed from: c */
    public void m15999c() {
        try {
            this.f14540d.shutdownNow();
            f14537a = null;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    public C5134c() {
        int i11;
        int iM15997a = (m15997a() / 2) + 2;
        if (iM15997a > 5) {
            i11 = 5;
        } else {
            i11 = iM15997a;
        }
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i11, f14538b, f14539c, TimeUnit.SECONDS, new PriorityBlockingQueue());
        this.f14540d = threadPoolExecutor;
        threadPoolExecutor.setThreadFactory(new ThreadFactoryC5133b());
    }

    /* renamed from: a */
    public int m15997a() {
        try {
            return new File(C5464b.f15975c).listFiles(new a(this)).length;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return 2;
        }
    }
}

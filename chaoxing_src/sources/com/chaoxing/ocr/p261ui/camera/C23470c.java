package com.chaoxing.ocr.p261ui.camera;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.ocr.ui.camera.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23470c {

    /* renamed from: a */
    public static Timer f86892a = null;

    /* renamed from: b */
    public static final long f86893b = 2000;

    /* renamed from: c */
    public static int f86894c;

    /* renamed from: d */
    public static ExecutorService f86895d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.c$a */
    public class a extends TimerTask {
        final /* synthetic */ Runnable val$runnable;

        public a(Runnable runnable) {
            this.val$runnable = runnable;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.val$runnable.run();
        }
    }

    /* renamed from: a */
    public static void m94228a() {
        Timer timer = f86892a;
        if (timer != null) {
            timer.cancel();
            f86892a = null;
        }
    }

    /* renamed from: b */
    public static Timer m94229b(Runnable runnable) {
        Timer timer = f86892a;
        if (timer != null) {
            return timer;
        }
        f86892a = new Timer();
        f86892a.scheduleAtFixedRate(new a(runnable), 0L, f86893b);
        return f86892a;
    }

    /* renamed from: c */
    public static void m94230c(Runnable runnable) {
        f86895d.execute(runnable);
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f86894c = iAvailableProcessors;
        f86895d = Executors.newFixedThreadPool(iAvailableProcessors);
    }
}

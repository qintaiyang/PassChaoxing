package cn.com.chinatelecom.account.api.p037c;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: cn.com.chinatelecom.account.api.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2724a {

    /* renamed from: b */
    private static Executor f2393b = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    public Handler f2394a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static void m2436a(Runnable runnable) {
        f2393b.execute(runnable);
    }
}

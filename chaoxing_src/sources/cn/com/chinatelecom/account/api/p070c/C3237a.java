package cn.com.chinatelecom.account.api.p070c;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: cn.com.chinatelecom.account.api.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3237a {

    /* renamed from: b */
    private static Executor f4094b = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    public Handler f4095a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static void m5727a(Runnable runnable) {
        f4094b.execute(runnable);
    }
}

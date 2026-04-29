package l00;

import android.os.Handler;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC37289a {
    /* renamed from: a */
    public static final Object m153252a(Handler handler, Object obj, Callable callable) {
        C35645f0.m144276p(handler, "<this>");
        C35645f0.m144276p(callable, "callable");
        try {
            if (C35645f0.m144267g(Thread.currentThread(), handler.getLooper().getThread())) {
                return callable.call();
            }
            FutureTask futureTask = new FutureTask(callable);
            handler.post(futureTask);
            return futureTask.get(C23470c.f86893b, TimeUnit.MILLISECONDS);
        } catch (Exception e11) {
            C37291c.m153266h("Extensions.kt", "Handler.post", e11);
            return obj;
        }
    }

    /* renamed from: b */
    public static final void m153253b(Handler handler, Runnable runnable) {
        C35645f0.m144276p(handler, "<this>");
        C35645f0.m144276p(runnable, "runnable");
        if (C35645f0.m144267g(Thread.currentThread(), handler.getLooper().getThread())) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }
}

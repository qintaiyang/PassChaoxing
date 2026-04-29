package pl.droidsonroids.gif;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.Thread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: pl.droidsonroids.gif.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractRunnableC39106s implements Runnable {
    final C39093e mGifDrawable;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public abstract void doWork();

    public AbstractRunnableC39106s(C39093e c39093e) {
        this.mGifDrawable = c39093e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            if (!this.mGifDrawable.m159169v()) {
                doWork();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th2;
        }
    }
}

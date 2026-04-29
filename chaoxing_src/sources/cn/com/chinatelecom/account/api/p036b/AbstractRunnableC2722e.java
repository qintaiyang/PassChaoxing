package cn.com.chinatelecom.account.api.p036b;

import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

@NBSInstrumented
/* renamed from: cn.com.chinatelecom.account.api.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractRunnableC2722e implements Runnable {
    private static Handler handler = new Handler(Looper.getMainLooper());
    private a timeOutTask;
    private long timeout;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private boolean isCompleted = false;

    @NBSInstrumented
    /* renamed from: cn.com.chinatelecom.account.api.b.e$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private AbstractRunnableC2722e f2392a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(AbstractRunnableC2722e abstractRunnableC2722e) {
            this.f2392a = abstractRunnableC2722e;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractRunnableC2722e abstractRunnableC2722e = this.f2392a;
            if (abstractRunnableC2722e != null) {
                abstractRunnableC2722e.timeout();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public AbstractRunnableC2722e() {
    }

    public abstract void runTask();

    public AbstractRunnableC2722e(long j9) {
        this.timeout = j9;
    }

    private void checkTimeOut() {
        a aVar = new a(this);
        this.timeOutTask = aVar;
        handler.postDelayed(aVar, this.timeout);
    }

    public boolean isCompleted() {
        return this.isCompleted;
    }

    public void removeTimeoutTask() {
        try {
            a aVar = this.timeOutTask;
            if (aVar != null) {
                handler.removeCallbacks(aVar);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setCompleted(boolean z9) {
        this.isCompleted = z9;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.timeout > 0) {
            checkTimeOut();
        }
        runTask();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public void timeout() {
    }
}

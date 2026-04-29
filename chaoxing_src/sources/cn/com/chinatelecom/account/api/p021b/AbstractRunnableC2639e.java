package cn.com.chinatelecom.account.api.p021b;

import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

@NBSInstrumented
/* renamed from: cn.com.chinatelecom.account.api.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractRunnableC2639e implements Runnable {
    private static Handler handler = new Handler(Looper.getMainLooper());
    private a timeOutTask;
    private long timeout;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private boolean isCompleted = false;

    @NBSInstrumented
    /* renamed from: cn.com.chinatelecom.account.api.b.e$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private AbstractRunnableC2639e f2150a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(AbstractRunnableC2639e abstractRunnableC2639e) {
            this.f2150a = abstractRunnableC2639e;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractRunnableC2639e abstractRunnableC2639e = this.f2150a;
            if (abstractRunnableC2639e != null) {
                abstractRunnableC2639e.timeout();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public AbstractRunnableC2639e() {
    }

    public abstract void runTask();

    public AbstractRunnableC2639e(long j2) {
        this.timeout = j2;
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

    public void setCompleted(boolean z) {
        this.isCompleted = z;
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

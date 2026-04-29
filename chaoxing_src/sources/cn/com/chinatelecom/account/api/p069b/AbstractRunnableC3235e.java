package cn.com.chinatelecom.account.api.p069b;

import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

@NBSInstrumented
/* renamed from: cn.com.chinatelecom.account.api.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractRunnableC3235e implements Runnable {
    private static Handler handler = new Handler(Looper.getMainLooper());
    private a timeOutTask;
    private long timeout;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private boolean isCompleted = false;

    @NBSInstrumented
    /* renamed from: cn.com.chinatelecom.account.api.b.e$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private AbstractRunnableC3235e f4093a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(AbstractRunnableC3235e abstractRunnableC3235e) {
            this.f4093a = abstractRunnableC3235e;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractRunnableC3235e abstractRunnableC3235e = this.f4093a;
            if (abstractRunnableC3235e != null) {
                abstractRunnableC3235e.timeout();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public AbstractRunnableC3235e() {
    }

    public abstract void runTask();

    public AbstractRunnableC3235e(long j11) {
        this.timeout = j11;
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
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void setCompleted(boolean z11) {
        this.isCompleted = z11;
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

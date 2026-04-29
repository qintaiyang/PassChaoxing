package cn.fly.tools.utils;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ExecutorDispatcher implements PublicMemberKeeper, IExecutor {
    private static volatile ExecutorDispatcher instance;
    private final IExecutor defaultExecutor = new DefaultExecutorImpl();

    public static final class DefaultExecutorImpl implements IExecutor {
        private static final int N_THREADS = 2;
        private final ExecutorService ductileService;
        private final ExecutorService immediatelyService;
        private final Handler innerHandler;
        private final ExecutorService serialService;

        private DefaultExecutorImpl() {
            this.innerHandler = new Handler(Looper.getMainLooper());
            TimeUnit timeUnit = TimeUnit.SECONDS;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, timeUnit, new SynchronousQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            this.immediatelyService = threadPoolExecutor;
            this.ductileService = new ThreadPoolExecutor(2, 2, 10L, timeUnit, new LinkedBlockingQueue());
            this.serialService = Executors.newSingleThreadExecutor();
        }

        @Override // cn.fly.tools.utils.IExecutor
        public <T extends SafeRunnable> void executeDelayed(final T t11, long j11) {
            if (t11 == null) {
                return;
            }
            try {
                this.innerHandler.postDelayed(new SafeRunnable() { // from class: cn.fly.tools.utils.ExecutorDispatcher.DefaultExecutorImpl.1
                    @Override // cn.fly.tools.utils.ExecutorDispatcher.SafeRunnable
                    public void safeRun() {
                        DefaultExecutorImpl.this.executeImmediately(t11);
                    }
                }, j11);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }

        @Override // cn.fly.tools.utils.IExecutor
        public <T extends SafeRunnable> void executeDuctile(T t11) {
            try {
                this.ductileService.execute(t11);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }

        @Override // cn.fly.tools.utils.IExecutor
        public <T extends SafeRunnable> void executeImmediately(T t11) {
            try {
                this.immediatelyService.execute(t11);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }

        @Override // cn.fly.tools.utils.IExecutor
        public <T extends SafeRunnable> void executeSerial(T t11) {
            try {
                this.serialService.execute(t11);
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
    }

    @NBSInstrumented
    public static abstract class SafeRunnable implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public abstract void safeRun();

        public String name() {
            return "";
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strName = name();
                if (!TextUtils.isEmpty(strName)) {
                    Thread.currentThread().setName(strName);
                }
                beforeRun();
                safeRun();
                afterRun();
            } catch (Throwable th2) {
                try {
                    handleException(th2);
                } catch (Throwable unused) {
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void afterRun() {
        }

        public void beforeRun() {
        }

        public void handleException(Throwable th2) {
        }
    }

    public static IExecutor getInstance() {
        if (instance == null) {
            synchronized (ExecutorDispatcher.class) {
                try {
                    if (instance == null) {
                        instance = new ExecutorDispatcher();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    @Override // cn.fly.tools.utils.IExecutor
    public <T extends SafeRunnable> void executeDelayed(T t11, long j11) {
        if (t11 == null) {
            return;
        }
        try {
            if (j11 <= 0) {
                this.defaultExecutor.executeDuctile(t11);
            } else {
                this.defaultExecutor.executeDelayed(t11, j11);
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    @Override // cn.fly.tools.utils.IExecutor
    public <T extends SafeRunnable> void executeDuctile(T t11) {
        if (t11 == null) {
            return;
        }
        try {
            this.defaultExecutor.executeDuctile(t11);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    @Override // cn.fly.tools.utils.IExecutor
    public <T extends SafeRunnable> void executeImmediately(T t11) {
        if (t11 == null) {
            return;
        }
        try {
            this.defaultExecutor.executeImmediately(t11);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    @Override // cn.fly.tools.utils.IExecutor
    public <T extends SafeRunnable> void executeSerial(T t11) {
        if (t11 == null) {
            return;
        }
        try {
            this.defaultExecutor.executeSerial(t11);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    private ExecutorDispatcher() {
    }
}

package org.junit.internal.runners.statements;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.Thread;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.junit.internal.management.ManagementFactory;
import org.junit.internal.management.ThreadMXBean;
import org.junit.runners.model.MultipleFailureException;
import org.junit.runners.model.Statement;
import org.junit.runners.model.TestTimedOutException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class FailOnTimeout extends Statement {
    private final boolean lookForStuckThread;
    private final Statement originalStatement;
    private final TimeUnit timeUnit;
    private final long timeout;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private boolean lookForStuckThread;
        private long timeout;
        private TimeUnit unit;

        private Builder() {
            this.lookForStuckThread = false;
            this.timeout = 0L;
            this.unit = TimeUnit.SECONDS;
        }

        public FailOnTimeout build(Statement statement) {
            if (statement != null) {
                return new FailOnTimeout(this, statement);
            }
            throw new NullPointerException("statement cannot be null");
        }

        public Builder withLookingForStuckThread(boolean z11) {
            this.lookForStuckThread = z11;
            return this;
        }

        public Builder withTimeout(long j11, TimeUnit timeUnit) {
            if (j11 < 0) {
                throw new IllegalArgumentException("timeout must be non-negative");
            }
            if (timeUnit == null) {
                throw new NullPointerException("TimeUnit cannot be null");
            }
            this.timeout = j11;
            this.unit = timeUnit;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class CallableStatement implements Callable<Throwable> {
        public transient NBSRunnableInspect nbsHandler;
        private final CountDownLatch startLatch;
        final /* synthetic */ FailOnTimeout this$0;

        private CallableStatement(FailOnTimeout failOnTimeout) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = failOnTimeout;
            this.startLatch = new CountDownLatch(1);
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Throwable call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Throwable thCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return thCall2;
        }

        public void awaitStarted() throws InterruptedException {
            this.startLatch.await();
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public Throwable call2() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.startLatch.countDown();
                this.this$0.originalStatement.evaluate();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            } catch (Exception e11) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw e11;
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return th2;
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ CallableStatement(FailOnTimeout failOnTimeout, C385711 c385711) {
            this(failOnTimeout);
            this.nbsHandler = new NBSRunnableInspect();
        }
    }

    @Deprecated
    public FailOnTimeout(Statement statement, long j11) {
        this(builder().withTimeout(j11, TimeUnit.MILLISECONDS), statement);
    }

    public static Builder builder() {
        return new Builder();
    }

    private Throwable getResult(FutureTask<Throwable> futureTask, Thread thread) {
        try {
            long j11 = this.timeout;
            return j11 > 0 ? futureTask.get(j11, this.timeUnit) : futureTask.get();
        } catch (InterruptedException e11) {
            return e11;
        } catch (ExecutionException e12) {
            return e12.getCause();
        } catch (TimeoutException unused) {
            return createTimeoutException(thread);
        }
    }

    private ThreadGroup threadGroupForNewThread() {
        if (!this.lookForStuckThread) {
            return null;
        }
        ThreadGroup threadGroup = new ThreadGroup("FailOnTimeoutGroup");
        if (!threadGroup.isDaemon()) {
            try {
                threadGroup.setDaemon(true);
            } catch (SecurityException unused) {
            }
        }
        return threadGroup;
    }

    @Override // org.junit.runners.model.Statement
    public void evaluate() throws Throwable {
        CallableStatement callableStatement = new CallableStatement(this, null);
        FutureTask<Throwable> futureTask = new FutureTask<>(callableStatement);
        Thread thread = new Thread(threadGroupForNewThread(), futureTask, "Time-limited test");
        thread.setDaemon(true);
        thread.start();
        callableStatement.awaitStarted();
        Throwable result = getResult(futureTask, thread);
        if (result != null) {
            throw result;
        }
    }

    private FailOnTimeout(Builder builder, Statement statement) {
        this.originalStatement = statement;
        this.timeout = builder.timeout;
        this.timeUnit = builder.unit;
        this.lookForStuckThread = builder.lookForStuckThread;
    }

    private long cpuTime(Thread thread) {
        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        if (threadMXBean.isThreadCpuTimeSupported()) {
            try {
                return threadMXBean.getThreadCpuTime(thread.getId());
            } catch (UnsupportedOperationException unused) {
                return 0L;
            }
        }
        return 0L;
    }

    private Exception createTimeoutException(Thread thread) {
        Thread stuckThread;
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (this.lookForStuckThread) {
            stuckThread = getStuckThread(thread);
        } else {
            stuckThread = null;
        }
        TestTimedOutException testTimedOutException = new TestTimedOutException(this.timeout, this.timeUnit);
        if (stackTrace != null) {
            testTimedOutException.setStackTrace(stackTrace);
            thread.interrupt();
        }
        if (stuckThread != null) {
            Exception exc = new Exception("Appears to be stuck in thread " + stuckThread.getName());
            exc.setStackTrace(getStackTrace(stuckThread));
            return new MultipleFailureException(Arrays.asList(testTimedOutException, exc));
        }
        return testTimedOutException;
    }

    private StackTraceElement[] getStackTrace(Thread thread) {
        try {
            return thread.getStackTrace();
        } catch (SecurityException unused) {
            return new StackTraceElement[0];
        }
    }

    private Thread getStuckThread(Thread thread) {
        List<Thread> threadsInGroup = getThreadsInGroup(thread.getThreadGroup());
        if (threadsInGroup.isEmpty()) {
            return null;
        }
        long j11 = 0;
        Thread thread2 = null;
        for (Thread thread3 : threadsInGroup) {
            if (thread3.getState() == Thread.State.RUNNABLE) {
                long jCpuTime = cpuTime(thread3);
                if (thread2 == null || jCpuTime > j11) {
                    thread2 = thread3;
                    j11 = jCpuTime;
                }
            }
        }
        if (thread2 == thread) {
            return null;
        }
        return thread2;
    }

    private List<Thread> getThreadsInGroup(ThreadGroup threadGroup) {
        int iMax = Math.max(threadGroup.activeCount() * 2, 100);
        for (int i11 = 0; i11 < 5; i11++) {
            Thread[] threadArr = new Thread[iMax];
            int iEnumerate = threadGroup.enumerate(threadArr);
            if (iEnumerate < iMax) {
                return Arrays.asList(threadArr).subList(0, iEnumerate);
            }
            iMax += 100;
        }
        return Collections.EMPTY_LIST;
    }
}

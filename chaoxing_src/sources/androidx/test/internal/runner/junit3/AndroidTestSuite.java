package androidx.test.internal.runner.junit3;

import android.os.Looper;
import android.util.Log;
import androidx.test.internal.util.AndroidRunnerParams;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import junit.framework.C35220j;
import junit.framework.C35221k;
import junit.framework.InterfaceC35216f;
import org.junit.Ignore;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Ignore
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class AndroidTestSuite extends DelegatingFilterableTestSuite {
    private static final String TAG = "AndroidTestSuite";
    private final AndroidRunnerParams androidRunnerParams;

    public AndroidTestSuite(Class<?> testClass, AndroidRunnerParams runnerParams) {
        this(new NonLeakyTestSuite(testClass), runnerParams);
    }

    public AndroidTestSuite(C35221k s11, AndroidRunnerParams runnerParams) {
        super(s11);
        this.androidRunnerParams = runnerParams;
    }

    private String getStackTraces() {
        StringBuilder sb2 = new StringBuilder();
        Thread threadCurrentThread = Thread.currentThread();
        sb2.append(threadCurrentThread.toString());
        sb2.append('\n');
        for (StackTraceElement stackTraceElement : threadCurrentThread.getStackTrace()) {
            sb2.append("\tat ");
            sb2.append(stackTraceElement.toString());
            sb2.append('\n');
        }
        sb2.append('\n');
        Thread thread = Looper.getMainLooper().getThread();
        sb2.append(thread.toString());
        sb2.append('\n');
        for (StackTraceElement stackTraceElement2 : thread.getStackTrace()) {
            sb2.append("\tat ");
            sb2.append(stackTraceElement2.toString());
            sb2.append('\n');
        }
        sb2.append('\n');
        return sb2.toString();
    }

    private void runTestWithTimeout(final InterfaceC35216f test, final AndroidTestResult androidTestResult, final long timeout) throws ExecutionException, InterruptedException, TimeoutException {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory(this) { // from class: androidx.test.internal.runner.junit3.AndroidTestSuite.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable r11) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(r11);
                threadNewThread.setName(AndroidTestSuite.TAG);
                return threadNewThread;
            }
        });
        Runnable runnable = new Runnable(this) { // from class: androidx.test.internal.runner.junit3.AndroidTestSuite.2
            @Override // java.lang.Runnable
            public void run() {
                test.run(androidTestResult);
            }
        };
        androidTestResult.setCurrentTimeout(timeout);
        Future<?> futureSubmit = executorServiceNewSingleThreadExecutor.submit(runnable);
        executorServiceNewSingleThreadExecutor.shutdown();
        try {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (executorServiceNewSingleThreadExecutor.awaitTermination(timeout, timeUnit)) {
                return;
            }
            executorServiceNewSingleThreadExecutor.shutdownNow();
            if (executorServiceNewSingleThreadExecutor.awaitTermination(1L, TimeUnit.MINUTES)) {
                return;
            }
            Log.e(TAG, "Failed to to stop test execution thread, the correctness of the test runner is at risk. Abort all execution!");
            try {
                futureSubmit.get(0L, timeUnit);
            } catch (ExecutionException e11) {
                Log.e(TAG, "Exception from the execution thread", e11.getCause());
            } catch (TimeoutException e12) {
                Log.e(TAG, "Exception from the execution thread", e12);
            }
            terminateAllRunnerExecution(new IllegalStateException(String.format("Test timed out after %d milliseconds but execution thread failed to terminate\nDumping instr and main threads:\n%s", Long.valueOf(timeout), getStackTraces())));
        } catch (InterruptedException e13) {
            Log.e(TAG, "The correctness of the test runner is at risk. Abort all execution!");
            terminateAllRunnerExecution(new IllegalStateException(String.format("Test execution thread got interrupted:\n%s\nDumping instr and main threads:\n%s", e13, getStackTraces())));
        }
    }

    private void terminateAllRunnerExecution(final RuntimeException exception) throws InterruptedException {
        Thread thread = new Thread(new Runnable(this) { // from class: androidx.test.internal.runner.junit3.AndroidTestSuite.3
            @Override // java.lang.Runnable
            public void run() {
                throw exception;
            }
        }, "Terminator");
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException unused) {
        }
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite, junit.framework.C35221k, junit.framework.InterfaceC35216f
    public void run(C35220j result) throws ExecutionException, InterruptedException, TimeoutException {
        AndroidTestResult androidTestResult = new AndroidTestResult(this.androidRunnerParams.getBundle(), this.androidRunnerParams.getInstrumentation(), result);
        long perTestTimeout = this.androidRunnerParams.getPerTestTimeout();
        if (perTestTimeout > 0) {
            runTestsWithTimeout(perTestTimeout, androidTestResult);
        } else {
            super.run(androidTestResult);
        }
    }

    private void runTestsWithTimeout(long timeout, AndroidTestResult result) throws ExecutionException, InterruptedException, TimeoutException {
        int iTestCount = testCount();
        for (int i11 = 0; i11 < iTestCount; i11++) {
            runTestWithTimeout(testAt(i11), result, timeout);
        }
    }
}

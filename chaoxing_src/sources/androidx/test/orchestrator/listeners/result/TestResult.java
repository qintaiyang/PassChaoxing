package androidx.test.orchestrator.listeners.result;

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class TestResult {
    private Map<String, String> metrics;
    private String stackTrace;
    private long startTime;
    private long endTime = 0;
    private TestStatus status = TestStatus.INCOMPLETE;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TestStatus {
        FAILURE,
        PASSED,
        INCOMPLETE,
        ASSUMPTION_FAILURE,
        IGNORED
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TestResult testResult = (TestResult) obj;
        return equal(this.metrics, testResult.metrics) && equal(this.stackTrace, testResult.stackTrace) && equal(this.status, testResult.status);
    }

    private static boolean equal(Object a11, Object b11) {
        if (a11 != b11) {
            return a11 != null && a11.equals(b11);
        }
        return true;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public Map<String, String> getMetrics() {
        return this.metrics;
    }

    public String getStackTrace() {
        return this.stackTrace;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public TestStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.metrics, this.stackTrace, this.status});
    }

    public void setEndTime(long currentTimeMillis) {
        this.endTime = currentTimeMillis;
    }

    public void setMetrics(Map<String, String> metrics) {
        this.metrics = metrics;
    }

    public void setStackTrace(String trace) {
        this.stackTrace = trace;
    }

    public TestResult setStatus(TestStatus status) {
        this.status = status;
        return this;
    }

    public TestResult() {
        this.startTime = 0L;
        this.startTime = System.currentTimeMillis();
    }
}

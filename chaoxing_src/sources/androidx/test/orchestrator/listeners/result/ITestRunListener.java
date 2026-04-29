package androidx.test.orchestrator.listeners.result;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface ITestRunListener {
    void testAssumptionFailure(TestIdentifier test, String trace);

    void testEnded(TestIdentifier test, Map<String, String> testMetrics);

    void testFailed(TestIdentifier test, String trace);

    void testIgnored(TestIdentifier test);

    void testRunEnded(long elapsedTime, Map<String, String> runMetrics);

    void testRunFailed(String errorMessage);

    void testRunStarted(String runName, int testCount);

    void testRunStopped(long elapsedTime);

    void testStarted(TestIdentifier test);
}

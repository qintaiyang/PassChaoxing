package androidx.test.internal.runner.tracker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface UsageTracker {
    void sendUsages();

    void trackUsage(String usage, String version);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NoOpUsageTracker implements UsageTracker {
        @Override // androidx.test.internal.runner.tracker.UsageTracker
        public void sendUsages() {
        }

        @Override // androidx.test.internal.runner.tracker.UsageTracker
        public void trackUsage(String unused, String unusedVersion) {
        }
    }
}

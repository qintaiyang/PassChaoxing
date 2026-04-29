package androidx.test.internal.events.client;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TestEventClientArgs {

    @Nullable
    public final ConnectionFactory connectionFactory;
    public final boolean isOrchestrated;
    public final boolean isPrimaryInstrProcess;
    public final boolean isTestDiscoveryRequested;
    public final boolean isTestRunEventsRequested;
    public final int orchestratorVersion;

    @Nullable
    public final String testDiscoveryService;
    public final boolean testPlatformMigration;

    @Nullable
    public final String testRunEventService;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private static final String TAG = "TestEventClient";

        @Nullable
        private ConnectionFactory connectionFactory;

        @Nullable
        private String orchestratorService;

        @Nullable
        private String testDiscoveryService;

        @Nullable
        private String testRunEventService;
        boolean isPrimaryInstProcess = true;
        boolean testDiscoveryRequested = false;
        boolean testRunEventsRequested = false;
        boolean testPlatformMigration = false;

        @NonNull
        public TestEventClientArgs build() {
            String str = this.testDiscoveryService;
            int i11 = 2;
            if (str == null || str.isEmpty()) {
                String str2 = this.testRunEventService;
                if (str2 == null || str2.isEmpty()) {
                    String str3 = this.orchestratorService;
                    if (str3 == null) {
                        Log.v(TAG, "No service name argument was given (testDiscoveryService, testRunEventService or orchestratorService)");
                        this.testDiscoveryRequested = false;
                        this.testRunEventsRequested = false;
                    } else if (this.connectionFactory == null) {
                        Log.w(TAG, "Orchestrator service [" + str3 + "] argument given, but no connectionFactory was provided for the v1 service");
                    } else if (this.testDiscoveryRequested || this.testRunEventsRequested) {
                        i11 = 1;
                    } else {
                        Log.w(TAG, "Orchestrator service [" + str3 + "] argument given, but neither test discovery nor run event services was requested");
                    }
                    i11 = 0;
                } else {
                    this.testRunEventsRequested = true;
                    this.testDiscoveryRequested = false;
                }
            } else {
                this.testDiscoveryRequested = true;
                this.testRunEventsRequested = false;
            }
            if (this.testDiscoveryRequested && this.testRunEventsRequested) {
                Log.w(TAG, "Can't use both the test discovery and run event services simultaneously");
                this.testRunEventsRequested = false;
            }
            if (i11 > 0) {
                Log.v(TAG, "Connecting to Orchestrator v" + i11);
            }
            return new TestEventClientArgs(i11 > 0, i11, this);
        }

        @NonNull
        public Builder setConnectionFactory(@Nullable ConnectionFactory connectionFactory) {
            this.connectionFactory = connectionFactory;
            return this;
        }

        @NonNull
        public Builder setOrchestratorService(@Nullable String orchestratorService) {
            this.orchestratorService = orchestratorService;
            return this;
        }

        @NonNull
        public Builder setPrimaryInstProcess(boolean isPrimaryInstProcess) {
            this.isPrimaryInstProcess = isPrimaryInstProcess;
            return this;
        }

        @NonNull
        public Builder setTestDiscoveryRequested(boolean discoveryRequested) {
            this.testDiscoveryRequested = discoveryRequested;
            return this;
        }

        @NonNull
        public Builder setTestDiscoveryService(@Nullable String testDiscoveryService) {
            this.testDiscoveryService = testDiscoveryService;
            return this;
        }

        @NonNull
        public Builder setTestPlatformMigration(boolean testPlatformMigration) {
            this.testPlatformMigration = testPlatformMigration;
            return this;
        }

        @NonNull
        public Builder setTestRunEventService(@Nullable String testRunEventService) {
            this.testRunEventService = testRunEventService;
            return this;
        }

        @NonNull
        public Builder setTestRunEventsRequested(boolean runEventsRequested) {
            this.testRunEventsRequested = runEventsRequested;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ConnectionFactory {
        @NonNull
        TestEventServiceConnection create(@NonNull TestEventClientConnectListener listener);
    }

    private TestEventClientArgs(boolean isOrchestrated, int orchestratorVersion, @NonNull Builder builder) {
        this.isOrchestrated = isOrchestrated;
        this.isPrimaryInstrProcess = builder.isPrimaryInstProcess;
        this.isTestDiscoveryRequested = builder.testDiscoveryRequested;
        this.isTestRunEventsRequested = builder.testRunEventsRequested;
        this.testDiscoveryService = builder.testDiscoveryService;
        this.testRunEventService = builder.testRunEventService;
        this.connectionFactory = builder.connectionFactory;
        this.orchestratorVersion = orchestratorVersion;
        this.testPlatformMigration = builder.testPlatformMigration;
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }
}

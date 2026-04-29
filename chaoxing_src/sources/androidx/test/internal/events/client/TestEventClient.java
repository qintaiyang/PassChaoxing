package androidx.test.internal.events.client;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.test.internal.events.client.TestEventClientArgs;
import androidx.test.internal.util.Checks;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.junit.runner.notification.RunListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TestEventClient {
    public static final TestEventClient NO_OP_CLIENT = new TestEventClient();
    private static final String TAG = "TestEventClient";
    private static TestEventServiceConnection defaultConn;
    private final AtomicBoolean isConnectedToOrchestrator;

    @Nullable
    private final OrchestratedInstrumentationListener notificationRunListener;

    @Nullable
    private final TestDiscoveryListener testDiscoveryListener;

    @Nullable
    private final TestPlatformListener testPlatformListener;

    private TestEventClient() {
        this.isConnectedToOrchestrator = new AtomicBoolean(false);
        this.testDiscoveryListener = null;
        this.notificationRunListener = null;
        this.testPlatformListener = null;
    }

    public boolean reportProcessCrash(Throwable t11) {
        return reportProcessCrash(t11, TimeUnit.SECONDS.toMillis(20L));
    }

    public static TestEventClient connect(@NonNull Context context, @NonNull TestEventClientConnectListener listener, @NonNull TestEventClientArgs args) {
        Checks.checkNotNull(context, "context parameter cannot be null!");
        Checks.checkNotNull(listener, "listener parameter cannot be null!");
        Checks.checkNotNull(args, "args parameter cannot be null!");
        if (!args.isOrchestrated) {
            return NO_OP_CLIENT;
        }
        if (!args.isPrimaryInstrProcess) {
            Log.w(TAG, "Orchestration requested, but this isn't the primary instrumentation");
            return NO_OP_CLIENT;
        }
        TestEventServiceConnection connection = defaultConn;
        if (connection == null) {
            connection = getConnection(listener, args);
        }
        TestEventClient testEventClient = NO_OP_CLIENT;
        if (args.isTestDiscoveryRequested) {
            Log.v(TAG, "Test discovery events requested");
            testEventClient = new TestEventClient(new TestDiscoveryListener((TestDiscoveryEventService) connection));
        } else if (args.isTestRunEventsRequested) {
            Log.v(TAG, "Test run events requested");
            testEventClient = args.testPlatformMigration ? new TestEventClient(new TestPlatformListener((TestPlatformEventService) connection)) : new TestEventClient(new OrchestratedInstrumentationListener((TestRunEventService) connection));
        }
        connection.connect(context);
        return testEventClient;
    }

    @NonNull
    private static TestEventServiceConnection getConnection(@NonNull TestEventClientConnectListener listener, @NonNull TestEventClientArgs args) {
        int i11 = args.orchestratorVersion;
        if (i11 == 1) {
            TestEventClientArgs.ConnectionFactory connectionFactory = args.connectionFactory;
            if (connectionFactory != null) {
                return connectionFactory.create(listener);
            }
            throw new IllegalArgumentException("Orchestrator v1 connectionFactory must be provided by TestEventClientArgs.Builder#setConnectionFactory()");
        }
        if (i11 == 2) {
            if (args.isTestDiscoveryRequested) {
                return new TestDiscoveryEventServiceConnection((String) Checks.checkNotNull(args.testDiscoveryService), listener);
            }
            if (args.isTestRunEventsRequested) {
                return args.testPlatformMigration ? new TestPlatformEventServiceConnection((String) Checks.checkNotNull(args.testRunEventService), listener) : new TestRunEventServiceConnection((String) Checks.checkNotNull(args.testRunEventService), listener);
            }
        }
        throw new IllegalArgumentException("TestEventClientArgs misconfiguration - can't determine which service connection to use.");
    }

    private boolean isTestDiscoveryEnabled() {
        return this.testDiscoveryListener != null;
    }

    private boolean isTestRunEventsEnabled() {
        return (this.notificationRunListener == null && this.testPlatformListener == null) ? false : true;
    }

    public boolean reportProcessCrash(Throwable t11, long timeoutMillis) {
        if (!this.isConnectedToOrchestrator.get()) {
            Log.w(TAG, "Process crashed before connection to orchestrator");
            return false;
        }
        if (isTestRunEventsEnabled()) {
            if (this.notificationRunListener != null) {
                Log.d(TAG, "Reporting process crashed to orchestration test run event service.");
                return this.notificationRunListener.reportProcessCrash(t11, timeoutMillis);
            }
            if (this.testPlatformListener != null) {
                Log.d(TAG, "Reporting process crash to platform test event service.");
                return this.testPlatformListener.reportProcessCrash(t11);
            }
        } else if (isTestDiscoveryEnabled()) {
            Log.d(TAG, "Reporting process crash to platform test discovery service.");
            return this.testDiscoveryListener.reportProcessCrash(t11);
        }
        return false;
    }

    public void setConnectedToOrchestrator(boolean b11) {
        this.isConnectedToOrchestrator.set(b11);
    }

    public static void setOrchestratorConnection(TestEventServiceConnection conn) {
        defaultConn = (TestEventServiceConnection) Checks.checkNotNull(conn);
    }

    @Nullable
    public RunListener getRunListener() {
        if (isTestDiscoveryEnabled()) {
            return this.testDiscoveryListener;
        }
        if (isTestRunEventsEnabled()) {
            OrchestratedInstrumentationListener orchestratedInstrumentationListener = this.notificationRunListener;
            if (orchestratedInstrumentationListener != null) {
                return orchestratedInstrumentationListener;
            }
            return this.testPlatformListener;
        }
        return null;
    }

    public boolean isOrchestrationServiceEnabled() {
        if (!isTestDiscoveryEnabled() && !isTestRunEventsEnabled()) {
            return false;
        }
        return true;
    }

    private TestEventClient(@NonNull TestDiscoveryListener testDiscoveryListener) {
        this.isConnectedToOrchestrator = new AtomicBoolean(false);
        Checks.checkNotNull(testDiscoveryListener, "testDiscovery cannot be null");
        this.testDiscoveryListener = testDiscoveryListener;
        this.notificationRunListener = null;
        this.testPlatformListener = null;
    }

    private TestEventClient(@NonNull OrchestratedInstrumentationListener runListener) {
        this.isConnectedToOrchestrator = new AtomicBoolean(false);
        Checks.checkNotNull(runListener, "runListener cannot be null");
        this.testDiscoveryListener = null;
        this.notificationRunListener = runListener;
        this.testPlatformListener = null;
    }

    private TestEventClient(@NonNull TestPlatformListener runListener) {
        this.isConnectedToOrchestrator = new AtomicBoolean(false);
        Checks.checkNotNull(runListener, "runListener cannot be null");
        this.testDiscoveryListener = null;
        this.notificationRunListener = null;
        this.testPlatformListener = runListener;
    }
}

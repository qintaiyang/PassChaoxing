package androidx.test.orchestrator.callback;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.test.internal.events.client.TestDiscoveryEventService;
import androidx.test.internal.events.client.TestEventClientConnectListener;
import androidx.test.internal.events.client.TestEventClientException;
import androidx.test.internal.events.client.TestEventServiceConnectionBase;
import androidx.test.internal.events.client.TestRunEventService;
import androidx.test.internal.util.Checks;
import androidx.test.orchestrator.callback.OrchestratorCallback;
import androidx.test.services.events.discovery.TestDiscoveryEvent;
import androidx.test.services.events.discovery.TestFoundEvent;
import androidx.test.services.events.run.TestRunEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class OrchestratorV1Connection extends TestEventServiceConnectionBase<OrchestratorCallback> implements TestRunEventService, TestDiscoveryEventService {
    private static final String ORCHESTRATOR_SERVICE = "androidx.test.orchestrator/.OrchestratorService";

    @Override // androidx.test.internal.events.client.TestRunEventService
    public void send(@NonNull TestRunEvent event) throws TestEventClientException {
        Checks.checkNotNull(event, "event cannot be null");
        T t11 = this.service;
        if (t11 == 0) {
            throw new TestEventClientException("Unable to send notification, Orchestrator callback is null");
        }
        try {
            ((OrchestratorCallback) t11).sendTestNotification(BundleConverter.getBundleFromTestRunEvent(event));
        } catch (RemoteException e11) {
            throw new TestEventClientException("Unable to send test run event [" + String.valueOf(event.getClass()) + "]", e11);
        }
    }

    public OrchestratorV1Connection(@NonNull TestEventClientConnectListener listener) {
        super(ORCHESTRATOR_SERVICE, new TestEventServiceConnectionBase.ServiceFromBinder() { // from class: androidx.test.orchestrator.callback.OrchestratorV1Connection$$ExternalSyntheticLambda0
            @Override // androidx.test.internal.events.client.TestEventServiceConnectionBase.ServiceFromBinder
            public final IInterface asInterface(IBinder iBinder) {
                return OrchestratorCallback.Stub.asInterface(iBinder);
            }
        }, listener);
    }

    @Override // androidx.test.internal.events.client.TestDiscoveryEventService
    public void send(@NonNull TestDiscoveryEvent event) throws TestEventClientException {
        Checks.checkNotNull(event, "event cannot be null");
        if (this.service != 0) {
            if (event instanceof TestFoundEvent) {
                String classAndMethodName = ((TestFoundEvent) event).testCase.getClassAndMethodName();
                try {
                    ((OrchestratorCallback) this.service).addTest(classAndMethodName);
                    return;
                } catch (RemoteException e11) {
                    throw new TestEventClientException("Failed to add test [" + classAndMethodName + "]", e11);
                }
            }
            return;
        }
        throw new TestEventClientException("Unable to add test, Orchestrator callback is null");
    }
}

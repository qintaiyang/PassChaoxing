package androidx.test.orchestrator.callback;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.test.internal.events.client.TestDiscoveryEventService;
import androidx.test.internal.events.client.TestEventServiceConnection;
import androidx.test.internal.events.client.TestRunEventService;
import androidx.test.services.events.discovery.TestDiscoveryEvent;
import androidx.test.services.events.run.TestRunEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class NoOpOrchestratorConnection implements TestEventServiceConnection, TestRunEventService, TestDiscoveryEventService {
    @Override // androidx.test.internal.events.client.TestDiscoveryEventService
    public void send(TestDiscoveryEvent testDiscoveryEvent) {
    }

    @Override // androidx.test.internal.events.client.TestRunEventService
    public void send(TestRunEvent event) {
    }

    @Override // androidx.test.internal.events.client.TestEventServiceConnection
    public void connect(Context context) {
    }
}

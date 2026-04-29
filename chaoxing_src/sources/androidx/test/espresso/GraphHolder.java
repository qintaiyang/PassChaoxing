package androidx.test.espresso;

import android.util.Log;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.platform.p025io.PlatformTestStorage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class GraphHolder {
    private static final String TAG = "GraphHolder";
    private static final AtomicReference<GraphHolder> instance = new AtomicReference<>(null);
    private final BaseLayerComponent component;

    public static BaseLayerComponent baseLayer() {
        AtomicReference<GraphHolder> atomicReference = instance;
        GraphHolder graphHolder = atomicReference.get();
        if (graphHolder != null) {
            return graphHolder.component;
        }
        GraphHolder graphHolder2 = new GraphHolder(DaggerBaseLayerComponent.create());
        if (!GraphHolder$$ExternalSyntheticBackportWithForwarding0.m2161m(atomicReference, null, graphHolder2)) {
            return atomicReference.get().component;
        }
        HashMap map = new HashMap();
        map.put("Espresso", "1");
        addUsageToOutputProperties(map, graphHolder2.component.testStorage());
        return graphHolder2.component;
    }

    private GraphHolder(BaseLayerComponent baseLayerComponent) {
        this.component = (BaseLayerComponent) Preconditions.checkNotNull(baseLayerComponent);
    }

    private static void addUsageToOutputProperties(Map<String, Serializable> map, PlatformTestStorage platformTestStorage) {
        try {
            platformTestStorage.addOutputProperties(map);
        } catch (RuntimeException unused) {
            Log.w(TAG, "Failed to add the output properties. This could happen when running on Robolectric or an automotive emulator with API 30. Ignore for now.");
        }
    }
}

package androidx.customview.poolingcontainer;

import java.util.ArrayList;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class PoolingContainerListenerHolder {

    @NotNull
    private final ArrayList<PoolingContainerListener> listeners = new ArrayList<>();

    public final void addListener(@NotNull PoolingContainerListener listener) {
        C35645f0.m144276p(listener, "listener");
        this.listeners.add(listener);
    }

    public final void onRelease() {
        for (int iM142537L = C35381h0.m142537L(this.listeners); -1 < iM142537L; iM142537L--) {
            this.listeners.get(iM142537L).onRelease();
        }
    }

    public final void removeListener(@NotNull PoolingContainerListener listener) {
        C35645f0.m144276p(listener, "listener");
        this.listeners.remove(listener);
    }
}

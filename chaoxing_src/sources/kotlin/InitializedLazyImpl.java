package kotlin;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class InitializedLazyImpl<T> implements InterfaceC35477f0<T>, Serializable {
    private final T value;

    @Override // kotlin.InterfaceC35477f0
    public boolean isInitialized() {
        return true;
    }

    @Override // kotlin.InterfaceC35477f0
    public T getValue() {
        return this.value;
    }

    public InitializedLazyImpl(T t11) {
        this.value = t11;
    }

    @NotNull
    public String toString() {
        return String.valueOf(getValue());
    }
}

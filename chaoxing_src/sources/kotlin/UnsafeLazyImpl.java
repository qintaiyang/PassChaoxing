package kotlin;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class UnsafeLazyImpl<T> implements InterfaceC35477f0<T>, Serializable {

    @Nullable
    private Object _value;

    @Nullable
    private InterfaceC39199a<? extends T> initializer;

    public UnsafeLazyImpl(@NotNull InterfaceC39199a<? extends T> initializer) {
        C35645f0.m144276p(initializer, "initializer");
        this.initializer = initializer;
        this._value = C35333b2.f133357a;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // kotlin.InterfaceC35477f0
    public T getValue() {
        if (this._value == C35333b2.f133357a) {
            InterfaceC39199a<? extends T> interfaceC39199a = this.initializer;
            C35645f0.m144273m(interfaceC39199a);
            this._value = interfaceC39199a.invoke();
            this.initializer = null;
        }
        return (T) this._value;
    }

    @Override // kotlin.InterfaceC35477f0
    public boolean isInitialized() {
        return this._value != C35333b2.f133357a;
    }

    @NotNull
    public String toString() {
        if (isInitialized()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}

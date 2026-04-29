package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class SynchronizedLazyImpl<T> implements InterfaceC35477f0<T>, Serializable {

    @Nullable
    private volatile Object _value;

    @Nullable
    private InterfaceC39199a<? extends T> initializer;

    @NotNull
    private final Object lock;

    public SynchronizedLazyImpl(@NotNull InterfaceC39199a<? extends T> initializer, @Nullable Object obj) {
        C35645f0.m144276p(initializer, "initializer");
        this.initializer = initializer;
        this._value = C35333b2.f133357a;
        this.lock = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // kotlin.InterfaceC35477f0
    public T getValue() {
        T tInvoke;
        T t11 = (T) this._value;
        C35333b2 c35333b2 = C35333b2.f133357a;
        if (t11 != c35333b2) {
            return t11;
        }
        synchronized (this.lock) {
            tInvoke = (T) this._value;
            if (tInvoke == c35333b2) {
                InterfaceC39199a<? extends T> interfaceC39199a = this.initializer;
                C35645f0.m144273m(interfaceC39199a);
                tInvoke = interfaceC39199a.invoke();
                this._value = tInvoke;
                this.initializer = null;
            }
        }
        return tInvoke;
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

    public /* synthetic */ SynchronizedLazyImpl(InterfaceC39199a interfaceC39199a, Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC39199a, (i11 & 2) != 0 ? null : obj);
    }
}

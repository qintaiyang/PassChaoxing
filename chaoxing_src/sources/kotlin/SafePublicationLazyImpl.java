package kotlin;

import androidx.concurrent.futures.C0995a;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
final class SafePublicationLazyImpl<T> implements InterfaceC35477f0<T>, Serializable {

    @NotNull
    public static final C35325a Companion = new C35325a(null);
    private static final AtomicReferenceFieldUpdater<SafePublicationLazyImpl<?>, Object> valueUpdater = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "_value");

    @Nullable
    private volatile Object _value;

    /* renamed from: final, reason: not valid java name */
    @NotNull
    private final Object f152640final;

    @Nullable
    private volatile InterfaceC39199a<? extends T> initializer;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.SafePublicationLazyImpl$a */
    public static final class C35325a {
        public /* synthetic */ C35325a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35325a() {
        }
    }

    public SafePublicationLazyImpl(@NotNull InterfaceC39199a<? extends T> initializer) {
        C35645f0.m144276p(initializer, "initializer");
        this.initializer = initializer;
        C35333b2 c35333b2 = C35333b2.f133357a;
        this._value = c35333b2;
        this.f152640final = c35333b2;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // kotlin.InterfaceC35477f0
    public T getValue() {
        T t11 = (T) this._value;
        C35333b2 c35333b2 = C35333b2.f133357a;
        if (t11 != c35333b2) {
            return t11;
        }
        InterfaceC39199a<? extends T> interfaceC39199a = this.initializer;
        if (interfaceC39199a != null) {
            T tInvoke = interfaceC39199a.invoke();
            if (C0995a.m1537a(valueUpdater, this, c35333b2, tInvoke)) {
                this.initializer = null;
                return tInvoke;
            }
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

    private static /* synthetic */ void getFinal$annotations() {
    }
}

package androidx.test.espresso.util;

import androidx.test.espresso.core.internal.deps.guava.base.Function;
import androidx.test.espresso.core.internal.deps.guava.base.Optional;
import androidx.test.espresso.core.internal.deps.guava.base.Supplier;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class EspressoOptional<T> {
    private static final long serialVersionUID = 0;
    private final Optional<T> delegate;

    /* renamed from: or */
    public Optional<T> m2190or(Optional<? extends T> optional) {
        return this.delegate.mo2169or((Optional) optional);
    }

    public static <T> EspressoOptional<T> absent() {
        return new EspressoOptional<>(Optional.absent());
    }

    public static <T> EspressoOptional<T> fromNullable(T t11) {
        return new EspressoOptional<>(Optional.fromNullable(t11));
    }

    /* renamed from: of */
    public static <T> EspressoOptional<T> m2189of(T t11) {
        return new EspressoOptional<>(Optional.m2173of(t11));
    }

    public Set<T> asSet() {
        return this.delegate.asSet();
    }

    public boolean equals(Object obj) {
        if (obj instanceof EspressoOptional) {
            return ((EspressoOptional) obj).delegate.equals(this.delegate);
        }
        return false;
    }

    public T get() {
        return (T) this.delegate.get();
    }

    public int hashCode() {
        return this.delegate.hashCode();
    }

    public boolean isPresent() {
        return this.delegate.isPresent();
    }

    /* renamed from: or */
    public T m2191or(Supplier<? extends T> supplier) {
        return (T) this.delegate.mo2170or((Supplier) supplier);
    }

    public T orNull() {
        return (T) this.delegate.orNull();
    }

    public String toString() {
        return this.delegate.toString();
    }

    public <V> Optional<V> transform(Function<? super T, V> function) {
        return this.delegate.transform(function);
    }

    private EspressoOptional(Optional<T> optional) {
        this.delegate = optional;
    }

    public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> iterable) {
        return Optional.presentInstances(iterable);
    }

    /* renamed from: or */
    public T m2192or(T t11) {
        return (T) this.delegate.mo2171or(t11);
    }
}

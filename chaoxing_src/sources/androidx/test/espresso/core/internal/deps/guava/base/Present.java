package androidx.test.espresso.core.internal.deps.guava.base;

import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class Present extends Optional {
    private static final long serialVersionUID = 0;
    private final Object reference;

    @Override // androidx.test.espresso.core.internal.deps.guava.base.Optional
    public boolean isPresent() {
        return true;
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.base.Optional
    /* renamed from: or */
    public Optional mo2169or(Optional optional) {
        Preconditions.checkNotNull(optional);
        return this;
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.base.Optional
    public Set asSet() {
        return Collections.singleton(this.reference);
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.base.Optional
    public boolean equals(Object obj) {
        if (obj instanceof Present) {
            return this.reference.equals(((Present) obj).reference);
        }
        return false;
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.base.Optional
    public Object get() {
        return this.reference;
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.base.Optional
    public int hashCode() {
        return this.reference.hashCode() + 1502476572;
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.base.Optional
    /* renamed from: or */
    public Object mo2170or(Supplier supplier) {
        Preconditions.checkNotNull(supplier);
        return this.reference;
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.base.Optional
    public Object orNull() {
        return this.reference;
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.base.Optional
    public String toString() {
        return "Optional.of(" + this.reference + ")";
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.base.Optional
    public Optional transform(Function function) {
        return new Present(Preconditions.checkNotNull(function.apply(this.reference), "the Function passed to Optional.transform() must not return null."));
    }

    public Present(Object obj) {
        this.reference = obj;
    }

    @Override // androidx.test.espresso.core.internal.deps.guava.base.Optional
    /* renamed from: or */
    public Object mo2171or(Object obj) {
        Preconditions.checkNotNull(obj, "use Optional.orNull() instead of Optional.or(null)");
        return this.reference;
    }
}

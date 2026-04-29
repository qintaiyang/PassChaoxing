package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36283g<T> {

    /* renamed from: a */
    public final T f135653a;

    @NotNull
    /* renamed from: a */
    public abstract AbstractC36466d0 mo148039a(@NotNull InterfaceC35855d0 interfaceC35855d0);

    /* renamed from: b */
    public T mo148049b() {
        return this.f135653a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        T tMo148049b = mo148049b();
        AbstractC36283g abstractC36283g = obj instanceof AbstractC36283g ? (AbstractC36283g) obj : null;
        return C35645f0.m144267g(tMo148049b, abstractC36283g != null ? abstractC36283g.mo148049b() : null);
    }

    public AbstractC36283g(T t11) {
        this.f135653a = t11;
    }

    public int hashCode() {
        T tMo148049b = mo148049b();
        if (tMo148049b != null) {
            return tMo148049b.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return String.valueOf(mo148049b());
    }
}

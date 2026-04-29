package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.C35846g;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36477h extends AbstractC36516u0<C36477h> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35844e f136093a;

    public C36477h(@NotNull InterfaceC35844e annotations) {
        C35645f0.m144276p(annotations, "annotations");
        this.f136093a = annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36516u0
    @NotNull
    /* renamed from: b */
    public InterfaceC35725d<? extends C36477h> mo148908b() {
        return C35661n0.m144339d(C36477h.class);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36516u0
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C36477h mo148907a(@Nullable C36477h c36477h) {
        return c36477h == null ? this : new C36477h(C35846g.m145400a(this.f136093a, c36477h.f136093a));
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC35844e m148911e() {
        return this.f136093a;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof C36477h) {
            return C35645f0.m144267g(((C36477h) obj).f136093a, this.f136093a);
        }
        return false;
    }

    public int hashCode() {
        return this.f136093a.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36516u0
    @Nullable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C36477h mo148909c(@Nullable C36477h c36477h) {
        if (C35645f0.m144267g(c36477h, this)) {
            return this;
        }
        return null;
    }
}

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.InterfaceC35477f0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.load.java.C36040r;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36010d {

    /* renamed from: a */
    @NotNull
    public final C36007a f134695a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC36029g f134696b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC35477f0<C36040r> f134697c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC35477f0 f134698d;

    /* renamed from: e */
    @NotNull
    public final JavaTypeResolver f134699e;

    public C36010d(@NotNull C36007a components, @NotNull InterfaceC36029g typeParameterResolver, @NotNull InterfaceC35477f0<C36040r> delegateForDefaultTypeQualifiers) {
        C35645f0.m144276p(components, "components");
        C35645f0.m144276p(typeParameterResolver, "typeParameterResolver");
        C35645f0.m144276p(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f134695a = components;
        this.f134696b = typeParameterResolver;
        this.f134697c = delegateForDefaultTypeQualifiers;
        this.f134698d = delegateForDefaultTypeQualifiers;
        this.f134699e = new JavaTypeResolver(this, typeParameterResolver);
    }

    @NotNull
    /* renamed from: a */
    public final C36007a m146076a() {
        return this.f134695a;
    }

    @Nullable
    /* renamed from: b */
    public final C36040r m146077b() {
        return (C36040r) this.f134698d.getValue();
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC35477f0<C36040r> m146078c() {
        return this.f134697c;
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC35855d0 m146079d() {
        return this.f134695a.m146059m();
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC36414m m146080e() {
        return this.f134695a.m146067u();
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC36029g m146081f() {
        return this.f134696b;
    }

    @NotNull
    /* renamed from: g */
    public final JavaTypeResolver m146082g() {
        return this.f134699e;
    }
}

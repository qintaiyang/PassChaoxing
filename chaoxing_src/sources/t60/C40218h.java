package t60;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35381h0;
import kotlin.collections.C35421u1;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t60.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C40218h {

    /* renamed from: a */
    @NotNull
    public static final C40218h f146504a = new C40218h();

    /* renamed from: b */
    @NotNull
    public static final InterfaceC35855d0 f146505b = C40213c.f146485a;

    /* renamed from: c */
    @NotNull
    public static final C40211a f146506c;

    /* renamed from: d */
    @NotNull
    public static final AbstractC36466d0 f146507d;

    /* renamed from: e */
    @NotNull
    public static final AbstractC36466d0 f146508e;

    /* renamed from: f */
    @NotNull
    public static final InterfaceC35920o0 f146509f;

    /* renamed from: g */
    @NotNull
    public static final Set<InterfaceC35920o0> f146510g;

    @InterfaceC38930o
    /* renamed from: o */
    public static final boolean m163388o(@Nullable AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            return false;
        }
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = abstractC36466d0.mo148013J0();
        return (interfaceC36526z0Mo148013J0 instanceof C40217g) && ((C40217g) interfaceC36526z0Mo148013J0).m163382e() == ErrorTypeKind.UNINFERRED_TYPE_VARIABLE;
    }

    static {
        String str = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        C35645f0.m144275o(str, "format(this, *args)");
        C36206f c36206fM147337k = C36206f.m147337k(str);
        C35645f0.m144275o(c36206fM147337k, "special(ErrorEntity.ERRO….format(\"unknown class\"))");
        f146506c = new C40211a(c36206fM147337k);
        f146507d = m163386d(ErrorTypeKind.CYCLIC_SUPERTYPES, new String[0]);
        f146508e = m163386d(ErrorTypeKind.ERROR_PROPERTY_TYPE, new String[0]);
        C40214d c40214d = new C40214d();
        f146509f = c40214d;
        f146510g = C35421u1.m143431f(c40214d);
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: a */
    public static final C40215e m163384a(@NotNull ErrorScopeKind kind, boolean z11, @NotNull String... formatParams) {
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(formatParams, "formatParams");
        return z11 ? new C40219i(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)) : new C40215e(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: b */
    public static final C40215e m163385b(@NotNull ErrorScopeKind kind, @NotNull String... formatParams) {
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(formatParams, "formatParams");
        return m163384a(kind, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: d */
    public static final C40216f m163386d(@NotNull ErrorTypeKind kind, @NotNull String... formatParams) {
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(formatParams, "formatParams");
        return f146504a.m163392g(kind, C35381h0.m142535J(), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @InterfaceC38930o
    /* renamed from: m */
    public static final boolean m163387m(@Nullable InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            return false;
        }
        C40218h c40218h = f146504a;
        return c40218h.m163398n(interfaceC35911k) || c40218h.m163398n(interfaceC35911k.mo468b()) || interfaceC35911k == f146505b;
    }

    @NotNull
    /* renamed from: c */
    public final C40216f m163389c(@NotNull ErrorTypeKind kind, @NotNull InterfaceC36526z0 typeConstructor, @NotNull String... formatParams) {
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(typeConstructor, "typeConstructor");
        C35645f0.m144276p(formatParams, "formatParams");
        return m163391f(kind, C35381h0.m142535J(), typeConstructor, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    /* renamed from: e */
    public final C40217g m163390e(@NotNull ErrorTypeKind kind, @NotNull String... formatParams) {
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(formatParams, "formatParams");
        return new C40217g(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    /* renamed from: f */
    public final C40216f m163391f(@NotNull ErrorTypeKind kind, @NotNull List<? extends InterfaceC36437c1> arguments, @NotNull InterfaceC36526z0 typeConstructor, @NotNull String... formatParams) {
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(arguments, "arguments");
        C35645f0.m144276p(typeConstructor, "typeConstructor");
        C35645f0.m144276p(formatParams, "formatParams");
        return new C40216f(typeConstructor, m163385b(ErrorScopeKind.ERROR_TYPE_SCOPE, typeConstructor.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    /* renamed from: g */
    public final C40216f m163392g(@NotNull ErrorTypeKind kind, @NotNull List<? extends InterfaceC36437c1> arguments, @NotNull String... formatParams) {
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(arguments, "arguments");
        C35645f0.m144276p(formatParams, "formatParams");
        return m163391f(kind, arguments, m163390e(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    /* renamed from: h */
    public final C40211a m163393h() {
        return f146506c;
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC35855d0 m163394i() {
        return f146505b;
    }

    @NotNull
    /* renamed from: j */
    public final Set<InterfaceC35920o0> m163395j() {
        return f146510g;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC36466d0 m163396k() {
        return f146508e;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC36466d0 m163397l() {
        return f146507d;
    }

    /* renamed from: n */
    public final boolean m163398n(InterfaceC35911k interfaceC35911k) {
        return interfaceC35911k instanceof C40211a;
    }

    @NotNull
    /* renamed from: p */
    public final String m163399p(@NotNull AbstractC36466d0 type) {
        C35645f0.m144276p(type, "type");
        TypeUtilsKt.m149026u(type);
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = type.mo148013J0();
        C35645f0.m144274n(interfaceC36526z0Mo148013J0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((C40217g) interfaceC36526z0Mo148013J0).m163383f(0);
    }
}

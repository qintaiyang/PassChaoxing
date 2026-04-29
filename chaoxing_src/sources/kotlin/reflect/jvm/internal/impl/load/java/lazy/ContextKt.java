package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import h60.InterfaceC33587z;
import kotlin.C35485h0;
import kotlin.InterfaceC35477f0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35857e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.load.java.C36040r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ContextKt {
    @NotNull
    /* renamed from: b */
    public static final C36010d m146029b(@NotNull C36010d c36010d, @NotNull InterfaceC36029g typeParameterResolver) {
        C35645f0.m144276p(c36010d, "<this>");
        C35645f0.m144276p(typeParameterResolver, "typeParameterResolver");
        return new C36010d(c36010d.m146076a(), typeParameterResolver, c36010d.m146078c());
    }

    @NotNull
    /* renamed from: c */
    public static final C36010d m146030c(@NotNull final C36010d c36010d, @NotNull final InterfaceC35857e containingDeclaration, @Nullable InterfaceC33587z interfaceC33587z, int i11) {
        C35645f0.m144276p(c36010d, "<this>");
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        return m146028a(c36010d, containingDeclaration, interfaceC33587z, i11, C35485h0.m143660b(LazyThreadSafetyMode.NONE, new InterfaceC39199a<C36040r>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt$childForClassOrPackage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final C36040r invoke() {
                return ContextKt.m146034g(c36010d, containingDeclaration.getAnnotations());
            }
        }));
    }

    /* renamed from: d */
    public static /* synthetic */ C36010d m146031d(C36010d c36010d, InterfaceC35857e interfaceC35857e, InterfaceC33587z interfaceC33587z, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            interfaceC33587z = null;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return m146030c(c36010d, interfaceC35857e, interfaceC33587z, i11);
    }

    @NotNull
    /* renamed from: e */
    public static final C36010d m146032e(@NotNull C36010d c36010d, @NotNull InterfaceC35911k containingDeclaration, @NotNull InterfaceC33587z typeParameterOwner, int i11) {
        C35645f0.m144276p(c36010d, "<this>");
        C35645f0.m144276p(containingDeclaration, "containingDeclaration");
        C35645f0.m144276p(typeParameterOwner, "typeParameterOwner");
        return m146028a(c36010d, containingDeclaration, typeParameterOwner, i11, c36010d.m146078c());
    }

    /* renamed from: f */
    public static /* synthetic */ C36010d m146033f(C36010d c36010d, InterfaceC35911k interfaceC35911k, InterfaceC33587z interfaceC33587z, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return m146032e(c36010d, interfaceC35911k, interfaceC33587z, i11);
    }

    @Nullable
    /* renamed from: g */
    public static final C36040r m146034g(@NotNull C36010d c36010d, @NotNull InterfaceC35844e additionalAnnotations) {
        C35645f0.m144276p(c36010d, "<this>");
        C35645f0.m144276p(additionalAnnotations, "additionalAnnotations");
        return c36010d.m146076a().m146047a().m145865c(c36010d.m146077b(), additionalAnnotations);
    }

    @NotNull
    /* renamed from: h */
    public static final C36010d m146035h(@NotNull final C36010d c36010d, @NotNull final InterfaceC35844e additionalAnnotations) {
        C35645f0.m144276p(c36010d, "<this>");
        C35645f0.m144276p(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? c36010d : new C36010d(c36010d.m146076a(), c36010d.m146081f(), C35485h0.m143660b(LazyThreadSafetyMode.NONE, new InterfaceC39199a<C36040r>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt$copyWithNewDefaultTypeQualifiers$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final C36040r invoke() {
                return ContextKt.m146034g(c36010d, additionalAnnotations);
            }
        }));
    }

    @NotNull
    /* renamed from: i */
    public static final C36010d m146036i(@NotNull C36010d c36010d, @NotNull C36007a components) {
        C35645f0.m144276p(c36010d, "<this>");
        C35645f0.m144276p(components, "components");
        return new C36010d(components, c36010d.m146081f(), c36010d.m146078c());
    }

    /* renamed from: a */
    public static final C36010d m146028a(C36010d c36010d, InterfaceC35911k interfaceC35911k, InterfaceC33587z interfaceC33587z, int i11, InterfaceC35477f0<C36040r> interfaceC35477f0) {
        InterfaceC36029g interfaceC36029gM146081f;
        C36007a c36007aM146076a = c36010d.m146076a();
        if (interfaceC33587z != null) {
            interfaceC36029gM146081f = new LazyJavaTypeParameterResolver(c36010d, interfaceC35911k, interfaceC33587z, i11);
        } else {
            interfaceC36029gM146081f = c36010d.m146081f();
        }
        return new C36010d(c36007aM146076a, interfaceC36029gM146081f, interfaceC35477f0);
    }
}

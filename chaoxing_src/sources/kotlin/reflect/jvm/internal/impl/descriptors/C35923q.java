package kotlin.reflect.jvm.internal.impl.descriptors;

import f60.InterfaceC32981b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36306e;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.C36547o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ndescriptorUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 descriptorUtil.kt\norg/jetbrains/kotlin/descriptors/DescriptorUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n*L\n1#1,108:1\n1#2:109\n19#3:110\n*S KotlinDebug\n*F\n+ 1 descriptorUtil.kt\norg/jetbrains/kotlin/descriptors/DescriptorUtilKt\n*L\n38#1:110\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35923q {
    @Nullable
    /* renamed from: a */
    public static final InterfaceC35860f m145766a(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        InterfaceC35911k interfaceC35911kMo468b = interfaceC35911k.mo468b();
        if (interfaceC35911kMo468b != null && !(interfaceC35911k instanceof InterfaceC35864g0)) {
            if (!m145767b(interfaceC35911kMo468b)) {
                return m145766a(interfaceC35911kMo468b);
            }
            if (interfaceC35911kMo468b instanceof InterfaceC35860f) {
                return (InterfaceC35860f) interfaceC35911kMo468b;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final boolean m145767b(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        return interfaceC35911k.mo468b() instanceof InterfaceC35864g0;
    }

    /* renamed from: c */
    public static final boolean m145768c(@NotNull InterfaceC35962w interfaceC35962w) {
        AbstractC36484j0 abstractC36484j0Mo145407u;
        AbstractC36466d0 abstractC36466d0M149030y;
        AbstractC36466d0 returnType;
        C35645f0.m144276p(interfaceC35962w, "<this>");
        InterfaceC35911k interfaceC35911kMo468b = interfaceC35962w.mo468b();
        InterfaceC35854d interfaceC35854d = interfaceC35911kMo468b instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35911kMo468b : null;
        if (interfaceC35854d != null) {
            InterfaceC35854d interfaceC35854d2 = C36306e.m148139f(interfaceC35854d) ? interfaceC35854d : null;
            if (interfaceC35854d2 != null && (abstractC36484j0Mo145407u = interfaceC35854d2.mo145407u()) != null && (abstractC36466d0M149030y = TypeUtilsKt.m149030y(abstractC36484j0Mo145407u)) != null && (returnType = interfaceC35962w.getReturnType()) != null && C35645f0.m144267g(interfaceC35962w.getName(), C36547o.f136222e) && ((TypeUtilsKt.m149019n(returnType) || TypeUtilsKt.m149020o(returnType)) && interfaceC35962w.mo145382g().size() == 1)) {
                AbstractC36466d0 type = interfaceC35962w.mo145382g().get(0).getType();
                C35645f0.m144275o(type, "valueParameters[0].type");
                if (C35645f0.m144267g(TypeUtilsKt.m149030y(type), abstractC36466d0M149030y) && interfaceC35962w.mo145379B0().isEmpty() && interfaceC35962w.mo145383g0() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    /* renamed from: d */
    public static final InterfaceC35854d m145769d(@NotNull InterfaceC35855d0 interfaceC35855d0, @NotNull C36203c fqName, @NotNull InterfaceC32981b lookupLocation) {
        InterfaceC35860f interfaceC35860fMo146093h;
        MemberScope memberScopeMo145416I;
        C35645f0.m144276p(interfaceC35855d0, "<this>");
        C35645f0.m144276p(fqName, "fqName");
        C35645f0.m144276p(lookupLocation, "lookupLocation");
        if (fqName.m147305d()) {
            return null;
        }
        C36203c c36203cM147306e = fqName.m147306e();
        C35645f0.m144275o(c36203cM147306e, "fqName.parent()");
        MemberScope memberScopeMo145460t = interfaceC35855d0.mo145422O(c36203cM147306e).mo145460t();
        C36206f c36206fM147308g = fqName.m147308g();
        C35645f0.m144275o(c36206fM147308g, "fqName.shortName()");
        InterfaceC35860f interfaceC35860fMo146093h2 = memberScopeMo145460t.mo146093h(c36206fM147308g, lookupLocation);
        InterfaceC35854d interfaceC35854d = interfaceC35860fMo146093h2 instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo146093h2 : null;
        if (interfaceC35854d != null) {
            return interfaceC35854d;
        }
        C36203c c36203cM147306e2 = fqName.m147306e();
        C35645f0.m144275o(c36203cM147306e2, "fqName.parent()");
        InterfaceC35854d interfaceC35854dM145769d = m145769d(interfaceC35855d0, c36203cM147306e2, lookupLocation);
        if (interfaceC35854dM145769d == null || (memberScopeMo145416I = interfaceC35854dM145769d.mo145416I()) == null) {
            interfaceC35860fMo146093h = null;
        } else {
            C36206f c36206fM147308g2 = fqName.m147308g();
            C35645f0.m144275o(c36206fM147308g2, "fqName.shortName()");
            interfaceC35860fMo146093h = memberScopeMo145416I.mo146093h(c36206fM147308g2, lookupLocation);
        }
        if (interfaceC35860fMo146093h instanceof InterfaceC35854d) {
            return (InterfaceC35854d) interfaceC35860fMo146093h;
        }
        return null;
    }
}

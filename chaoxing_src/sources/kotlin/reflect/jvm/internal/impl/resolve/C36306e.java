package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35858e0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35964x;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35922p0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ninlineClassesUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 inlineClassesUtils.kt\norg/jetbrains/kotlin/resolve/InlineClassesUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1549#2:84\n1620#2,3:85\n1549#2:89\n1620#2,3:90\n1747#2,3:93\n1#3:88\n*S KotlinDebug\n*F\n+ 1 inlineClassesUtils.kt\norg/jetbrains/kotlin/resolve/InlineClassesUtilsKt\n*L\n38#1:84\n38#1:85,3\n53#1:89\n53#1:90,3\n64#1:93,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36306e {

    /* renamed from: a */
    @NotNull
    public static final C36203c f135671a;

    /* renamed from: b */
    @NotNull
    public static final C36202b f135672b;

    static {
        C36203c c36203c = new C36203c("kotlin.jvm.JvmInline");
        f135671a = c36203c;
        C36202b c36202bM147291m = C36202b.m147291m(c36203c);
        C35645f0.m144275o(c36202bM147291m, "topLevel(JVM_INLINE_ANNOTATION_FQ_NAME)");
        f135672b = c36202bM147291m;
    }

    /* renamed from: a */
    public static final boolean m148134a(@NotNull InterfaceC35834a interfaceC35834a) {
        C35645f0.m144276p(interfaceC35834a, "<this>");
        if (!(interfaceC35834a instanceof InterfaceC35922p0)) {
            return false;
        }
        InterfaceC35920o0 correspondingProperty = ((InterfaceC35922p0) interfaceC35834a).mo145713i0();
        C35645f0.m144275o(correspondingProperty, "correspondingProperty");
        return m148138e(correspondingProperty);
    }

    /* renamed from: b */
    public static final boolean m148135b(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        return (interfaceC35911k instanceof InterfaceC35854d) && (((InterfaceC35854d) interfaceC35911k).mo471h0() instanceof C35964x);
    }

    /* renamed from: c */
    public static final boolean m148136c(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c != null) {
            return m148135b(interfaceC35860fMo486c);
        }
        return false;
    }

    /* renamed from: d */
    public static final boolean m148137d(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        return (interfaceC35911k instanceof InterfaceC35854d) && (((InterfaceC35854d) interfaceC35911k).mo471h0() instanceof C35858e0);
    }

    /* renamed from: e */
    public static final boolean m148138e(@NotNull InterfaceC35856d1 interfaceC35856d1) {
        C35964x<AbstractC36484j0> c35964xM148121n;
        C35645f0.m144276p(interfaceC35856d1, "<this>");
        if (interfaceC35856d1.mo145383g0() != null) {
            return false;
        }
        InterfaceC35911k interfaceC35911kMo468b = interfaceC35856d1.mo468b();
        C36206f c36206fM145854c = null;
        InterfaceC35854d interfaceC35854d = interfaceC35911kMo468b instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35911kMo468b : null;
        if (interfaceC35854d != null && (c35964xM148121n = DescriptorUtilsKt.m148121n(interfaceC35854d)) != null) {
            c36206fM145854c = c35964xM148121n.m145854c();
        }
        return C35645f0.m144267g(c36206fM145854c, interfaceC35856d1.getName());
    }

    /* renamed from: f */
    public static final boolean m148139f(@NotNull InterfaceC35911k interfaceC35911k) {
        C35645f0.m144276p(interfaceC35911k, "<this>");
        return m148135b(interfaceC35911k) || m148137d(interfaceC35911k);
    }

    @Nullable
    /* renamed from: g */
    public static final AbstractC36466d0 m148140g(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35964x<AbstractC36484j0> c35964xM148121n;
        C35645f0.m144276p(abstractC36466d0, "<this>");
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        InterfaceC35854d interfaceC35854d = interfaceC35860fMo486c instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo486c : null;
        if (interfaceC35854d == null || (c35964xM148121n = DescriptorUtilsKt.m148121n(interfaceC35854d)) == null) {
            return null;
        }
        return (AbstractC36484j0) c35964xM148121n.m145855d();
    }
}

package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.C36312k;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nfindClassInModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 findClassInModule.kt\norg/jetbrains/kotlin/descriptors/FindClassInModuleKt\n*L\n1#1,66:1\n43#1,2:67\n*S KotlinDebug\n*F\n+ 1 findClassInModule.kt\norg/jetbrains/kotlin/descriptors/FindClassInModuleKt\n*L\n23#1:67,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FindClassInModuleKt {
    @Nullable
    /* renamed from: a */
    public static final InterfaceC35854d m145352a(@NotNull InterfaceC35855d0 interfaceC35855d0, @NotNull C36202b classId) {
        C35645f0.m144276p(interfaceC35855d0, "<this>");
        C35645f0.m144276p(classId, "classId");
        InterfaceC35860f interfaceC35860fM145353b = m145353b(interfaceC35855d0, classId);
        if (interfaceC35860fM145353b instanceof InterfaceC35854d) {
            return (InterfaceC35854d) interfaceC35860fM145353b;
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static final InterfaceC35860f m145353b(@NotNull InterfaceC35855d0 interfaceC35855d0, @NotNull C36202b classId) {
        C35645f0.m144276p(interfaceC35855d0, "<this>");
        C35645f0.m144276p(classId, "classId");
        InterfaceC35855d0 interfaceC35855d0M148238a = C36312k.m148238a(interfaceC35855d0);
        if (interfaceC35855d0M148238a == null) {
            C36203c c36203cM147296h = classId.m147296h();
            C35645f0.m144275o(c36203cM147296h, "classId.packageFqName");
            InterfaceC35912k0 interfaceC35912k0Mo145422O = interfaceC35855d0.mo145422O(c36203cM147296h);
            List<C36206f> listM147307f = classId.m147297i().m147307f();
            C35645f0.m144275o(listM147307f, "classId.relativeClassName.pathSegments()");
            MemberScope memberScopeMo145460t = interfaceC35912k0Mo145422O.mo145460t();
            Object objM143185G2 = C35411r0.m143185G2(listM147307f);
            C35645f0.m144275o(objM143185G2, "segments.first()");
            InterfaceC35860f interfaceC35860fMo146093h = memberScopeMo145460t.mo146093h((C36206f) objM143185G2, NoLookupLocation.FROM_DESERIALIZATION);
            if (interfaceC35860fMo146093h == null) {
                return null;
            }
            for (C36206f name : listM147307f.subList(1, listM147307f.size())) {
                if (!(interfaceC35860fMo146093h instanceof InterfaceC35854d)) {
                    return null;
                }
                MemberScope memberScopeMo145416I = ((InterfaceC35854d) interfaceC35860fMo146093h).mo145416I();
                C35645f0.m144275o(name, "name");
                InterfaceC35860f interfaceC35860fMo146093h2 = memberScopeMo145416I.mo146093h(name, NoLookupLocation.FROM_DESERIALIZATION);
                interfaceC35860fMo146093h = interfaceC35860fMo146093h2 instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo146093h2 : null;
                if (interfaceC35860fMo146093h == null) {
                    return null;
                }
            }
            return interfaceC35860fMo146093h;
        }
        C36203c c36203cM147296h2 = classId.m147296h();
        C35645f0.m144275o(c36203cM147296h2, "classId.packageFqName");
        InterfaceC35912k0 interfaceC35912k0Mo145422O2 = interfaceC35855d0M148238a.mo145422O(c36203cM147296h2);
        List<C36206f> listM147307f2 = classId.m147297i().m147307f();
        C35645f0.m144275o(listM147307f2, "classId.relativeClassName.pathSegments()");
        MemberScope memberScopeMo145460t2 = interfaceC35912k0Mo145422O2.mo145460t();
        Object objM143185G22 = C35411r0.m143185G2(listM147307f2);
        C35645f0.m144275o(objM143185G22, "segments.first()");
        InterfaceC35860f interfaceC35860fMo146093h3 = memberScopeMo145460t2.mo146093h((C36206f) objM143185G22, NoLookupLocation.FROM_DESERIALIZATION);
        if (interfaceC35860fMo146093h3 == null) {
            interfaceC35860fMo146093h3 = null;
            break;
        }
        for (C36206f name2 : listM147307f2.subList(1, listM147307f2.size())) {
            if (interfaceC35860fMo146093h3 instanceof InterfaceC35854d) {
                MemberScope memberScopeMo145416I2 = ((InterfaceC35854d) interfaceC35860fMo146093h3).mo145416I();
                C35645f0.m144275o(name2, "name");
                InterfaceC35860f interfaceC35860fMo146093h4 = memberScopeMo145416I2.mo146093h(name2, NoLookupLocation.FROM_DESERIALIZATION);
                interfaceC35860fMo146093h3 = interfaceC35860fMo146093h4 instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo146093h4 : null;
                if (interfaceC35860fMo146093h3 != null) {
                }
            }
            interfaceC35860fMo146093h3 = null;
        }
        if (interfaceC35860fMo146093h3 != null) {
            return interfaceC35860fMo146093h3;
        }
        C36203c c36203cM147296h3 = classId.m147296h();
        C35645f0.m144275o(c36203cM147296h3, "classId.packageFqName");
        InterfaceC35912k0 interfaceC35912k0Mo145422O3 = interfaceC35855d0.mo145422O(c36203cM147296h3);
        List<C36206f> listM147307f3 = classId.m147297i().m147307f();
        C35645f0.m144275o(listM147307f3, "classId.relativeClassName.pathSegments()");
        MemberScope memberScopeMo145460t3 = interfaceC35912k0Mo145422O3.mo145460t();
        Object objM143185G23 = C35411r0.m143185G2(listM147307f3);
        C35645f0.m144275o(objM143185G23, "segments.first()");
        InterfaceC35860f interfaceC35860fMo146093h5 = memberScopeMo145460t3.mo146093h((C36206f) objM143185G23, NoLookupLocation.FROM_DESERIALIZATION);
        if (interfaceC35860fMo146093h5 == null) {
            return null;
        }
        for (C36206f name3 : listM147307f3.subList(1, listM147307f3.size())) {
            if (!(interfaceC35860fMo146093h5 instanceof InterfaceC35854d)) {
                return null;
            }
            MemberScope memberScopeMo145416I3 = ((InterfaceC35854d) interfaceC35860fMo146093h5).mo145416I();
            C35645f0.m144275o(name3, "name");
            InterfaceC35860f interfaceC35860fMo146093h6 = memberScopeMo145416I3.mo146093h(name3, NoLookupLocation.FROM_DESERIALIZATION);
            interfaceC35860fMo146093h5 = interfaceC35860fMo146093h6 instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo146093h6 : null;
            if (interfaceC35860fMo146093h5 == null) {
                return null;
            }
        }
        return interfaceC35860fMo146093h5;
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC35854d m145354c(@NotNull InterfaceC35855d0 interfaceC35855d0, @NotNull C36202b classId, @NotNull NotFoundClasses notFoundClasses) {
        C35645f0.m144276p(interfaceC35855d0, "<this>");
        C35645f0.m144276p(classId, "classId");
        C35645f0.m144276p(notFoundClasses, "notFoundClasses");
        InterfaceC35854d interfaceC35854dM145352a = m145352a(interfaceC35855d0, classId);
        return interfaceC35854dM145352a != null ? interfaceC35854dM145352a : notFoundClasses.m145360d(classId, SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149353N1(SequencesKt__SequencesKt.m149293t(classId, C35825x24bfe126.INSTANCE), new InterfaceC39210l<C36202b, Integer>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$2
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Integer invoke(@NotNull C36202b it) {
                C35645f0.m144276p(it, "it");
                return 0;
            }
        })));
    }

    @Nullable
    /* renamed from: d */
    public static final InterfaceC35965x0 m145355d(@NotNull InterfaceC35855d0 interfaceC35855d0, @NotNull C36202b classId) {
        C35645f0.m144276p(interfaceC35855d0, "<this>");
        C35645f0.m144276p(classId, "classId");
        InterfaceC35860f interfaceC35860fM145353b = m145353b(interfaceC35855d0, classId);
        if (interfaceC35860fM145353b instanceof InterfaceC35965x0) {
            return (InterfaceC35965x0) interfaceC35860fM145353b;
        }
        return null;
    }
}

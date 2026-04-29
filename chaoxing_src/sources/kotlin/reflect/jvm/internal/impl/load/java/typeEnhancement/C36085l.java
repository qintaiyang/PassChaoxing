package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35819d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.load.java.C36042t;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.checker.C36457o;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36085l {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC35844e f134907a;

    /* renamed from: b */
    @NotNull
    public static final C36075b f134908b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.l$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f134909a;

        static {
            int[] iArr = new int[NullabilityQualifier.values().length];
            try {
                iArr[NullabilityQualifier.NULLABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NullabilityQualifier.NOT_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f134909a = iArr;
        }
    }

    static {
        C36203c ENHANCED_NULLABILITY_ANNOTATION = C36042t.f134864u;
        C35645f0.m144275o(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        f134907a = new C36075b(ENHANCED_NULLABILITY_ANNOTATION);
        C36203c ENHANCED_MUTABILITY_ANNOTATION = C36042t.f134865v;
        C35645f0.m144275o(ENHANCED_MUTABILITY_ANNOTATION, "ENHANCED_MUTABILITY_ANNOTATION");
        f134908b = new C36075b(ENHANCED_MUTABILITY_ANNOTATION);
    }

    /* renamed from: f */
    public static final InterfaceC35860f m146433f(InterfaceC35860f interfaceC35860f, C36077d c36077d, TypeComponentPosition typeComponentPosition) {
        C35819d c35819d = C35819d.f134163a;
        if (!C36083j.m146426a(typeComponentPosition) || !(interfaceC35860f instanceof InterfaceC35854d)) {
            return null;
        }
        if (c36077d.m146394c() == MutabilityQualifier.READ_ONLY && typeComponentPosition == TypeComponentPosition.FLEXIBLE_LOWER) {
            InterfaceC35854d interfaceC35854d = (InterfaceC35854d) interfaceC35860f;
            if (c35819d.m145331c(interfaceC35854d)) {
                return c35819d.m145329a(interfaceC35854d);
            }
        }
        if (c36077d.m146394c() == MutabilityQualifier.MUTABLE && typeComponentPosition == TypeComponentPosition.FLEXIBLE_UPPER) {
            InterfaceC35854d interfaceC35854d2 = (InterfaceC35854d) interfaceC35860f;
            if (c35819d.m145332d(interfaceC35854d2)) {
                return c35819d.m145330b(interfaceC35854d2);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC35844e m146434g() {
        return f134907a;
    }

    /* renamed from: i */
    public static final boolean m146436i(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return C36086m.m146439c(C36457o.f136075a, abstractC36466d0);
    }

    /* renamed from: e */
    public static final InterfaceC35844e m146432e(List<? extends InterfaceC35844e> list) {
        int size = list.size();
        if (size != 0) {
            if (size != 1) {
                return new CompositeAnnotations((List<? extends InterfaceC35844e>) C35411r0.m143288a6(list));
            }
            return (InterfaceC35844e) C35411r0.m143347m5(list);
        }
        throw new IllegalStateException("At least one Annotations object expected");
    }

    /* renamed from: h */
    public static final Boolean m146435h(C36077d c36077d, TypeComponentPosition typeComponentPosition) {
        int i11;
        if (!C36083j.m146426a(typeComponentPosition)) {
            return null;
        }
        NullabilityQualifier nullabilityQualifierM146395d = c36077d.m146395d();
        if (nullabilityQualifierM146395d == null) {
            i11 = -1;
        } else {
            i11 = a.f134909a[nullabilityQualifierM146395d.ordinal()];
        }
        if (i11 != 1) {
            if (i11 != 2) {
                return null;
            }
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }
}

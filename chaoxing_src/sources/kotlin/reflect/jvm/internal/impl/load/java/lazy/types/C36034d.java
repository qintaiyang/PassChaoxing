package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36517v;
import kotlin.reflect.jvm.internal.impl.types.C36519w;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36034d extends C36517v {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f134819a;

        static {
            int[] iArr = new int[JavaTypeFlexibility.values().length];
            try {
                iArr[JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JavaTypeFlexibility.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f134819a = iArr;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.C36517v
    @NotNull
    /* renamed from: a */
    public InterfaceC36437c1 mo146296a(@NotNull InterfaceC35967y0 parameter, @NotNull C36519w typeAttr, @NotNull TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, @NotNull AbstractC36466d0 erasedUpperBound) {
        InterfaceC36437c1 c36470e1;
        C35645f0.m144276p(parameter, "parameter");
        C35645f0.m144276p(typeAttr, "typeAttr");
        C35645f0.m144276p(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        C35645f0.m144276p(erasedUpperBound, "erasedUpperBound");
        if (!(typeAttr instanceof C36031a)) {
            return super.mo146296a(parameter, typeAttr, typeParameterUpperBoundEraser, erasedUpperBound);
        }
        C36031a c36031aM146291l = (C36031a) typeAttr;
        if (!c36031aM146291l.m146288i()) {
            c36031aM146291l = c36031aM146291l.m146291l(JavaTypeFlexibility.INFLEXIBLE);
        }
        int i11 = a.f134819a[c36031aM146291l.m146286g().ordinal()];
        if (i11 == 1) {
            return new C36470e1(Variance.INVARIANT, erasedUpperBound);
        }
        if (i11 != 2 && i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (parameter.mo145406l().getAllowsOutPosition()) {
            List<InterfaceC35967y0> parameters = erasedUpperBound.mo148013J0().getParameters();
            C35645f0.m144275o(parameters, "erasedUpperBound.constructor.parameters");
            c36470e1 = !parameters.isEmpty() ? new C36470e1(Variance.OUT_VARIANCE, erasedUpperBound) : C36482i1.m148935t(parameter, c36031aM146291l);
        } else {
            c36470e1 = new C36470e1(Variance.INVARIANT, DescriptorUtilsKt.m148117j(parameter).m145205H());
        }
        C35645f0.m144275o(c36470e1, "{\n                if (!p…          }\n            }");
        return c36470e1;
    }
}

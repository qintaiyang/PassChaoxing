package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36517v {
    /* renamed from: b */
    public static /* synthetic */ InterfaceC36437c1 m149050b(C36517v c36517v, InterfaceC35967y0 interfaceC35967y0, C36519w c36519w, TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, AbstractC36466d0 abstractC36466d0, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
        }
        if ((i11 & 8) != 0) {
            abstractC36466d0 = typeParameterUpperBoundEraser.m148688c(interfaceC35967y0, c36519w);
        }
        return c36517v.mo146296a(interfaceC35967y0, c36519w, typeParameterUpperBoundEraser, abstractC36466d0);
    }

    @NotNull
    /* renamed from: a */
    public InterfaceC36437c1 mo146296a(@NotNull InterfaceC35967y0 parameter, @NotNull C36519w typeAttr, @NotNull TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, @NotNull AbstractC36466d0 erasedUpperBound) {
        C35645f0.m144276p(parameter, "parameter");
        C35645f0.m144276p(typeAttr, "typeAttr");
        C35645f0.m144276p(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        C35645f0.m144276p(erasedUpperBound, "erasedUpperBound");
        return new C36470e1(Variance.OUT_VARIANCE, erasedUpperBound);
    }
}

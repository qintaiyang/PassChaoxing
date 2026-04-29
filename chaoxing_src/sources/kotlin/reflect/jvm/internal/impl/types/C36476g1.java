package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.C35847h;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38926k;
import t60.C40216f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36476g1 {
    @NotNull
    /* renamed from: a */
    public static final AbstractC36484j0 m148901a(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        AbstractC36491l1 abstractC36491l1Mo148888M0 = abstractC36466d0.mo148888M0();
        AbstractC36484j0 abstractC36484j0 = abstractC36491l1Mo148888M0 instanceof AbstractC36484j0 ? (AbstractC36484j0) abstractC36491l1Mo148888M0 : null;
        if (abstractC36484j0 != null) {
            return abstractC36484j0;
        }
        throw new IllegalStateException(("This is should be simple type: " + abstractC36466d0).toString());
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: b */
    public static final AbstractC36466d0 m148902b(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull List<? extends InterfaceC36437c1> newArguments, @NotNull InterfaceC35844e newAnnotations) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        C35645f0.m144276p(newArguments, "newArguments");
        C35645f0.m144276p(newAnnotations, "newAnnotations");
        return m148905e(abstractC36466d0, newArguments, newAnnotations, null, 4, null);
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: c */
    public static final AbstractC36466d0 m148903c(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull List<? extends InterfaceC36437c1> newArguments, @NotNull InterfaceC35844e newAnnotations, @NotNull List<? extends InterfaceC36437c1> newArgumentsForUpperBound) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        C35645f0.m144276p(newArguments, "newArguments");
        C35645f0.m144276p(newAnnotations, "newAnnotations");
        C35645f0.m144276p(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArguments.isEmpty() || newArguments == abstractC36466d0.mo148011H0()) && newAnnotations == abstractC36466d0.getAnnotations()) {
            return abstractC36466d0;
        }
        C36520w0 c36520w0Mo148012I0 = abstractC36466d0.mo148012I0();
        if ((newAnnotations instanceof C35847h) && newAnnotations.isEmpty()) {
            newAnnotations = InterfaceC35844e.f134204w0.m145396b();
        }
        C36520w0 c36520w0M149065a = C36522x0.m149065a(c36520w0Mo148012I0, newAnnotations);
        AbstractC36491l1 abstractC36491l1Mo148888M0 = abstractC36466d0.mo148888M0();
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36523y) {
            AbstractC36523y abstractC36523y = (AbstractC36523y) abstractC36491l1Mo148888M0;
            return KotlinTypeFactory.m148643d(m148904d(abstractC36523y.m149067R0(), newArguments, c36520w0M149065a), m148904d(abstractC36523y.m149068S0(), newArgumentsForUpperBound, c36520w0M149065a));
        }
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36484j0) {
            return m148904d((AbstractC36484j0) abstractC36491l1Mo148888M0, newArguments, c36520w0M149065a);
        }
        throw new NoWhenBranchMatchedException();
    }

    @InterfaceC38926k
    @NotNull
    /* renamed from: d */
    public static final AbstractC36484j0 m148904d(@NotNull AbstractC36484j0 abstractC36484j0, @NotNull List<? extends InterfaceC36437c1> newArguments, @NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(abstractC36484j0, "<this>");
        C35645f0.m144276p(newArguments, "newArguments");
        C35645f0.m144276p(newAttributes, "newAttributes");
        return (newArguments.isEmpty() && newAttributes == abstractC36484j0.mo148012I0()) ? abstractC36484j0 : newArguments.isEmpty() ? abstractC36484j0.mo146273P0(newAttributes) : abstractC36484j0 instanceof C40216f ? ((C40216f) abstractC36484j0).m163381V0(newArguments) : KotlinTypeFactory.m148650l(newAttributes, abstractC36484j0.mo148013J0(), newArguments, abstractC36484j0.mo146399K0(), null, 16, null);
    }

    /* renamed from: e */
    public static /* synthetic */ AbstractC36466d0 m148905e(AbstractC36466d0 abstractC36466d0, List list, InterfaceC35844e interfaceC35844e, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = abstractC36466d0.mo148011H0();
        }
        if ((i11 & 2) != 0) {
            interfaceC35844e = abstractC36466d0.getAnnotations();
        }
        if ((i11 & 4) != 0) {
            list2 = list;
        }
        return m148903c(abstractC36466d0, list, interfaceC35844e, list2);
    }

    /* renamed from: f */
    public static /* synthetic */ AbstractC36484j0 m148906f(AbstractC36484j0 abstractC36484j0, List list, C36520w0 c36520w0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = abstractC36484j0.mo148011H0();
        }
        if ((i11 & 2) != 0) {
            c36520w0 = abstractC36484j0.mo148012I0();
        }
        return m148904d(abstractC36484j0, list, c36520w0);
    }
}

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nflexibleTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 flexibleTypes.kt\norg/jetbrains/kotlin/types/FlexibleTypesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n288#2:186\n1726#2,3:187\n289#2:190\n1549#2:191\n1620#2,3:192\n1549#2:195\n1620#2,3:196\n*S KotlinDebug\n*F\n+ 1 flexibleTypes.kt\norg/jetbrains/kotlin/types/FlexibleTypesKt\n*L\n50#1:186\n51#1:187,3\n50#1:190\n62#1:191\n62#1:192,3\n65#1:195\n65#1:196,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36433b0 {
    @NotNull
    /* renamed from: a */
    public static final AbstractC36523y m148738a(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        AbstractC36491l1 abstractC36491l1Mo148888M0 = abstractC36466d0.mo148888M0();
        C35645f0.m144274n(abstractC36491l1Mo148888M0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (AbstractC36523y) abstractC36491l1Mo148888M0;
    }

    /* renamed from: b */
    public static final boolean m148739b(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        return abstractC36466d0.mo148888M0() instanceof AbstractC36523y;
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC36484j0 m148740c(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        AbstractC36491l1 abstractC36491l1Mo148888M0 = abstractC36466d0.mo148888M0();
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36523y) {
            return ((AbstractC36523y) abstractC36491l1Mo148888M0).m149067R0();
        }
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36484j0) {
            return (AbstractC36484j0) abstractC36491l1Mo148888M0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC36484j0 m148741d(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        AbstractC36491l1 abstractC36491l1Mo148888M0 = abstractC36466d0.mo148888M0();
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36523y) {
            return ((AbstractC36523y) abstractC36491l1Mo148888M0).m149068S0();
        }
        if (abstractC36491l1Mo148888M0 instanceof AbstractC36484j0) {
            return (AbstractC36484j0) abstractC36491l1Mo148888M0;
        }
        throw new NoWhenBranchMatchedException();
    }
}

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypeWithEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeWithEnhancement.kt\norg/jetbrains/kotlin/types/TypeWithEnhancementKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,169:1\n1549#2:170\n1620#2,3:171\n1726#2,3:174\n*S KotlinDebug\n*F\n+ 1 TypeWithEnhancement.kt\norg/jetbrains/kotlin/types/TypeWithEnhancementKt\n*L\n97#1:170\n97#1:171,3\n112#1:174,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36488k1 {
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: a */
    public static final AbstractC36466d0 m148945a(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        if (abstractC36466d0 instanceof InterfaceC36485j1) {
            return ((InterfaceC36485j1) abstractC36466d0).mo148727p0();
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC36491l1 m148946b(@NotNull AbstractC36491l1 abstractC36491l1, @NotNull AbstractC36466d0 origin) {
        C35645f0.m144276p(abstractC36491l1, "<this>");
        C35645f0.m144276p(origin, "origin");
        return m148948d(abstractC36491l1, m148945a(origin));
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC36491l1 m148947c(@NotNull AbstractC36491l1 abstractC36491l1, @NotNull AbstractC36466d0 origin, @NotNull InterfaceC39210l<? super AbstractC36466d0, ? extends AbstractC36466d0> transform) {
        C35645f0.m144276p(abstractC36491l1, "<this>");
        C35645f0.m144276p(origin, "origin");
        C35645f0.m144276p(transform, "transform");
        AbstractC36466d0 abstractC36466d0M148945a = m148945a(origin);
        return m148948d(abstractC36491l1, abstractC36466d0M148945a != null ? transform.invoke(abstractC36466d0M148945a) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: d */
    public static final AbstractC36491l1 m148948d(@NotNull AbstractC36491l1 abstractC36491l1, @Nullable AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36491l1, "<this>");
        if (abstractC36491l1 instanceof InterfaceC36485j1) {
            return m148948d(((InterfaceC36485j1) abstractC36491l1).mo148726p(), abstractC36466d0);
        }
        if (abstractC36466d0 == null || C35645f0.m144267g(abstractC36466d0, abstractC36491l1)) {
            return abstractC36491l1;
        }
        if (abstractC36491l1 instanceof AbstractC36484j0) {
            return new C36493m0((AbstractC36484j0) abstractC36491l1, abstractC36466d0);
        }
        if (abstractC36491l1 instanceof AbstractC36523y) {
            return new C36430a0((AbstractC36523y) abstractC36491l1, abstractC36466d0);
        }
        throw new NoWhenBranchMatchedException();
    }
}

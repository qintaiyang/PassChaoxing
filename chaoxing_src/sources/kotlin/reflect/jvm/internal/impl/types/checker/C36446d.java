package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36523y;
import kotlin.reflect.jvm.internal.impl.types.C36433b0;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.C36515u;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nIntersectionType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/IntersectionTypeKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n1549#2:184\n1620#2,3:185\n1549#2:188\n1620#2,3:189\n1549#2:192\n1620#2,3:193\n*S KotlinDebug\n*F\n+ 1 IntersectionType.kt\norg/jetbrains/kotlin/types/checker/IntersectionTypeKt\n*L\n26#1:184\n26#1:185,3\n38#1:188\n38#1:189,3\n58#1:192\n58#1:193,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36446d {
    @NotNull
    /* renamed from: a */
    public static final AbstractC36491l1 m148837a(@NotNull List<? extends AbstractC36491l1> types) {
        AbstractC36484j0 abstractC36484j0M149067R0;
        C35645f0.m144276p(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (AbstractC36491l1) C35411r0.m143347m5(types);
        }
        List<? extends AbstractC36491l1> list = types;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        boolean z11 = false;
        boolean z12 = false;
        for (AbstractC36491l1 abstractC36491l1 : list) {
            z11 = z11 || C36469e0.m148892a(abstractC36491l1);
            if (abstractC36491l1 instanceof AbstractC36484j0) {
                abstractC36484j0M149067R0 = (AbstractC36484j0) abstractC36491l1;
            } else {
                if (!(abstractC36491l1 instanceof AbstractC36523y)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (C36515u.m149049a(abstractC36491l1)) {
                    return abstractC36491l1;
                }
                abstractC36484j0M149067R0 = ((AbstractC36523y) abstractC36491l1).m149067R0();
                z12 = true;
            }
            arrayList.add(abstractC36484j0M149067R0);
        }
        if (z11) {
            return C40218h.m163386d(ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, types.toString());
        }
        if (!z12) {
            return TypeIntersector.f136055a.m148761c(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(C36433b0.m148741d((AbstractC36491l1) it.next()));
        }
        TypeIntersector typeIntersector = TypeIntersector.f136055a;
        return KotlinTypeFactory.m148643d(typeIntersector.m148761c(arrayList), typeIntersector.m148761c(arrayList2));
    }
}

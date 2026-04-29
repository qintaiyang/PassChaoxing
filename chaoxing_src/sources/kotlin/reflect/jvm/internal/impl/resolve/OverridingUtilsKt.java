package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.LinkedList;
import kotlin.C35487h2;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.utils.C36556f;
import org.jetbrains.annotations.NotNull;
import p001a0.AbstractC0000a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\noverridingUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 overridingUtils.kt\norg/jetbrains/kotlin/resolve/OverridingUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1620#2,3:85\n847#2,2:88\n*S KotlinDebug\n*F\n+ 1 overridingUtils.kt\norg/jetbrains/kotlin/resolve/OverridingUtilsKt\n*L\n40#1:85,3\n72#1:88,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class OverridingUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: a */
    public static final <H> Collection<H> m147983a(@NotNull Collection<? extends H> collection, @NotNull InterfaceC39210l<? super H, ? extends InterfaceC35834a> descriptorByHandle) {
        C35645f0.m144276p(collection, "<this>");
        C35645f0.m144276p(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        C36556f c36556fM149144a = C36556f.f136268c.m149144a();
        while (!linkedList.isEmpty()) {
            Object objM143185G2 = C35411r0.m143185G2(linkedList);
            final C36556f c36556fM149144a2 = C36556f.f136268c.m149144a();
            Collection<AbstractC0000a.a> collectionM147954p = OverridingUtil.m147954p(objM143185G2, linkedList, descriptorByHandle, new InterfaceC39210l<H, C35487h2>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt$selectMostSpecificInEachOverridableGroup$overridableGroup$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Object obj) {
                    invoke2((C36267x410e6287<H>) obj);
                    return C35487h2.f133515a;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(H it) {
                    C36556f<H> c36556f = c36556fM149144a2;
                    C35645f0.m144275o(it, "it");
                    c36556f.add(it);
                }
            });
            C35645f0.m144275o(collectionM147954p, "conflictedHandles = Smar…nflictedHandles.add(it) }");
            if (collectionM147954p.size() == 1 && c36556fM149144a2.isEmpty()) {
                Object objM143337k5 = C35411r0.m143337k5(collectionM147954p);
                C35645f0.m144275o(objM143337k5, "overridableGroup.single()");
                c36556fM149144a.add(objM143337k5);
            } else {
                AbstractC0000a.a aVar = (Object) OverridingUtil.m147940L(collectionM147954p, descriptorByHandle);
                C35645f0.m144275o(aVar, "selectMostSpecificMember…roup, descriptorByHandle)");
                InterfaceC35834a interfaceC35834aInvoke = descriptorByHandle.invoke(aVar);
                for (AbstractC0000a.a it : collectionM147954p) {
                    C35645f0.m144275o(it, "it");
                    if (!OverridingUtil.m147933B(interfaceC35834aInvoke, descriptorByHandle.invoke(it))) {
                        c36556fM149144a2.add(it);
                    }
                }
                if (!c36556fM149144a2.isEmpty()) {
                    c36556fM149144a.addAll(c36556fM149144a2);
                }
                c36556fM149144a.add(aVar);
            }
        }
        return c36556fM149144a;
    }
}

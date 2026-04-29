package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35852c0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKotlinTypeRefiner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinTypeRefiner.kt\norg/jetbrains/kotlin/types/checker/KotlinTypeRefinerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1549#2:91\n1620#2,3:92\n*S KotlinDebug\n*F\n+ 1 KotlinTypeRefiner.kt\norg/jetbrains/kotlin/types/checker/KotlinTypeRefinerKt\n*L\n78#1:91\n78#1:92,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36449g {

    /* renamed from: a */
    @NotNull
    public static final C35852c0<C36456n<AbstractC36463u>> f136060a = new C35852c0<>("KotlinTypeRefiner");

    @NotNull
    /* renamed from: a */
    public static final C35852c0<C36456n<AbstractC36463u>> m148849a() {
        return f136060a;
    }

    @NotNull
    /* renamed from: b */
    public static final List<AbstractC36466d0> m148850b(@NotNull AbstractC36448f abstractC36448f, @NotNull Iterable<? extends AbstractC36466d0> types) {
        C35645f0.m144276p(abstractC36448f, "<this>");
        C35645f0.m144276p(types, "types");
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(types, 10));
        Iterator<? extends AbstractC36466d0> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(abstractC36448f.mo148847a(it.next()));
        }
        return arrayList;
    }
}

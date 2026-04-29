package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCompanionObjectMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompanionObjectMapping.kt\norg/jetbrains/kotlin/builtins/CompanionObjectMapping\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,20:1\n1549#2:21\n1620#2,3:22\n1620#2,3:25\n*S KotlinDebug\n*F\n+ 1 CompanionObjectMapping.kt\norg/jetbrains/kotlin/builtins/CompanionObjectMapping\n*L\n12#1:21\n12#1:22,3\n16#1:25,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35795b {

    /* renamed from: a */
    @NotNull
    public static final C35795b f133963a = new C35795b();

    /* renamed from: b */
    @NotNull
    public static final Set<C36202b> f133964b;

    static {
        Set<PrimitiveType> set = PrimitiveType.NUMBER_TYPES;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(C35803h.m145249c((PrimitiveType) it.next()));
        }
        C36203c c36203cM147324l = C35803h.a.f134067h.m147324l();
        C35645f0.m144275o(c36203cM147324l, "string.toSafe()");
        List listM143202J4 = C35411r0.m143202J4(arrayList, c36203cM147324l);
        C36203c c36203cM147324l2 = C35803h.a.f134071j.m147324l();
        C35645f0.m144275o(c36203cM147324l2, "_boolean.toSafe()");
        List listM143202J42 = C35411r0.m143202J4(listM143202J4, c36203cM147324l2);
        C36203c c36203cM147324l3 = C35803h.a.f134089s.m147324l();
        C35645f0.m144275o(c36203cM147324l3, "_enum.toSafe()");
        List listM143202J43 = C35411r0.m143202J4(listM143202J42, c36203cM147324l3);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = listM143202J43.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(C36202b.m147291m((C36203c) it2.next()));
        }
        f133964b = linkedHashSet;
    }

    @NotNull
    /* renamed from: a */
    public final Set<C36202b> m145127a() {
        return f133964b;
    }

    @NotNull
    /* renamed from: b */
    public final Set<C36202b> m145128b() {
        return f133964b;
    }
}

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C35411r0;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.load.java.C36042t;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1;
import org.jetbrains.annotations.NotNull;
import v60.InterfaceC40669g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ntypeEnhancementUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeEnhancementUtils.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/TypeEnhancementUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1#2:62\n1#2:73\n1#2:86\n1#2:99\n1603#3,9:63\n1855#3:72\n1856#3:74\n1612#3:75\n1603#3,9:76\n1855#3:85\n1856#3:87\n1612#3:88\n1603#3,9:89\n1855#3:98\n1856#3:100\n1612#3:101\n1747#3,3:102\n*S KotlinDebug\n*F\n+ 1 typeEnhancementUtils.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/TypeEnhancementUtilsKt\n*L\n41#1:73\n43#1:86\n45#1:99\n41#1:63,9\n41#1:72\n41#1:74\n41#1:75\n43#1:76,9\n43#1:85\n43#1:87\n43#1:88\n45#1:89,9\n45#1:98\n45#1:100\n45#1:101\n54#1:102,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36086m {
    @NotNull
    /* renamed from: a */
    public static final C36077d m146437a(@NotNull C36077d c36077d, @NotNull Collection<C36077d> superQualifiers, boolean z11, boolean z12, boolean z13) {
        NullabilityQualifier nullabilityQualifierM146441e;
        boolean z14;
        C35645f0.m144276p(c36077d, "<this>");
        C35645f0.m144276p(superQualifiers, "superQualifiers");
        Collection<C36077d> collection = superQualifiers;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            NullabilityQualifier nullabilityQualifierM146438b = m146438b((C36077d) it.next());
            if (nullabilityQualifierM146438b != null) {
                arrayList.add(nullabilityQualifierM146438b);
            }
        }
        NullabilityQualifier nullabilityQualifierM146441e2 = m146441e(C35411r0.m143313f6(arrayList), m146438b(c36077d), z11);
        if (nullabilityQualifierM146441e2 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = collection.iterator();
            while (it2.hasNext()) {
                NullabilityQualifier nullabilityQualifierM146395d = ((C36077d) it2.next()).m146395d();
                if (nullabilityQualifierM146395d != null) {
                    arrayList2.add(nullabilityQualifierM146395d);
                }
            }
            nullabilityQualifierM146441e = m146441e(C35411r0.m143313f6(arrayList2), c36077d.m146395d(), z11);
        } else {
            nullabilityQualifierM146441e = nullabilityQualifierM146441e2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = collection.iterator();
        while (it3.hasNext()) {
            MutabilityQualifier mutabilityQualifierM146394c = ((C36077d) it3.next()).m146394c();
            if (mutabilityQualifierM146394c != null) {
                arrayList3.add(mutabilityQualifierM146394c);
            }
        }
        MutabilityQualifier mutabilityQualifier = (MutabilityQualifier) m146440d(C35411r0.m143313f6(arrayList3), MutabilityQualifier.MUTABLE, MutabilityQualifier.READ_ONLY, c36077d.m146394c(), z11);
        NullabilityQualifier nullabilityQualifier = null;
        if (nullabilityQualifierM146441e != null && !z13 && (!z12 || nullabilityQualifierM146441e != NullabilityQualifier.NULLABLE)) {
            nullabilityQualifier = nullabilityQualifierM146441e;
        }
        boolean z15 = false;
        if (nullabilityQualifier == NullabilityQualifier.NOT_NULL) {
            if (!c36077d.m146393b()) {
                if (!collection.isEmpty()) {
                    Iterator<T> it4 = collection.iterator();
                    while (it4.hasNext()) {
                        if (((C36077d) it4.next()).m146393b()) {
                        }
                    }
                }
                z14 = false;
            }
            z14 = true;
            break;
        }
        z14 = false;
        if (nullabilityQualifier != null && nullabilityQualifierM146441e2 != nullabilityQualifierM146441e) {
            z15 = true;
        }
        return new C36077d(nullabilityQualifier, mutabilityQualifier, z14, z15);
    }

    /* renamed from: c */
    public static final boolean m146439c(@NotNull InterfaceC36479h1 interfaceC36479h1, @NotNull InterfaceC40669g type) {
        C35645f0.m144276p(interfaceC36479h1, "<this>");
        C35645f0.m144276p(type, "type");
        C36203c ENHANCED_NULLABILITY_ANNOTATION = C36042t.f134864u;
        C35645f0.m144275o(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return interfaceC36479h1.mo148206l(type, ENHANCED_NULLABILITY_ANNOTATION);
    }

    /* renamed from: d */
    public static final <T> T m146440d(Set<? extends T> set, T t11, T t12, T t13, boolean z11) {
        Set<? extends T> setM143313f6;
        if (!z11) {
            if (t13 != null && (setM143313f6 = C35411r0.m143313f6(C35427w1.m143452D(set, t13))) != null) {
                set = setM143313f6;
            }
            return (T) C35411r0.m143352n5(set);
        }
        T t14 = set.contains(t11) ? t11 : set.contains(t12) ? t12 : null;
        if (C35645f0.m144267g(t14, t11) && C35645f0.m144267g(t13, t12)) {
            return null;
        }
        return t13 == null ? t14 : t13;
    }

    /* renamed from: e */
    public static final NullabilityQualifier m146441e(Set<? extends NullabilityQualifier> set, NullabilityQualifier nullabilityQualifier, boolean z11) {
        NullabilityQualifier nullabilityQualifier2 = NullabilityQualifier.FORCE_FLEXIBILITY;
        return nullabilityQualifier == nullabilityQualifier2 ? nullabilityQualifier2 : (NullabilityQualifier) m146440d(set, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, nullabilityQualifier, z11);
    }

    /* renamed from: b */
    public static final NullabilityQualifier m146438b(C36077d c36077d) {
        if (c36077d.m146396e()) {
            return null;
        }
        return c36077d.m146395d();
    }
}

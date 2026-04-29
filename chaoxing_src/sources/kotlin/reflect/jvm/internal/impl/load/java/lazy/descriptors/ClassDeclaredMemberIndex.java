package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import h60.C33577p;
import h60.InterfaceC33568g;
import h60.InterfaceC33575n;
import h60.InterfaceC33578q;
import h60.InterfaceC33579r;
import h60.InterfaceC33584w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDeclaredMemberIndex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeclaredMemberIndex.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/ClassDeclaredMemberIndex\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n970#2:67\n999#2,3:68\n1002#2,3:78\n674#2:81\n704#2,4:82\n1137#2,3:95\n1137#2,3:98\n361#3,7:71\n766#4:86\n857#4,2:87\n1194#4,2:89\n1222#4,4:91\n*S KotlinDebug\n*F\n+ 1 DeclaredMemberIndex.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/ClassDeclaredMemberIndex\n*L\n52#1:67\n52#1:68,3\n52#1:78,3\n53#1:81\n53#1:82,4\n57#1:95,3\n60#1:98,3\n52#1:71,7\n54#1:86\n54#1:87,2\n54#1:89,2\n54#1:91,4\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ClassDeclaredMemberIndex implements InterfaceC36022a {

    /* renamed from: a */
    @NotNull
    public final InterfaceC33568g f134700a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<InterfaceC33578q, Boolean> f134701b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC39210l<InterfaceC33579r, Boolean> f134702c;

    /* renamed from: d */
    @NotNull
    public final Map<C36206f, List<InterfaceC33579r>> f134703d;

    /* renamed from: e */
    @NotNull
    public final Map<C36206f, InterfaceC33575n> f134704e;

    /* renamed from: f */
    @NotNull
    public final Map<C36206f, InterfaceC33584w> f134705f;

    /* JADX WARN: Multi-variable type inference failed */
    public ClassDeclaredMemberIndex(@NotNull InterfaceC33568g jClass, @NotNull InterfaceC39210l<? super InterfaceC33578q, Boolean> memberFilter) {
        C35645f0.m144276p(jClass, "jClass");
        C35645f0.m144276p(memberFilter, "memberFilter");
        this.f134700a = jClass;
        this.f134701b = memberFilter;
        InterfaceC39210l<InterfaceC33579r, Boolean> interfaceC39210l = new InterfaceC39210l<InterfaceC33579r, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.ClassDeclaredMemberIndex$methodFilter$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull InterfaceC33579r m11) {
                C35645f0.m144276p(m11, "m");
                return Boolean.valueOf(((Boolean) this.this$0.f134701b.invoke(m11)).booleanValue() && !C33577p.m135878c(m11));
            }
        };
        this.f134702c = interfaceC39210l;
        InterfaceC36625m interfaceC36625mM149360P0 = SequencesKt___SequencesKt.m149360P0(C35411r0.m143174E1(jClass.mo135863t()), interfaceC39210l);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : interfaceC36625mM149360P0) {
            C36206f name = ((InterfaceC33579r) obj).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f134703d = linkedHashMap;
        InterfaceC36625m interfaceC36625mM149360P02 = SequencesKt___SequencesKt.m149360P0(C35411r0.m143174E1(this.f134700a.mo135854J()), this.f134701b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : interfaceC36625mM149360P02) {
            linkedHashMap2.put(((InterfaceC33575n) obj2).getName(), obj2);
        }
        this.f134704e = linkedHashMap2;
        Collection<InterfaceC33584w> collectionMo135850D = this.f134700a.mo135850D();
        InterfaceC39210l<InterfaceC33578q, Boolean> interfaceC39210l2 = this.f134701b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionMo135850D) {
            if (((Boolean) interfaceC39210l2.invoke(obj3)).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C35384i0.m142570d0(arrayList2, 10)), 16));
        for (Object obj4 : arrayList2) {
            linkedHashMap3.put(((InterfaceC33584w) obj4).getName(), obj4);
        }
        this.f134705f = linkedHashMap3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
    @NotNull
    /* renamed from: a */
    public Set<C36206f> mo146084a() {
        InterfaceC36625m interfaceC36625mM149360P0 = SequencesKt___SequencesKt.m149360P0(C35411r0.m143174E1(this.f134700a.mo135863t()), this.f134702c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = interfaceC36625mM149360P0.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((InterfaceC33579r) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
    @NotNull
    /* renamed from: b */
    public Set<C36206f> mo146085b() {
        return this.f134705f.keySet();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
    @Nullable
    /* renamed from: c */
    public InterfaceC33575n mo146086c(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        return this.f134704e.get(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
    @NotNull
    /* renamed from: d */
    public Set<C36206f> mo146087d() {
        InterfaceC36625m interfaceC36625mM149360P0 = SequencesKt___SequencesKt.m149360P0(C35411r0.m143174E1(this.f134700a.mo135854J()), this.f134701b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = interfaceC36625mM149360P0.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((InterfaceC33575n) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
    @NotNull
    /* renamed from: e */
    public Collection<InterfaceC33579r> mo146088e(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        List<InterfaceC33579r> list = this.f134703d.get(name);
        return list != null ? list : C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.InterfaceC36022a
    @Nullable
    /* renamed from: f */
    public InterfaceC33584w mo146089f(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        return this.f134705f.get(name);
    }
}

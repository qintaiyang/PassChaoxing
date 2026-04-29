package kotlin.collections;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p001a0.AbstractC0000a;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import q50.InterfaceC39216r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nGrouping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n*L\n1#1,291:1\n80#1,6:292\n53#1:298\n80#1,6:299\n80#1,6:305\n53#1:311\n80#1,6:312\n80#1,6:318\n53#1:324\n80#1,6:325\n80#1,6:331\n189#1:337\n80#1,6:338\n*S KotlinDebug\n*F\n+ 1 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n*L\n53#1:292,6\n112#1:298\n112#1:299,6\n143#1:305,6\n164#1:311\n164#1:312,6\n189#1:318,6\n211#1:324\n211#1:325,6\n239#1:331,6\n257#1:337\n257#1:338,6\n*E\n"})
/* renamed from: kotlin.collections.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35432y0 extends C35429x0 {
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: c */
    public static final <T, K, R> Map<K, R> m143463c(@NotNull InterfaceC35423v0<T, ? extends K> interfaceC35423v0, @NotNull InterfaceC39216r<? super K, ? super R, ? super T, ? super Boolean, ? extends R> operation) {
        C35645f0.m144276p(interfaceC35423v0, "<this>");
        C35645f0.m144276p(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itMo142411b = interfaceC35423v0.mo142411b();
        while (itMo142411b.hasNext()) {
            ?? next = itMo142411b.next();
            Object objMo142410a = interfaceC35423v0.mo142410a(next);
            AbstractC0000a.a aVar = (Object) linkedHashMap.get(objMo142410a);
            linkedHashMap.put(objMo142410a, operation.invoke(objMo142410a, aVar, next, Boolean.valueOf(aVar == null && !linkedHashMap.containsKey(objMo142410a))));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: d */
    public static final <T, K, R, M extends Map<? super K, R>> M m143464d(@NotNull InterfaceC35423v0<T, ? extends K> interfaceC35423v0, @NotNull M destination, @NotNull InterfaceC39216r<? super K, ? super R, ? super T, ? super Boolean, ? extends R> operation) {
        C35645f0.m144276p(interfaceC35423v0, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(operation, "operation");
        Iterator<T> itMo142411b = interfaceC35423v0.mo142411b();
        while (itMo142411b.hasNext()) {
            ?? next = itMo142411b.next();
            Object objMo142410a = interfaceC35423v0.mo142410a(next);
            AbstractC0000a.a aVar = (Object) destination.get(objMo142410a);
            destination.put(objMo142410a, operation.invoke(objMo142410a, aVar, next, Boolean.valueOf(aVar == null && !destination.containsKey(objMo142410a))));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: e */
    public static final <T, K, M extends Map<? super K, Integer>> M m143465e(@NotNull InterfaceC35423v0<T, ? extends K> interfaceC35423v0, @NotNull M destination) {
        C35645f0.m144276p(interfaceC35423v0, "<this>");
        C35645f0.m144276p(destination, "destination");
        Iterator<T> itMo142411b = interfaceC35423v0.mo142411b();
        while (itMo142411b.hasNext()) {
            K kMo142410a = interfaceC35423v0.mo142410a(itMo142411b.next());
            Object obj = destination.get(kMo142410a);
            if (obj == null && !destination.containsKey(kMo142410a)) {
                obj = 0;
            }
            destination.put(kMo142410a, Integer.valueOf(((Number) obj).intValue() + 1));
        }
        return destination;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: f */
    public static final <T, K, R> Map<K, R> m143466f(@NotNull InterfaceC35423v0<T, ? extends K> interfaceC35423v0, R r11, @NotNull InterfaceC39214p<? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(interfaceC35423v0, "<this>");
        C35645f0.m144276p(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itMo142411b = interfaceC35423v0.mo142411b();
        while (itMo142411b.hasNext()) {
            ?? next = itMo142411b.next();
            K kMo142410a = interfaceC35423v0.mo142410a(next);
            AbstractC0000a.b bVar = (Object) linkedHashMap.get(kMo142410a);
            if (bVar == null && !linkedHashMap.containsKey(kMo142410a)) {
                bVar = (Object) r11;
            }
            linkedHashMap.put(kMo142410a, operation.invoke(bVar, next));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: g */
    public static final <T, K, R> Map<K, R> m143467g(@NotNull InterfaceC35423v0<T, ? extends K> interfaceC35423v0, @NotNull InterfaceC39214p<? super K, ? super T, ? extends R> initialValueSelector, @NotNull InterfaceC39215q<? super K, ? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(interfaceC35423v0, "<this>");
        C35645f0.m144276p(initialValueSelector, "initialValueSelector");
        C35645f0.m144276p(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itMo142411b = interfaceC35423v0.mo142411b();
        while (itMo142411b.hasNext()) {
            ?? next = itMo142411b.next();
            Object objMo142410a = interfaceC35423v0.mo142410a(next);
            R rInvoke = (Object) linkedHashMap.get(objMo142410a);
            if (rInvoke == null && !linkedHashMap.containsKey(objMo142410a)) {
                rInvoke = initialValueSelector.invoke(objMo142410a, next);
            }
            linkedHashMap.put(objMo142410a, operation.invoke(objMo142410a, rInvoke, next));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: h */
    public static final <T, K, R, M extends Map<? super K, R>> M m143468h(@NotNull InterfaceC35423v0<T, ? extends K> interfaceC35423v0, @NotNull M destination, R r11, @NotNull InterfaceC39214p<? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(interfaceC35423v0, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(operation, "operation");
        Iterator<T> itMo142411b = interfaceC35423v0.mo142411b();
        while (itMo142411b.hasNext()) {
            ?? next = itMo142411b.next();
            K kMo142410a = interfaceC35423v0.mo142410a(next);
            AbstractC0000a.b bVar = (Object) destination.get(kMo142410a);
            if (bVar == null && !destination.containsKey(kMo142410a)) {
                bVar = (Object) r11;
            }
            destination.put(kMo142410a, operation.invoke(bVar, next));
        }
        return destination;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: i */
    public static final <T, K, R, M extends Map<? super K, R>> M m143469i(@NotNull InterfaceC35423v0<T, ? extends K> interfaceC35423v0, @NotNull M destination, @NotNull InterfaceC39214p<? super K, ? super T, ? extends R> initialValueSelector, @NotNull InterfaceC39215q<? super K, ? super R, ? super T, ? extends R> operation) {
        C35645f0.m144276p(interfaceC35423v0, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(initialValueSelector, "initialValueSelector");
        C35645f0.m144276p(operation, "operation");
        Iterator<T> itMo142411b = interfaceC35423v0.mo142411b();
        while (itMo142411b.hasNext()) {
            ?? next = itMo142411b.next();
            Object objMo142410a = interfaceC35423v0.mo142410a(next);
            R rInvoke = (Object) destination.get(objMo142410a);
            if (rInvoke == null && !destination.containsKey(objMo142410a)) {
                rInvoke = initialValueSelector.invoke(objMo142410a, next);
            }
            destination.put(objMo142410a, operation.invoke(objMo142410a, rInvoke, next));
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: j */
    public static final <S, T extends S, K> Map<K, S> m143470j(@NotNull InterfaceC35423v0<T, ? extends K> interfaceC35423v0, @NotNull InterfaceC39215q<? super K, ? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(interfaceC35423v0, "<this>");
        C35645f0.m144276p(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itMo142411b = interfaceC35423v0.mo142411b();
        while (itMo142411b.hasNext()) {
            S sInvoke = (Object) itMo142411b.next();
            Object objMo142410a = interfaceC35423v0.mo142410a(sInvoke);
            AbstractC0000a.a aVar = (Object) linkedHashMap.get(objMo142410a);
            if (!(aVar == null && !linkedHashMap.containsKey(objMo142410a))) {
                sInvoke = operation.invoke(objMo142410a, aVar, sInvoke);
            }
            linkedHashMap.put(objMo142410a, sInvoke);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: k */
    public static final <S, T extends S, K, M extends Map<? super K, S>> M m143471k(@NotNull InterfaceC35423v0<T, ? extends K> interfaceC35423v0, @NotNull M destination, @NotNull InterfaceC39215q<? super K, ? super S, ? super T, ? extends S> operation) {
        C35645f0.m144276p(interfaceC35423v0, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(operation, "operation");
        Iterator itMo142411b = interfaceC35423v0.mo142411b();
        while (itMo142411b.hasNext()) {
            S sInvoke = (Object) itMo142411b.next();
            Object objMo142410a = interfaceC35423v0.mo142410a(sInvoke);
            AbstractC0000a.a aVar = (Object) destination.get(objMo142410a);
            if (!(aVar == null && !destination.containsKey(objMo142410a))) {
                sInvoke = operation.invoke(objMo142410a, aVar, sInvoke);
            }
            destination.put(objMo142410a, sInvoke);
        }
        return destination;
    }
}

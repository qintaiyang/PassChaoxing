package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Random;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35674u;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCollectionsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionsJVM.kt\nkotlin/collections/CollectionsKt__CollectionsJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
/* renamed from: kotlin.collections.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35378g0 {
    @InterfaceC35063f
    /* renamed from: a */
    public static final <T> ArrayList<T> m142506a(T[] tArr) {
        C35645f0.m144276p(tArr, "<this>");
        return new ArrayList<>(C35381h0.m142558u(tArr, true));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: b */
    public static <E> List<E> m142507b(@NotNull List<E> builder) {
        C35645f0.m144276p(builder, "builder");
        return ((ListBuilder) builder).build();
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: c */
    public static final <E> List<E> m142508c(int i11, InterfaceC39210l<? super List<E>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        List listM142516k = m142516k(i11);
        builderAction.invoke(listM142516k);
        return m142507b(listM142516k);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: d */
    public static final <E> List<E> m142509d(InterfaceC39210l<? super List<E>, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        List listM142515j = m142515j();
        builderAction.invoke(listM142515j);
        return m142507b(listM142515j);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: e */
    public static final int m142510e(int i11) {
        if (i11 < 0) {
            C35381h0.m142552a0();
        }
        return i11;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: f */
    public static final int m142511f(int i11) {
        if (i11 < 0) {
            C35381h0.m142553b0();
        }
        return i11;
    }

    @InterfaceC35063f
    /* renamed from: g */
    public static final Object[] m142512g(Collection<?> collection) {
        C35645f0.m144276p(collection, "collection");
        return C35674u.m144434a(collection);
    }

    @InterfaceC35063f
    /* renamed from: h */
    public static final <T> T[] m142513h(Collection<?> collection, T[] array) {
        C35645f0.m144276p(collection, "collection");
        C35645f0.m144276p(array, "array");
        return (T[]) C35674u.m144435b(collection, array);
    }

    @NotNull
    /* renamed from: i */
    public static final <T> Object[] m142514i(@NotNull T[] tArr, boolean z11) {
        C35645f0.m144276p(tArr, "<this>");
        if (z11 && C35645f0.m144267g(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        C35645f0.m144275o(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: j */
    public static <E> List<E> m142515j() {
        return new ListBuilder(0, 1, null);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: k */
    public static <E> List<E> m142516k(int i11) {
        return new ListBuilder(i11);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: m */
    public static final <T> List<T> m142518m(@NotNull Iterable<? extends T> iterable) {
        C35645f0.m144276p(iterable, "<this>");
        List<T> listM143298c6 = C35411r0.m143298c6(iterable);
        Collections.shuffle(listM143298c6);
        return listM143298c6;
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: n */
    public static final <T> List<T> m142519n(@NotNull Iterable<? extends T> iterable, @NotNull Random random) {
        C35645f0.m144276p(iterable, "<this>");
        C35645f0.m144276p(random, "random");
        List<T> listM143298c6 = C35411r0.m143298c6(iterable);
        Collections.shuffle(listM143298c6, random);
        return listM143298c6;
    }

    @NotNull
    /* renamed from: o */
    public static <T> T[] m142520o(int i11, @NotNull T[] array) {
        C35645f0.m144276p(array, "array");
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }

    @InterfaceC35063f
    /* renamed from: p */
    public static final <T> List<T> m142521p(Enumeration<T> enumeration) {
        C35645f0.m144276p(enumeration, "<this>");
        ArrayList list = Collections.list(enumeration);
        C35645f0.m144275o(list, "list(...)");
        return list;
    }

    @NotNull
    /* renamed from: l */
    public static <T> List<T> m142517l(T t11) {
        List<T> listSingletonList = Collections.singletonList(t11);
        C35645f0.m144275o(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }
}

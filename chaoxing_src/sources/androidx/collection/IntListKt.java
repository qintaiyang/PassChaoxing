package androidx.collection;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nIntList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntList.kt\nandroidx/collection/IntListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntList.kt\nandroidx/collection/MutableIntList\n*L\n1#1,969:1\n1#2:970\n713#3,2:971\n713#3,2:973\n713#3,2:975\n713#3,2:977\n713#3,2:979\n713#3,2:981\n*S KotlinDebug\n*F\n+ 1 IntList.kt\nandroidx/collection/IntListKt\n*L\n938#1:971,2\n947#1:973,2\n948#1:975,2\n958#1:977,2\n959#1:979,2\n960#1:981,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class IntListKt {

    @NotNull
    private static final IntList EmptyIntList = new MutableIntList(0);

    @NotNull
    public static final IntList intListOf() {
        return EmptyIntList;
    }

    @NotNull
    public static final MutableIntList mutableIntListOf() {
        return new MutableIntList(0, 1, null);
    }

    @NotNull
    public static final IntList emptyIntList() {
        return EmptyIntList;
    }

    @NotNull
    public static final IntList intListOf(int i11) {
        return mutableIntListOf(i11);
    }

    @NotNull
    public static final MutableIntList mutableIntListOf(int i11) {
        MutableIntList mutableIntList = new MutableIntList(1);
        mutableIntList.add(i11);
        return mutableIntList;
    }

    @NotNull
    public static final IntList intListOf(int i11, int i12) {
        return mutableIntListOf(i11, i12);
    }

    @NotNull
    public static final IntList intListOf(int i11, int i12, int i13) {
        return mutableIntListOf(i11, i12, i13);
    }

    @NotNull
    public static final MutableIntList mutableIntListOf(int i11, int i12) {
        MutableIntList mutableIntList = new MutableIntList(2);
        mutableIntList.add(i11);
        mutableIntList.add(i12);
        return mutableIntList;
    }

    @NotNull
    public static final IntList intListOf(@NotNull int... elements) {
        C35645f0.m144276p(elements, "elements");
        MutableIntList mutableIntList = new MutableIntList(elements.length);
        mutableIntList.plusAssign(elements);
        return mutableIntList;
    }

    @NotNull
    public static final MutableIntList mutableIntListOf(int i11, int i12, int i13) {
        MutableIntList mutableIntList = new MutableIntList(3);
        mutableIntList.add(i11);
        mutableIntList.add(i12);
        mutableIntList.add(i13);
        return mutableIntList;
    }

    @NotNull
    public static final MutableIntList mutableIntListOf(@NotNull int... elements) {
        C35645f0.m144276p(elements, "elements");
        MutableIntList mutableIntList = new MutableIntList(elements.length);
        mutableIntList.plusAssign(elements);
        return mutableIntList;
    }
}

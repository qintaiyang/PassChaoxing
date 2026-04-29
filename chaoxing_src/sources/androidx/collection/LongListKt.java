package androidx.collection;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLongList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongList.kt\nandroidx/collection/LongListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LongList.kt\nandroidx/collection/MutableLongList\n*L\n1#1,969:1\n1#2:970\n713#3,2:971\n713#3,2:973\n713#3,2:975\n713#3,2:977\n713#3,2:979\n713#3,2:981\n*S KotlinDebug\n*F\n+ 1 LongList.kt\nandroidx/collection/LongListKt\n*L\n938#1:971,2\n947#1:973,2\n948#1:975,2\n958#1:977,2\n959#1:979,2\n960#1:981,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class LongListKt {

    @NotNull
    private static final LongList EmptyLongList = new MutableLongList(0);

    @NotNull
    public static final LongList longListOf() {
        return EmptyLongList;
    }

    @NotNull
    public static final MutableLongList mutableLongListOf() {
        return new MutableLongList(0, 1, null);
    }

    @NotNull
    public static final LongList emptyLongList() {
        return EmptyLongList;
    }

    @NotNull
    public static final LongList longListOf(long j11) {
        return mutableLongListOf(j11);
    }

    @NotNull
    public static final MutableLongList mutableLongListOf(long j11) {
        MutableLongList mutableLongList = new MutableLongList(1);
        mutableLongList.add(j11);
        return mutableLongList;
    }

    @NotNull
    public static final LongList longListOf(long j11, long j12) {
        return mutableLongListOf(j11, j12);
    }

    @NotNull
    public static final LongList longListOf(long j11, long j12, long j13) {
        return mutableLongListOf(j11, j12, j13);
    }

    @NotNull
    public static final MutableLongList mutableLongListOf(long j11, long j12) {
        MutableLongList mutableLongList = new MutableLongList(2);
        mutableLongList.add(j11);
        mutableLongList.add(j12);
        return mutableLongList;
    }

    @NotNull
    public static final LongList longListOf(@NotNull long... elements) {
        C35645f0.m144276p(elements, "elements");
        MutableLongList mutableLongList = new MutableLongList(elements.length);
        mutableLongList.plusAssign(elements);
        return mutableLongList;
    }

    @NotNull
    public static final MutableLongList mutableLongListOf(long j11, long j12, long j13) {
        MutableLongList mutableLongList = new MutableLongList(3);
        mutableLongList.add(j11);
        mutableLongList.add(j12);
        mutableLongList.add(j13);
        return mutableLongList;
    }

    @NotNull
    public static final MutableLongList mutableLongListOf(@NotNull long... elements) {
        C35645f0.m144276p(elements, "elements");
        MutableLongList mutableLongList = new MutableLongList(elements.length);
        mutableLongList.plusAssign(elements);
        return mutableLongList;
    }
}

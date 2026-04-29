package androidx.collection;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFloatList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatList.kt\nandroidx/collection/FloatListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FloatList.kt\nandroidx/collection/MutableFloatList\n*L\n1#1,969:1\n1#2:970\n713#3,2:971\n713#3,2:973\n713#3,2:975\n713#3,2:977\n713#3,2:979\n713#3,2:981\n*S KotlinDebug\n*F\n+ 1 FloatList.kt\nandroidx/collection/FloatListKt\n*L\n938#1:971,2\n947#1:973,2\n948#1:975,2\n958#1:977,2\n959#1:979,2\n960#1:981,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FloatListKt {

    @NotNull
    private static final FloatList EmptyFloatList = new MutableFloatList(0);

    @NotNull
    public static final FloatList floatListOf() {
        return EmptyFloatList;
    }

    @NotNull
    public static final MutableFloatList mutableFloatListOf() {
        return new MutableFloatList(0, 1, null);
    }

    @NotNull
    public static final FloatList emptyFloatList() {
        return EmptyFloatList;
    }

    @NotNull
    public static final FloatList floatListOf(float f11) {
        return mutableFloatListOf(f11);
    }

    @NotNull
    public static final MutableFloatList mutableFloatListOf(float f11) {
        MutableFloatList mutableFloatList = new MutableFloatList(1);
        mutableFloatList.add(f11);
        return mutableFloatList;
    }

    @NotNull
    public static final FloatList floatListOf(float f11, float f12) {
        return mutableFloatListOf(f11, f12);
    }

    @NotNull
    public static final FloatList floatListOf(float f11, float f12, float f13) {
        return mutableFloatListOf(f11, f12, f13);
    }

    @NotNull
    public static final MutableFloatList mutableFloatListOf(float f11, float f12) {
        MutableFloatList mutableFloatList = new MutableFloatList(2);
        mutableFloatList.add(f11);
        mutableFloatList.add(f12);
        return mutableFloatList;
    }

    @NotNull
    public static final FloatList floatListOf(@NotNull float... elements) {
        C35645f0.m144276p(elements, "elements");
        MutableFloatList mutableFloatList = new MutableFloatList(elements.length);
        mutableFloatList.plusAssign(elements);
        return mutableFloatList;
    }

    @NotNull
    public static final MutableFloatList mutableFloatListOf(float f11, float f12, float f13) {
        MutableFloatList mutableFloatList = new MutableFloatList(3);
        mutableFloatList.add(f11);
        mutableFloatList.add(f12);
        mutableFloatList.add(f13);
        return mutableFloatList;
    }

    @NotNull
    public static final MutableFloatList mutableFloatListOf(@NotNull float... elements) {
        C35645f0.m144276p(elements, "elements");
        MutableFloatList mutableFloatList = new MutableFloatList(elements.length);
        mutableFloatList.plusAssign(elements);
        return mutableFloatList;
    }
}

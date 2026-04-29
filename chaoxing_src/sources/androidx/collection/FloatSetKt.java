package androidx.collection;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFloatSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatSet.kt\nandroidx/collection/FloatSetKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,853:1\n1#2:854\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FloatSetKt {

    @NotNull
    private static final MutableFloatSet EmptyFloatSet = new MutableFloatSet(0);

    @NotNull
    private static final float[] EmptyFloatArray = new float[0];

    @NotNull
    public static final FloatSet floatSetOf() {
        return EmptyFloatSet;
    }

    @NotNull
    public static final MutableFloatSet mutableFloatSetOf() {
        return new MutableFloatSet(0, 1, null);
    }

    @NotNull
    public static final FloatSet emptyFloatSet() {
        return EmptyFloatSet;
    }

    @NotNull
    public static final FloatSet floatSetOf(float f11) {
        return mutableFloatSetOf(f11);
    }

    @NotNull
    public static final float[] getEmptyFloatArray() {
        return EmptyFloatArray;
    }

    @NotNull
    public static final MutableFloatSet mutableFloatSetOf(float f11) {
        MutableFloatSet mutableFloatSet = new MutableFloatSet(1);
        mutableFloatSet.plusAssign(f11);
        return mutableFloatSet;
    }

    @NotNull
    public static final FloatSet floatSetOf(float f11, float f12) {
        return mutableFloatSetOf(f11, f12);
    }

    public static final int hash(float f11) {
        int iFloatToIntBits = Float.floatToIntBits(f11) * ScatterMapKt.MurmurHashC1;
        return iFloatToIntBits ^ (iFloatToIntBits << 16);
    }

    @NotNull
    public static final FloatSet floatSetOf(float f11, float f12, float f13) {
        return mutableFloatSetOf(f11, f12, f13);
    }

    @NotNull
    public static final MutableFloatSet mutableFloatSetOf(float f11, float f12) {
        MutableFloatSet mutableFloatSet = new MutableFloatSet(2);
        mutableFloatSet.plusAssign(f11);
        mutableFloatSet.plusAssign(f12);
        return mutableFloatSet;
    }

    @NotNull
    public static final FloatSet floatSetOf(@NotNull float... elements) {
        C35645f0.m144276p(elements, "elements");
        MutableFloatSet mutableFloatSet = new MutableFloatSet(elements.length);
        mutableFloatSet.plusAssign(elements);
        return mutableFloatSet;
    }

    @NotNull
    public static final MutableFloatSet mutableFloatSetOf(float f11, float f12, float f13) {
        MutableFloatSet mutableFloatSet = new MutableFloatSet(3);
        mutableFloatSet.plusAssign(f11);
        mutableFloatSet.plusAssign(f12);
        mutableFloatSet.plusAssign(f13);
        return mutableFloatSet;
    }

    @NotNull
    public static final MutableFloatSet mutableFloatSetOf(@NotNull float... elements) {
        C35645f0.m144276p(elements, "elements");
        MutableFloatSet mutableFloatSet = new MutableFloatSet(elements.length);
        mutableFloatSet.plusAssign(elements);
        return mutableFloatSet;
    }
}

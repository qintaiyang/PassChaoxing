package androidx.collection;

import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import p50.InterfaceC38923h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFloatFloatPair.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 2 PackingUtils.kt\nandroidx/collection/PackingUtilsKt\n+ 3 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n*L\n1#1,85:1\n48#1:93\n54#1:95\n24#2,3:86\n22#3:89\n22#3:90\n22#3:91\n22#3:92\n22#3:94\n*S KotlinDebug\n*F\n+ 1 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n*L\n83#1:93\n83#1:95\n42#1:86,3\n48#1:89\n54#1:90\n67#1:91\n81#1:92\n83#1:94\n*E\n"})
@InterfaceC38923h
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FloatFloatPair {

    @InterfaceC38922g
    public final long packedValue;

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m170208constructorimpl(long j11) {
        return j11;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FloatFloatPair m170204boximpl(long j11) {
        return new FloatFloatPair(j11);
    }

    /* renamed from: component1-impl, reason: not valid java name */
    public static final float m170205component1impl(long j11) {
        return Float.intBitsToFloat((int) (j11 >> 32));
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m170207constructorimpl(float f11, float f12) {
        return m170208constructorimpl((Float.floatToRawIntBits(f12) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32));
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m170209equalsimpl(long j11, Object obj) {
        return (obj instanceof FloatFloatPair) && j11 == ((FloatFloatPair) obj).m170215unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m170210equalsimpl0(long j11, long j12) {
        return j11 == j12;
    }

    /* renamed from: getFirst-impl, reason: not valid java name */
    public static final float m170211getFirstimpl(long j11) {
        return Float.intBitsToFloat((int) (j11 >> 32));
    }

    @NotNull
    /* renamed from: toString-impl, reason: not valid java name */
    public static String m170214toStringimpl(long j11) {
        return '(' + Float.intBitsToFloat((int) (j11 >> 32)) + ", " + Float.intBitsToFloat((int) (j11 & 4294967295L)) + ')';
    }

    public boolean equals(Object obj) {
        return m170209equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m170213hashCodeimpl(this.packedValue);
    }

    @NotNull
    public String toString() {
        return m170214toStringimpl(this.packedValue);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m170215unboximpl() {
        return this.packedValue;
    }

    private /* synthetic */ FloatFloatPair(long j11) {
        this.packedValue = j11;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m170213hashCodeimpl(long j11) {
        return C0990a.m1535a(j11);
    }

    /* renamed from: component2-impl, reason: not valid java name */
    public static final float m170206component2impl(long j11) {
        return Float.intBitsToFloat((int) (j11 & 4294967295L));
    }

    /* renamed from: getSecond-impl, reason: not valid java name */
    public static final float m170212getSecondimpl(long j11) {
        return Float.intBitsToFloat((int) (j11 & 4294967295L));
    }

    @InterfaceC36762y0
    public static /* synthetic */ void getPackedValue$annotations() {
    }
}

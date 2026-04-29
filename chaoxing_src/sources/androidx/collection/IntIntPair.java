package androidx.collection;

import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import p50.InterfaceC38923h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nIntIntPair.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntIntPair.kt\nandroidx/collection/IntIntPair\n+ 2 PackingUtils.kt\nandroidx/collection/PackingUtilsKt\n*L\n1#1,83:1\n33#2:84\n*S KotlinDebug\n*F\n+ 1 IntIntPair.kt\nandroidx/collection/IntIntPair\n*L\n41#1:84\n*E\n"})
@InterfaceC38923h
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class IntIntPair {

    @InterfaceC38922g
    public final long packedValue;

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m170220constructorimpl(long j11) {
        return j11;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ IntIntPair m170216boximpl(long j11) {
        return new IntIntPair(j11);
    }

    /* renamed from: component1-impl, reason: not valid java name */
    public static final int m170217component1impl(long j11) {
        return (int) (j11 >> 32);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m170219constructorimpl(int i11, int i12) {
        return m170220constructorimpl((i12 & 4294967295L) | (i11 << 32));
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m170221equalsimpl(long j11, Object obj) {
        return (obj instanceof IntIntPair) && j11 == ((IntIntPair) obj).m170227unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m170222equalsimpl0(long j11, long j12) {
        return j11 == j12;
    }

    /* renamed from: getFirst-impl, reason: not valid java name */
    public static final int m170223getFirstimpl(long j11) {
        return (int) (j11 >> 32);
    }

    @NotNull
    /* renamed from: toString-impl, reason: not valid java name */
    public static String m170226toStringimpl(long j11) {
        return '(' + m170223getFirstimpl(j11) + ", " + m170224getSecondimpl(j11) + ')';
    }

    public boolean equals(Object obj) {
        return m170221equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m170225hashCodeimpl(this.packedValue);
    }

    @NotNull
    public String toString() {
        return m170226toStringimpl(this.packedValue);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m170227unboximpl() {
        return this.packedValue;
    }

    private /* synthetic */ IntIntPair(long j11) {
        this.packedValue = j11;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m170225hashCodeimpl(long j11) {
        return C0990a.m1535a(j11);
    }

    /* renamed from: component2-impl, reason: not valid java name */
    public static final int m170218component2impl(long j11) {
        return (int) (j11 & 4294967295L);
    }

    /* renamed from: getSecond-impl, reason: not valid java name */
    public static final int m170224getSecondimpl(long j11) {
        return (int) (j11 & 4294967295L);
    }

    @InterfaceC36762y0
    public static /* synthetic */ void getPackedValue$annotations() {
    }
}

package kotlin;

import j50.InterfaceC35063f;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "UNumbersKt")
/* renamed from: kotlin.c2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35337c2 {
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: a */
    public static final int m140714a(byte b11) {
        return Integer.numberOfLeadingZeros(b11 & 255) - 24;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: e */
    public static final int m140718e(byte b11) {
        return Integer.bitCount(C36649t1.m149667j(b11 & 255));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: i */
    public static final int m140722i(byte b11) {
        return Integer.numberOfTrailingZeros(b11 | 256);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: l */
    public static final int m140725l(short s11) {
        return Integer.numberOfTrailingZeros(s11 | 65536);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: u */
    public static final byte m140734u(byte b11) {
        return C35705p1.m144704j((byte) Integer.highestOneBit(b11 & 255));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: y */
    public static final byte m140738y(byte b11) {
        return C35705p1.m144704j((byte) Integer.lowestOneBit(b11 & 255));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: A */
    public static final int m140712A(int i11) {
        return C36649t1.m149667j(Integer.lowestOneBit(i11));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: B */
    public static final short m140713B(short s11) {
        return C35467d2.m143601j((short) Integer.lowestOneBit(s11 & C35467d2.f133506d));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: b */
    public static final int m140715b(long j11) {
        return Long.numberOfLeadingZeros(j11);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: c */
    public static final int m140716c(int i11) {
        return Integer.numberOfLeadingZeros(i11);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: d */
    public static final int m140717d(short s11) {
        return Integer.numberOfLeadingZeros(s11 & C35467d2.f133506d) - 16;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: f */
    public static final int m140719f(long j11) {
        return Long.bitCount(j11);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: g */
    public static final int m140720g(int i11) {
        return Integer.bitCount(i11);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: h */
    public static final int m140721h(short s11) {
        return Integer.bitCount(C36649t1.m149667j(s11 & C35467d2.f133506d));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: j */
    public static final int m140723j(long j11) {
        return Long.numberOfTrailingZeros(j11);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: k */
    public static final int m140724k(int i11) {
        return Integer.numberOfTrailingZeros(i11);
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: m */
    public static final long m140726m(long j11, int i11) {
        return C36760x1.m150955j(Long.rotateLeft(j11, i11));
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: n */
    public static final byte m140727n(byte b11, int i11) {
        return C35705p1.m144704j(C35704p0.m144661Z0(b11, i11));
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: o */
    public static final int m140728o(int i11, int i12) {
        return C36649t1.m149667j(Integer.rotateLeft(i11, i12));
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: p */
    public static final short m140729p(short s11, int i11) {
        return C35467d2.m143601j(C35704p0.m144662a1(s11, i11));
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: q */
    public static final long m140730q(long j11, int i11) {
        return C36760x1.m150955j(Long.rotateRight(j11, i11));
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: r */
    public static final byte m140731r(byte b11, int i11) {
        return C35705p1.m144704j(C35704p0.m144663b1(b11, i11));
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: s */
    public static final int m140732s(int i11, int i12) {
        return C36649t1.m149667j(Integer.rotateRight(i11, i12));
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: t */
    public static final short m140733t(short s11, int i11) {
        return C35467d2.m143601j(C35704p0.m144664c1(s11, i11));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: v */
    public static final long m140735v(long j11) {
        return C36760x1.m150955j(Long.highestOneBit(j11));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: w */
    public static final int m140736w(int i11) {
        return C36649t1.m149667j(Integer.highestOneBit(i11));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: x */
    public static final short m140737x(short s11) {
        return C35467d2.m143601j((short) Integer.highestOneBit(s11 & C35467d2.f133506d));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: z */
    public static final long m140739z(long j11) {
        return C36760x1.m150955j(Long.lowestOneBit(j11));
    }
}

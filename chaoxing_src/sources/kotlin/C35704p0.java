package kotlin;

import j50.InterfaceC35063f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35704p0 extends C35701o0 {
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: T0 */
    public static final int m144655T0(byte b11) {
        return Integer.numberOfLeadingZeros(b11 & 255) - 24;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: V0 */
    public static final int m144657V0(byte b11) {
        return Integer.bitCount(b11 & 255);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: X0 */
    public static final int m144659X0(byte b11) {
        return Integer.numberOfTrailingZeros(b11 | 256);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: Y0 */
    public static final int m144660Y0(short s11) {
        return Integer.numberOfTrailingZeros(s11 | 65536);
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: Z0 */
    public static final byte m144661Z0(byte b11, int i11) {
        int i12 = i11 & 7;
        return (byte) (((b11 & 255) >>> (8 - i12)) | (b11 << i12));
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: a1 */
    public static final short m144662a1(short s11, int i11) {
        int i12 = i11 & 15;
        return (short) (((s11 & 65535) >>> (16 - i12)) | (s11 << i12));
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: b1 */
    public static final byte m144663b1(byte b11, int i11) {
        int i12 = i11 & 7;
        return (byte) (((b11 & 255) >>> i12) | (b11 << (8 - i12)));
    }

    @InterfaceC35332b1(version = "1.6")
    /* renamed from: c1 */
    public static final short m144664c1(short s11, int i11) {
        int i12 = i11 & 15;
        return (short) (((s11 & 65535) >>> i12) | (s11 << (16 - i12)));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: d1 */
    public static final byte m144665d1(byte b11) {
        return (byte) Integer.highestOneBit(b11 & 255);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: U0 */
    public static final int m144656U0(short s11) {
        return Integer.numberOfLeadingZeros(s11 & C35467d2.f133506d) - 16;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: W0 */
    public static final int m144658W0(short s11) {
        return Integer.bitCount(s11 & C35467d2.f133506d);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: e1 */
    public static final short m144666e1(short s11) {
        return (short) Integer.highestOneBit(s11 & C35467d2.f133506d);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: f1 */
    public static final byte m144667f1(byte b11) {
        return (byte) Integer.lowestOneBit(b11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: g1 */
    public static final short m144668g1(short s11) {
        return (short) Integer.lowestOneBit(s11);
    }
}

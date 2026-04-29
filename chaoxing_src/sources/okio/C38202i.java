package okio;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import okio.C38223l;
import okio.internal.C38208b;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,187:1\n68#1:188\n74#1:189\n*S KotlinDebug\n*F\n+ 1 Util.kt\nokio/-SegmentedByteString\n*L\n106#1:188\n107#1:189\n*E\n"})
@InterfaceC38925j(name = "-SegmentedByteString")
/* renamed from: okio.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38202i {

    /* renamed from: a */
    @NotNull
    public static final C38223l.a f141011a = new C38223l.a();

    /* renamed from: b */
    public static final int f141012b = -1234567890;

    /* renamed from: a */
    public static final int m157309a(byte b11, int i11) {
        return b11 & i11;
    }

    /* renamed from: b */
    public static final long m157310b(byte b11, long j11) {
        return j11 & b11;
    }

    /* renamed from: c */
    public static final long m157311c(int i11, long j11) {
        return j11 & i11;
    }

    /* renamed from: j */
    public static final long m157318j(int i11, long j11) {
        return Math.min(i11, j11);
    }

    /* renamed from: k */
    public static final long m157319k(long j11, int i11) {
        return Math.min(j11, i11);
    }

    /* renamed from: s */
    public static final int m157327s(byte b11, int i11) {
        return b11 << i11;
    }

    /* renamed from: t */
    public static final int m157328t(byte b11, int i11) {
        return b11 >> i11;
    }

    /* renamed from: x */
    public static final byte m157332x(byte b11, byte b12) {
        return (byte) (b11 ^ b12);
    }

    /* renamed from: d */
    public static final boolean m157312d(@NotNull byte[] a11, int i11, @NotNull byte[] b11, int i12, int i13) {
        C35645f0.m144276p(a11, "a");
        C35645f0.m144276p(b11, "b");
        for (int i14 = 0; i14 < i13; i14++) {
            if (a11[i14 + i11] != b11[i14 + i12]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public static final void m157313e(long j11, long j12, long j13) {
        if ((j12 | j13) < 0 || j12 > j11 || j11 - j12 < j13) {
            throw new ArrayIndexOutOfBoundsException("size=" + j11 + " offset=" + j12 + " byteCount=" + j13);
        }
    }

    /* renamed from: f */
    public static final int m157314f() {
        return f141012b;
    }

    @NotNull
    /* renamed from: g */
    public static final C38223l.a m157315g() {
        return f141011a;
    }

    /* renamed from: i */
    public static final int m157317i(int i11, int i12) {
        return (i11 >>> (32 - i12)) | (i11 << i12);
    }

    /* renamed from: l */
    public static final int m157320l(@NotNull ByteString byteString, int i11) {
        C35645f0.m144276p(byteString, "<this>");
        return i11 == f141012b ? byteString.size() : i11;
    }

    /* renamed from: m */
    public static final int m157321m(@NotNull byte[] bArr, int i11) {
        C35645f0.m144276p(bArr, "<this>");
        return i11 == f141012b ? bArr.length : i11;
    }

    @NotNull
    /* renamed from: n */
    public static final C38223l.a m157322n(@NotNull C38223l.a unsafeCursor) {
        C35645f0.m144276p(unsafeCursor, "unsafeCursor");
        return unsafeCursor == f141011a ? new C38223l.a() : unsafeCursor;
    }

    /* renamed from: o */
    public static final int m157323o(int i11) {
        return ((i11 & 255) << 24) | (((-16777216) & i11) >>> 24) | ((16711680 & i11) >>> 8) | ((65280 & i11) << 8);
    }

    /* renamed from: p */
    public static final long m157324p(long j11) {
        return ((j11 & 255) << 56) | (((-72057594037927936L) & j11) >>> 56) | ((71776119061217280L & j11) >>> 40) | ((280375465082880L & j11) >>> 24) | ((1095216660480L & j11) >>> 8) | ((4278190080L & j11) << 8) | ((16711680 & j11) << 24) | ((65280 & j11) << 40);
    }

    /* renamed from: r */
    public static final long m157326r(long j11, int i11) {
        return (j11 << (64 - i11)) | (j11 >>> i11);
    }

    @NotNull
    /* renamed from: v */
    public static final String m157330v(int i11) {
        if (i11 == 0) {
            return "0";
        }
        int i12 = 0;
        char[] cArr = {C38208b.m157443J()[(i11 >> 28) & 15], C38208b.m157443J()[(i11 >> 24) & 15], C38208b.m157443J()[(i11 >> 20) & 15], C38208b.m157443J()[(i11 >> 16) & 15], C38208b.m157443J()[(i11 >> 12) & 15], C38208b.m157443J()[(i11 >> 8) & 15], C38208b.m157443J()[(i11 >> 4) & 15], C38208b.m157443J()[i11 & 15]};
        while (i12 < 8 && cArr[i12] == '0') {
            i12++;
        }
        return C36670g0.m149889M1(cArr, i12, 8);
    }

    @NotNull
    /* renamed from: w */
    public static final String m157331w(long j11) {
        if (j11 == 0) {
            return "0";
        }
        int i11 = 0;
        char[] cArr = {C38208b.m157443J()[(int) ((j11 >> 60) & 15)], C38208b.m157443J()[(int) ((j11 >> 56) & 15)], C38208b.m157443J()[(int) ((j11 >> 52) & 15)], C38208b.m157443J()[(int) ((j11 >> 48) & 15)], C38208b.m157443J()[(int) ((j11 >> 44) & 15)], C38208b.m157443J()[(int) ((j11 >> 40) & 15)], C38208b.m157443J()[(int) ((j11 >> 36) & 15)], C38208b.m157443J()[(int) ((j11 >> 32) & 15)], C38208b.m157443J()[(int) ((j11 >> 28) & 15)], C38208b.m157443J()[(int) ((j11 >> 24) & 15)], C38208b.m157443J()[(int) ((j11 >> 20) & 15)], C38208b.m157443J()[(int) ((j11 >> 16) & 15)], C38208b.m157443J()[(int) ((j11 >> 12) & 15)], C38208b.m157443J()[(int) ((j11 >> 8) & 15)], C38208b.m157443J()[(int) ((j11 >> 4) & 15)], C38208b.m157443J()[(int) (j11 & 15)]};
        while (i11 < 16 && cArr[i11] == '0') {
            i11++;
        }
        return C36670g0.m149889M1(cArr, i11, 16);
    }

    /* renamed from: q */
    public static final short m157325q(short s11) {
        return (short) (((s11 & 255) << 8) | ((65280 & s11) >>> 8));
    }

    @NotNull
    /* renamed from: u */
    public static final String m157329u(byte b11) {
        return C36670g0.m149887L1(new char[]{C38208b.m157443J()[(b11 >> 4) & 15], C38208b.m157443J()[b11 & 15]});
    }

    /* renamed from: h */
    public static /* synthetic */ void m157316h() {
    }
}

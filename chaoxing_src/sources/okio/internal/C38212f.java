package okio.internal;

import kotlin.C35487h2;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import okio.ByteString;
import okio.C38186c1;
import okio.C38202i;
import okio.C38223l;
import okio.SegmentedByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n63#1,12:252\n85#1,14:264\n85#1,14:278\n85#1,14:292\n85#1,14:306\n63#1,12:320\n1#2:251\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n*L\n147#1:252,12\n160#1:264,14\n182#1:278,14\n202#1:292,14\n219#1:306,14\n239#1:320,12\n*E\n"})
@InterfaceC38925j(name = "-SegmentedByteString")
/* renamed from: okio.internal.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38212f {
    /* renamed from: a */
    public static final int m157575a(@NotNull int[] iArr, int i11, int i12, int i13) {
        C35645f0.m144276p(iArr, "<this>");
        int i14 = i13 - 1;
        while (i12 <= i14) {
            int i15 = (i12 + i14) >>> 1;
            int i16 = iArr[i15];
            if (i16 < i11) {
                i12 = i15 + 1;
            } else {
                if (i16 <= i11) {
                    return i15;
                }
                i14 = i15 - 1;
            }
        }
        return (-i12) - 1;
    }

    /* renamed from: b */
    public static final void m157576b(@NotNull SegmentedByteString segmentedByteString, int i11, @NotNull byte[] target, int i12, int i13) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        C35645f0.m144276p(target, "target");
        long j11 = i13;
        C38202i.m157313e(segmentedByteString.size(), i11, j11);
        C38202i.m157313e(target.length, i12, j11);
        int i14 = i13 + i11;
        int iM157588n = m157588n(segmentedByteString, i11);
        while (i11 < i14) {
            int i15 = iM157588n == 0 ? 0 : segmentedByteString.getDirectory$okio()[iM157588n - 1];
            int i16 = segmentedByteString.getDirectory$okio()[iM157588n] - i15;
            int i17 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iM157588n];
            int iMin = Math.min(i14, i16 + i15) - i11;
            int i18 = i17 + (i11 - i15);
            C35407q.m143091v0(segmentedByteString.getSegments$okio()[iM157588n], target, i12, i18, i18 + iMin);
            i12 += iMin;
            i11 += iMin;
            iM157588n++;
        }
    }

    /* renamed from: c */
    public static final boolean m157577c(@NotNull SegmentedByteString segmentedByteString, @Nullable Object obj) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        if (obj == segmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == segmentedByteString.size() && segmentedByteString.rangeEquals(0, byteString, 0, segmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static final int m157578d(@NotNull SegmentedByteString segmentedByteString) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        return segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length - 1];
    }

    /* renamed from: e */
    public static final int m157579e(@NotNull SegmentedByteString segmentedByteString) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        int hashCode$okio = segmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = segmentedByteString.getSegments$okio().length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1;
        while (i11 < length) {
            int i14 = segmentedByteString.getDirectory$okio()[length + i11];
            int i15 = segmentedByteString.getDirectory$okio()[i11];
            byte[] bArr = segmentedByteString.getSegments$okio()[i11];
            int i16 = (i15 - i12) + i14;
            while (i14 < i16) {
                i13 = (i13 * 31) + bArr[i14];
                i14++;
            }
            i11++;
            i12 = i15;
        }
        segmentedByteString.setHashCode$okio(i13);
        return i13;
    }

    /* renamed from: f */
    public static final byte m157580f(@NotNull SegmentedByteString segmentedByteString, int i11) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        C38202i.m157313e(segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length - 1], i11, 1L);
        int iM157588n = m157588n(segmentedByteString, i11);
        return segmentedByteString.getSegments$okio()[iM157588n][(i11 - (iM157588n == 0 ? 0 : segmentedByteString.getDirectory$okio()[iM157588n - 1])) + segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iM157588n]];
    }

    /* renamed from: g */
    public static final boolean m157581g(@NotNull SegmentedByteString segmentedByteString, int i11, @NotNull ByteString other, int i12, int i13) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        C35645f0.m144276p(other, "other");
        if (i11 < 0 || i11 > segmentedByteString.size() - i13) {
            return false;
        }
        int i14 = i13 + i11;
        int iM157588n = m157588n(segmentedByteString, i11);
        while (i11 < i14) {
            int i15 = iM157588n == 0 ? 0 : segmentedByteString.getDirectory$okio()[iM157588n - 1];
            int i16 = segmentedByteString.getDirectory$okio()[iM157588n] - i15;
            int i17 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iM157588n];
            int iMin = Math.min(i14, i16 + i15) - i11;
            if (!other.rangeEquals(i12, segmentedByteString.getSegments$okio()[iM157588n], i17 + (i11 - i15), iMin)) {
                return false;
            }
            i12 += iMin;
            i11 += iMin;
            iM157588n++;
        }
        return true;
    }

    /* renamed from: h */
    public static final boolean m157582h(@NotNull SegmentedByteString segmentedByteString, int i11, @NotNull byte[] other, int i12, int i13) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        C35645f0.m144276p(other, "other");
        if (i11 < 0 || i11 > segmentedByteString.size() - i13 || i12 < 0 || i12 > other.length - i13) {
            return false;
        }
        int i14 = i13 + i11;
        int iM157588n = m157588n(segmentedByteString, i11);
        while (i11 < i14) {
            int i15 = iM157588n == 0 ? 0 : segmentedByteString.getDirectory$okio()[iM157588n - 1];
            int i16 = segmentedByteString.getDirectory$okio()[iM157588n] - i15;
            int i17 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iM157588n];
            int iMin = Math.min(i14, i16 + i15) - i11;
            if (!C38202i.m157312d(segmentedByteString.getSegments$okio()[iM157588n], i17 + (i11 - i15), other, i12, iMin)) {
                return false;
            }
            i12 += iMin;
            i11 += iMin;
            iM157588n++;
        }
        return true;
    }

    @NotNull
    /* renamed from: i */
    public static final ByteString m157583i(@NotNull SegmentedByteString segmentedByteString, int i11, int i12) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        int iM157320l = C38202i.m157320l(segmentedByteString, i12);
        if (i11 < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i11 + " < 0").toString());
        }
        if (iM157320l > segmentedByteString.size()) {
            throw new IllegalArgumentException(("endIndex=" + iM157320l + " > length(" + segmentedByteString.size() + ')').toString());
        }
        int i13 = iM157320l - i11;
        if (i13 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iM157320l + " < beginIndex=" + i11).toString());
        }
        if (i11 == 0 && iM157320l == segmentedByteString.size()) {
            return segmentedByteString;
        }
        if (i11 == iM157320l) {
            return ByteString.EMPTY;
        }
        int iM157588n = m157588n(segmentedByteString, i11);
        int iM157588n2 = m157588n(segmentedByteString, iM157320l - 1);
        byte[][] bArr = (byte[][]) C35407q.m143033l1(segmentedByteString.getSegments$okio(), iM157588n, iM157588n2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iM157588n <= iM157588n2) {
            int i14 = iM157588n;
            int i15 = 0;
            while (true) {
                iArr[i15] = Math.min(segmentedByteString.getDirectory$okio()[i14] - i11, i13);
                int i16 = i15 + 1;
                iArr[i15 + bArr.length] = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + i14];
                if (i14 == iM157588n2) {
                    break;
                }
                i14++;
                i15 = i16;
            }
        }
        int i17 = iM157588n != 0 ? segmentedByteString.getDirectory$okio()[iM157588n - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i11 - i17);
        return new SegmentedByteString(bArr, iArr);
    }

    @NotNull
    /* renamed from: j */
    public static final byte[] m157584j(@NotNull SegmentedByteString segmentedByteString) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        byte[] bArr = new byte[segmentedByteString.size()];
        int length = segmentedByteString.getSegments$okio().length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < length) {
            int i14 = segmentedByteString.getDirectory$okio()[length + i11];
            int i15 = segmentedByteString.getDirectory$okio()[i11];
            int i16 = i15 - i12;
            C35407q.m143091v0(segmentedByteString.getSegments$okio()[i11], bArr, i13, i14, i14 + i16);
            i13 += i16;
            i11++;
            i12 = i15;
        }
        return bArr;
    }

    /* renamed from: k */
    public static final void m157585k(@NotNull SegmentedByteString segmentedByteString, @NotNull C38223l buffer, int i11, int i12) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        int i13 = i11 + i12;
        int iM157588n = m157588n(segmentedByteString, i11);
        while (i11 < i13) {
            int i14 = iM157588n == 0 ? 0 : segmentedByteString.getDirectory$okio()[iM157588n - 1];
            int i15 = segmentedByteString.getDirectory$okio()[iM157588n] - i14;
            int i16 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iM157588n];
            int iMin = Math.min(i13, i15 + i14) - i11;
            int i17 = i16 + (i11 - i14);
            C38186c1 c38186c1 = new C38186c1(segmentedByteString.getSegments$okio()[iM157588n], i17, i17 + iMin, true, false);
            C38186c1 c38186c12 = buffer.f141074a;
            if (c38186c12 == null) {
                c38186c1.f140983g = c38186c1;
                c38186c1.f140982f = c38186c1;
                buffer.f141074a = c38186c1;
            } else {
                C35645f0.m144273m(c38186c12);
                C38186c1 c38186c13 = c38186c12.f140983g;
                C35645f0.m144273m(c38186c13);
                c38186c13.m157267c(c38186c1);
            }
            i11 += iMin;
            iM157588n++;
        }
        buffer.m157646H0(buffer.size() + i12);
    }

    /* renamed from: m */
    public static final void m157587m(@NotNull SegmentedByteString segmentedByteString, @NotNull InterfaceC39215q<? super byte[], ? super Integer, ? super Integer, C35487h2> action) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        C35645f0.m144276p(action, "action");
        int length = segmentedByteString.getSegments$okio().length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = segmentedByteString.getDirectory$okio()[length + i11];
            int i14 = segmentedByteString.getDirectory$okio()[i11];
            action.invoke(segmentedByteString.getSegments$okio()[i11], Integer.valueOf(i13), Integer.valueOf(i14 - i12));
            i11++;
            i12 = i14;
        }
    }

    /* renamed from: n */
    public static final int m157588n(@NotNull SegmentedByteString segmentedByteString, int i11) {
        C35645f0.m144276p(segmentedByteString, "<this>");
        int iM157575a = m157575a(segmentedByteString.getDirectory$okio(), i11 + 1, 0, segmentedByteString.getSegments$okio().length);
        return iM157575a >= 0 ? iM157575a : ~iM157575a;
    }

    /* renamed from: l */
    public static final void m157586l(SegmentedByteString segmentedByteString, int i11, int i12, InterfaceC39215q<? super byte[], ? super Integer, ? super Integer, C35487h2> interfaceC39215q) {
        int i13;
        int iM157588n = m157588n(segmentedByteString, i11);
        while (i11 < i12) {
            if (iM157588n == 0) {
                i13 = 0;
            } else {
                i13 = segmentedByteString.getDirectory$okio()[iM157588n - 1];
            }
            int i14 = segmentedByteString.getDirectory$okio()[iM157588n] - i13;
            int i15 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + iM157588n];
            int iMin = Math.min(i12, i14 + i13) - i11;
            interfaceC39215q.invoke(segmentedByteString.getSegments$okio()[iM157588n], Integer.valueOf(i15 + (i11 - i13)), Integer.valueOf(iMin));
            i11 += iMin;
            iM157588n++;
        }
    }
}

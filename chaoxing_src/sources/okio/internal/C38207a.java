package okio.internal;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import java.io.EOFException;
import java.io.IOException;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36673i;
import kotlin.text.C36700v0;
import okhttp3.internal.connection.RealConnection;
import okio.ByteString;
import okio.C38186c1;
import okio.C38189d1;
import okio.C38202i;
import okio.C38223l;
import okio.C38225l1;
import okio.C38245v0;
import okio.InterfaceC38192e1;
import okio.InterfaceC38198g1;
import okio.SegmentedByteString;
import org.easydarwin.util.C38398C;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/internal/-Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1730:1\n112#1,20:1753\n112#1,20:1786\n112#1:1806\n114#1,18:1808\n112#1,20:1826\n74#2:1731\n74#2:1732\n74#2:1733\n74#2:1734\n74#2:1735\n74#2:1736\n74#2:1737\n74#2:1738\n74#2:1739\n74#2:1740\n74#2:1741\n74#2:1742\n83#2:1743\n83#2:1744\n77#2:1745\n77#2:1746\n77#2:1747\n77#2:1748\n77#2:1749\n77#2:1750\n77#2:1751\n77#2:1752\n86#2:1773\n89#2:1775\n74#2:1776\n74#2:1777\n74#2:1778\n74#2:1779\n74#2:1780\n74#2:1781\n74#2:1782\n74#2:1783\n74#2:1784\n74#2:1785\n89#2:1807\n86#2:1846\n1#3:1774\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/internal/-Buffer\n*L\n415#1:1753,20\n1292#1:1786,20\n1323#1:1806\n1323#1:1808,18\n1357#1:1826,20\n178#1:1731\n202#1:1732\n321#1:1733\n326#1:1734\n349#1:1735\n350#1:1736\n351#1:1737\n352#1:1738\n358#1:1739\n359#1:1740\n360#1:1741\n361#1:1742\n385#1:1743\n386#1:1744\n392#1:1745\n393#1:1746\n394#1:1747\n395#1:1748\n396#1:1749\n397#1:1750\n398#1:1751\n399#1:1752\n427#1:1773\n888#1:1775\n906#1:1776\n908#1:1777\n912#1:1778\n914#1:1779\n918#1:1780\n920#1:1781\n924#1:1782\n926#1:1783\n946#1:1784\n949#1:1785\n1336#1:1807\n1676#1:1846\n*E\n"})
@InterfaceC38925j(name = "-Buffer")
/* renamed from: okio.internal.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38207a {

    /* renamed from: a */
    @NotNull
    public static final byte[] f141030a = C38225l1.m157701a(C36673i.f136455a);

    /* renamed from: b */
    public static final int f141031b = 4096;

    /* renamed from: c */
    public static final long f141032c = -922337203685477580L;

    /* renamed from: d */
    public static final long f141033d = -7;

    /* renamed from: A */
    public static final void m157369A(@NotNull C38223l c38223l, @NotNull byte[] sink) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(sink, "sink");
        int i11 = 0;
        while (i11 < sink.length) {
            int i12 = c38223l.read(sink, i11, sink.length - i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 += i12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af A[EDGE_INSN: B:43:0x00af->B:37:0x00af BREAK  A[LOOP:0: B:5:0x0013->B:45:?], SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long m157370B(@NotNull C38223l c38223l) throws EOFException {
        int i11;
        C35645f0.m144276p(c38223l, "<this>");
        if (c38223l.size() == 0) {
            throw new EOFException();
        }
        int i12 = 0;
        long j11 = 0;
        boolean z11 = false;
        do {
            C38186c1 c38186c1 = c38223l.f141074a;
            C35645f0.m144273m(c38186c1);
            byte[] bArr = c38186c1.f140977a;
            int i13 = c38186c1.f140978b;
            int i14 = c38186c1.f140979c;
            while (i13 < i14) {
                byte b11 = bArr[i13];
                if (b11 >= 48 && b11 <= 57) {
                    i11 = b11 - 48;
                } else if (b11 >= 97 && b11 <= 102) {
                    i11 = b11 + InterfaceC3877j.a.f7845n;
                } else if (b11 >= 65 && b11 <= 70) {
                    i11 = b11 - 55;
                } else {
                    if (i12 == 0) {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + C38202i.m157329u(b11));
                    }
                    z11 = true;
                    if (i13 != i14) {
                        c38223l.f141074a = c38186c1.m157266b();
                        C38189d1.m157280d(c38186c1);
                    } else {
                        c38186c1.f140978b = i13;
                    }
                    if (!z11) {
                        break;
                    }
                }
                if (((-1152921504606846976L) & j11) != 0) {
                    throw new NumberFormatException("Number too large: " + new C38223l().mo157232H(j11).writeByte(b11).mo157140K());
                }
                j11 = (j11 << 4) | i11;
                i13++;
                i12++;
            }
            if (i13 != i14) {
            }
            if (!z11) {
            }
        } while (c38223l.f141074a != null);
        c38223l.m157646H0(c38223l.size() - i12);
        return j11;
    }

    /* renamed from: C */
    public static final int m157371C(@NotNull C38223l c38223l) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        if (c38223l.size() < 4) {
            throw new EOFException();
        }
        C38186c1 c38186c1 = c38223l.f141074a;
        C35645f0.m144273m(c38186c1);
        int i11 = c38186c1.f140978b;
        int i12 = c38186c1.f140979c;
        if (i12 - i11 < 4) {
            return (c38223l.readByte() & 255) | ((c38223l.readByte() & 255) << 24) | ((c38223l.readByte() & 255) << 16) | ((c38223l.readByte() & 255) << 8);
        }
        byte[] bArr = c38186c1.f140977a;
        int i13 = i11 + 3;
        int i14 = ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 2] & 255) << 8);
        int i15 = i11 + 4;
        int i16 = (bArr[i13] & 255) | i14;
        c38223l.m157646H0(c38223l.size() - 4);
        if (i15 != i12) {
            c38186c1.f140978b = i15;
            return i16;
        }
        c38223l.f141074a = c38186c1.m157266b();
        C38189d1.m157280d(c38186c1);
        return i16;
    }

    /* renamed from: D */
    public static final long m157372D(@NotNull C38223l c38223l) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        if (c38223l.size() < 8) {
            throw new EOFException();
        }
        C38186c1 c38186c1 = c38223l.f141074a;
        C35645f0.m144273m(c38186c1);
        int i11 = c38186c1.f140978b;
        int i12 = c38186c1.f140979c;
        if (i12 - i11 < 8) {
            return ((c38223l.readInt() & 4294967295L) << 32) | (4294967295L & c38223l.readInt());
        }
        byte[] bArr = c38186c1.f140977a;
        int i13 = i11 + 7;
        long j11 = ((bArr[i11 + 3] & 255) << 32) | ((bArr[i11] & 255) << 56) | ((bArr[i11 + 1] & 255) << 48) | ((bArr[i11 + 2] & 255) << 40) | ((bArr[i11 + 4] & 255) << 24) | ((bArr[i11 + 5] & 255) << 16) | ((bArr[i11 + 6] & 255) << 8);
        int i14 = i11 + 8;
        long j12 = j11 | (bArr[i13] & 255);
        c38223l.m157646H0(c38223l.size() - 8);
        if (i14 != i12) {
            c38186c1.f140978b = i14;
            return j12;
        }
        c38223l.f141074a = c38186c1.m157266b();
        C38189d1.m157280d(c38186c1);
        return j12;
    }

    /* renamed from: E */
    public static final short m157373E(@NotNull C38223l c38223l) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        if (c38223l.size() < 2) {
            throw new EOFException();
        }
        C38186c1 c38186c1 = c38223l.f141074a;
        C35645f0.m144273m(c38186c1);
        int i11 = c38186c1.f140978b;
        int i12 = c38186c1.f140979c;
        if (i12 - i11 < 2) {
            return (short) ((c38223l.readByte() & 255) | ((c38223l.readByte() & 255) << 8));
        }
        byte[] bArr = c38186c1.f140977a;
        int i13 = i11 + 1;
        int i14 = (bArr[i11] & 255) << 8;
        int i15 = i11 + 2;
        int i16 = (bArr[i13] & 255) | i14;
        c38223l.m157646H0(c38223l.size() - 2);
        if (i15 == i12) {
            c38223l.f141074a = c38186c1.m157266b();
            C38189d1.m157280d(c38186c1);
        } else {
            c38186c1.f140978b = i15;
        }
        return (short) i16;
    }

    @NotNull
    /* renamed from: F */
    public static final C38223l.a m157374F(@NotNull C38223l c38223l, @NotNull C38223l.a unsafeCursor) {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(unsafeCursor, "unsafeCursor");
        C38223l.a aVarM157322n = C38202i.m157322n(unsafeCursor);
        if (aVarM157322n.f141076a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarM157322n.f141076a = c38223l;
        aVarM157322n.f141077b = false;
        return aVarM157322n;
    }

    @NotNull
    /* renamed from: G */
    public static final String m157375G(@NotNull C38223l c38223l, long j11) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j11).toString());
        }
        if (c38223l.size() < j11) {
            throw new EOFException();
        }
        if (j11 == 0) {
            return "";
        }
        C38186c1 c38186c1 = c38223l.f141074a;
        C35645f0.m144273m(c38186c1);
        int i11 = c38186c1.f140978b;
        if (i11 + j11 > c38186c1.f140979c) {
            return C38216j.m157605c(c38223l.mo157149a0(j11), 0, 0, 3, null);
        }
        int i12 = (int) j11;
        String strM157604b = C38216j.m157604b(c38186c1.f140977a, i11, i11 + i12);
        c38186c1.f140978b += i12;
        c38223l.m157646H0(c38223l.size() - j11);
        if (c38186c1.f140978b == c38186c1.f140979c) {
            c38223l.f141074a = c38186c1.m157266b();
            C38189d1.m157280d(c38186c1);
        }
        return strM157604b;
    }

    /* renamed from: H */
    public static final int m157376H(@NotNull C38223l c38223l) throws EOFException {
        int i11;
        int i12;
        int i13;
        C35645f0.m144276p(c38223l, "<this>");
        if (c38223l.size() == 0) {
            throw new EOFException();
        }
        byte bM157685s0 = c38223l.m157685s0(0L);
        if ((bM157685s0 & 128) == 0) {
            i11 = bM157685s0 & Byte.MAX_VALUE;
            i12 = 1;
            i13 = 0;
        } else if ((bM157685s0 & SecureStorageProvider.INS_CREATE_SS_ENTRY) == 192) {
            i11 = bM157685s0 & 31;
            i12 = 2;
            i13 = 128;
        } else if ((bM157685s0 & InterfaceC3877j.a.f7822b0) == 224) {
            i11 = bM157685s0 & 15;
            i12 = 3;
            i13 = 2048;
        } else {
            if ((bM157685s0 & 248) != 240) {
                c38223l.skip(1L);
                return 65533;
            }
            i11 = bM157685s0 & 7;
            i12 = 4;
            i13 = 65536;
        }
        long j11 = i12;
        if (c38223l.size() < j11) {
            throw new EOFException("size < " + i12 + ": " + c38223l.size() + " (to read code point prefixed 0x" + C38202i.m157329u(bM157685s0) + ')');
        }
        for (int i14 = 1; i14 < i12; i14++) {
            long j12 = i14;
            byte bM157685s02 = c38223l.m157685s0(j12);
            if ((bM157685s02 & 192) != 128) {
                c38223l.skip(j12);
                return 65533;
            }
            i11 = (i11 << 6) | (bM157685s02 & 63);
        }
        c38223l.skip(j11);
        if (i11 > 1114111) {
            return 65533;
        }
        if ((55296 > i11 || i11 >= 57344) && i11 >= i13) {
            return i11;
        }
        return 65533;
    }

    @Nullable
    /* renamed from: I */
    public static final String m157377I(@NotNull C38223l c38223l) {
        C35645f0.m144276p(c38223l, "<this>");
        long jMo157165x = c38223l.mo157165x((byte) 10);
        if (jMo157165x != -1) {
            return m157414j0(c38223l, jMo157165x);
        }
        if (c38223l.size() != 0) {
            return c38223l.mo157166y(c38223l.size());
        }
        return null;
    }

    @NotNull
    /* renamed from: J */
    public static final String m157378J(@NotNull C38223l c38223l, long j11) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        if (j11 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j11).toString());
        }
        long j12 = j11 != Long.MAX_VALUE ? j11 + 1 : Long.MAX_VALUE;
        long jMo157145S = c38223l.mo157145S((byte) 10, 0L, j12);
        if (jMo157145S != -1) {
            return m157414j0(c38223l, jMo157145S);
        }
        if (j12 < c38223l.size() && c38223l.m157685s0(j12 - 1) == 13 && c38223l.m157685s0(j12) == 10) {
            return m157414j0(c38223l, j12);
        }
        C38223l c38223l2 = new C38223l();
        c38223l.m157679l0(c38223l2, 0L, Math.min(32, c38223l.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(c38223l.size(), j11) + " content=" + c38223l2.mo157139I().hex() + C36700v0.f136546F);
    }

    /* renamed from: K */
    public static final long m157379K(@NotNull C38223l.a aVar, long j11) {
        C35645f0.m144276p(aVar, "<this>");
        C38223l c38223l = aVar.f141076a;
        if (c38223l == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!aVar.f141077b) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long size = c38223l.size();
        if (j11 <= size) {
            if (j11 < 0) {
                throw new IllegalArgumentException(("newSize < 0: " + j11).toString());
            }
            long j12 = size - j11;
            while (true) {
                if (j12 <= 0) {
                    break;
                }
                C38186c1 c38186c1 = c38223l.f141074a;
                C35645f0.m144273m(c38186c1);
                C38186c1 c38186c12 = c38186c1.f140983g;
                C35645f0.m144273m(c38186c12);
                int i11 = c38186c12.f140979c;
                long j13 = i11 - c38186c12.f140978b;
                if (j13 > j12) {
                    c38186c12.f140979c = i11 - ((int) j12);
                    break;
                }
                c38223l.f141074a = c38186c12.m157266b();
                C38189d1.m157280d(c38186c12);
                j12 -= j13;
            }
            aVar.m157699p(null);
            aVar.f141079d = j11;
            aVar.f141080e = null;
            aVar.f141081f = -1;
            aVar.f141082g = -1;
        } else if (j11 > size) {
            long j14 = j11 - size;
            boolean z11 = true;
            for (long j15 = 0; j14 > j15; j15 = 0) {
                C38186c1 c38186c1M157652N0 = c38223l.m157652N0(1);
                int iMin = (int) Math.min(j14, 8192 - c38186c1M157652N0.f140979c);
                c38186c1M157652N0.f140979c += iMin;
                j14 -= iMin;
                if (z11) {
                    aVar.m157699p(c38186c1M157652N0);
                    aVar.f141079d = size;
                    aVar.f141080e = c38186c1M157652N0.f140977a;
                    int i12 = c38186c1M157652N0.f140979c;
                    aVar.f141081f = i12 - iMin;
                    aVar.f141082g = i12;
                    z11 = false;
                }
            }
        }
        c38223l.m157646H0(j11);
        return size;
    }

    /* renamed from: L */
    public static final int m157380L(@NotNull C38223l.a aVar, long j11) {
        C38186c1 c38186c1M157267c;
        C35645f0.m144276p(aVar, "<this>");
        C38223l c38223l = aVar.f141076a;
        if (c38223l == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j11 < -1 || j11 > c38223l.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + j11 + " > size=" + c38223l.size());
        }
        if (j11 == -1 || j11 == c38223l.size()) {
            aVar.m157699p(null);
            aVar.f141079d = j11;
            aVar.f141080e = null;
            aVar.f141081f = -1;
            aVar.f141082g = -1;
            return -1;
        }
        long size = c38223l.size();
        C38186c1 c38186c1M157695g = c38223l.f141074a;
        long j12 = 0;
        if (aVar.m157695g() != null) {
            long j13 = aVar.f141079d;
            int i11 = aVar.f141081f;
            C35645f0.m144273m(aVar.m157695g());
            long j14 = j13 - (i11 - r9.f140978b);
            if (j14 > j11) {
                c38186c1M157267c = c38186c1M157695g;
                c38186c1M157695g = aVar.m157695g();
                size = j14;
            } else {
                c38186c1M157267c = aVar.m157695g();
                j12 = j14;
            }
        } else {
            c38186c1M157267c = c38186c1M157695g;
        }
        if (size - j11 > j11 - j12) {
            while (true) {
                C35645f0.m144273m(c38186c1M157267c);
                int i12 = c38186c1M157267c.f140979c;
                int i13 = c38186c1M157267c.f140978b;
                if (j11 < (i12 - i13) + j12) {
                    break;
                }
                j12 += i12 - i13;
                c38186c1M157267c = c38186c1M157267c.f140982f;
            }
        } else {
            while (size > j11) {
                C35645f0.m144273m(c38186c1M157695g);
                c38186c1M157695g = c38186c1M157695g.f140983g;
                C35645f0.m144273m(c38186c1M157695g);
                size -= c38186c1M157695g.f140979c - c38186c1M157695g.f140978b;
            }
            j12 = size;
            c38186c1M157267c = c38186c1M157695g;
        }
        if (aVar.f141077b) {
            C35645f0.m144273m(c38186c1M157267c);
            if (c38186c1M157267c.f140980d) {
                C38186c1 c38186c1M157270f = c38186c1M157267c.m157270f();
                if (c38223l.f141074a == c38186c1M157267c) {
                    c38223l.f141074a = c38186c1M157270f;
                }
                c38186c1M157267c = c38186c1M157267c.m157267c(c38186c1M157270f);
                C38186c1 c38186c1 = c38186c1M157267c.f140983g;
                C35645f0.m144273m(c38186c1);
                c38186c1.m157266b();
            }
        }
        aVar.m157699p(c38186c1M157267c);
        aVar.f141079d = j11;
        C35645f0.m144273m(c38186c1M157267c);
        aVar.f141080e = c38186c1M157267c.f140977a;
        int i14 = c38186c1M157267c.f140978b + ((int) (j11 - j12));
        aVar.f141081f = i14;
        int i15 = c38186c1M157267c.f140979c;
        aVar.f141082g = i15;
        return i15 - i14;
    }

    /* renamed from: M */
    public static final int m157381M(@NotNull C38223l c38223l, @NotNull C38245v0 options) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(options, "options");
        int iM157420m0 = m157420m0(c38223l, options, false, 2, null);
        if (iM157420m0 == -1) {
            return -1;
        }
        c38223l.skip(options.m157844i()[iM157420m0].size());
        return iM157420m0;
    }

    /* renamed from: N */
    public static final void m157382N(@NotNull C38223l c38223l, long j11) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        while (j11 > 0) {
            C38186c1 c38186c1 = c38223l.f141074a;
            if (c38186c1 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j11, c38186c1.f140979c - c38186c1.f140978b);
            long j12 = iMin;
            c38223l.m157646H0(c38223l.size() - j12);
            j11 -= j12;
            int i11 = c38186c1.f140978b + iMin;
            c38186c1.f140978b = i11;
            if (i11 == c38186c1.f140979c) {
                c38223l.f141074a = c38186c1.m157266b();
                C38189d1.m157280d(c38186c1);
            }
        }
    }

    @NotNull
    /* renamed from: O */
    public static final ByteString m157383O(@NotNull C38223l c38223l) {
        C35645f0.m144276p(c38223l, "<this>");
        if (c38223l.size() <= 2147483647L) {
            return c38223l.m157651M0((int) c38223l.size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + c38223l.size()).toString());
    }

    @NotNull
    /* renamed from: P */
    public static final ByteString m157384P(@NotNull C38223l c38223l, int i11) {
        C35645f0.m144276p(c38223l, "<this>");
        if (i11 == 0) {
            return ByteString.EMPTY;
        }
        C38202i.m157313e(c38223l.size(), 0L, i11);
        C38186c1 c38186c1 = c38223l.f141074a;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            C35645f0.m144273m(c38186c1);
            int i15 = c38186c1.f140979c;
            int i16 = c38186c1.f140978b;
            if (i15 == i16) {
                throw new AssertionError("s.limit == s.pos");
            }
            i13 += i15 - i16;
            i14++;
            c38186c1 = c38186c1.f140982f;
        }
        byte[][] bArr = new byte[i14][];
        int[] iArr = new int[i14 * 2];
        C38186c1 c38186c12 = c38223l.f141074a;
        int i17 = 0;
        while (i12 < i11) {
            C35645f0.m144273m(c38186c12);
            bArr[i17] = c38186c12.f140977a;
            i12 += c38186c12.f140979c - c38186c12.f140978b;
            iArr[i17] = Math.min(i12, i11);
            iArr[i17 + i14] = c38186c12.f140978b;
            c38186c12.f140980d = true;
            i17++;
            c38186c12 = c38186c12.f140982f;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    @NotNull
    /* renamed from: Q */
    public static final C38186c1 m157385Q(@NotNull C38223l c38223l, int i11) {
        C35645f0.m144276p(c38223l, "<this>");
        if (i11 < 1 || i11 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C38186c1 c38186c1 = c38223l.f141074a;
        if (c38186c1 != null) {
            C35645f0.m144273m(c38186c1);
            C38186c1 c38186c12 = c38186c1.f140983g;
            C35645f0.m144273m(c38186c12);
            return (c38186c12.f140979c + i11 > 8192 || !c38186c12.f140981e) ? c38186c12.m157267c(C38189d1.m157281e()) : c38186c12;
        }
        C38186c1 c38186c1M157281e = C38189d1.m157281e();
        c38223l.f141074a = c38186c1M157281e;
        c38186c1M157281e.f140983g = c38186c1M157281e;
        c38186c1M157281e.f140982f = c38186c1M157281e;
        return c38186c1M157281e;
    }

    @NotNull
    /* renamed from: R */
    public static final C38223l m157386R(@NotNull C38223l c38223l, @NotNull ByteString byteString, int i11, int i12) {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(byteString, "byteString");
        byteString.write$okio(c38223l, i11, i12);
        return c38223l;
    }

    @NotNull
    /* renamed from: S */
    public static final C38223l m157387S(@NotNull C38223l c38223l, @NotNull InterfaceC38198g1 source, long j11) throws IOException {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(source, "source");
        while (j11 > 0) {
            long j12 = source.read(c38223l, j11);
            if (j12 == -1) {
                throw new EOFException();
            }
            j11 -= j12;
        }
        return c38223l;
    }

    @NotNull
    /* renamed from: T */
    public static final C38223l m157388T(@NotNull C38223l c38223l, @NotNull byte[] source) {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(source, "source");
        return c38223l.write(source, 0, source.length);
    }

    @NotNull
    /* renamed from: U */
    public static final C38223l m157389U(@NotNull C38223l c38223l, @NotNull byte[] source, int i11, int i12) {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(source, "source");
        long j11 = i12;
        C38202i.m157313e(source.length, i11, j11);
        int i13 = i12 + i11;
        while (i11 < i13) {
            C38186c1 c38186c1M157652N0 = c38223l.m157652N0(1);
            int iMin = Math.min(i13 - i11, 8192 - c38186c1M157652N0.f140979c);
            int i14 = i11 + iMin;
            C35407q.m143091v0(source, c38186c1M157652N0.f140977a, c38186c1M157652N0.f140979c, i11, i14);
            c38186c1M157652N0.f140979c += iMin;
            i11 = i14;
        }
        c38223l.m157646H0(c38223l.size() + j11);
        return c38223l;
    }

    /* renamed from: V */
    public static final void m157390V(@NotNull C38223l c38223l, @NotNull C38223l source, long j11) {
        C38186c1 c38186c1;
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(source, "source");
        if (source == c38223l) {
            throw new IllegalArgumentException("source == this");
        }
        C38202i.m157313e(source.size(), 0L, j11);
        while (j11 > 0) {
            C38186c1 c38186c12 = source.f141074a;
            C35645f0.m144273m(c38186c12);
            int i11 = c38186c12.f140979c;
            C35645f0.m144273m(source.f141074a);
            if (j11 < i11 - r1.f140978b) {
                C38186c1 c38186c13 = c38223l.f141074a;
                if (c38186c13 != null) {
                    C35645f0.m144273m(c38186c13);
                    c38186c1 = c38186c13.f140983g;
                } else {
                    c38186c1 = null;
                }
                if (c38186c1 != null && c38186c1.f140981e) {
                    if ((c38186c1.f140979c + j11) - (c38186c1.f140980d ? 0 : c38186c1.f140978b) <= 8192) {
                        C38186c1 c38186c14 = source.f141074a;
                        C35645f0.m144273m(c38186c14);
                        c38186c14.m157271g(c38186c1, (int) j11);
                        source.m157646H0(source.size() - j11);
                        c38223l.m157646H0(c38223l.size() + j11);
                        return;
                    }
                }
                C38186c1 c38186c15 = source.f141074a;
                C35645f0.m144273m(c38186c15);
                source.f141074a = c38186c15.m157269e((int) j11);
            }
            C38186c1 c38186c16 = source.f141074a;
            C35645f0.m144273m(c38186c16);
            long j12 = c38186c16.f140979c - c38186c16.f140978b;
            source.f141074a = c38186c16.m157266b();
            C38186c1 c38186c17 = c38223l.f141074a;
            if (c38186c17 == null) {
                c38223l.f141074a = c38186c16;
                c38186c16.f140983g = c38186c16;
                c38186c16.f140982f = c38186c16;
            } else {
                C35645f0.m144273m(c38186c17);
                C38186c1 c38186c18 = c38186c17.f140983g;
                C35645f0.m144273m(c38186c18);
                c38186c18.m157267c(c38186c16).m157265a();
            }
            source.m157646H0(source.size() - j12);
            c38223l.m157646H0(c38223l.size() + j12);
            j11 -= j12;
        }
    }

    /* renamed from: W */
    public static /* synthetic */ C38223l m157391W(C38223l c38223l, ByteString byteString, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = byteString.size();
        }
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(byteString, "byteString");
        byteString.write$okio(c38223l, i11, i12);
        return c38223l;
    }

    /* renamed from: X */
    public static final long m157392X(@NotNull C38223l c38223l, @NotNull InterfaceC38198g1 source) throws IOException {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(source, "source");
        long j11 = 0;
        while (true) {
            long j12 = source.read(c38223l, 8192L);
            if (j12 == -1) {
                return j11;
            }
            j11 += j12;
        }
    }

    @NotNull
    /* renamed from: Y */
    public static final C38223l m157393Y(@NotNull C38223l c38223l, int i11) {
        C35645f0.m144276p(c38223l, "<this>");
        C38186c1 c38186c1M157652N0 = c38223l.m157652N0(1);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i12 = c38186c1M157652N0.f140979c;
        c38186c1M157652N0.f140979c = i12 + 1;
        bArr[i12] = (byte) i11;
        c38223l.m157646H0(c38223l.size() + 1);
        return c38223l;
    }

    @NotNull
    /* renamed from: Z */
    public static final C38223l m157394Z(@NotNull C38223l c38223l, long j11) {
        boolean z11;
        C35645f0.m144276p(c38223l, "<this>");
        if (j11 == 0) {
            return c38223l.writeByte(48);
        }
        int i11 = 1;
        if (j11 < 0) {
            j11 = -j11;
            if (j11 < 0) {
                return c38223l.mo157238V("-9223372036854775808");
            }
            z11 = true;
        } else {
            z11 = false;
        }
        if (j11 >= 100000000) {
            i11 = j11 < 1000000000000L ? j11 < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j11 < C38398C.NANOS_PER_SECOND ? 9 : 10 : j11 < 100000000000L ? 11 : 12 : j11 < 1000000000000000L ? j11 < 10000000000000L ? 13 : j11 < 100000000000000L ? 14 : 15 : j11 < 100000000000000000L ? j11 < 10000000000000000L ? 16 : 17 : j11 < 1000000000000000000L ? 18 : 19;
        } else if (j11 >= 10000) {
            i11 = j11 < 1000000 ? j11 < 100000 ? 5 : 6 : j11 < 10000000 ? 7 : 8;
        } else if (j11 >= 100) {
            i11 = j11 < 1000 ? 3 : 4;
        } else if (j11 >= 10) {
            i11 = 2;
        }
        if (z11) {
            i11++;
        }
        C38186c1 c38186c1M157652N0 = c38223l.m157652N0(i11);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i12 = c38186c1M157652N0.f140979c + i11;
        while (j11 != 0) {
            long j12 = 10;
            i12--;
            bArr[i12] = m157408g0()[(int) (j11 % j12)];
            j11 /= j12;
        }
        if (z11) {
            bArr[i12 - 1] = 45;
        }
        c38186c1M157652N0.f140979c += i11;
        c38223l.m157646H0(c38223l.size() + i11);
        return c38223l;
    }

    /* renamed from: a */
    public static final void m157395a(@NotNull C38223l c38223l) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        c38223l.skip(c38223l.size());
    }

    @NotNull
    /* renamed from: a0 */
    public static final C38223l m157396a0(@NotNull C38223l c38223l, long j11) {
        C35645f0.m144276p(c38223l, "<this>");
        if (j11 == 0) {
            return c38223l.writeByte(48);
        }
        long j12 = (j11 >>> 1) | j11;
        long j13 = j12 | (j12 >>> 2);
        long j14 = j13 | (j13 >>> 4);
        long j15 = j14 | (j14 >>> 8);
        long j16 = j15 | (j15 >>> 16);
        long j17 = j16 | (j16 >>> 32);
        long j18 = j17 - ((j17 >>> 1) & 6148914691236517205L);
        long j19 = ((j18 >>> 2) & 3689348814741910323L) + (j18 & 3689348814741910323L);
        long j21 = ((j19 >>> 4) + j19) & 1085102592571150095L;
        long j22 = j21 + (j21 >>> 8);
        long j23 = j22 + (j22 >>> 16);
        int i11 = (int) ((((j23 & 63) + ((j23 >>> 32) & 63)) + 3) / 4);
        C38186c1 c38186c1M157652N0 = c38223l.m157652N0(i11);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i12 = c38186c1M157652N0.f140979c;
        for (int i13 = (i12 + i11) - 1; i13 >= i12; i13--) {
            bArr[i13] = m157408g0()[(int) (15 & j11)];
            j11 >>>= 4;
        }
        c38186c1M157652N0.f140979c += i11;
        c38223l.m157646H0(c38223l.size() + i11);
        return c38223l;
    }

    /* renamed from: b */
    public static final void m157397b(@NotNull C38223l.a aVar) {
        C35645f0.m144276p(aVar, "<this>");
        if (aVar.f141076a == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        aVar.f141076a = null;
        aVar.m157699p(null);
        aVar.f141079d = -1L;
        aVar.f141080e = null;
        aVar.f141081f = -1;
        aVar.f141082g = -1;
    }

    @NotNull
    /* renamed from: b0 */
    public static final C38223l m157398b0(@NotNull C38223l c38223l, int i11) {
        C35645f0.m144276p(c38223l, "<this>");
        C38186c1 c38186c1M157652N0 = c38223l.m157652N0(4);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i12 = c38186c1M157652N0.f140979c;
        bArr[i12] = (byte) ((i11 >>> 24) & 255);
        bArr[i12 + 1] = (byte) ((i11 >>> 16) & 255);
        bArr[i12 + 2] = (byte) ((i11 >>> 8) & 255);
        bArr[i12 + 3] = (byte) (i11 & 255);
        c38186c1M157652N0.f140979c = i12 + 4;
        c38223l.m157646H0(c38223l.size() + 4);
        return c38223l;
    }

    /* renamed from: c */
    public static final long m157399c(@NotNull C38223l c38223l) {
        C35645f0.m144276p(c38223l, "<this>");
        long size = c38223l.size();
        if (size == 0) {
            return 0L;
        }
        C38186c1 c38186c1 = c38223l.f141074a;
        C35645f0.m144273m(c38186c1);
        C38186c1 c38186c12 = c38186c1.f140983g;
        C35645f0.m144273m(c38186c12);
        return (c38186c12.f140979c >= 8192 || !c38186c12.f140981e) ? size : size - (r2 - c38186c12.f140978b);
    }

    @NotNull
    /* renamed from: c0 */
    public static final C38223l m157400c0(@NotNull C38223l c38223l, long j11) {
        C35645f0.m144276p(c38223l, "<this>");
        C38186c1 c38186c1M157652N0 = c38223l.m157652N0(8);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i11 = c38186c1M157652N0.f140979c;
        bArr[i11] = (byte) ((j11 >>> 56) & 255);
        bArr[i11 + 1] = (byte) ((j11 >>> 48) & 255);
        bArr[i11 + 2] = (byte) ((j11 >>> 40) & 255);
        bArr[i11 + 3] = (byte) ((j11 >>> 32) & 255);
        bArr[i11 + 4] = (byte) ((j11 >>> 24) & 255);
        bArr[i11 + 5] = (byte) ((j11 >>> 16) & 255);
        bArr[i11 + 6] = (byte) ((j11 >>> 8) & 255);
        bArr[i11 + 7] = (byte) (j11 & 255);
        c38186c1M157652N0.f140979c = i11 + 8;
        c38223l.m157646H0(c38223l.size() + 8);
        return c38223l;
    }

    @NotNull
    /* renamed from: d */
    public static final C38223l m157401d(@NotNull C38223l c38223l) {
        C35645f0.m144276p(c38223l, "<this>");
        C38223l c38223l2 = new C38223l();
        if (c38223l.size() == 0) {
            return c38223l2;
        }
        C38186c1 c38186c1 = c38223l.f141074a;
        C35645f0.m144273m(c38186c1);
        C38186c1 c38186c1M157268d = c38186c1.m157268d();
        c38223l2.f141074a = c38186c1M157268d;
        c38186c1M157268d.f140983g = c38186c1M157268d;
        c38186c1M157268d.f140982f = c38186c1M157268d;
        for (C38186c1 c38186c12 = c38186c1.f140982f; c38186c12 != c38186c1; c38186c12 = c38186c12.f140982f) {
            C38186c1 c38186c13 = c38186c1M157268d.f140983g;
            C35645f0.m144273m(c38186c13);
            C35645f0.m144273m(c38186c12);
            c38186c13.m157267c(c38186c12.m157268d());
        }
        c38223l2.m157646H0(c38223l.size());
        return c38223l2;
    }

    @NotNull
    /* renamed from: d0 */
    public static final C38223l m157402d0(@NotNull C38223l c38223l, int i11) {
        C35645f0.m144276p(c38223l, "<this>");
        C38186c1 c38186c1M157652N0 = c38223l.m157652N0(2);
        byte[] bArr = c38186c1M157652N0.f140977a;
        int i12 = c38186c1M157652N0.f140979c;
        bArr[i12] = (byte) ((i11 >>> 8) & 255);
        bArr[i12 + 1] = (byte) (i11 & 255);
        c38186c1M157652N0.f140979c = i12 + 2;
        c38223l.m157646H0(c38223l.size() + 2);
        return c38223l;
    }

    @NotNull
    /* renamed from: e */
    public static final C38223l m157403e(@NotNull C38223l c38223l, @NotNull C38223l out, long j11, long j12) {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(out, "out");
        long j13 = j11;
        C38202i.m157313e(c38223l.size(), j13, j12);
        if (j12 != 0) {
            out.m157646H0(out.size() + j12);
            C38186c1 c38186c1 = c38223l.f141074a;
            while (true) {
                C35645f0.m144273m(c38186c1);
                int i11 = c38186c1.f140979c;
                int i12 = c38186c1.f140978b;
                if (j13 < i11 - i12) {
                    break;
                }
                j13 -= i11 - i12;
                c38186c1 = c38186c1.f140982f;
            }
            C38186c1 c38186c12 = c38186c1;
            long j14 = j12;
            while (j14 > 0) {
                C35645f0.m144273m(c38186c12);
                C38186c1 c38186c1M157268d = c38186c12.m157268d();
                int i13 = c38186c1M157268d.f140978b + ((int) j13);
                c38186c1M157268d.f140978b = i13;
                c38186c1M157268d.f140979c = Math.min(i13 + ((int) j14), c38186c1M157268d.f140979c);
                C38186c1 c38186c13 = out.f141074a;
                if (c38186c13 == null) {
                    c38186c1M157268d.f140983g = c38186c1M157268d;
                    c38186c1M157268d.f140982f = c38186c1M157268d;
                    out.f141074a = c38186c1M157268d;
                } else {
                    C35645f0.m144273m(c38186c13);
                    C38186c1 c38186c14 = c38186c13.f140983g;
                    C35645f0.m144273m(c38186c14);
                    c38186c14.m157267c(c38186c1M157268d);
                }
                j14 -= c38186c1M157268d.f140979c - c38186c1M157268d.f140978b;
                c38186c12 = c38186c12.f140982f;
                j13 = 0;
            }
        }
        return c38223l;
    }

    @NotNull
    /* renamed from: e0 */
    public static final C38223l m157404e0(@NotNull C38223l c38223l, @NotNull String string, int i11, int i12) {
        char cCharAt;
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(string, "string");
        if (i11 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i11).toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i12 + " < " + i11).toString());
        }
        if (i12 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i12 + " > " + string.length()).toString());
        }
        while (i11 < i12) {
            char cCharAt2 = string.charAt(i11);
            if (cCharAt2 < 128) {
                C38186c1 c38186c1M157652N0 = c38223l.m157652N0(1);
                byte[] bArr = c38186c1M157652N0.f140977a;
                int i13 = c38186c1M157652N0.f140979c - i11;
                int iMin = Math.min(i12, 8192 - i13);
                int i14 = i11 + 1;
                bArr[i11 + i13] = (byte) cCharAt2;
                while (true) {
                    i11 = i14;
                    if (i11 >= iMin || (cCharAt = string.charAt(i11)) >= 128) {
                        break;
                    }
                    i14 = i11 + 1;
                    bArr[i11 + i13] = (byte) cCharAt;
                }
                int i15 = c38186c1M157652N0.f140979c;
                int i16 = (i13 + i11) - i15;
                c38186c1M157652N0.f140979c = i15 + i16;
                c38223l.m157646H0(c38223l.size() + i16);
            } else {
                if (cCharAt2 < 2048) {
                    C38186c1 c38186c1M157652N02 = c38223l.m157652N0(2);
                    byte[] bArr2 = c38186c1M157652N02.f140977a;
                    int i17 = c38186c1M157652N02.f140979c;
                    bArr2[i17] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i17 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c38186c1M157652N02.f140979c = i17 + 2;
                    c38223l.m157646H0(c38223l.size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C38186c1 c38186c1M157652N03 = c38223l.m157652N0(3);
                    byte[] bArr3 = c38186c1M157652N03.f140977a;
                    int i18 = c38186c1M157652N03.f140979c;
                    bArr3[i18] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i18 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i18 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c38186c1M157652N03.f140979c = i18 + 3;
                    c38223l.m157646H0(c38223l.size() + 3);
                } else {
                    int i19 = i11 + 1;
                    char cCharAt3 = i19 < i12 ? string.charAt(i19) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        c38223l.writeByte(63);
                        i11 = i19;
                    } else {
                        int i21 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        C38186c1 c38186c1M157652N04 = c38223l.m157652N0(4);
                        byte[] bArr4 = c38186c1M157652N04.f140977a;
                        int i22 = c38186c1M157652N04.f140979c;
                        bArr4[i22] = (byte) ((i21 >> 18) | 240);
                        bArr4[i22 + 1] = (byte) (((i21 >> 12) & 63) | 128);
                        bArr4[i22 + 2] = (byte) (((i21 >> 6) & 63) | 128);
                        bArr4[i22 + 3] = (byte) ((i21 & 63) | 128);
                        c38186c1M157652N04.f140979c = i22 + 4;
                        c38223l.m157646H0(c38223l.size() + 4);
                        i11 += 2;
                    }
                }
                i11++;
            }
        }
        return c38223l;
    }

    /* renamed from: f */
    public static final boolean m157405f(@NotNull C38223l c38223l, @Nullable Object obj) {
        C35645f0.m144276p(c38223l, "<this>");
        if (c38223l == obj) {
            return true;
        }
        if (!(obj instanceof C38223l)) {
            return false;
        }
        C38223l c38223l2 = (C38223l) obj;
        if (c38223l.size() != c38223l2.size()) {
            return false;
        }
        if (c38223l.size() == 0) {
            return true;
        }
        C38186c1 c38186c1 = c38223l.f141074a;
        C35645f0.m144273m(c38186c1);
        C38186c1 c38186c12 = c38223l2.f141074a;
        C35645f0.m144273m(c38186c12);
        int i11 = c38186c1.f140978b;
        int i12 = c38186c12.f140978b;
        long j11 = 0;
        while (j11 < c38223l.size()) {
            long jMin = Math.min(c38186c1.f140979c - i11, c38186c12.f140979c - i12);
            long j12 = 0;
            while (j12 < jMin) {
                int i13 = i11 + 1;
                int i14 = i12 + 1;
                if (c38186c1.f140977a[i11] != c38186c12.f140977a[i12]) {
                    return false;
                }
                j12++;
                i11 = i13;
                i12 = i14;
            }
            if (i11 == c38186c1.f140979c) {
                c38186c1 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c1);
                i11 = c38186c1.f140978b;
            }
            if (i12 == c38186c12.f140979c) {
                c38186c12 = c38186c12.f140982f;
                C35645f0.m144273m(c38186c12);
                i12 = c38186c12.f140978b;
            }
            j11 += jMin;
        }
        return true;
    }

    @NotNull
    /* renamed from: f0 */
    public static final C38223l m157406f0(@NotNull C38223l c38223l, int i11) {
        C35645f0.m144276p(c38223l, "<this>");
        if (i11 < 128) {
            c38223l.writeByte(i11);
            return c38223l;
        }
        if (i11 < 2048) {
            C38186c1 c38186c1M157652N0 = c38223l.m157652N0(2);
            byte[] bArr = c38186c1M157652N0.f140977a;
            int i12 = c38186c1M157652N0.f140979c;
            bArr[i12] = (byte) ((i11 >> 6) | 192);
            bArr[i12 + 1] = (byte) ((i11 & 63) | 128);
            c38186c1M157652N0.f140979c = i12 + 2;
            c38223l.m157646H0(c38223l.size() + 2);
            return c38223l;
        }
        if (55296 <= i11 && i11 < 57344) {
            c38223l.writeByte(63);
            return c38223l;
        }
        if (i11 < 65536) {
            C38186c1 c38186c1M157652N02 = c38223l.m157652N0(3);
            byte[] bArr2 = c38186c1M157652N02.f140977a;
            int i13 = c38186c1M157652N02.f140979c;
            bArr2[i13] = (byte) ((i11 >> 12) | 224);
            bArr2[i13 + 1] = (byte) (((i11 >> 6) & 63) | 128);
            bArr2[i13 + 2] = (byte) ((i11 & 63) | 128);
            c38186c1M157652N02.f140979c = i13 + 3;
            c38223l.m157646H0(c38223l.size() + 3);
            return c38223l;
        }
        if (i11 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + C38202i.m157330v(i11));
        }
        C38186c1 c38186c1M157652N03 = c38223l.m157652N0(4);
        byte[] bArr3 = c38186c1M157652N03.f140977a;
        int i14 = c38186c1M157652N03.f140979c;
        bArr3[i14] = (byte) ((i11 >> 18) | 240);
        bArr3[i14 + 1] = (byte) (((i11 >> 12) & 63) | 128);
        bArr3[i14 + 2] = (byte) (((i11 >> 6) & 63) | 128);
        bArr3[i14 + 3] = (byte) ((i11 & 63) | 128);
        c38186c1M157652N03.f140979c = i14 + 4;
        c38223l.m157646H0(c38223l.size() + 4);
        return c38223l;
    }

    /* renamed from: g */
    public static final long m157407g(@NotNull C38223l.a aVar, int i11) {
        C35645f0.m144276p(aVar, "<this>");
        if (i11 <= 0) {
            throw new IllegalArgumentException(("minByteCount <= 0: " + i11).toString());
        }
        if (i11 > 8192) {
            throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + i11).toString());
        }
        C38223l c38223l = aVar.f141076a;
        if (c38223l == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!aVar.f141077b) {
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
        }
        long size = c38223l.size();
        C38186c1 c38186c1M157652N0 = c38223l.m157652N0(i11);
        int i12 = 8192 - c38186c1M157652N0.f140979c;
        c38186c1M157652N0.f140979c = 8192;
        long j11 = i12;
        c38223l.m157646H0(size + j11);
        aVar.m157699p(c38186c1M157652N0);
        aVar.f141079d = size;
        aVar.f141080e = c38186c1M157652N0.f140977a;
        aVar.f141081f = 8192 - i12;
        aVar.f141082g = 8192;
        return j11;
    }

    @NotNull
    /* renamed from: g0 */
    public static final byte[] m157408g0() {
        return f141030a;
    }

    /* renamed from: h */
    public static final byte m157409h(@NotNull C38223l c38223l, long j11) {
        C35645f0.m144276p(c38223l, "<this>");
        C38202i.m157313e(c38223l.size(), j11, 1L);
        C38186c1 c38186c1 = c38223l.f141074a;
        if (c38186c1 == null) {
            C35645f0.m144273m(null);
            throw null;
        }
        if (c38223l.size() - j11 < j11) {
            long size = c38223l.size();
            while (size > j11) {
                c38186c1 = c38186c1.f140983g;
                C35645f0.m144273m(c38186c1);
                size -= c38186c1.f140979c - c38186c1.f140978b;
            }
            C35645f0.m144273m(c38186c1);
            return c38186c1.f140977a[(int) ((c38186c1.f140978b + j11) - size)];
        }
        long j12 = 0;
        while (true) {
            long j13 = (c38186c1.f140979c - c38186c1.f140978b) + j12;
            if (j13 > j11) {
                C35645f0.m144273m(c38186c1);
                return c38186c1.f140977a[(int) ((c38186c1.f140978b + j11) - j12)];
            }
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            j12 = j13;
        }
    }

    /* renamed from: i */
    public static final int m157411i(@NotNull C38223l c38223l) {
        C35645f0.m144276p(c38223l, "<this>");
        C38186c1 c38186c1 = c38223l.f141074a;
        if (c38186c1 == null) {
            return 0;
        }
        int i11 = 1;
        do {
            int i12 = c38186c1.f140979c;
            for (int i13 = c38186c1.f140978b; i13 < i12; i13++) {
                i11 = (i11 * 31) + c38186c1.f140977a[i13];
            }
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
        } while (c38186c1 != c38223l.f141074a);
        return i11;
    }

    /* renamed from: i0 */
    public static final boolean m157412i0(@NotNull C38186c1 segment, int i11, @NotNull byte[] bytes, int i12, int i13) {
        C35645f0.m144276p(segment, "segment");
        C35645f0.m144276p(bytes, "bytes");
        int i14 = segment.f140979c;
        byte[] bArr = segment.f140977a;
        while (i12 < i13) {
            if (i11 == i14) {
                segment = segment.f140982f;
                C35645f0.m144273m(segment);
                byte[] bArr2 = segment.f140977a;
                bArr = bArr2;
                i11 = segment.f140978b;
                i14 = segment.f140979c;
            }
            if (bArr[i11] != bytes[i12]) {
                return false;
            }
            i11++;
            i12++;
        }
        return true;
    }

    /* renamed from: j */
    public static final long m157413j(@NotNull C38223l c38223l, byte b11, long j11, long j12) {
        C38186c1 c38186c1;
        int i11;
        C35645f0.m144276p(c38223l, "<this>");
        long size = 0;
        if (0 > j11 || j11 > j12) {
            throw new IllegalArgumentException(("size=" + c38223l.size() + " fromIndex=" + j11 + " toIndex=" + j12).toString());
        }
        if (j12 > c38223l.size()) {
            j12 = c38223l.size();
        }
        if (j11 == j12 || (c38186c1 = c38223l.f141074a) == null) {
            return -1L;
        }
        if (c38223l.size() - j11 < j11) {
            size = c38223l.size();
            while (size > j11) {
                c38186c1 = c38186c1.f140983g;
                C35645f0.m144273m(c38186c1);
                size -= c38186c1.f140979c - c38186c1.f140978b;
            }
            while (size < j12) {
                byte[] bArr = c38186c1.f140977a;
                int iMin = (int) Math.min(c38186c1.f140979c, (c38186c1.f140978b + j12) - size);
                i11 = (int) ((c38186c1.f140978b + j11) - size);
                while (i11 < iMin) {
                    if (bArr[i11] != b11) {
                        i11++;
                    }
                }
                size += c38186c1.f140979c - c38186c1.f140978b;
                c38186c1 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c1);
                j11 = size;
            }
            return -1L;
        }
        while (true) {
            long j13 = (c38186c1.f140979c - c38186c1.f140978b) + size;
            if (j13 > j11) {
                break;
            }
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            size = j13;
        }
        while (size < j12) {
            byte[] bArr2 = c38186c1.f140977a;
            int iMin2 = (int) Math.min(c38186c1.f140979c, (c38186c1.f140978b + j12) - size);
            i11 = (int) ((c38186c1.f140978b + j11) - size);
            while (i11 < iMin2) {
                if (bArr2[i11] != b11) {
                    i11++;
                }
            }
            size += c38186c1.f140979c - c38186c1.f140978b;
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            j11 = size;
        }
        return -1L;
        return (i11 - c38186c1.f140978b) + size;
    }

    @NotNull
    /* renamed from: j0 */
    public static final String m157414j0(@NotNull C38223l c38223l, long j11) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        if (j11 > 0) {
            long j12 = j11 - 1;
            if (c38223l.m157685s0(j12) == 13) {
                String strMo157166y = c38223l.mo157166y(j12);
                c38223l.skip(2L);
                return strMo157166y;
            }
        }
        String strMo157166y2 = c38223l.mo157166y(j11);
        c38223l.skip(1L);
        return strMo157166y2;
    }

    /* renamed from: k */
    public static final long m157415k(@NotNull C38223l c38223l, @NotNull ByteString bytes, long j11) {
        int i11;
        long j12 = j11;
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(bytes, "bytes");
        if (bytes.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j12 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j12).toString());
        }
        C38186c1 c38186c1 = c38223l.f141074a;
        if (c38186c1 == null) {
            return -1L;
        }
        if (c38223l.size() - j12 < j12) {
            size = c38223l.size();
            while (size > j12) {
                c38186c1 = c38186c1.f140983g;
                C35645f0.m144273m(c38186c1);
                size -= c38186c1.f140979c - c38186c1.f140978b;
            }
            byte[] bArrInternalArray$okio = bytes.internalArray$okio();
            byte b11 = bArrInternalArray$okio[0];
            int size2 = bytes.size();
            long size3 = (c38223l.size() - size2) + 1;
            while (size < size3) {
                byte[] bArr = c38186c1.f140977a;
                int iMin = (int) Math.min(c38186c1.f140979c, (c38186c1.f140978b + size3) - size);
                i11 = (int) ((c38186c1.f140978b + j12) - size);
                while (i11 < iMin) {
                    if (bArr[i11] != b11 || !m157412i0(c38186c1, i11 + 1, bArrInternalArray$okio, 1, size2)) {
                        i11++;
                    }
                }
                size += c38186c1.f140979c - c38186c1.f140978b;
                c38186c1 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c1);
                j12 = size;
            }
            return -1L;
        }
        while (true) {
            long j13 = (c38186c1.f140979c - c38186c1.f140978b) + size;
            if (j13 > j12) {
                break;
            }
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            size = j13;
        }
        byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
        byte b12 = bArrInternalArray$okio2[0];
        int size4 = bytes.size();
        long size5 = (c38223l.size() - size4) + 1;
        while (size < size5) {
            byte[] bArr2 = c38186c1.f140977a;
            int iMin2 = (int) Math.min(c38186c1.f140979c, (c38186c1.f140978b + size5) - size);
            i11 = (int) ((c38186c1.f140978b + j12) - size);
            while (i11 < iMin2) {
                if (bArr2[i11] == b12 && m157412i0(c38186c1, i11 + 1, bArrInternalArray$okio2, 1, size4)) {
                }
                i11++;
            }
            size += c38186c1.f140979c - c38186c1.f140978b;
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            j12 = size;
        }
        return -1L;
        return (i11 - c38186c1.f140978b) + size;
    }

    /* renamed from: k0 */
    public static final <T> T m157416k0(@NotNull C38223l c38223l, long j11, @NotNull InterfaceC39214p<? super C38186c1, ? super Long, ? extends T> lambda) {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(lambda, "lambda");
        C38186c1 c38186c1 = c38223l.f141074a;
        if (c38186c1 == null) {
            return lambda.invoke(null, -1L);
        }
        if (c38223l.size() - j11 < j11) {
            long size = c38223l.size();
            while (size > j11) {
                c38186c1 = c38186c1.f140983g;
                C35645f0.m144273m(c38186c1);
                size -= c38186c1.f140979c - c38186c1.f140978b;
            }
            return lambda.invoke(c38186c1, Long.valueOf(size));
        }
        long j12 = 0;
        while (true) {
            long j13 = (c38186c1.f140979c - c38186c1.f140978b) + j12;
            if (j13 > j11) {
                return lambda.invoke(c38186c1, Long.valueOf(j12));
            }
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            j12 = j13;
        }
    }

    /* renamed from: l */
    public static final long m157417l(@NotNull C38223l c38223l, @NotNull ByteString targetBytes, long j11) {
        int i11;
        int i12;
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(targetBytes, "targetBytes");
        long size = 0;
        if (j11 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j11).toString());
        }
        C38186c1 c38186c1 = c38223l.f141074a;
        if (c38186c1 == null) {
            return -1L;
        }
        if (c38223l.size() - j11 < j11) {
            size = c38223l.size();
            while (size > j11) {
                c38186c1 = c38186c1.f140983g;
                C35645f0.m144273m(c38186c1);
                size -= c38186c1.f140979c - c38186c1.f140978b;
            }
            if (targetBytes.size() == 2) {
                byte b11 = targetBytes.getByte(0);
                byte b12 = targetBytes.getByte(1);
                while (size < c38223l.size()) {
                    byte[] bArr = c38186c1.f140977a;
                    i11 = (int) ((c38186c1.f140978b + j11) - size);
                    int i13 = c38186c1.f140979c;
                    while (i11 < i13) {
                        byte b13 = bArr[i11];
                        if (b13 == b11 || b13 == b12) {
                            i12 = c38186c1.f140978b;
                        } else {
                            i11++;
                        }
                    }
                    size += c38186c1.f140979c - c38186c1.f140978b;
                    c38186c1 = c38186c1.f140982f;
                    C35645f0.m144273m(c38186c1);
                    j11 = size;
                }
            } else {
                byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                while (size < c38223l.size()) {
                    byte[] bArr2 = c38186c1.f140977a;
                    i11 = (int) ((c38186c1.f140978b + j11) - size);
                    int i14 = c38186c1.f140979c;
                    while (i11 < i14) {
                        byte b14 = bArr2[i11];
                        for (byte b15 : bArrInternalArray$okio) {
                            if (b14 == b15) {
                                i12 = c38186c1.f140978b;
                            }
                        }
                        i11++;
                    }
                    size += c38186c1.f140979c - c38186c1.f140978b;
                    c38186c1 = c38186c1.f140982f;
                    C35645f0.m144273m(c38186c1);
                    j11 = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j12 = (c38186c1.f140979c - c38186c1.f140978b) + size;
            if (j12 > j11) {
                break;
            }
            c38186c1 = c38186c1.f140982f;
            C35645f0.m144273m(c38186c1);
            size = j12;
        }
        if (targetBytes.size() == 2) {
            byte b16 = targetBytes.getByte(0);
            byte b17 = targetBytes.getByte(1);
            while (size < c38223l.size()) {
                byte[] bArr3 = c38186c1.f140977a;
                i11 = (int) ((c38186c1.f140978b + j11) - size);
                int i15 = c38186c1.f140979c;
                while (i11 < i15) {
                    byte b18 = bArr3[i11];
                    if (b18 == b16 || b18 == b17) {
                        i12 = c38186c1.f140978b;
                    } else {
                        i11++;
                    }
                }
                size += c38186c1.f140979c - c38186c1.f140978b;
                c38186c1 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c1);
                j11 = size;
            }
        } else {
            byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
            while (size < c38223l.size()) {
                byte[] bArr4 = c38186c1.f140977a;
                i11 = (int) ((c38186c1.f140978b + j11) - size);
                int i16 = c38186c1.f140979c;
                while (i11 < i16) {
                    byte b19 = bArr4[i11];
                    for (byte b21 : bArrInternalArray$okio2) {
                        if (b19 == b21) {
                            i12 = c38186c1.f140978b;
                        }
                    }
                    i11++;
                }
                size += c38186c1.f140979c - c38186c1.f140978b;
                c38186c1 = c38186c1.f140982f;
                C35645f0.m144273m(c38186c1);
                j11 = size;
            }
        }
        return -1L;
        return (i11 - i12) + size;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        if (r19 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7 A[LOOP:0: B:8:0x0028->B:46:0x00a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a6 A[SYNTHETIC] */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int m157418l0(@NotNull C38223l c38223l, @NotNull C38245v0 options, boolean z11) {
        int i11;
        int i12;
        C38186c1 c38186c1;
        int i13;
        int i14;
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(options, "options");
        C38186c1 c38186c12 = c38223l.f141074a;
        if (c38186c12 != null) {
            byte[] bArr = c38186c12.f140977a;
            int i15 = c38186c12.f140978b;
            int i16 = c38186c12.f140979c;
            int[] iArrM157845k = options.m157845k();
            C38186c1 c38186c13 = c38186c12;
            int i17 = 0;
            int i18 = -1;
            loop0: while (true) {
                int i19 = i17 + 1;
                int i21 = iArrM157845k[i17];
                int i22 = i17 + 2;
                int i23 = iArrM157845k[i19];
                if (i23 != -1) {
                    i18 = i23;
                }
                if (c38186c13 == null) {
                    break;
                }
                if (i21 >= 0) {
                    i11 = i15 + 1;
                    int i24 = bArr[i15] & 255;
                    int i25 = i22 + i21;
                    while (i22 != i25) {
                        if (i24 == iArrM157845k[i22]) {
                            i12 = iArrM157845k[i22 + i21];
                            if (i11 == i16) {
                                c38186c13 = c38186c13.f140982f;
                                C35645f0.m144273m(c38186c13);
                                i11 = c38186c13.f140978b;
                                bArr = c38186c13.f140977a;
                                i16 = c38186c13.f140979c;
                                if (c38186c13 == c38186c12) {
                                    c38186c13 = null;
                                }
                            }
                            if (i12 < 0) {
                            }
                        } else {
                            i22++;
                        }
                    }
                    break loop0;
                }
                int i26 = i22 + (i21 * (-1));
                while (true) {
                    int i27 = i15 + 1;
                    int i28 = i22 + 1;
                    if ((bArr[i15] & 255) != iArrM157845k[i22]) {
                        break loop0;
                    }
                    boolean z12 = i28 == i26;
                    if (i27 == i16) {
                        C35645f0.m144273m(c38186c13);
                        C38186c1 c38186c14 = c38186c13.f140982f;
                        C35645f0.m144273m(c38186c14);
                        i14 = c38186c14.f140978b;
                        byte[] bArr2 = c38186c14.f140977a;
                        i13 = c38186c14.f140979c;
                        if (c38186c14 != c38186c12) {
                            c38186c1 = c38186c14;
                            bArr = bArr2;
                        } else {
                            if (!z12) {
                                break loop0;
                            }
                            bArr = bArr2;
                            c38186c1 = null;
                        }
                    } else {
                        c38186c1 = c38186c13;
                        i13 = i16;
                        i14 = i27;
                    }
                    if (z12) {
                        i12 = iArrM157845k[i28];
                        i11 = i14;
                        i16 = i13;
                        c38186c13 = c38186c1;
                        break;
                    }
                    i15 = i14;
                    i16 = i13;
                    c38186c13 = c38186c1;
                    i22 = i28;
                }
                if (i12 < 0) {
                    return i12;
                }
                i17 = -i12;
                i15 = i11;
            }
        } else {
            return z11 ? -2 : -1;
        }
    }

    /* renamed from: m */
    public static final int m157419m(@NotNull C38223l.a aVar) {
        C35645f0.m144276p(aVar, "<this>");
        long j11 = aVar.f141079d;
        C38223l c38223l = aVar.f141076a;
        C35645f0.m144273m(c38223l);
        if (j11 == c38223l.size()) {
            throw new IllegalStateException("no more bytes");
        }
        long j12 = aVar.f141079d;
        return aVar.m157698j(j12 == -1 ? 0L : j12 + (aVar.f141082g - aVar.f141081f));
    }

    /* renamed from: m0 */
    public static /* synthetic */ int m157420m0(C38223l c38223l, C38245v0 c38245v0, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m157418l0(c38223l, c38245v0, z11);
    }

    /* renamed from: n */
    public static final boolean m157421n(@NotNull C38223l c38223l, long j11, @NotNull ByteString bytes, int i11, int i12) {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(bytes, "bytes");
        if (j11 < 0 || i11 < 0 || i12 < 0 || c38223l.size() - j11 < i12 || bytes.size() - i11 < i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (c38223l.m157685s0(i13 + j11) != bytes.getByte(i11 + i13)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: o */
    public static final int m157422o(@NotNull C38223l c38223l, @NotNull byte[] sink) {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(sink, "sink");
        return c38223l.read(sink, 0, sink.length);
    }

    /* renamed from: p */
    public static final int m157423p(@NotNull C38223l c38223l, @NotNull byte[] sink, int i11, int i12) {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(sink, "sink");
        C38202i.m157313e(sink.length, i11, i12);
        C38186c1 c38186c1 = c38223l.f141074a;
        if (c38186c1 == null) {
            return -1;
        }
        int iMin = Math.min(i12, c38186c1.f140979c - c38186c1.f140978b);
        byte[] bArr = c38186c1.f140977a;
        int i13 = c38186c1.f140978b;
        C35407q.m143091v0(bArr, sink, i11, i13, i13 + iMin);
        c38186c1.f140978b += iMin;
        c38223l.m157646H0(c38223l.size() - iMin);
        if (c38186c1.f140978b == c38186c1.f140979c) {
            c38223l.f141074a = c38186c1.m157266b();
            C38189d1.m157280d(c38186c1);
        }
        return iMin;
    }

    /* renamed from: q */
    public static final long m157424q(@NotNull C38223l c38223l, @NotNull C38223l sink, long j11) {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (c38223l.size() == 0) {
            return -1L;
        }
        if (j11 > c38223l.size()) {
            j11 = c38223l.size();
        }
        sink.write(c38223l, j11);
        return j11;
    }

    /* renamed from: r */
    public static final long m157425r(@NotNull C38223l c38223l, @NotNull InterfaceC38192e1 sink) throws IOException {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(sink, "sink");
        long size = c38223l.size();
        if (size > 0) {
            sink.write(c38223l, size);
        }
        return size;
    }

    @NotNull
    /* renamed from: s */
    public static final C38223l.a m157426s(@NotNull C38223l c38223l, @NotNull C38223l.a unsafeCursor) {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(unsafeCursor, "unsafeCursor");
        C38223l.a aVarM157322n = C38202i.m157322n(unsafeCursor);
        if (aVarM157322n.f141076a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarM157322n.f141076a = c38223l;
        aVarM157322n.f141077b = true;
        return aVarM157322n;
    }

    /* renamed from: t */
    public static final byte m157427t(@NotNull C38223l c38223l) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        if (c38223l.size() == 0) {
            throw new EOFException();
        }
        C38186c1 c38186c1 = c38223l.f141074a;
        C35645f0.m144273m(c38186c1);
        int i11 = c38186c1.f140978b;
        int i12 = c38186c1.f140979c;
        int i13 = i11 + 1;
        byte b11 = c38186c1.f140977a[i11];
        c38223l.m157646H0(c38223l.size() - 1);
        if (i13 != i12) {
            c38186c1.f140978b = i13;
            return b11;
        }
        c38223l.f141074a = c38186c1.m157266b();
        C38189d1.m157280d(c38186c1);
        return b11;
    }

    @NotNull
    /* renamed from: u */
    public static final byte[] m157428u(@NotNull C38223l c38223l) {
        C35645f0.m144276p(c38223l, "<this>");
        return c38223l.mo157149a0(c38223l.size());
    }

    @NotNull
    /* renamed from: v */
    public static final byte[] m157429v(@NotNull C38223l c38223l, long j11) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j11).toString());
        }
        if (c38223l.size() < j11) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j11];
        c38223l.readFully(bArr);
        return bArr;
    }

    @NotNull
    /* renamed from: w */
    public static final ByteString m157430w(@NotNull C38223l c38223l) {
        C35645f0.m144276p(c38223l, "<this>");
        return c38223l.mo157167z(c38223l.size());
    }

    @NotNull
    /* renamed from: x */
    public static final ByteString m157431x(@NotNull C38223l c38223l, long j11) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j11).toString());
        }
        if (c38223l.size() < j11) {
            throw new EOFException();
        }
        if (j11 < 4096) {
            return new ByteString(c38223l.mo157149a0(j11));
        }
        ByteString byteStringM157651M0 = c38223l.m157651M0((int) j11);
        c38223l.skip(j11);
        return byteStringM157651M0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        r0 = new okio.C38223l().m157659U0(r8).m157658T0(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        r0.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: " + r0.mo157140K());
     */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long m157432y(@NotNull C38223l c38223l) throws EOFException {
        long j11;
        C35645f0.m144276p(c38223l, "<this>");
        long j12 = 0;
        if (c38223l.size() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        long j13 = 0;
        long j14 = -7;
        boolean z11 = false;
        boolean z12 = false;
        loop0: while (true) {
            C38186c1 c38186c1 = c38223l.f141074a;
            C35645f0.m144273m(c38186c1);
            byte[] bArr = c38186c1.f140977a;
            int i12 = c38186c1.f140978b;
            int i13 = c38186c1.f140979c;
            while (i12 < i13) {
                byte b11 = bArr[i12];
                if (b11 < 48 || b11 > 57) {
                    j11 = j12;
                    if (b11 != 45 || i11 != 0) {
                        z12 = true;
                        break;
                    }
                    j14--;
                    z11 = true;
                } else {
                    int i14 = 48 - b11;
                    if (j13 < -922337203685477580L) {
                        break loop0;
                    }
                    if (j13 == -922337203685477580L) {
                        j11 = j12;
                        if (i14 < j14) {
                            break loop0;
                        }
                    } else {
                        j11 = j12;
                    }
                    j13 = (j13 * 10) + i14;
                }
                i12++;
                i11++;
                j12 = j11;
            }
            j11 = j12;
            if (i12 == i13) {
                c38223l.f141074a = c38186c1.m157266b();
                C38189d1.m157280d(c38186c1);
            } else {
                c38186c1.f140978b = i12;
            }
            if (z12 || c38223l.f141074a == null) {
                break;
            }
            j12 = j11;
        }
        c38223l.m157646H0(c38223l.size() - i11);
        if (i11 >= (z11 ? 2 : 1)) {
            return z11 ? j13 : -j13;
        }
        if (c38223l.size() == j11) {
            throw new EOFException();
        }
        throw new NumberFormatException((z11 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + C38202i.m157329u(c38223l.m157685s0(j11)));
    }

    /* renamed from: z */
    public static final void m157433z(@NotNull C38223l c38223l, @NotNull C38223l sink, long j11) throws EOFException {
        C35645f0.m144276p(c38223l, "<this>");
        C35645f0.m144276p(sink, "sink");
        if (c38223l.size() >= j11) {
            sink.write(c38223l, j11);
        } else {
            sink.write(c38223l, c38223l.size());
            throw new EOFException();
        }
    }

    /* renamed from: h0 */
    public static /* synthetic */ void m157410h0() {
    }
}

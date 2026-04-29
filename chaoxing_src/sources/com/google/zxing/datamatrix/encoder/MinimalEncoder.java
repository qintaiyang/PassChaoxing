package com.google.zxing.datamatrix.encoder;

import com.landicorp.android.band.openmobileapi.FileViewProvider;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.C36700v0;
import p501d1.InterfaceC32369r;
import p563f2.C32947a;
import p637hx.C33713m;
import p732l3.C37313d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class MinimalEncoder {

    /* renamed from: a */
    public static final char[] f101538a = {'!', C36700v0.f136558b, '#', '$', '%', C36700v0.f136560d, '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', C36700v0.f136561e, C32947a.f126952h, C36700v0.f136562f, '?', '@', '[', '\\', ']', '^', '_'};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Mode {
        ASCII,
        C40,
        TEXT,
        X12,
        EDF,
        B256
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.datamatrix.encoder.MinimalEncoder$b */
    public static final class C26962b {

        /* renamed from: g */
        public static final int[] f101541g = {3, 5, 8, 10, 12, 16, 18, 22, 30, 32, 36, 44, 49, 62, 86, 114, 144, InterfaceC32369r.f125186a1, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};

        /* renamed from: h */
        public static final int[] f101542h = {3, 5, 8, 12, 18, 22, 30, 36, 44, 62, 86, 114, 144, InterfaceC32369r.f125186a1, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};

        /* renamed from: i */
        public static final int[] f101543i = {5, 10, 16, 33, 32, 49};

        /* renamed from: j */
        public static final /* synthetic */ boolean f101544j = false;

        /* renamed from: a */
        public final C26963c f101545a;

        /* renamed from: b */
        public final Mode f101546b;

        /* renamed from: c */
        public final int f101547c;

        /* renamed from: d */
        public final int f101548d;

        /* renamed from: e */
        public final C26962b f101549e;

        /* renamed from: f */
        public final int f101550f;

        public /* synthetic */ C26962b(C26963c c26963c, Mode mode, int i11, int i12, C26962b c26962b, C26961a c26961a) {
            this(c26963c, mode, i11, i12, c26962b);
        }

        /* renamed from: h */
        public static byte[] m108481h(int i11) {
            return new byte[]{(byte) i11};
        }

        /* renamed from: i */
        public static byte[] m108482i(int i11, int i12) {
            return new byte[]{(byte) i11, (byte) i12};
        }

        /* renamed from: g */
        public int m108487g() {
            int i11 = 0;
            for (C26962b c26962b = this; c26962b != null && c26962b.f101546b == Mode.B256 && i11 <= 250; c26962b = c26962b.f101549e) {
                i11++;
            }
            return i11;
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x0073 A[PHI: r10
  0x0073: PHI (r10v12 int) = (r10v8 int), (r10v8 int), (r10v8 int), (r10v15 int), (r10v15 int), (r10v15 int) binds: [B:55:0x0093, B:57:0x0097, B:59:0x009b, B:38:0x006b, B:40:0x006f, B:41:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0076 A[PHI: r10
  0x0076: PHI (r10v10 int) = (r10v5 int), (r10v5 int), (r10v5 int), (r10v8 int), (r10v15 int), (r10v15 int) binds: [B:69:0x00bb, B:71:0x00bf, B:73:0x00c3, B:52:0x008e, B:32:0x0060, B:34:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C26962b(C26963c c26963c, Mode mode, int i11, int i12, C26962b c26962b) {
            this.f101545a = c26963c;
            this.f101546b = mode;
            this.f101547c = i11;
            this.f101548d = i12;
            this.f101549e = c26962b;
            int iM108469k = c26962b != null ? c26962b.f101550f : 0;
            Mode modeM108497t = m108497t();
            switch (C26961a.f101539a[mode.ordinal()]) {
                case 1:
                    iM108469k = (c26963c.mo136518c(i11) || MinimalEncoder.m108470l(c26963c.charAt(i11), c26963c.m136540g())) ? iM108469k + 2 : iM108469k + 1;
                    if (modeM108497t == Mode.C40 || modeM108497t == Mode.TEXT || modeM108497t == Mode.X12) {
                        iM108469k++;
                        break;
                    }
                    break;
                case 2:
                    iM108469k = (modeM108497t == Mode.B256 && m108487g() != 250) ? iM108469k + 1 : iM108469k + 2;
                    if (modeM108497t != Mode.ASCII) {
                        if (modeM108497t == Mode.C40 || modeM108497t == Mode.TEXT || modeM108497t == Mode.X12) {
                            iM108469k += 2;
                            break;
                        }
                    }
                    break;
                case 3:
                case 4:
                case 5:
                    Mode mode2 = Mode.X12;
                    if (mode == mode2) {
                        iM108469k += 2;
                    } else {
                        iM108469k += MinimalEncoder.m108469k(c26963c, i11, mode == Mode.C40, new int[1]) * 2;
                    }
                    if (modeM108497t != Mode.ASCII && modeM108497t != Mode.B256) {
                        if (modeM108497t != mode && (modeM108497t == Mode.C40 || modeM108497t == Mode.TEXT || modeM108497t == mode2)) {
                        }
                    }
                    break;
                case 6:
                    int i13 = iM108469k + 3;
                    if (modeM108497t != Mode.ASCII && modeM108497t != Mode.B256) {
                        if (modeM108497t != Mode.C40 && modeM108497t != Mode.TEXT && modeM108497t != Mode.X12) {
                            iM108469k = i13;
                            break;
                        } else {
                            iM108469k += 5;
                            break;
                        }
                    } else {
                        iM108469k += 4;
                        break;
                    }
            }
            this.f101550f = iM108469k;
        }

        /* renamed from: j */
        public static int m108483j(boolean z11, int i11, char c11, int i12) {
            if (c11 == i12) {
                return 27;
            }
            if (z11) {
                if (c11 <= 31) {
                    return c11;
                }
                if (c11 == ' ') {
                    return 3;
                }
                return c11 <= '/' ? c11 - '!' : c11 <= '9' ? c11 - ',' : c11 <= '@' ? c11 - '+' : c11 <= 'Z' ? c11 - '3' : c11 <= '_' ? c11 - 'E' : c11 <= 127 ? c11 - '`' : c11;
            }
            if (c11 == 0) {
                return 0;
            }
            if (i11 == 0 && c11 <= 3) {
                return c11 - 1;
            }
            if (i11 == 1 && c11 <= 31) {
                return c11;
            }
            if (c11 == ' ') {
                return 3;
            }
            if (c11 >= '!' && c11 <= '/') {
                return c11 - '!';
            }
            if (c11 >= '0' && c11 <= '9') {
                return c11 - ',';
            }
            if (c11 >= ':' && c11 <= '@') {
                return c11 - '+';
            }
            if (c11 >= 'A' && c11 <= 'Z') {
                return c11 - '@';
            }
            if (c11 >= '[' && c11 <= '_') {
                return c11 - 'E';
            }
            if (c11 == '`') {
                return 0;
            }
            return (c11 < 'a' || c11 > 'z') ? (c11 < '{' || c11 > 127) ? c11 : c11 - '`' : c11 - 'S';
        }

        /* renamed from: v */
        public static int m108484v(char c11, boolean z11, int i11) {
            if (z11 && MinimalEncoder.m108471m(c11)) {
                return 0;
            }
            if (!z11 && MinimalEncoder.m108473o(c11)) {
                return 0;
            }
            if (z11 && MinimalEncoder.m108472n(c11, i11)) {
                return 1;
            }
            return (z11 || !MinimalEncoder.m108474p(c11, i11)) ? 2 : 1;
        }

        /* renamed from: w */
        public static int m108485w(char c11) {
            if (c11 == '\r') {
                return 0;
            }
            if (c11 == '*') {
                return 1;
            }
            if (c11 == '>') {
                return 2;
            }
            if (c11 == ' ') {
                return 3;
            }
            return (c11 < '0' || c11 > '9') ? (c11 < 'A' || c11 > 'Z') ? c11 : c11 - '3' : c11 - ',';
        }

        /* renamed from: y */
        public static void m108486y(byte[] bArr, int i11, int i12, int i13, int i14) {
            int i15 = ((i12 & 255) * 1600) + ((i13 & 255) * 40) + (i14 & 255) + 1;
            bArr[i11] = (byte) (i15 / 256);
            bArr[i11 + 1] = (byte) (i15 % 256);
        }

        /* renamed from: k */
        public byte[] m108488k(boolean z11, int i11) {
            ArrayList arrayList = new ArrayList();
            for (int i12 = 0; i12 < this.f101548d; i12++) {
                char cCharAt = this.f101545a.charAt(this.f101547c + i12);
                if ((z11 && C26974j.m108567j(cCharAt)) || (!z11 && C26974j.m108569l(cCharAt))) {
                    arrayList.add(Byte.valueOf((byte) m108483j(z11, 0, cCharAt, i11)));
                } else if (MinimalEncoder.m108470l(cCharAt, i11)) {
                    char c11 = (char) ((cCharAt & 255) - 128);
                    if (!(z11 && C26974j.m108567j(c11)) && (z11 || !C26974j.m108569l(c11))) {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        int iM108484v = m108484v(c11, z11, i11);
                        arrayList.add(Byte.valueOf((byte) iM108484v));
                        arrayList.add(Byte.valueOf((byte) m108483j(z11, iM108484v, c11, i11)));
                    } else {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        arrayList.add(Byte.valueOf((byte) m108483j(z11, 0, c11, i11)));
                    }
                } else {
                    int iM108484v2 = m108484v(cCharAt, z11, i11);
                    arrayList.add(Byte.valueOf((byte) iM108484v2));
                    arrayList.add(Byte.valueOf((byte) m108483j(z11, iM108484v2, cCharAt, i11)));
                }
            }
            if (arrayList.size() % 3 != 0) {
                arrayList.add((byte) 0);
            }
            byte[] bArr = new byte[(arrayList.size() / 3) * 2];
            int i13 = 0;
            for (int i14 = 0; i14 < arrayList.size(); i14 += 3) {
                m108486y(bArr, i13, ((Byte) arrayList.get(i14)).byteValue() & 255, ((Byte) arrayList.get(i14 + 1)).byteValue() & 255, ((Byte) arrayList.get(i14 + 2)).byteValue() & 255);
                i13 += 2;
            }
            return bArr;
        }

        /* renamed from: m */
        public byte[] m108490m() {
            switch (C26961a.f101539a[this.f101546b.ordinal()]) {
                case 1:
                    return this.f101545a.mo136518c(this.f101547c) ? m108482i(241, this.f101545a.mo136516a(this.f101547c) + 1) : MinimalEncoder.m108470l(this.f101545a.charAt(this.f101547c), this.f101545a.m136540g()) ? m108482i(235, this.f101545a.charAt(this.f101547c) - 127) : this.f101548d == 2 ? m108481h(((this.f101545a.charAt(this.f101547c) - '0') * 10) + this.f101545a.charAt(this.f101547c + 1) + 82) : this.f101545a.m136541h(this.f101547c) ? m108481h(232) : m108481h(this.f101545a.charAt(this.f101547c) + 1);
                case 2:
                    return m108481h(this.f101545a.charAt(this.f101547c));
                case 3:
                    return m108488k(true, this.f101545a.m136540g());
                case 4:
                    return m108488k(false, this.f101545a.m136540g());
                case 5:
                    return m108499x();
                case 6:
                    return m108491n();
                default:
                    return new byte[0];
            }
        }

        /* renamed from: n */
        public byte[] m108491n() {
            int iCeil = (int) Math.ceil(this.f101548d / 4.0d);
            byte[] bArr = new byte[iCeil * 3];
            int i11 = this.f101547c;
            int iMin = Math.min((this.f101548d + i11) - 1, this.f101545a.length() - 1);
            for (int i12 = 0; i12 < iCeil; i12 += 3) {
                int[] iArr = new int[4];
                for (int i13 = 0; i13 < 4; i13++) {
                    if (i11 <= iMin) {
                        iArr[i13] = this.f101545a.charAt(i11) & '?';
                        i11++;
                    } else {
                        iArr[i13] = i11 == iMin + 1 ? 31 : 0;
                    }
                }
                int i14 = (iArr[0] << 18) | (iArr[1] << 12) | (iArr[2] << 6) | iArr[3];
                bArr[i12] = (byte) ((i14 >> 16) & 255);
                bArr[i12 + 1] = (byte) ((i14 >> 8) & 255);
                bArr[i12 + 2] = (byte) (i14 & 255);
            }
            return bArr;
        }

        /* renamed from: o */
        public Mode m108492o() {
            if (this.f101546b == Mode.EDF) {
                if (this.f101548d < 4) {
                    return Mode.ASCII;
                }
                int iM108493p = m108493p();
                if (iM108493p > 0 && m108489l(this.f101550f + iM108493p) <= 2 - iM108493p) {
                    return Mode.ASCII;
                }
            }
            Mode mode = this.f101546b;
            if (mode == Mode.C40 || mode == Mode.TEXT || mode == Mode.X12) {
                if (this.f101547c + this.f101548d >= this.f101545a.length() && m108489l(this.f101550f) == 0) {
                    return Mode.ASCII;
                }
                if (m108493p() == 1 && m108489l(this.f101550f + 1) == 0) {
                    return Mode.ASCII;
                }
            }
            return this.f101546b;
        }

        /* renamed from: p */
        public int m108493p() {
            int length = this.f101545a.length();
            int i11 = this.f101547c + this.f101548d;
            int i12 = length - i11;
            if (i12 <= 4 && i11 < length) {
                if (i12 == 1) {
                    return MinimalEncoder.m108470l(this.f101545a.charAt(i11), this.f101545a.m136540g()) ? 0 : 1;
                }
                if (i12 == 2) {
                    if (!MinimalEncoder.m108470l(this.f101545a.charAt(i11), this.f101545a.m136540g())) {
                        int i13 = i11 + 1;
                        if (!MinimalEncoder.m108470l(this.f101545a.charAt(i13), this.f101545a.m136540g())) {
                            return (C26974j.m108565h(this.f101545a.charAt(i11)) && C26974j.m108565h(this.f101545a.charAt(i13))) ? 1 : 2;
                        }
                    }
                    return 0;
                }
                if (i12 == 3) {
                    if (C26974j.m108565h(this.f101545a.charAt(i11)) && C26974j.m108565h(this.f101545a.charAt(i11 + 1)) && !MinimalEncoder.m108470l(this.f101545a.charAt(i11 + 2), this.f101545a.m136540g())) {
                        return 2;
                    }
                    return (C26974j.m108565h(this.f101545a.charAt(i11 + 1)) && C26974j.m108565h(this.f101545a.charAt(i11 + 2)) && !MinimalEncoder.m108470l(this.f101545a.charAt(i11), this.f101545a.m136540g())) ? 2 : 0;
                }
                if (C26974j.m108565h(this.f101545a.charAt(i11)) && C26974j.m108565h(this.f101545a.charAt(i11 + 1)) && C26974j.m108565h(this.f101545a.charAt(i11 + 2)) && C26974j.m108565h(this.f101545a.charAt(i11 + 3))) {
                    return 2;
                }
            }
            return 0;
        }

        /* renamed from: q */
        public byte[] m108494q() {
            int[] iArr = C26961a.f101539a;
            switch (iArr[m108497t().ordinal()]) {
                case 1:
                case 2:
                    int i11 = iArr[this.f101546b.ordinal()];
                    if (i11 == 2) {
                        return m108481h(231);
                    }
                    if (i11 == 3) {
                        return m108481h(230);
                    }
                    if (i11 == 4) {
                        return m108481h(239);
                    }
                    if (i11 == 5) {
                        return m108481h(238);
                    }
                    if (i11 == 6) {
                        return m108481h(240);
                    }
                    break;
                case 3:
                case 4:
                case 5:
                    if (this.f101546b != m108497t()) {
                        switch (iArr[this.f101546b.ordinal()]) {
                            case 1:
                                return m108481h(254);
                            case 2:
                                return m108482i(254, 231);
                            case 3:
                                return m108482i(254, 230);
                            case 4:
                                return m108482i(254, 239);
                            case 5:
                                return m108482i(254, 238);
                            case 6:
                                return m108482i(254, 240);
                        }
                    }
                    break;
            }
            return new byte[0];
        }

        /* renamed from: r */
        public int m108495r(int i11) {
            int i12 = C26961a.f101540b[this.f101545a.m108503l().ordinal()];
            if (i12 == 1) {
                for (int i13 : f101542h) {
                    if (i13 >= i11) {
                        return i13;
                    }
                }
            } else if (i12 == 2) {
                for (int i14 : f101543i) {
                    if (i14 >= i11) {
                        return i14;
                    }
                }
            }
            for (int i15 : f101541g) {
                if (i15 >= i11) {
                    return i15;
                }
            }
            int[] iArr = f101541g;
            return iArr[iArr.length - 1];
        }

        /* renamed from: s */
        public Mode m108496s() {
            return this.f101546b;
        }

        /* renamed from: t */
        public Mode m108497t() {
            C26962b c26962b = this.f101549e;
            return c26962b == null ? Mode.ASCII : c26962b.m108492o();
        }

        /* renamed from: u */
        public Mode m108498u() {
            C26962b c26962b = this.f101549e;
            return c26962b == null ? Mode.ASCII : c26962b.f101546b;
        }

        /* renamed from: x */
        public byte[] m108499x() {
            int i11 = (this.f101548d / 3) * 2;
            byte[] bArr = new byte[i11];
            for (int i12 = 0; i12 < i11; i12 += 2) {
                int i13 = (i12 / 2) * 3;
                m108486y(bArr, i12, m108485w(this.f101545a.charAt(this.f101547c + i13)), m108485w(this.f101545a.charAt(this.f101547c + i13 + 1)), m108485w(this.f101545a.charAt(this.f101547c + i13 + 2)));
            }
            return bArr;
        }

        /* renamed from: l */
        public int m108489l(int i11) {
            return m108495r(i11) - i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.datamatrix.encoder.MinimalEncoder$c */
    public static final class C26963c extends C33713m {

        /* renamed from: d */
        public final SymbolShapeHint f101551d;

        /* renamed from: e */
        public final int f101552e;

        public /* synthetic */ C26963c(String str, Charset charset, int i11, SymbolShapeHint symbolShapeHint, int i12, C26961a c26961a) {
            this(str, charset, i11, symbolShapeHint, i12);
        }

        public C26963c(String str, Charset charset, int i11, SymbolShapeHint symbolShapeHint, int i12) {
            super(str, charset, i11);
            this.f101551d = symbolShapeHint;
            this.f101552e = i12;
        }

        /* renamed from: k */
        public final int m108502k() {
            return this.f101552e;
        }

        /* renamed from: l */
        public final SymbolShapeHint m108503l() {
            return this.f101551d;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.datamatrix.encoder.MinimalEncoder$d */
    public static final class C26964d {

        /* renamed from: a */
        public final byte[] f101553a;

        /* renamed from: a */
        public static void m108504a(List<Byte> list, int i11, int i12) {
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = i11 + i13;
                int iByteValue = (list.get(i14).byteValue() & 255) + (((i14 + 1) * InterfaceC32369r.f125137C0) % 255) + 1;
                if (iByteValue > 255) {
                    iByteValue -= 256;
                }
                list.set(i14, Byte.valueOf((byte) iByteValue));
            }
        }

        /* renamed from: c */
        public static int m108505c(byte[] bArr, List<Byte> list) {
            for (int length = bArr.length - 1; length >= 0; length--) {
                list.add(0, Byte.valueOf(bArr[length]));
            }
            return bArr.length;
        }

        /* renamed from: d */
        public static int m108506d(int i11) {
            int i12 = (i11 * InterfaceC32369r.f125137C0) % 253;
            int i13 = i12 + 130;
            return i13 <= 254 ? i13 : i12 - 124;
        }

        /* renamed from: b */
        public byte[] m108507b() {
            return this.f101553a;
        }

        public C26964d(C26962b c26962b) {
            int iM108505c;
            int i11;
            C26963c c26963c = c26962b.f101545a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i12 = 0;
            if ((c26962b.f101546b == Mode.C40 || c26962b.f101546b == Mode.TEXT || c26962b.f101546b == Mode.X12) && c26962b.m108492o() != Mode.ASCII) {
                iM108505c = m108505c(C26962b.m108481h(254), arrayList);
            } else {
                iM108505c = 0;
            }
            for (C26962b c26962b2 = c26962b; c26962b2 != null; c26962b2 = c26962b2.f101549e) {
                iM108505c += m108505c(c26962b2.m108490m(), arrayList);
                if (c26962b2.f101549e == null || c26962b2.m108498u() != c26962b2.m108496s()) {
                    if (c26962b2.m108496s() == Mode.B256) {
                        if (iM108505c <= 249) {
                            arrayList.add(0, Byte.valueOf((byte) iM108505c));
                            i11 = iM108505c + 1;
                        } else {
                            arrayList.add(0, Byte.valueOf((byte) (iM108505c % 250)));
                            arrayList.add(0, Byte.valueOf((byte) ((iM108505c / 250) + C37313d.f137844j)));
                            i11 = iM108505c + 2;
                        }
                        arrayList2.add(Integer.valueOf(arrayList.size()));
                        arrayList3.add(Integer.valueOf(i11));
                    }
                    m108505c(c26962b2.m108494q(), arrayList);
                    iM108505c = 0;
                }
            }
            if (c26963c.m108502k() == 5) {
                m108505c(C26962b.m108481h(236), arrayList);
            } else if (c26963c.m108502k() == 6) {
                m108505c(C26962b.m108481h(237), arrayList);
            }
            if (c26963c.m136540g() > 0) {
                m108505c(C26962b.m108481h(232), arrayList);
            }
            for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                m108504a(arrayList, arrayList.size() - ((Integer) arrayList2.get(i13)).intValue(), ((Integer) arrayList3.get(i13)).intValue());
            }
            int iM108495r = c26962b.m108495r(arrayList.size());
            if (arrayList.size() < iM108495r) {
                arrayList.add(Byte.valueOf(FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE));
            }
            while (arrayList.size() < iM108495r) {
                arrayList.add(Byte.valueOf((byte) m108506d(arrayList.size() + 1)));
            }
            this.f101553a = new byte[arrayList.size()];
            while (true) {
                byte[] bArr = this.f101553a;
                if (i12 < bArr.length) {
                    bArr[i12] = ((Byte) arrayList.get(i12)).byteValue();
                    i12++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: h */
    public static String m108466h(String str) {
        return m108467i(str, null, -1, SymbolShapeHint.FORCE_NONE);
    }

    /* renamed from: k */
    public static int m108469k(C26963c c26963c, int i11, boolean z11, int[] iArr) {
        int i12 = 0;
        for (int i13 = i11; i13 < c26963c.length(); i13++) {
            if (c26963c.mo136518c(i13)) {
                iArr[0] = 0;
                return 0;
            }
            char cCharAt = c26963c.charAt(i13);
            if ((z11 && C26974j.m108567j(cCharAt)) || (!z11 && C26974j.m108569l(cCharAt))) {
                i12++;
            } else if (m108470l(cCharAt, c26963c.m136540g())) {
                int i14 = cCharAt & 255;
                i12 = (i14 < 128 || (!(z11 && C26974j.m108567j((char) (i14 + (-128)))) && (z11 || !C26974j.m108569l((char) (i14 + (-128)))))) ? i12 + 4 : i12 + 3;
            } else {
                i12 += 2;
            }
            if (i12 % 3 == 0 || ((i12 - 2) % 3 == 0 && i13 + 1 == c26963c.length())) {
                iArr[0] = (i13 - i11) + 1;
                return (int) Math.ceil(i12 / 3.0d);
            }
        }
        iArr[0] = 0;
        return 0;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.datamatrix.encoder.MinimalEncoder$a */
    public static /* synthetic */ class C26961a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101539a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f101540b;

        static {
            int[] iArr = new int[SymbolShapeHint.values().length];
            f101540b = iArr;
            try {
                iArr[SymbolShapeHint.FORCE_SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101540b[SymbolShapeHint.FORCE_RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Mode.values().length];
            f101539a = iArr2;
            try {
                iArr2[Mode.ASCII.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101539a[Mode.B256.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f101539a[Mode.C40.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f101539a[Mode.TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f101539a[Mode.X12.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f101539a[Mode.EDF.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: g */
    public static byte[] m108465g(String str, Charset charset, int i11, SymbolShapeHint symbolShapeHint, int i12) {
        return m108468j(new C26963c(str, charset, i11, symbolShapeHint, i12, null)).m108507b();
    }

    /* renamed from: i */
    public static String m108467i(String str, Charset charset, int i11, SymbolShapeHint symbolShapeHint) {
        int i12;
        if (str.startsWith(C26974j.f101583l) && str.endsWith(C26974j.f101585n)) {
            str = str.substring(7, str.length() - 2);
            i12 = 5;
        } else if (str.startsWith(C26974j.f101584m) && str.endsWith(C26974j.f101585n)) {
            str = str.substring(7, str.length() - 2);
            i12 = 6;
        } else {
            i12 = 0;
        }
        return new String(m108465g(str, charset, i11, symbolShapeHint, i12), StandardCharsets.ISO_8859_1);
    }

    /* renamed from: l */
    public static boolean m108470l(char c11, int i11) {
        return c11 != i11 && c11 >= 128 && c11 <= 255;
    }

    /* renamed from: m */
    public static boolean m108471m(char c11) {
        return c11 <= 31;
    }

    /* renamed from: n */
    public static boolean m108472n(char c11, int i11) {
        for (char c12 : f101538a) {
            if (c12 == c11) {
                return true;
            }
        }
        return c11 == i11;
    }

    /* renamed from: e */
    public static void m108463e(C26962b[][] c26962bArr, C26962b c26962b) {
        int i11 = c26962b.f101547c + c26962b.f101548d;
        if (c26962bArr[i11][c26962b.m108492o().ordinal()] != null && c26962bArr[i11][c26962b.m108492o().ordinal()].f101550f <= c26962b.f101550f) {
            return;
        }
        c26962bArr[i11][c26962b.m108492o().ordinal()] = c26962b;
    }

    /* renamed from: f */
    public static void m108464f(C26963c c26963c, C26962b[][] c26962bArr, int i11, C26962b c26962b) {
        boolean z11;
        if (c26963c.mo136518c(i11)) {
            m108463e(c26962bArr, new C26962b(c26963c, Mode.ASCII, i11, 1, c26962b, null));
            return;
        }
        char cCharAt = c26963c.charAt(i11);
        int i12 = 0;
        if (c26962b == null || c26962b.m108492o() != Mode.EDF) {
            if (C26974j.m108565h(cCharAt) && c26963c.mo136517b(i11, 2) && C26974j.m108565h(c26963c.charAt(i11 + 1))) {
                m108463e(c26962bArr, new C26962b(c26963c, Mode.ASCII, i11, 2, c26962b, null));
            } else {
                m108463e(c26962bArr, new C26962b(c26963c, Mode.ASCII, i11, 1, c26962b, null));
            }
            Mode[] modeArr = {Mode.C40, Mode.TEXT};
            for (int i13 = 0; i13 < 2; i13++) {
                Mode mode = modeArr[i13];
                int[] iArr = new int[1];
                if (mode == Mode.C40) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (m108469k(c26963c, i11, z11, iArr) > 0) {
                    m108463e(c26962bArr, new C26962b(c26963c, mode, i11, iArr[0], c26962b, null));
                }
            }
            if (c26963c.mo136517b(i11, 3) && C26974j.m108570m(c26963c.charAt(i11)) && C26974j.m108570m(c26963c.charAt(i11 + 1)) && C26974j.m108570m(c26963c.charAt(i11 + 2))) {
                m108463e(c26962bArr, new C26962b(c26963c, Mode.X12, i11, 3, c26962b, null));
            }
            m108463e(c26962bArr, new C26962b(c26963c, Mode.B256, i11, 1, c26962b, null));
        }
        while (i12 < 3) {
            int i14 = i11 + i12;
            if (!c26963c.mo136517b(i14, 1) || !C26974j.m108568k(c26963c.charAt(i14))) {
                break;
            }
            int i15 = i12 + 1;
            m108463e(c26962bArr, new C26962b(c26963c, Mode.EDF, i11, i15, c26962b, null));
            i12 = i15;
        }
        if (i12 == 3 && c26963c.mo136517b(i11, 4) && C26974j.m108568k(c26963c.charAt(i11 + 3))) {
            m108463e(c26962bArr, new C26962b(c26963c, Mode.EDF, i11, 4, c26962b, null));
        }
    }

    /* renamed from: j */
    public static C26964d m108468j(C26963c c26963c) {
        int i11;
        int length = c26963c.length();
        C26962b[][] c26962bArr = (C26962b[][]) Array.newInstance((Class<?>) C26962b.class, length + 1, 6);
        m108464f(c26963c, c26962bArr, 0, null);
        for (int i12 = 1; i12 <= length; i12++) {
            for (int i13 = 0; i13 < 6; i13++) {
                C26962b c26962b = c26962bArr[i12][i13];
                if (c26962b != null && i12 < length) {
                    m108464f(c26963c, c26962bArr, i12, c26962b);
                }
            }
            for (int i14 = 0; i14 < 6; i14++) {
                c26962bArr[i12 - 1][i14] = null;
            }
        }
        int i15 = -1;
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < 6; i17++) {
            C26962b c26962b2 = c26962bArr[length][i17];
            if (c26962b2 != null) {
                if (i17 < 1 || i17 > 3) {
                    i11 = c26962b2.f101550f;
                } else {
                    i11 = c26962b2.f101550f + 1;
                }
                if (i11 < i16) {
                    i15 = i17;
                    i16 = i11;
                }
            }
        }
        if (i15 >= 0) {
            return new C26964d(c26962bArr[length][i15]);
        }
        throw new IllegalStateException("Failed to encode \"" + c26963c + "\"");
    }

    /* renamed from: o */
    public static boolean m108473o(char c11) {
        return m108471m(c11);
    }

    /* renamed from: p */
    public static boolean m108474p(char c11, int i11) {
        return m108472n(c11, i11);
    }
}

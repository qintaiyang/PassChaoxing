package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.C27061g;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p637hx.C33701a;
import p637hx.C33707g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class MinimalEncoder {

    /* renamed from: a */
    public final String f101922a;

    /* renamed from: b */
    public final boolean f101923b;

    /* renamed from: c */
    public final C33707g f101924c;

    /* renamed from: d */
    public final ErrorCorrectionLevel f101925d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum VersionSize {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        private final String description;

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }

        VersionSize(String str) {
            this.description = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.qrcode.encoder.MinimalEncoder$b */
    public final class C27069b {

        /* renamed from: a */
        public final Mode f101928a;

        /* renamed from: b */
        public final int f101929b;

        /* renamed from: c */
        public final int f101930c;

        /* renamed from: d */
        public final int f101931d;

        /* renamed from: e */
        public final C27069b f101932e;

        /* renamed from: f */
        public final int f101933f;

        public /* synthetic */ C27069b(MinimalEncoder minimalEncoder, Mode mode, int i11, int i12, int i13, C27069b c27069b, C27061g c27061g, C27068a c27068a) {
            this(mode, i11, i12, i13, c27069b, c27061g);
        }

        public C27069b(Mode mode, int i11, int i12, int i13, C27069b c27069b, C27061g c27061g) {
            this.f101928a = mode;
            this.f101929b = i11;
            Mode mode2 = Mode.BYTE;
            int i14 = (mode == mode2 || c27069b == null) ? i12 : c27069b.f101930c;
            this.f101930c = i14;
            this.f101931d = i13;
            this.f101932e = c27069b;
            boolean z11 = false;
            int characterCountBits = c27069b != null ? c27069b.f101933f : 0;
            if ((mode == mode2 && c27069b == null && i14 != 0) || (c27069b != null && i14 != c27069b.f101930c)) {
                z11 = true;
            }
            characterCountBits = (c27069b == null || mode != c27069b.f101928a || z11) ? characterCountBits + mode.getCharacterCountBits(c27061g) + 4 : characterCountBits;
            int i15 = C27068a.f101927b[mode.ordinal()];
            if (i15 == 1) {
                characterCountBits += 13;
            } else if (i15 == 2) {
                characterCountBits += i13 == 1 ? 6 : 11;
            } else if (i15 == 3) {
                characterCountBits += i13 != 1 ? i13 == 2 ? 7 : 10 : 4;
            } else if (i15 == 4) {
                characterCountBits += MinimalEncoder.this.f101924c.m136510c(MinimalEncoder.this.f101922a.substring(i11, i13 + i11), i12).length * 8;
                if (z11) {
                    characterCountBits += 12;
                }
            }
            this.f101933f = characterCountBits;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.qrcode.encoder.MinimalEncoder$c */
    public final class C27070c {

        /* renamed from: a */
        public final List<a> f101935a = new ArrayList();

        /* renamed from: b */
        public final C27061g f101936b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.google.zxing.qrcode.encoder.MinimalEncoder$c$a */
        public final class a {

            /* renamed from: a */
            public final Mode f101938a;

            /* renamed from: b */
            public final int f101939b;

            /* renamed from: c */
            public final int f101940c;

            /* renamed from: d */
            public final int f101941d;

            public a(Mode mode, int i11, int i12, int i13) {
                this.f101938a = mode;
                this.f101939b = i11;
                this.f101940c = i12;
                this.f101941d = i13;
            }

            /* renamed from: d */
            public final void m108984d(C33701a c33701a) throws WriterException {
                c33701a.m136441c(this.f101938a.getBits(), 4);
                if (this.f101941d > 0) {
                    c33701a.m136441c(m108985e(), this.f101938a.getCharacterCountBits(C27070c.this.f101936b));
                }
                if (this.f101938a == Mode.ECI) {
                    c33701a.m136441c(MinimalEncoder.this.f101924c.m136513f(this.f101940c), 8);
                } else if (this.f101941d > 0) {
                    String str = MinimalEncoder.this.f101922a;
                    int i11 = this.f101939b;
                    C27073c.m109000c(str.substring(i11, this.f101941d + i11), this.f101938a, c33701a, MinimalEncoder.this.f101924c.m136511d(this.f101940c));
                }
            }

            /* renamed from: e */
            public final int m108985e() {
                if (this.f101938a != Mode.BYTE) {
                    return this.f101941d;
                }
                C33707g c33707g = MinimalEncoder.this.f101924c;
                String str = MinimalEncoder.this.f101922a;
                int i11 = this.f101939b;
                return c33707g.m136510c(str.substring(i11, this.f101941d + i11), this.f101940c).length;
            }

            /* renamed from: f */
            public final int m108986f(C27061g c27061g) {
                int iM108985e;
                int characterCountBits = this.f101938a.getCharacterCountBits(c27061g);
                int i11 = characterCountBits + 4;
                int i12 = C27068a.f101927b[this.f101938a.ordinal()];
                if (i12 != 1) {
                    if (i12 == 2) {
                        int i13 = this.f101941d;
                        return i11 + ((i13 / 2) * 11) + (i13 % 2 == 1 ? 6 : 0);
                    }
                    if (i12 == 3) {
                        int i14 = this.f101941d;
                        int i15 = i11 + ((i14 / 3) * 10);
                        int i16 = i14 % 3;
                        if (i16 == 1) {
                            i = 4;
                        } else if (i16 == 2) {
                            i = 7;
                        }
                        return i15 + i;
                    }
                    if (i12 != 4) {
                        return i12 != 5 ? i11 : characterCountBits + 12;
                    }
                    iM108985e = m108985e() * 8;
                } else {
                    iM108985e = this.f101941d * 13;
                }
                return i11 + iM108985e;
            }

            /* renamed from: g */
            public final String m108987g(String str) {
                StringBuilder sb2 = new StringBuilder();
                for (int i11 = 0; i11 < str.length(); i11++) {
                    if (str.charAt(i11) < ' ' || str.charAt(i11) > '~') {
                        sb2.append('.');
                    } else {
                        sb2.append(str.charAt(i11));
                    }
                }
                return sb2.toString();
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f101938a);
                sb2.append('(');
                if (this.f101938a == Mode.ECI) {
                    sb2.append(MinimalEncoder.this.f101924c.m136511d(this.f101940c).displayName());
                } else {
                    String str = MinimalEncoder.this.f101922a;
                    int i11 = this.f101939b;
                    sb2.append(m108987g(str.substring(i11, this.f101941d + i11)));
                }
                sb2.append(')');
                return sb2.toString();
            }
        }

        public C27070c(C27061g c27061g, C27069b c27069b) {
            int i11;
            int i12;
            int i13;
            C27069b c27069b2 = c27069b;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                if (c27069b2 == null) {
                    break;
                }
                int i16 = i14 + c27069b2.f101931d;
                C27069b c27069b3 = c27069b2.f101932e;
                boolean z11 = (c27069b2.f101928a == Mode.BYTE && c27069b3 == null && c27069b2.f101930c != 0) || !(c27069b3 == null || c27069b2.f101930c == c27069b3.f101930c);
                i11 = z11 ? 1 : i15;
                if (c27069b3 == null || c27069b3.f101928a != c27069b2.f101928a || z11) {
                    this.f101935a.add(0, new a(c27069b2.f101928a, c27069b2.f101929b, c27069b2.f101930c, i16));
                    i13 = 0;
                } else {
                    i13 = i16;
                }
                if (z11) {
                    this.f101935a.add(0, new a(Mode.ECI, c27069b2.f101929b, c27069b2.f101930c, 0));
                }
                i15 = i11;
                c27069b2 = c27069b3;
                i14 = i13;
            }
            if (MinimalEncoder.this.f101923b) {
                a aVar = this.f101935a.get(0);
                if (aVar != null) {
                    Mode mode = aVar.f101938a;
                    int i17 = i15;
                    Mode mode2 = Mode.ECI;
                    if (mode != mode2 && i17 != 0) {
                        this.f101935a.add(0, new a(mode2, 0, 0, 0));
                    }
                }
                this.f101935a.add(this.f101935a.get(0).f101938a == Mode.ECI ? 1 : 0, new a(Mode.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int iM108900j = c27061g.m108900j();
            int i18 = C27068a.f101926a[MinimalEncoder.m108961m(c27061g).ordinal()];
            if (i18 == 1) {
                i12 = 9;
            } else if (i18 != 2) {
                i11 = 27;
                i12 = 40;
            } else {
                i11 = 10;
                i12 = 26;
            }
            int iM108979d = m108979d(c27061g);
            while (iM108900j < i12 && !C27073c.m109021x(iM108979d, C27061g.m108894i(iM108900j), MinimalEncoder.this.f101925d)) {
                iM108900j++;
            }
            while (iM108900j > i11 && C27073c.m109021x(iM108979d, C27061g.m108894i(iM108900j - 1), MinimalEncoder.this.f101925d)) {
                iM108900j--;
            }
            this.f101936b = C27061g.m108894i(iM108900j);
        }

        /* renamed from: b */
        public void m108977b(C33701a c33701a) throws WriterException {
            Iterator<a> it = this.f101935a.iterator();
            while (it.hasNext()) {
                it.next().m108984d(c33701a);
            }
        }

        /* renamed from: c */
        public int m108978c() {
            return m108979d(this.f101936b);
        }

        /* renamed from: d */
        public final int m108979d(C27061g c27061g) {
            Iterator<a> it = this.f101935a.iterator();
            int iM108986f = 0;
            while (it.hasNext()) {
                iM108986f += it.next().m108986f(c27061g);
            }
            return iM108986f;
        }

        /* renamed from: e */
        public C27061g m108980e() {
            return this.f101936b;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.f101935a) {
                if (aVar != null) {
                    sb2.append(",");
                }
                sb2.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb2.toString();
        }
    }

    /* renamed from: k */
    public static int m108959k(Mode mode) {
        int i11;
        if (mode == null || (i11 = C27068a.f101927b[mode.ordinal()]) == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 3) {
            return 2;
        }
        if (i11 == 4) {
            return 3;
        }
        throw new IllegalStateException("Illegal mode " + mode);
    }

    /* renamed from: f */
    public void m108966f(C27061g c27061g, C27069b[][][] c27069bArr, int i11, C27069b c27069b) {
        int i12;
        int iM136515h = this.f101924c.m136515h();
        int iM136514g = this.f101924c.m136514g();
        if (iM136514g < 0 || !this.f101924c.m136508a(this.f101922a.charAt(i11), iM136514g)) {
            iM136514g = 0;
        } else {
            iM136515h = iM136514g + 1;
        }
        int i13 = iM136515h;
        for (int i14 = iM136514g; i14 < i13; i14++) {
            if (this.f101924c.m136508a(this.f101922a.charAt(i11), i14)) {
                m108965e(c27069bArr, i11, new C27069b(this, Mode.BYTE, i11, i14, 1, c27069b, c27061g, null));
            }
        }
        Mode mode = Mode.KANJI;
        if (m108967g(mode, this.f101922a.charAt(i11))) {
            m108965e(c27069bArr, i11, new C27069b(this, mode, i11, 0, 1, c27069b, c27061g, null));
        }
        int length = this.f101922a.length();
        Mode mode2 = Mode.ALPHANUMERIC;
        if (m108967g(mode2, this.f101922a.charAt(i11))) {
            int i15 = i11 + 1;
            m108965e(c27069bArr, i11, new C27069b(this, mode2, i11, 0, (i15 >= length || !m108967g(mode2, this.f101922a.charAt(i15))) ? 1 : 2, c27069b, c27061g, null));
        }
        Mode mode3 = Mode.NUMERIC;
        if (m108967g(mode3, this.f101922a.charAt(i11))) {
            int i16 = i11 + 1;
            if (i16 >= length || !m108967g(mode3, this.f101922a.charAt(i16))) {
                i12 = 1;
            } else {
                int i17 = i11 + 2;
                i12 = (i17 >= length || !m108967g(mode3, this.f101922a.charAt(i17))) ? 2 : 3;
            }
            m108965e(c27069bArr, i11, new C27069b(this, mode3, i11, 0, i12, c27069b, c27061g, null));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.qrcode.encoder.MinimalEncoder$a */
    public static /* synthetic */ class C27068a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101926a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f101927b;

        static {
            int[] iArr = new int[Mode.values().length];
            f101927b = iArr;
            try {
                iArr[Mode.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101927b[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101927b[Mode.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101927b[Mode.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f101927b[Mode.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[VersionSize.values().length];
            f101926a = iArr2;
            try {
                iArr2[VersionSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f101926a[VersionSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f101926a[VersionSize.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: i */
    public static C27070c m108958i(String str, C27061g c27061g, Charset charset, boolean z11, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        return new MinimalEncoder(str, charset, z11, errorCorrectionLevel).m108968h(c27061g);
    }

    /* renamed from: l */
    public static C27061g m108960l(VersionSize versionSize) {
        int i11 = C27068a.f101926a[versionSize.ordinal()];
        return i11 != 1 ? i11 != 2 ? C27061g.m108894i(40) : C27061g.m108894i(26) : C27061g.m108894i(9);
    }

    /* renamed from: p */
    public static boolean m108964p(char c11) {
        return c11 >= '0' && c11 <= '9';
    }

    /* renamed from: g */
    public boolean m108967g(Mode mode, char c11) {
        int i11 = C27068a.f101927b[mode.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 == 4 : m108964p(c11) : m108962n(c11) : m108963o(c11);
    }

    /* renamed from: h */
    public C27070c m108968h(C27061g c27061g) throws WriterException {
        if (c27061g != null) {
            C27070c c27070cM108969j = m108969j(c27061g);
            if (C27073c.m109021x(c27070cM108969j.m108978c(), m108960l(m108961m(c27070cM108969j.m108980e())), this.f101925d)) {
                return c27070cM108969j;
            }
            throw new WriterException("Data too big for version" + c27061g);
        }
        C27061g[] c27061gArr = {m108960l(VersionSize.SMALL), m108960l(VersionSize.MEDIUM), m108960l(VersionSize.LARGE)};
        C27070c[] c27070cArr = {m108969j(c27061gArr[0]), m108969j(c27061gArr[1]), m108969j(c27061gArr[2])};
        int i11 = Integer.MAX_VALUE;
        int i12 = -1;
        for (int i13 = 0; i13 < 3; i13++) {
            int iM108978c = c27070cArr[i13].m108978c();
            if (C27073c.m109021x(iM108978c, c27061gArr[i13], this.f101925d) && iM108978c < i11) {
                i11 = iM108978c;
                i12 = i13;
            }
        }
        if (i12 >= 0) {
            return c27070cArr[i12];
        }
        throw new WriterException("Data too big for any version");
    }

    /* renamed from: j */
    public C27070c m108969j(C27061g c27061g) throws WriterException {
        int length = this.f101922a.length();
        C27069b[][][] c27069bArr = (C27069b[][][]) Array.newInstance((Class<?>) C27069b.class, length + 1, this.f101924c.m136515h(), 4);
        m108966f(c27061g, c27069bArr, 0, null);
        for (int i11 = 1; i11 <= length; i11++) {
            for (int i12 = 0; i12 < this.f101924c.m136515h(); i12++) {
                for (int i13 = 0; i13 < 4; i13++) {
                    C27069b c27069b = c27069bArr[i11][i12][i13];
                    if (c27069b != null && i11 < length) {
                        m108966f(c27061g, c27069bArr, i11, c27069b);
                    }
                }
            }
        }
        int i14 = -1;
        int i15 = -1;
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < this.f101924c.m136515h(); i17++) {
            for (int i18 = 0; i18 < 4; i18++) {
                C27069b c27069b2 = c27069bArr[length][i17][i18];
                if (c27069b2 != null && c27069b2.f101933f < i16) {
                    i16 = c27069b2.f101933f;
                    i14 = i17;
                    i15 = i18;
                }
            }
        }
        if (i14 >= 0) {
            return new C27070c(c27061g, c27069bArr[length][i14][i15]);
        }
        throw new WriterException("Internal error: failed to encode \"" + this.f101922a + "\"");
    }

    public MinimalEncoder(String str, Charset charset, boolean z11, ErrorCorrectionLevel errorCorrectionLevel) {
        this.f101922a = str;
        this.f101923b = z11;
        this.f101924c = new C33707g(str, charset, -1);
        this.f101925d = errorCorrectionLevel;
    }

    /* renamed from: m */
    public static VersionSize m108961m(C27061g c27061g) {
        if (c27061g.m108900j() <= 9) {
            return VersionSize.SMALL;
        }
        if (c27061g.m108900j() <= 26) {
            return VersionSize.MEDIUM;
        }
        return VersionSize.LARGE;
    }

    /* renamed from: n */
    public static boolean m108962n(char c11) {
        if (C27073c.m109015r(c11) != -1) {
            return true;
        }
        return false;
    }

    /* renamed from: o */
    public static boolean m108963o(char c11) {
        return C27073c.m109018u(String.valueOf(c11));
    }

    /* renamed from: e */
    public void m108965e(C27069b[][][] c27069bArr, int i11, C27069b c27069b) {
        C27069b[] c27069bArr2 = c27069bArr[i11 + c27069b.f101931d][c27069b.f101930c];
        int iM108959k = m108959k(c27069b.f101928a);
        C27069b c27069b2 = c27069bArr2[iM108959k];
        if (c27069b2 != null && c27069b2.f101933f <= c27069b.f101933f) {
            return;
        }
        c27069bArr2[iM108959k] = c27069b;
    }
}

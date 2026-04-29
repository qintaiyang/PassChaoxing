package kotlin.p721io.encoding;

import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.collections.AbstractC35368d;
import kotlin.enums.C35475c;
import kotlin.enums.InterfaceC35473a;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36661c;
import kotlin.text.C36665e;
import m50.C37658b;
import m50.InterfaceC37660d;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "2.2")
@InterfaceC35689k2(markerClass = {InterfaceC37660d.class})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Base64 {

    /* renamed from: g */
    public static final int f133524g = 8;

    /* renamed from: h */
    public static final int f133525h = 6;

    /* renamed from: i */
    public static final int f133526i = 3;

    /* renamed from: j */
    public static final int f133527j = 4;

    /* renamed from: k */
    public static final byte f133528k = 61;

    /* renamed from: l */
    public static final int f133529l = 76;

    /* renamed from: m */
    public static final int f133530m = 64;

    /* renamed from: o */
    @NotNull
    public static final Base64 f133532o;

    /* renamed from: p */
    @NotNull
    public static final Base64 f133533p;

    /* renamed from: q */
    @NotNull
    public static final Base64 f133534q;

    /* renamed from: a */
    public final boolean f133535a;

    /* renamed from: b */
    public final boolean f133536b;

    /* renamed from: c */
    public final int f133537c;

    /* renamed from: d */
    @NotNull
    public final PaddingOption f133538d;

    /* renamed from: e */
    public final int f133539e;

    /* renamed from: f */
    @NotNull
    public static final C35497a f133523f = new C35497a(null);

    /* renamed from: n */
    @NotNull
    public static final byte[] f133531n = {13, 10};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35332b1(version = "2.0")
    public static final class PaddingOption {
        private static final /* synthetic */ InterfaceC35473a $ENTRIES;
        private static final /* synthetic */ PaddingOption[] $VALUES;
        public static final PaddingOption PRESENT = new PaddingOption("PRESENT", 0);
        public static final PaddingOption ABSENT = new PaddingOption("ABSENT", 1);
        public static final PaddingOption PRESENT_OPTIONAL = new PaddingOption("PRESENT_OPTIONAL", 2);
        public static final PaddingOption ABSENT_OPTIONAL = new PaddingOption("ABSENT_OPTIONAL", 3);

        private static final /* synthetic */ PaddingOption[] $values() {
            return new PaddingOption[]{PRESENT, ABSENT, PRESENT_OPTIONAL, ABSENT_OPTIONAL};
        }

        static {
            PaddingOption[] paddingOptionArr$values = $values();
            $VALUES = paddingOptionArr$values;
            $ENTRIES = C35475c.m143652c(paddingOptionArr$values);
        }

        @NotNull
        public static InterfaceC35473a<PaddingOption> getEntries() {
            return $ENTRIES;
        }

        public static PaddingOption valueOf(String str) {
            return (PaddingOption) Enum.valueOf(PaddingOption.class, str);
        }

        public static PaddingOption[] values() {
            return (PaddingOption[]) $VALUES.clone();
        }

        private PaddingOption(String str, int i11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.io.encoding.Base64$a */
    public static final class C35497a extends Base64 {
        public /* synthetic */ C35497a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35497a() {
            super(false, false, -1, PaddingOption.PRESENT, null);
        }

        @NotNull
        /* renamed from: M */
        public final Base64 m143783M() {
            return Base64.f133533p;
        }

        @NotNull
        /* renamed from: N */
        public final byte[] m143784N() {
            return Base64.f133531n;
        }

        @NotNull
        /* renamed from: O */
        public final Base64 m143785O() {
            return Base64.f133534q;
        }

        @NotNull
        /* renamed from: P */
        public final Base64 m143786P() {
            return Base64.f133532o;
        }
    }

    public /* synthetic */ Base64(boolean z11, boolean z12, int i11, PaddingOption paddingOption, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, z12, i11, paddingOption);
    }

    /* renamed from: G */
    public final int m143761G(byte[] bArr, int i11, int i12, int i13) {
        if (i13 == -8) {
            throw new IllegalArgumentException("Redundant pad character at index " + i11);
        }
        if (i13 == -6) {
            m143770h(i11);
            return i11 + 1;
        }
        if (i13 != -4) {
            if (i13 == -2) {
                return i11 + 1;
            }
            throw new IllegalStateException("Unreachable");
        }
        m143770h(i11);
        int iM143765K = m143765K(bArr, i11 + 1, i12);
        if (iM143765K != i12 && bArr[iM143765K] == 61) {
            return iM143765K + 1;
        }
        throw new IllegalArgumentException("Missing one pad character at index " + iM143765K);
    }

    static {
        PaddingOption paddingOption = PaddingOption.PRESENT;
        f133532o = new Base64(true, false, -1, paddingOption);
        f133533p = new Base64(false, true, 76, paddingOption);
        f133534q = new Base64(false, true, 64, paddingOption);
    }

    public Base64(boolean z11, boolean z12, int i11, PaddingOption paddingOption) {
        this.f133535a = z11;
        this.f133536b = z12;
        this.f133537c = i11;
        this.f133538d = paddingOption;
        if (z11 && z12) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f133539e = i11 / 4;
    }

    /* renamed from: A */
    public static /* synthetic */ Appendable m143745A(Base64 base64, byte[] bArr, Appendable appendable, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeToAppendable");
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = bArr.length;
        }
        return base64.m143782z(bArr, appendable, i11, i12);
    }

    /* renamed from: C */
    public static /* synthetic */ byte[] m143746C(Base64 base64, byte[] bArr, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeToByteArray");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = bArr.length;
        }
        return base64.m143757B(bArr, i11, i12);
    }

    /* renamed from: l */
    public static /* synthetic */ byte[] m143751l(Base64 base64, CharSequence charSequence, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = charSequence.length();
        }
        return base64.m143772j(charSequence, i11, i12);
    }

    /* renamed from: m */
    public static /* synthetic */ byte[] m143752m(Base64 base64, byte[] bArr, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = bArr.length;
        }
        return base64.m143773k(bArr, i11, i12);
    }

    /* renamed from: q */
    public static /* synthetic */ int m143753q(Base64 base64, CharSequence charSequence, byte[] bArr, int i11, int i12, int i13, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeIntoByteArray");
        }
        if ((i14 & 4) != 0) {
            i11 = 0;
        }
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        if ((i14 & 16) != 0) {
            i13 = charSequence.length();
        }
        return base64.m143775o(charSequence, bArr, i11, i12, i13);
    }

    /* renamed from: r */
    public static /* synthetic */ int m143754r(Base64 base64, byte[] bArr, byte[] bArr2, int i11, int i12, int i13, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeIntoByteArray");
        }
        if ((i14 & 4) != 0) {
            i11 = 0;
        }
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        if ((i14 & 16) != 0) {
            i13 = bArr.length;
        }
        return base64.m143776p(bArr, bArr2, i11, i12, i13);
    }

    /* renamed from: u */
    public static /* synthetic */ String m143755u(Base64 base64, byte[] bArr, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encode");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = bArr.length;
        }
        return base64.m143778t(bArr, i11, i12);
    }

    /* renamed from: w */
    public static /* synthetic */ int m143756w(Base64 base64, byte[] bArr, byte[] bArr2, int i11, int i12, int i13, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeIntoByteArray");
        }
        if ((i14 & 4) != 0) {
            i11 = 0;
        }
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        if ((i14 & 16) != 0) {
            i13 = bArr.length;
        }
        return base64.m143779v(bArr, bArr2, i11, i12, i13);
    }

    @NotNull
    /* renamed from: B */
    public final byte[] m143757B(@NotNull byte[] source, int i11, int i12) {
        C35645f0.m144276p(source, "source");
        return m143758D(source, i11, i12);
    }

    @NotNull
    /* renamed from: D */
    public final byte[] m143758D(@NotNull byte[] source, int i11, int i12) {
        C35645f0.m144276p(source, "source");
        m143771i(source.length, i11, i12);
        byte[] bArr = new byte[m143781y(i12 - i11)];
        m143780x(source, bArr, 0, i11, i12);
        return bArr;
    }

    /* renamed from: E */
    public final int m143759E() {
        return this.f133537c;
    }

    @NotNull
    /* renamed from: F */
    public final PaddingOption m143760F() {
        return this.f133538d;
    }

    /* renamed from: H */
    public final boolean m143762H() {
        return this.f133536b;
    }

    /* renamed from: I */
    public final boolean m143763I() {
        return this.f133535a;
    }

    /* renamed from: J */
    public final boolean m143764J() {
        PaddingOption paddingOption = this.f133538d;
        return paddingOption == PaddingOption.PRESENT || paddingOption == PaddingOption.PRESENT_OPTIONAL;
    }

    /* renamed from: K */
    public final int m143765K(byte[] bArr, int i11, int i12) {
        if (!this.f133536b) {
            return i11;
        }
        while (i11 < i12) {
            if (C37658b.f138704b[bArr[i11] & 255] != -1) {
                break;
            }
            i11++;
        }
        return i11;
    }

    @InterfaceC35332b1(version = "2.0")
    @NotNull
    /* renamed from: L */
    public final Base64 m143766L(@NotNull PaddingOption option) {
        C35645f0.m144276p(option, "option");
        return this.f133538d == option ? this : new Base64(this.f133535a, this.f133536b, this.f133537c, option);
    }

    @NotNull
    /* renamed from: e */
    public final String m143767e(@NotNull byte[] source) {
        C35645f0.m144276p(source, "source");
        StringBuilder sb2 = new StringBuilder(source.length);
        for (byte b11 : source) {
            sb2.append((char) b11);
        }
        return sb2.toString();
    }

    @NotNull
    /* renamed from: f */
    public final byte[] m143768f(@NotNull CharSequence source, int i11, int i12) {
        C35645f0.m144276p(source, "source");
        m143771i(source.length(), i11, i12);
        byte[] bArr = new byte[i12 - i11];
        int i13 = 0;
        while (i11 < i12) {
            char cCharAt = source.charAt(i11);
            if (cCharAt <= 255) {
                bArr[i13] = (byte) cCharAt;
                i13++;
            } else {
                bArr[i13] = 63;
                i13++;
            }
            i11++;
        }
        return bArr;
    }

    /* renamed from: g */
    public final void m143769g(int i11, int i12, int i13) {
        if (i12 < 0 || i12 > i11) {
            throw new IndexOutOfBoundsException("destination offset: " + i12 + ", destination size: " + i11);
        }
        int i14 = i12 + i13;
        if (i14 < 0 || i14 > i11) {
            throw new IndexOutOfBoundsException("The destination array does not have enough capacity, destination offset: " + i12 + ", destination size: " + i11 + ", capacity needed: " + i13);
        }
    }

    /* renamed from: h */
    public final void m143770h(int i11) {
        if (this.f133538d != PaddingOption.ABSENT) {
            return;
        }
        throw new IllegalArgumentException("The padding option is set to ABSENT, but the input has a pad character at index " + i11);
    }

    /* renamed from: i */
    public final void m143771i(int i11, int i12, int i13) {
        AbstractC35368d.Companion.m142475a(i12, i13, i11);
    }

    @NotNull
    /* renamed from: j */
    public final byte[] m143772j(@NotNull CharSequence source, int i11, int i12) {
        byte[] bArrM143768f;
        C35645f0.m144276p(source, "source");
        if (source instanceof String) {
            String str = (String) source;
            m143771i(str.length(), i11, i12);
            String strSubstring = str.substring(i11, i12);
            C35645f0.m144275o(strSubstring, "substring(...)");
            Charset charset = C36665e.f136440g;
            C35645f0.m144274n(strSubstring, "null cannot be cast to non-null type java.lang.String");
            bArrM143768f = strSubstring.getBytes(charset);
            C35645f0.m144275o(bArrM143768f, "getBytes(...)");
        } else {
            bArrM143768f = m143768f(source, i11, i12);
        }
        return m143752m(this, bArrM143768f, 0, 0, 6, null);
    }

    @NotNull
    /* renamed from: k */
    public final byte[] m143773k(@NotNull byte[] source, int i11, int i12) {
        C35645f0.m144276p(source, "source");
        m143771i(source.length, i11, i12);
        int iM143777s = m143777s(source, i11, i12);
        byte[] bArr = new byte[iM143777s];
        if (m143774n(source, bArr, 0, i11, i12) == iM143777s) {
            return bArr;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00de, code lost:
    
        if (r7 == (-2)) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e1, code lost:
    
        if (r7 == (-8)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e3, code lost:
    
        if (r4 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e9, code lost:
    
        if (r19.f133538d == kotlin.io.encoding.Base64.PaddingOption.PRESENT) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f4, code lost:
    
        throw new java.lang.IllegalArgumentException("The padding option is set to PRESENT, but the input is not properly padded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f5, code lost:
    
        if (r8 != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f7, code lost:
    
        r3 = m143765K(r20, r6, r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fb, code lost:
    
        if (r3 < r24) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ff, code lost:
    
        return r9 - r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0100, code lost:
    
        r1 = r20[r3] & 255;
        r4 = new java.lang.StringBuilder();
        r4.append("Symbol '");
        r4.append((char) r1);
        r4.append("'(");
        r1 = java.lang.Integer.toString(r1, kotlin.text.C36661c.m149711a(r23));
        kotlin.jvm.internal.C35645f0.m144275o(r1, "toString(...)");
        r4.append(r1);
        r4.append(") at index ");
        r4.append(r3 - 1);
        r4.append(" is prohibited after the pad character");
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x013b, code lost:
    
        throw new java.lang.IllegalArgumentException(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0144, code lost:
    
        throw new java.lang.IllegalArgumentException("The pad bits must be zeros");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x014d, code lost:
    
        throw new java.lang.IllegalArgumentException("The last unit of input does not have enough bits");
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m143774n(byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        int i14;
        boolean z11;
        int i15;
        int[] iArr = this.f133535a ? C37658b.f138706d : C37658b.f138704b;
        int i16 = -8;
        int i17 = i11;
        int iM143761G = i12;
        int i18 = -8;
        int i19 = 0;
        while (true) {
            if (iM143761G >= i13) {
                i14 = 8;
                z11 = false;
                break;
            }
            if (i18 != i16 || iM143761G + 3 >= i13) {
                i14 = 8;
                i15 = 1;
            } else {
                i14 = 8;
                i15 = 1;
                int i21 = iM143761G + 4;
                int i22 = (iArr[bArr[iM143761G + 1] & 255] << 12) | (iArr[bArr[iM143761G] & 255] << 18) | (iArr[bArr[iM143761G + 2] & 255] << 6) | iArr[bArr[iM143761G + 3] & 255];
                if (i22 >= 0) {
                    bArr2[i17] = (byte) (i22 >> 16);
                    int i23 = i17 + 2;
                    bArr2[i17 + 1] = (byte) (i22 >> 8);
                    i17 += 3;
                    bArr2[i23] = (byte) i22;
                    iM143761G = i21;
                }
                i16 = -8;
            }
            int i24 = bArr[iM143761G] & 255;
            int i25 = iArr[i24];
            if (i25 >= 0) {
                iM143761G++;
                i19 = (i19 << 6) | i25;
                int i26 = i18 + 6;
                if (i26 >= 0) {
                    bArr2[i17] = (byte) (i19 >>> i26);
                    i19 &= (i15 << i26) - 1;
                    i18 -= 2;
                    i17++;
                } else {
                    i18 = i26;
                }
            } else {
                if (i25 == -2) {
                    iM143761G = m143761G(bArr, iM143761G, i13, i18);
                    z11 = true;
                    break;
                }
                if (!this.f133536b) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Invalid symbol '");
                    sb2.append((char) i24);
                    sb2.append("'(");
                    String string = Integer.toString(i24, C36661c.m149711a(i14));
                    C35645f0.m144275o(string, "toString(...)");
                    sb2.append(string);
                    sb2.append(") at index ");
                    sb2.append(iM143761G);
                    throw new IllegalArgumentException(sb2.toString());
                }
                iM143761G++;
            }
            i16 = -8;
        }
    }

    /* renamed from: o */
    public final int m143775o(@NotNull CharSequence source, @NotNull byte[] destination, int i11, int i12, int i13) {
        byte[] bArrM143768f;
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(destination, "destination");
        if (source instanceof String) {
            String str = (String) source;
            m143771i(str.length(), i12, i13);
            String strSubstring = str.substring(i12, i13);
            C35645f0.m144275o(strSubstring, "substring(...)");
            Charset charset = C36665e.f136440g;
            C35645f0.m144274n(strSubstring, "null cannot be cast to non-null type java.lang.String");
            bArrM143768f = strSubstring.getBytes(charset);
            C35645f0.m144275o(bArrM143768f, "getBytes(...)");
        } else {
            bArrM143768f = m143768f(source, i12, i13);
        }
        return m143754r(this, bArrM143768f, destination, i11, 0, 0, 24, null);
    }

    /* renamed from: p */
    public final int m143776p(@NotNull byte[] source, @NotNull byte[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(destination, "destination");
        m143771i(source.length, i12, i13);
        m143769g(destination.length, i11, m143777s(source, i12, i13));
        return m143774n(source, destination, i11, i12, i13);
    }

    /* renamed from: s */
    public final int m143777s(@NotNull byte[] source, int i11, int i12) {
        C35645f0.m144276p(source, "source");
        int i13 = i12 - i11;
        if (i13 == 0) {
            return 0;
        }
        if (i13 == 1) {
            throw new IllegalArgumentException("Input should have at least 2 symbols for Base64 decoding, startIndex: " + i11 + ", endIndex: " + i12);
        }
        if (this.f133536b) {
            while (true) {
                if (i11 >= i12) {
                    break;
                }
                int i14 = C37658b.f138704b[source[i11] & 255];
                if (i14 < 0) {
                    if (i14 == -2) {
                        i13 -= i12 - i11;
                        break;
                    }
                    i13--;
                }
                i11++;
            }
        } else if (source[i12 - 1] == 61) {
            i13 = source[i12 + (-2)] == 61 ? i13 - 2 : i13 - 1;
        }
        return (int) ((i13 * 6) / 8);
    }

    @NotNull
    /* renamed from: t */
    public final String m143778t(@NotNull byte[] source, int i11, int i12) {
        C35645f0.m144276p(source, "source");
        return new String(m143758D(source, i11, i12), C36665e.f136440g);
    }

    /* renamed from: v */
    public final int m143779v(@NotNull byte[] source, @NotNull byte[] destination, int i11, int i12, int i13) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(destination, "destination");
        return m143780x(source, destination, i11, i12, i13);
    }

    /* renamed from: x */
    public final int m143780x(@NotNull byte[] source, @NotNull byte[] destination, int i11, int i12, int i13) {
        int i14 = i12;
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(destination, "destination");
        m143771i(source.length, i14, i13);
        m143769g(destination.length, i11, m143781y(i13 - i14));
        byte[] bArr = this.f133535a ? C37658b.f138705c : C37658b.f138703a;
        int i15 = this.f133536b ? this.f133539e : Integer.MAX_VALUE;
        int i16 = i11;
        while (i14 + 2 < i13) {
            int iMin = Math.min((i13 - i14) / 3, i15);
            for (int i17 = 0; i17 < iMin; i17++) {
                int i18 = source[i14] & 255;
                int i19 = i14 + 2;
                int i21 = source[i14 + 1] & 255;
                i14 += 3;
                int i22 = (i21 << 8) | (i18 << 16) | (source[i19] & 255);
                destination[i16] = bArr[i22 >>> 18];
                destination[i16 + 1] = bArr[(i22 >>> 12) & 63];
                int i23 = i16 + 3;
                destination[i16 + 2] = bArr[(i22 >>> 6) & 63];
                i16 += 4;
                destination[i23] = bArr[i22 & 63];
            }
            if (iMin == i15 && i14 != i13) {
                int i24 = i16 + 1;
                byte[] bArr2 = f133531n;
                destination[i16] = bArr2[0];
                i16 += 2;
                destination[i24] = bArr2[1];
            }
        }
        int i25 = i13 - i14;
        if (i25 == 1) {
            int i26 = i14 + 1;
            int i27 = (source[i14] & 255) << 4;
            destination[i16] = bArr[i27 >>> 6];
            int i28 = i16 + 2;
            destination[i16 + 1] = bArr[i27 & 63];
            if (m143764J()) {
                int i29 = i16 + 3;
                destination[i28] = f133528k;
                i16 += 4;
                destination[i29] = f133528k;
                i14 = i26;
            } else {
                i14 = i26;
                i16 = i28;
            }
        } else if (i25 == 2) {
            int i31 = i14 + 1;
            int i32 = source[i14] & 255;
            i14 += 2;
            int i33 = ((source[i31] & 255) << 2) | (i32 << 10);
            destination[i16] = bArr[i33 >>> 12];
            destination[i16 + 1] = bArr[(i33 >>> 6) & 63];
            int i34 = i16 + 3;
            destination[i16 + 2] = bArr[i33 & 63];
            if (m143764J()) {
                i16 += 4;
                destination[i34] = f133528k;
            } else {
                i16 = i34;
            }
        }
        if (i14 == i13) {
            return i16 - i11;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* renamed from: y */
    public final int m143781y(int i11) {
        int i12 = i11 / 3;
        int i13 = i11 % 3;
        int i14 = i12 * 4;
        if (i13 != 0) {
            i14 += m143764J() ? 4 : i13 + 1;
        }
        if (i14 < 0) {
            throw new IllegalArgumentException("Input is too big");
        }
        if (this.f133536b) {
            i14 += ((i14 - 1) / this.f133537c) * 2;
        }
        if (i14 >= 0) {
            return i14;
        }
        throw new IllegalArgumentException("Input is too big");
    }

    @NotNull
    /* renamed from: z */
    public final <A extends Appendable> A m143782z(@NotNull byte[] source, @NotNull A destination, int i11, int i12) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(destination, "destination");
        destination.append(new String(m143758D(source, i11, i12), C36665e.f136440g));
        return destination;
    }
}

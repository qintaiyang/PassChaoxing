package com.heytap.msp.push.encrypt;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import java.math.BigInteger;
import kotlin.p721io.encoding.Base64;
import org.apache.commons.codec.binary.StringUtils;

/* renamed from: com.heytap.msp.push.encrypt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27127a extends AbstractC27128b {

    /* renamed from: m */
    private static final int f102177m = 6;

    /* renamed from: n */
    private static final int f102178n = 3;

    /* renamed from: o */
    private static final int f102179o = 4;

    /* renamed from: s */
    private static final int f102183s = 63;

    /* renamed from: t */
    private final byte[] f102184t;

    /* renamed from: u */
    private final byte[] f102185u;

    /* renamed from: v */
    private final byte[] f102186v;

    /* renamed from: w */
    private final int f102187w;

    /* renamed from: x */
    private final int f102188x;

    /* renamed from: y */
    private int f102189y;

    /* renamed from: a */
    static final byte[] f102176a = {13, 10};

    /* renamed from: p */
    private static final byte[] f102180p = {65, 66, 67, 68, 69, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7836i0, InterfaceC3877j.a.f7838j0, 73, InterfaceC3877j.a.f7850p0, 75, 76, 77, 78, ASN1.TAG_ApplIdentifier, 80, ASN1.TAG_ApplPath, 82, 83, 84, 85, 86, 87, 88, 89, 90, ASN1.TAG_ApplTemplate, 98, ISO7816.SW1_63, 100, 101, 102, 103, 104, InterfaceC3877j.a.f7856s0, 106, 107, 108, InterfaceC3877j.a.f7858t0, 110, 111, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7866x0, InterfaceC3877j.a.f7868y0, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, InterfaceC3877j.a.f7824c0};

    /* renamed from: q */
    private static final byte[] f102181q = {65, 66, 67, 68, 69, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7836i0, InterfaceC3877j.a.f7838j0, 73, InterfaceC3877j.a.f7850p0, 75, 76, 77, 78, ASN1.TAG_ApplIdentifier, 80, ASN1.TAG_ApplPath, 82, 83, 84, 85, 86, 87, 88, 89, 90, ASN1.TAG_ApplTemplate, 98, ISO7816.SW1_63, 100, 101, 102, 103, 104, InterfaceC3877j.a.f7856s0, 106, 107, 108, InterfaceC3877j.a.f7858t0, 110, 111, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7866x0, InterfaceC3877j.a.f7868y0, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* renamed from: r */
    private static final byte[] f102182r = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.f133528k, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, CommPackage.ETB, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, ISO7816.INS_VERIFY_20, ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 35, ISO7816.INS_CHANGE_REF_DATA, 37, ISO7816.INS_DISABLE_VERIF_REQ, 39, 40, 41, 42, 43, ISO7816.INS_RESET_RETRY_CTR, 45, 46, InterfaceC3877j.a.f7824c0, 48, 49, 50, 51};

    public C27127a() {
        this(0);
    }

    /* renamed from: c */
    public static byte[] m109220c(byte[] bArr) {
        return m109214a(bArr, false);
    }

    /* renamed from: d */
    public static String m109221d(byte[] bArr) {
        return StringUtils.newStringUtf8(m109214a(bArr, false));
    }

    /* renamed from: e */
    public static byte[] m109222e(byte[] bArr) {
        return m109215a(bArr, false, true);
    }

    /* renamed from: f */
    public static String m109223f(byte[] bArr) {
        return StringUtils.newStringUtf8(m109215a(bArr, false, true));
    }

    /* renamed from: g */
    public static byte[] m109224g(byte[] bArr) {
        return m109214a(bArr, true);
    }

    @Override // com.heytap.msp.push.encrypt.AbstractC27128b
    /* renamed from: a */
    public void mo109227a(byte[] bArr, int i11, int i12) {
        if (this.f102200j) {
            return;
        }
        if (i12 >= 0) {
            int i13 = 0;
            while (i13 < i12) {
                m109234a(this.f102188x);
                int i14 = (this.f102202l + 1) % 3;
                this.f102202l = i14;
                int i15 = i11 + 1;
                int i16 = bArr[i11];
                if (i16 < 0) {
                    i16 += 256;
                }
                int i17 = (this.f102189y << 8) + i16;
                this.f102189y = i17;
                if (i14 == 0) {
                    byte[] bArr2 = this.f102198h;
                    int i18 = this.f102199i;
                    int i19 = i18 + 1;
                    this.f102199i = i19;
                    byte[] bArr3 = this.f102184t;
                    bArr2[i18] = bArr3[(i17 >> 18) & 63];
                    int i21 = i18 + 2;
                    this.f102199i = i21;
                    bArr2[i19] = bArr3[(i17 >> 12) & 63];
                    int i22 = i18 + 3;
                    this.f102199i = i22;
                    bArr2[i21] = bArr3[(i17 >> 6) & 63];
                    int i23 = i18 + 4;
                    this.f102199i = i23;
                    bArr2[i22] = bArr3[i17 & 63];
                    int i24 = this.f102201k + 4;
                    this.f102201k = i24;
                    int i25 = this.f102197g;
                    if (i25 > 0 && i25 <= i24) {
                        byte[] bArr4 = this.f102186v;
                        System.arraycopy(bArr4, 0, bArr2, i23, bArr4.length);
                        this.f102199i += this.f102186v.length;
                        this.f102201k = 0;
                    }
                }
                i13++;
                i11 = i15;
            }
            return;
        }
        this.f102200j = true;
        if (this.f102202l == 0 && this.f102197g == 0) {
            return;
        }
        m109234a(this.f102188x);
        int i26 = this.f102199i;
        int i27 = this.f102202l;
        if (i27 == 1) {
            byte[] bArr5 = this.f102198h;
            int i28 = i26 + 1;
            this.f102199i = i28;
            byte[] bArr6 = this.f102184t;
            int i29 = this.f102189y;
            bArr5[i26] = bArr6[(i29 >> 2) & 63];
            int i31 = i26 + 2;
            this.f102199i = i31;
            bArr5[i28] = bArr6[(i29 << 4) & 63];
            if (bArr6 == f102180p) {
                int i32 = i26 + 3;
                this.f102199i = i32;
                bArr5[i31] = Base64.f133528k;
                this.f102199i = i26 + 4;
                bArr5[i32] = Base64.f133528k;
            }
        } else if (i27 == 2) {
            byte[] bArr7 = this.f102198h;
            int i33 = i26 + 1;
            this.f102199i = i33;
            byte[] bArr8 = this.f102184t;
            int i34 = this.f102189y;
            bArr7[i26] = bArr8[(i34 >> 10) & 63];
            int i35 = i26 + 2;
            this.f102199i = i35;
            bArr7[i33] = bArr8[(i34 >> 4) & 63];
            int i36 = i26 + 3;
            this.f102199i = i36;
            bArr7[i35] = bArr8[(i34 << 2) & 63];
            if (bArr8 == f102180p) {
                this.f102199i = i26 + 4;
                bArr7[i36] = Base64.f133528k;
            }
        }
        int i37 = this.f102201k;
        int i38 = this.f102199i;
        int i39 = i37 + (i38 - i26);
        this.f102201k = i39;
        if (this.f102197g <= 0 || i39 <= 0) {
            return;
        }
        byte[] bArr9 = this.f102186v;
        System.arraycopy(bArr9, 0, this.f102198h, i38, bArr9.length);
        this.f102199i += this.f102186v.length;
    }

    @Override // com.heytap.msp.push.encrypt.AbstractC27128b
    /* renamed from: b */
    public void mo109229b(byte[] bArr, int i11, int i12) {
        byte b11;
        if (this.f102200j) {
            return;
        }
        if (i12 < 0) {
            this.f102200j = true;
        }
        int i13 = 0;
        while (true) {
            if (i13 >= i12) {
                break;
            }
            m109234a(this.f102187w);
            int i14 = i11 + 1;
            byte b12 = bArr[i11];
            if (b12 == 61) {
                this.f102200j = true;
                break;
            }
            if (b12 >= 0) {
                byte[] bArr2 = f102182r;
                if (b12 < bArr2.length && (b11 = bArr2[b12]) >= 0) {
                    int i15 = (this.f102202l + 1) % 4;
                    this.f102202l = i15;
                    int i16 = (this.f102189y << 6) + b11;
                    this.f102189y = i16;
                    if (i15 == 0) {
                        byte[] bArr3 = this.f102198h;
                        int i17 = this.f102199i;
                        int i18 = i17 + 1;
                        this.f102199i = i18;
                        bArr3[i17] = (byte) ((i16 >> 16) & 255);
                        int i19 = i17 + 2;
                        this.f102199i = i19;
                        bArr3[i18] = (byte) ((i16 >> 8) & 255);
                        this.f102199i = i17 + 3;
                        bArr3[i19] = (byte) (i16 & 255);
                    }
                }
            }
            i13++;
            i11 = i14;
        }
        if (!this.f102200j || this.f102202l == 0) {
            return;
        }
        m109234a(this.f102187w);
        int i21 = this.f102202l;
        if (i21 == 2) {
            int i22 = this.f102189y >> 4;
            this.f102189y = i22;
            byte[] bArr4 = this.f102198h;
            int i23 = this.f102199i;
            this.f102199i = i23 + 1;
            bArr4[i23] = (byte) (i22 & 255);
            return;
        }
        if (i21 != 3) {
            return;
        }
        int i24 = this.f102189y;
        int i25 = i24 >> 2;
        this.f102189y = i25;
        byte[] bArr5 = this.f102198h;
        int i26 = this.f102199i;
        int i27 = i26 + 1;
        this.f102199i = i27;
        bArr5[i26] = (byte) ((i24 >> 10) & 255);
        this.f102199i = i26 + 2;
        bArr5[i27] = (byte) (i25 & 255);
    }

    public C27127a(int i11) {
        this(i11, f102176a);
    }

    /* renamed from: h */
    public static byte[] m109225h(byte[] bArr) {
        return new C27127a().decode(bArr);
    }

    /* renamed from: i */
    public static BigInteger m109226i(byte[] bArr) {
        return new BigInteger(1, m109225h(bArr));
    }

    /* renamed from: a */
    public boolean m109228a() {
        return this.f102184t == f102181q;
    }

    @Override // com.heytap.msp.push.encrypt.AbstractC27128b
    /* renamed from: b */
    public boolean mo109230b(byte b11) {
        if (b11 < 0) {
            return false;
        }
        byte[] bArr = this.f102185u;
        return b11 < bArr.length && bArr[b11] != -1;
    }

    public C27127a(int i11, byte[] bArr) {
        this(i11, bArr, false);
    }

    /* renamed from: a */
    public static boolean m109210a(byte b11) {
        if (b11 == 61) {
            return true;
        }
        if (b11 < 0) {
            return false;
        }
        byte[] bArr = f102182r;
        return b11 < bArr.length && bArr[b11] != -1;
    }

    /* renamed from: b */
    public static boolean m109217b(byte[] bArr) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (!m109210a(bArr[i11]) && !AbstractC27128b.m109232c(bArr[i11])) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C27127a(int i11, byte[] bArr, boolean z11) {
        super(3, 4, i11, bArr == null ? 0 : bArr.length);
        this.f102185u = f102182r;
        if (bArr == null) {
            this.f102188x = 4;
            this.f102186v = null;
        } else {
            if (m109244l(bArr)) {
                throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + StringUtils.newStringUtf8(bArr) + "]");
            }
            if (i11 > 0) {
                this.f102188x = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.f102186v = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
        this.f102187w = this.f102188x - 1;
        this.f102184t = z11 ? f102181q : f102180p;
    }

    /* renamed from: a */
    public static boolean m109211a(String str) {
        return m109217b(StringUtils.getBytesUtf8(str));
    }

    /* renamed from: b */
    public static byte[] m109218b(String str) {
        return new C27127a().m109239c(str);
    }

    public C27127a(boolean z11) {
        this(76, f102176a, z11);
    }

    /* renamed from: a */
    public static boolean m109212a(byte[] bArr) {
        return m109217b(bArr);
    }

    /* renamed from: b */
    public static byte[] m109219b(BigInteger bigInteger) {
        int iBitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i11 = 1;
        if (bigInteger.bitLength() % 8 != 0 && (bigInteger.bitLength() / 8) + 1 == iBitLength / 8) {
            return byteArray;
        }
        int length = byteArray.length;
        if (bigInteger.bitLength() % 8 == 0) {
            length--;
        } else {
            i11 = 0;
        }
        int i12 = iBitLength / 8;
        int i13 = i12 - length;
        byte[] bArr = new byte[i12];
        System.arraycopy(byteArray, i11, bArr, i13, length);
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m109213a(BigInteger bigInteger) {
        if (bigInteger != null) {
            return m109214a(m109219b(bigInteger), false);
        }
        throw new NullPointerException("encodeInteger called with null parameter");
    }

    /* renamed from: a */
    public static byte[] m109214a(byte[] bArr, boolean z11) {
        return m109215a(bArr, z11, false);
    }

    /* renamed from: a */
    public static byte[] m109215a(byte[] bArr, boolean z11, boolean z12) {
        return m109216a(bArr, z11, z12, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static byte[] m109216a(byte[] bArr, boolean z11, boolean z12, int i11) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        C27127a c27127a = z11 ? new C27127a(z12) : new C27127a(0, f102176a, z12);
        long jM109245m = c27127a.m109245m(bArr);
        if (jM109245m <= i11) {
            return c27127a.encode(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + jM109245m + ") than the specified maximum size of " + i11);
    }
}

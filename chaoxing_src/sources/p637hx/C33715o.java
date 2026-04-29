package p637hx;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.google.zxing.DecodeHintType;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hx.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33715o {

    /* renamed from: c */
    public static final Charset f129067c;

    /* renamed from: d */
    public static final Charset f129068d;

    /* renamed from: e */
    public static final boolean f129069e;

    /* renamed from: g */
    public static final String f129071g = "GB2312";

    /* renamed from: a */
    public static final Charset f129065a = Charset.defaultCharset();

    /* renamed from: f */
    public static final String f129070f = "SJIS";

    /* renamed from: b */
    public static final Charset f129066b = Charset.forName(f129070f);

    /* JADX WARN: Removed duplicated region for block: B:84:0x00da A[PHI: r19
  0x00da: PHI (r19v6 boolean) = (r19v5 boolean), (r19v5 boolean), (r19v5 boolean), (r19v7 boolean), (r19v7 boolean), (r19v7 boolean) binds: [B:86:0x00e0, B:88:0x00e4, B:90:0x00e8, B:78:0x00ce, B:79:0x00d0, B:81:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Charset m136554a(byte[] bArr, Map<DecodeHintType, ?> map) {
        boolean z11;
        boolean z12;
        boolean z13;
        byte b11;
        byte[] bArr2 = bArr;
        if (map != null) {
            DecodeHintType decodeHintType = DecodeHintType.CHARACTER_SET;
            if (map.containsKey(decodeHintType)) {
                return Charset.forName(map.get(decodeHintType).toString());
            }
        }
        boolean z14 = true;
        int i11 = 0;
        if (bArr2.length > 2 && (((b11 = bArr2[0]) == -2 && bArr2[1] == -1) || (b11 == -1 && bArr2[1] == -2))) {
            return StandardCharsets.UTF_16;
        }
        int length = bArr2.length;
        boolean z15 = bArr2.length > 3 && bArr2[0] == -17 && bArr2[1] == -69 && bArr2[2] == -65;
        int i12 = 0;
        boolean z16 = true;
        boolean z17 = true;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i13 < length && (z14 || z16 || z17)) {
            byte b12 = bArr2[i13];
            int i24 = b12 & 255;
            if (z17) {
                if (i14 <= 0) {
                    z11 = z14;
                    if ((b12 & 128) != 0) {
                        if ((b12 & InterfaceC3877j.a.f7832g0) != 0) {
                            int i25 = i14 + 1;
                            if ((b12 & ISO7816.INS_VERIFY_20) == 0) {
                                i16++;
                            } else {
                                i25 = i14 + 2;
                                if ((b12 & 16) == 0) {
                                    i17++;
                                } else {
                                    i14 += 3;
                                    if ((b12 & 8) == 0) {
                                        i18++;
                                    }
                                }
                            }
                            i14 = i25;
                        }
                    }
                } else if ((b12 & 128) == 0) {
                    z11 = z14;
                } else {
                    i14--;
                    z11 = z14;
                }
                z17 = false;
            } else {
                z11 = z14;
            }
            if (!z11) {
                z12 = z11;
            } else if (i24 <= 127 || i24 >= 160) {
                if (i24 > 159 && (i24 < 192 || i24 == 215 || i24 == 247)) {
                    i21++;
                }
                z12 = z11;
            } else {
                z12 = false;
            }
            if (!z16) {
                z13 = z12;
            } else if (i15 > 0) {
                z13 = z12;
                if (i24 < 64 || i24 == 127 || i24 > 252) {
                    z16 = false;
                } else {
                    i15--;
                }
            } else {
                z13 = z12;
                if (i24 != 128 && i24 != 160 && i24 <= 239) {
                    if (i24 <= 160 || i24 >= 224) {
                        if (i24 > 127) {
                            i15++;
                            int i26 = i22 + 1;
                            if (i26 > i11) {
                                i11 = i26;
                                i22 = i11;
                            } else {
                                i22 = i26;
                            }
                        } else {
                            i22 = 0;
                        }
                        i23 = 0;
                    } else {
                        i12++;
                        int i27 = i23 + 1;
                        if (i27 > i19) {
                            i19 = i27;
                            i23 = i19;
                        } else {
                            i23 = i27;
                        }
                        i22 = 0;
                    }
                }
            }
            i13++;
            bArr2 = bArr;
            z14 = z13;
        }
        boolean z18 = z14;
        if (z17 && i14 > 0) {
            z17 = false;
        }
        if (z16 && i15 > 0) {
            z16 = false;
        }
        return (!z17 || (!z15 && (i16 + i17) + i18 <= 0)) ? (!z16 || (!f129069e && i19 < 3 && i11 < 3)) ? (z18 && z16) ? (!(i19 == 2 && i12 == 2) && i21 * 10 < length) ? StandardCharsets.ISO_8859_1 : f129066b : z18 ? StandardCharsets.ISO_8859_1 : z16 ? f129066b : z17 ? StandardCharsets.UTF_8 : f129065a : f129066b : StandardCharsets.UTF_8;
    }

    static {
        Charset charsetForName;
        boolean z11;
        try {
            charsetForName = Charset.forName(f129071g);
        } catch (UnsupportedCharsetException unused) {
            charsetForName = null;
        }
        f129067c = charsetForName;
        Charset charsetForName2 = Charset.forName("EUC_JP");
        f129068d = charsetForName2;
        Charset charset = f129066b;
        Charset charset2 = f129065a;
        if (!charset.equals(charset2) && !charsetForName2.equals(charset2)) {
            z11 = false;
        } else {
            z11 = true;
        }
        f129069e = z11;
    }

    /* renamed from: b */
    public static String m136555b(byte[] bArr, Map<DecodeHintType, ?> map) {
        Charset charsetM136554a = m136554a(bArr, map);
        if (charsetM136554a.equals(f129066b)) {
            return f129070f;
        }
        if (charsetM136554a.equals(StandardCharsets.UTF_8)) {
            return "UTF8";
        }
        if (charsetM136554a.equals(StandardCharsets.ISO_8859_1)) {
            return "ISO8859_1";
        }
        return charsetM136554a.name();
    }
}

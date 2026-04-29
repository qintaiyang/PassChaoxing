package com.google.zxing.aztec.decoder;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.android.arouter.utils.C3734b;
import com.baidu.speech.utils.cuid.util.DeviceId;
import com.chaoxing.mobile.login.C16774n;
import com.fanzhou.document.SpeechInfo;
import com.fanzhou.scholarship.p293ui.C26024o;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.umeng.analytics.pro.C30777bt;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.image.C34306j;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p054c0.C3046g;
import p528dx.C32663a;
import p637hx.C33702b;
import p637hx.C33704d;
import p698jx.C35226a;
import p698jx.C35228c;
import p774n2.C37850f;
import p794nx.C38027b;
import p929rq.C39598f;
import p996uq.C40559g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class Decoder {

    /* renamed from: b */
    public static final String[] f101499b = {"CTRL_PS", " ", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, NBSSpanMetricUnit.Byte, "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", DeviceId.CUIDInfo.I_FIXED, "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c */
    public static final String[] f101500c = {"CTRL_PS", " ", "a", "b", "c", "d", "e", C39598f.f143720f, C40559g.f147957g, "h", "i", "j", "k", NotifyType.LIGHTS, NBSSpanMetricUnit.Minute, C16774n.f59671j, C26024o.f99856g, "p", "q", "r", "s", "t", C30777bt.f117964aN, "v", SpeechInfo.WORD, "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: d */
    public static final String[] f101501d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", C3046g.f3414d, "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", Constants.WAVE_SEPARATOR, "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: e */
    public static final String[] f101502e = {"FLG(n)", C3046g.f3414d, "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", C34306j.f129810a, "&", "'", "(", ")", "*", "+", ",", Constants.ACCEPT_TIME_SEPARATOR_SERVER, C3734b.f7400h, "/", Constants.COLON_SEPARATOR, ";", "<", "=", ">", "?", "[", "]", "{", C37850f.f139769d, "CTRL_UL"};

    /* renamed from: f */
    public static final String[] f101503f = {"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", C3734b.f7400h, "CTRL_UL", "CTRL_US"};

    /* renamed from: g */
    public static final Charset f101504g = StandardCharsets.ISO_8859_1;

    /* renamed from: a */
    public C32663a f101505a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Table {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.aztec.decoder.Decoder$b */
    public static final class C26952b {

        /* renamed from: a */
        public final boolean[] f101507a;

        /* renamed from: b */
        public final int f101508b;

        public C26952b(boolean[] zArr, int i11) {
            this.f101507a = zArr;
            this.f101508b = i11;
        }
    }

    /* renamed from: a */
    public static byte[] m108388a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = m108393i(zArr, i11 * 8);
        }
        return bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b8, code lost:
    
        throw com.google.zxing.FormatException.getFormatInstance();
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m108390f(boolean[] zArr) throws FormatException {
        int length = zArr.length;
        Table table = Table.UPPER;
        StringBuilder sb2 = new StringBuilder((zArr.length - 5) / 4);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Charset charset = f101504g;
        int i11 = 0;
        Table tableM108391g = table;
        loop0: while (i11 < length) {
            if (table != Table.BINARY) {
                int i12 = table == Table.DIGIT ? 4 : 5;
                if (length - i11 >= i12) {
                    int iM108394j = m108394j(zArr, i11, i12);
                    i11 += i12;
                    String strM108389e = m108389e(table, iM108394j);
                    if ("FLG(n)".equals(strM108389e)) {
                        if (length - i11 >= 3) {
                            int iM108394j2 = m108394j(zArr, i11, 3);
                            i11 += 3;
                            try {
                                sb2.append(byteArrayOutputStream.toString(charset.name()));
                                byteArrayOutputStream.reset();
                                if (iM108394j2 == 0) {
                                    sb2.append(C38027b.f140453o);
                                } else {
                                    if (iM108394j2 == 7) {
                                        throw FormatException.getFormatInstance();
                                    }
                                    if (length - i11 >= iM108394j2 * 4) {
                                        int i13 = 0;
                                        while (true) {
                                            int i14 = iM108394j2 - 1;
                                            if (iM108394j2 > 0) {
                                                int iM108394j3 = m108394j(zArr, i11, 4);
                                                i11 += 4;
                                                if (iM108394j3 < 2 || iM108394j3 > 11) {
                                                    break loop0;
                                                }
                                                i13 = (i13 * 10) + (iM108394j3 - 2);
                                                iM108394j2 = i14;
                                            } else {
                                                CharacterSetECI characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(i13);
                                                if (characterSetECIByValue == null) {
                                                    throw FormatException.getFormatInstance();
                                                }
                                                charset = characterSetECIByValue.getCharset();
                                            }
                                        }
                                    }
                                }
                            } catch (UnsupportedEncodingException e11) {
                                throw new IllegalStateException(e11);
                            }
                        }
                    } else if (strM108389e.startsWith("CTRL_")) {
                        tableM108391g = m108391g(strM108389e.charAt(5));
                        if (strM108389e.charAt(6) != 'L') {
                            tableM108391g = table;
                            table = tableM108391g;
                        }
                    } else {
                        byte[] bytes = strM108389e.getBytes(StandardCharsets.US_ASCII);
                        byteArrayOutputStream.write(bytes, 0, bytes.length);
                    }
                    table = tableM108391g;
                }
            } else if (length - i11 >= 5) {
                int iM108394j4 = m108394j(zArr, i11, 5);
                int i15 = i11 + 5;
                if (iM108394j4 == 0) {
                    if (length - i15 >= 11) {
                        iM108394j4 = m108394j(zArr, i15, 11) + 31;
                        i15 = i11 + 16;
                    }
                }
                int i16 = 0;
                while (true) {
                    if (i16 >= iM108394j4) {
                        i11 = i15;
                        break;
                    }
                    if (length - i15 < 8) {
                        i11 = length;
                        break;
                    }
                    byteArrayOutputStream.write((byte) m108394j(zArr, i15, 8));
                    i15 += 8;
                    i16++;
                }
                table = tableM108391g;
            }
        }
        try {
            sb2.append(byteArrayOutputStream.toString(charset.name()));
            return sb2.toString();
        } catch (UnsupportedEncodingException e12) {
            throw new IllegalStateException(e12);
        }
    }

    /* renamed from: i */
    public static byte m108393i(boolean[] zArr, int i11) {
        int length = zArr.length - i11;
        return (byte) (length >= 8 ? m108394j(zArr, i11, 8) : m108394j(zArr, i11, length) << (8 - length));
    }

    /* renamed from: j */
    public static int m108394j(boolean[] zArr, int i11, int i12) {
        int i13 = 0;
        for (int i14 = i11; i14 < i11 + i12; i14++) {
            i13 <<= 1;
            if (zArr[i14]) {
                i13 |= 1;
            }
        }
        return i13;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.aztec.decoder.Decoder$a */
    public static /* synthetic */ class C26951a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101506a;

        static {
            int[] iArr = new int[Table.values().length];
            f101506a = iArr;
            try {
                iArr[Table.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101506a[Table.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101506a[Table.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101506a[Table.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f101506a[Table.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: e */
    public static String m108389e(Table table, int i11) {
        int i12 = C26951a.f101506a[table.ordinal()];
        if (i12 == 1) {
            return f101499b[i11];
        }
        if (i12 == 2) {
            return f101500c[i11];
        }
        if (i12 == 3) {
            return f101501d[i11];
        }
        if (i12 == 4) {
            return f101502e[i11];
        }
        if (i12 == 5) {
            return f101503f[i11];
        }
        throw new IllegalStateException("Bad table");
    }

    /* renamed from: g */
    public static Table m108391g(char c11) {
        return c11 != 'B' ? c11 != 'D' ? c11 != 'P' ? c11 != 'L' ? c11 != 'M' ? Table.UPPER : Table.MIXED : Table.LOWER : Table.PUNCT : Table.DIGIT : Table.BINARY;
    }

    /* renamed from: k */
    public static int m108395k(int i11, boolean z11) {
        return ((z11 ? 88 : 112) + (i11 * 16)) * i11;
    }

    /* renamed from: b */
    public final C26952b m108396b(boolean[] zArr) throws FormatException {
        int i11;
        C35226a c35226a;
        if (this.f101505a.m132819d() <= 2) {
            c35226a = C35226a.f133066j;
            i11 = 6;
        } else {
            i11 = 8;
            if (this.f101505a.m132819d() <= 8) {
                c35226a = C35226a.f133070n;
            } else if (this.f101505a.m132819d() <= 22) {
                c35226a = C35226a.f133065i;
                i11 = 10;
            } else {
                c35226a = C35226a.f133064h;
                i11 = 12;
            }
        }
        int iM132818c = this.f101505a.m132818c();
        int length = zArr.length / i11;
        if (length < iM132818c) {
            throw FormatException.getFormatInstance();
        }
        int length2 = zArr.length % i11;
        int[] iArr = new int[length];
        int i12 = 0;
        while (i12 < length) {
            iArr[i12] = m108394j(zArr, length2, i11);
            i12++;
            length2 += i11;
        }
        try {
            C35228c c35228c = new C35228c(c35226a);
            int i13 = length - iM132818c;
            c35228c.m140179a(iArr, i13);
            int i14 = 1 << i11;
            int i15 = i14 - 1;
            int i16 = 0;
            for (int i17 = 0; i17 < iM132818c; i17++) {
                int i18 = iArr[i17];
                if (i18 == 0 || i18 == i15) {
                    throw FormatException.getFormatInstance();
                }
                if (i18 == 1 || i18 == i14 - 2) {
                    i16++;
                }
            }
            boolean[] zArr2 = new boolean[(iM132818c * i11) - i16];
            int i19 = 0;
            for (int i21 = 0; i21 < iM132818c; i21++) {
                int i22 = iArr[i21];
                if (i22 == 1 || i22 == i14 - 2) {
                    Arrays.fill(zArr2, i19, (i19 + i11) - 1, i22 > 1);
                    i19 += i11 - 1;
                } else {
                    int i23 = i11 - 1;
                    while (i23 >= 0) {
                        int i24 = i19 + 1;
                        zArr2[i19] = (i22 & (1 << i23)) != 0;
                        i23--;
                        i19 = i24;
                    }
                }
            }
            return new C26952b(zArr2, (i13 * 100) / length);
        } catch (ReedSolomonException e11) {
            throw FormatException.getFormatInstance(e11);
        }
    }

    /* renamed from: c */
    public C33704d m108397c(C32663a c32663a) throws FormatException {
        this.f101505a = c32663a;
        C26952b c26952bM108396b = m108396b(m108398d(c32663a.m136506a()));
        C33704d c33704d = new C33704d(m108388a(c26952bM108396b.f101507a), m108390f(c26952bM108396b.f101507a), null, String.format("%d%%", Integer.valueOf(c26952bM108396b.f101508b)));
        c33704d.m136502o(c26952bM108396b.f101507a.length);
        return c33704d;
    }

    /* renamed from: d */
    public final boolean[] m108398d(C33702b c33702b) {
        boolean zM132820e = this.f101505a.m132820e();
        int iM132819d = this.f101505a.m132819d();
        int i11 = (zM132820e ? 11 : 14) + (iM132819d * 4);
        int[] iArr = new int[i11];
        boolean[] zArr = new boolean[m108395k(iM132819d, zM132820e)];
        int i12 = 2;
        if (zM132820e) {
            for (int i13 = 0; i13 < i11; i13++) {
                iArr[i13] = i13;
            }
        } else {
            int i14 = i11 / 2;
            int i15 = ((i11 + 1) + (((i14 - 1) / 15) * 2)) / 2;
            for (int i16 = 0; i16 < i14; i16++) {
                iArr[(i14 - i16) - 1] = (i15 - r12) - 1;
                iArr[i14 + i16] = (i16 / 15) + i16 + i15 + 1;
            }
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < iM132819d) {
            int i19 = ((iM132819d - i17) * 4) + (zM132820e ? 9 : 12);
            int i21 = i17 * 2;
            int i22 = (i11 - 1) - i21;
            int i23 = 0;
            while (i23 < i19) {
                int i24 = i23 * 2;
                int i25 = 0;
                while (i25 < i12) {
                    int i26 = i21 + i25;
                    int i27 = i21 + i23;
                    zArr[i18 + i24 + i25] = c33702b.m136467f(iArr[i26], iArr[i27]);
                    int i28 = i22 - i25;
                    zArr[(i19 * 2) + i18 + i24 + i25] = c33702b.m136467f(iArr[i27], iArr[i28]);
                    int i29 = iArr[i28];
                    int i31 = i22 - i23;
                    zArr[(i19 * 4) + i18 + i24 + i25] = c33702b.m136467f(i29, iArr[i31]);
                    zArr[(i19 * 6) + i18 + i24 + i25] = c33702b.m136467f(iArr[i31], iArr[i26]);
                    i25++;
                    i12 = 2;
                }
                i23++;
                i12 = 2;
            }
            i18 += i19 * 8;
            i17++;
            i12 = 2;
        }
        return zArr;
    }

    /* renamed from: h */
    public static String m108392h(boolean[] zArr) throws FormatException {
        return m108390f(zArr);
    }
}

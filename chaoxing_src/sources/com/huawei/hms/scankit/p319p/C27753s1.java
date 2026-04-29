package com.huawei.hms.scankit.p319p;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.android.arouter.utils.C3734b;
import com.baidu.speech.utils.cuid.util.DeviceId;
import com.chaoxing.mobile.login.C16774n;
import com.fanzhou.document.SpeechInfo;
import com.fanzhou.scholarship.p293ui.C26024o;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.umeng.analytics.pro.C30777bt;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.image.C34306j;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Map;
import p054c0.C3046g;
import p774n2.C37850f;
import p929rq.C39598f;
import p996uq.C40559g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.s1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27753s1 {

    /* renamed from: b */
    private static final String[] f104668b = {"CTRL_PS", " ", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, NBSSpanMetricUnit.Byte, "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "I", "J", "K", "L", "M", "N", DeviceId.CUIDInfo.I_FIXED, "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c */
    private static final String[] f104669c = {"CTRL_PS", " ", "a", "b", "c", "d", "e", C39598f.f143720f, C40559g.f147957g, "h", "i", "j", "k", NotifyType.LIGHTS, NBSSpanMetricUnit.Minute, C16774n.f59671j, C26024o.f99856g, "p", "q", "r", "s", "t", C30777bt.f117964aN, "v", SpeechInfo.WORD, "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: d */
    private static final String[] f104670d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", C3046g.f3414d, "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", Constants.WAVE_SEPARATOR, "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: e */
    private static final String[] f104671e = {"", C3046g.f3414d, "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", C34306j.f129810a, "&", "'", "(", ")", "*", "+", ",", Constants.ACCEPT_TIME_SEPARATOR_SERVER, C3734b.f7400h, "/", Constants.COLON_SEPARATOR, ";", "<", "=", ">", "?", "[", "]", "{", C37850f.f139769d, "CTRL_UL"};

    /* renamed from: f */
    private static final String[] f104672f = {"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", C3734b.f7400h, "CTRL_UL", "CTRL_US"};

    /* renamed from: a */
    private C27633g f104673a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.s1$b */
    public enum b {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* renamed from: a */
    private static int m111989a(int i11, boolean z11) {
        return ((z11 ? 88 : 112) + (i11 * 16)) * i11;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.s1$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f104674a;

        static {
            int[] iArr = new int[b.values().length];
            f104674a = iArr;
            try {
                iArr[b.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f104674a[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f104674a[b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f104674a[b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f104674a[b.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: b */
    private boolean[] m111998b(boolean[] zArr) throws C27573a {
        int i11;
        C27717o3 c27717o3;
        C27633g c27633g = this.f104673a;
        if (c27633g == null) {
            throw C27573a.m110993a();
        }
        if (c27633g.m111342f() <= 2) {
            c27717o3 = C27717o3.f104547j;
            i11 = 6;
        } else {
            i11 = 8;
            if (this.f104673a.m111342f() <= 8) {
                c27717o3 = C27717o3.f104551n;
            } else if (this.f104673a.m111342f() <= 22) {
                c27717o3 = C27717o3.f104546i;
                i11 = 10;
            } else {
                c27717o3 = C27717o3.f104545h;
                i11 = 12;
            }
        }
        int iM111341e = this.f104673a.m111341e();
        int length = zArr.length / i11;
        if (length < iM111341e) {
            throw C27573a.m110993a();
        }
        int length2 = zArr.length % i11;
        int[] iArr = new int[length];
        int i12 = 0;
        while (i12 < length) {
            iArr[i12] = m111990a(zArr, length2, i11);
            i12++;
            length2 += i11;
        }
        try {
            new C27730p6(c27717o3).m111856a(iArr, length - iM111341e);
            return m111996a(iM111341e, i11, iArr);
        } catch (C27573a e11) {
            throw C27573a.m110994a(e11.getMessage());
        }
    }

    /* renamed from: a */
    public C27789w1 m111999a(C27633g c27633g, Map<EnumC27685l1, ?> map) throws C27573a {
        this.f104673a = c27633g;
        boolean[] zArrM111998b = m111998b(m111997a(c27633g.m111539a()));
        C27789w1 c27789w1 = new C27789w1(m111995a(zArrM111998b), m111993a(zArrM111998b, map), null, null);
        c27789w1.m112198a(zArrM111998b.length);
        return c27789w1;
    }

    /* renamed from: a */
    private static String m111993a(boolean[] zArr, Map<EnumC27685l1, ?> map) throws C27573a {
        b bVar = b.UPPER;
        StringBuilder sbM111994a = m111994a(zArr, bVar, bVar);
        int length = sbM111994a.length();
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = (byte) sbM111994a.charAt(i11);
        }
        try {
            return new String(bArr, C27601c7.m111186a(bArr, map));
        } catch (UnsupportedEncodingException unused) {
            throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    private static StringBuilder m111994a(boolean[] zArr, b bVar, b bVar2) {
        int length = zArr.length;
        StringBuilder sb2 = new StringBuilder(20);
        int i11 = 0;
        while (i11 < length) {
            if (bVar2 != b.BINARY) {
                int i12 = bVar2 == b.DIGIT ? 4 : 5;
                if (length - i11 < i12) {
                    break;
                }
                int iM111990a = m111990a(zArr, i11, i12);
                i11 += i12;
                String strM111992a = m111992a(bVar2, iM111990a);
                if (strM111992a.startsWith("CTRL_")) {
                    bVar = m111991a(strM111992a.charAt(5));
                    if (strM111992a.charAt(6) != 'L') {
                        b bVar3 = bVar2;
                        bVar2 = bVar;
                        bVar = bVar3;
                    }
                } else {
                    sb2.append(strM111992a);
                }
                bVar2 = bVar;
            } else {
                if (length - i11 < 5) {
                    break;
                }
                int iM111990a2 = m111990a(zArr, i11, 5);
                int i13 = i11 + 5;
                if (iM111990a2 == 0) {
                    if (length - i13 < 11) {
                        break;
                    }
                    iM111990a2 = m111990a(zArr, i13, 11) + 31;
                    i13 = i11 + 16;
                }
                int i14 = 0;
                while (true) {
                    if (i14 >= iM111990a2) {
                        i11 = i13;
                        break;
                    }
                    if (length - i13 < 8) {
                        i11 = length;
                        break;
                    }
                    sb2.append((char) m111990a(zArr, i13, 8));
                    i13 += 8;
                    i14++;
                }
                bVar2 = bVar;
            }
        }
        return sb2;
    }

    /* renamed from: a */
    private static b m111991a(char c11) {
        if (c11 == 'B') {
            return b.BINARY;
        }
        if (c11 == 'D') {
            return b.DIGIT;
        }
        if (c11 == 'P') {
            return b.PUNCT;
        }
        if (c11 == 'L') {
            return b.LOWER;
        }
        if (c11 != 'M') {
            return b.UPPER;
        }
        return b.MIXED;
    }

    /* renamed from: a */
    private static String m111992a(b bVar, int i11) {
        int i12 = a.f104674a[bVar.ordinal()];
        if (i12 == 1) {
            return f104668b[i11];
        }
        if (i12 == 2) {
            return f104669c[i11];
        }
        if (i12 == 3) {
            return f104670d[i11];
        }
        if (i12 == 4) {
            return f104671e[i11];
        }
        if (i12 == 5) {
            return f104672f[i11];
        }
        throw new IllegalStateException("Bad table");
    }

    /* renamed from: a */
    private boolean[] m111996a(int i11, int i12, int[] iArr) throws C27573a {
        int i13 = 1 << i12;
        int i14 = i13 - 1;
        int i15 = 0;
        for (int i16 = 0; i16 < i11; i16++) {
            int i17 = iArr[i16];
            if (i17 == 0 || i17 == i14) {
                throw C27573a.m110993a();
            }
            if (i17 == 1 || i17 == i13 - 2) {
                i15++;
            }
        }
        boolean[] zArr = new boolean[(i11 * i12) - i15];
        int i18 = 0;
        for (int i19 = 0; i19 < i11; i19++) {
            int i21 = iArr[i19];
            if (i21 == 1 || i21 == i13 - 2) {
                Arrays.fill(zArr, i18, (i18 + i12) - 1, i21 > 1);
                i18 += i12 - 1;
            } else {
                int i22 = i12 - 1;
                while (i22 >= 0) {
                    int i23 = i18 + 1;
                    zArr[i18] = ((1 << i22) & i21) != 0;
                    i22--;
                    i18 = i23;
                }
            }
        }
        return zArr;
    }

    /* renamed from: a */
    private boolean[] m111997a(C27751s c27751s) {
        C27633g c27633g = this.f104673a;
        boolean z11 = c27633g != null && c27633g.m111343g();
        C27633g c27633g2 = this.f104673a;
        int iM111342f = c27633g2 != null ? c27633g2.m111342f() : 0;
        int i11 = (z11 ? 11 : 14) + (iM111342f * 4);
        int[] iArr = new int[i11];
        boolean[] zArr = new boolean[m111989a(iM111342f, z11)];
        int i12 = 2;
        if (z11) {
            for (int i13 = 0; i13 < i11; i13++) {
                iArr[i13] = i13;
            }
        } else {
            int i14 = i11 / 2;
            int i15 = ((i11 + 1) + (((i14 - 1) / 15) * 2)) / 2;
            for (int i16 = 0; i16 < i14; i16++) {
                int i17 = (i16 / 15) + i16;
                iArr[(i14 - i16) - 1] = (i15 - i17) - 1;
                iArr[i14 + i16] = i17 + i15 + 1;
            }
        }
        int i18 = 0;
        int i19 = 0;
        while (i18 < iM111342f) {
            int i21 = ((iM111342f - i18) * 4) + (z11 ? 9 : 12);
            int i22 = i18 * 2;
            int i23 = (i11 - 1) - i22;
            int i24 = 0;
            while (i24 < i21) {
                int i25 = i24 * 2;
                int i26 = 0;
                while (i26 < i12) {
                    int i27 = i22 + i26;
                    int i28 = i22 + i24;
                    zArr[i19 + i25 + i26] = c27751s.m111980b(iArr[i27], iArr[i28]);
                    int i29 = i23 - i26;
                    zArr[(i21 * 2) + i19 + i25 + i26] = c27751s.m111980b(iArr[i28], iArr[i29]);
                    int i31 = i23 - i24;
                    zArr[(i21 * 4) + i19 + i25 + i26] = c27751s.m111980b(iArr[i29], iArr[i31]);
                    zArr[(i21 * 6) + i19 + i25 + i26] = c27751s.m111980b(iArr[i31], iArr[i27]);
                    i26++;
                    i12 = 2;
                }
                i24++;
                i12 = 2;
            }
            i19 += i21 * 8;
            i18++;
            i12 = 2;
        }
        return zArr;
    }

    /* renamed from: a */
    private static int m111990a(boolean[] zArr, int i11, int i12) {
        int i13 = 0;
        for (int i14 = i11; i14 < i11 + i12; i14++) {
            i13 <<= 1;
            if (zArr[i14]) {
                i13 |= 1;
            }
        }
        return i13;
    }

    /* renamed from: a */
    private static byte m111988a(boolean[] zArr, int i11) {
        int iM111990a;
        int length = zArr.length - i11;
        if (length >= 8) {
            iM111990a = m111990a(zArr, i11, 8);
        } else {
            iM111990a = m111990a(zArr, i11, length) << (8 - length);
        }
        return (byte) iM111990a;
    }

    /* renamed from: a */
    public static byte[] m111995a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = m111988a(zArr, i11 * 8);
        }
        return bArr;
    }
}

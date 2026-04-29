package p794nx;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.google.zxing.FormatException;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import java.text.DecimalFormat;
import p637hx.C33704d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C38027b {

    /* renamed from: a */
    public static final char f140439a = 65520;

    /* renamed from: b */
    public static final char f140440b = 65521;

    /* renamed from: c */
    public static final char f140441c = 65522;

    /* renamed from: d */
    public static final char f140442d = 65523;

    /* renamed from: e */
    public static final char f140443e = 65524;

    /* renamed from: f */
    public static final char f140444f = 65525;

    /* renamed from: g */
    public static final char f140445g = 65526;

    /* renamed from: h */
    public static final char f140446h = 65527;

    /* renamed from: i */
    public static final char f140447i = 65528;

    /* renamed from: j */
    public static final char f140448j = 65529;

    /* renamed from: k */
    public static final char f140449k = 65530;

    /* renamed from: l */
    public static final char f140450l = 65531;

    /* renamed from: m */
    public static final char f140451m = 65532;

    /* renamed from: n */
    public static final char f140452n = 28;

    /* renamed from: o */
    public static final char f140453o = 29;

    /* renamed from: p */
    public static final char f140454p = 30;

    /* renamed from: q */
    public static final byte[] f140455q = {53, 54, 43, ISO7816.INS_RESET_RETRY_CTR, 45, 46, InterfaceC3877j.a.f7824c0, 48, 37, ISO7816.INS_DISABLE_VERIF_REQ};

    /* renamed from: r */
    public static final byte[] f140456r = {55, 56, 57, 58, 59, 60, 49, 50, 51, 52};

    /* renamed from: s */
    public static final byte[] f140457s = {39, 40, 41, 42, 31, ISO7816.INS_VERIFY_20};

    /* renamed from: t */
    public static final byte[] f140458t = {ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 35, ISO7816.INS_CHANGE_REF_DATA, 25, 26, 27, 28, 29, 30, 19, 20, 21, 22, CommPackage.ETB, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2};

    /* renamed from: u */
    public static final byte[][] f140459u = {new byte[]{39, 40, 41, 42, 31, ISO7816.INS_VERIFY_20}, new byte[]{ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 35, ISO7816.INS_CHANGE_REF_DATA, 25, 26}, new byte[]{27, 28, 29, 30, 19, 20}, new byte[]{21, 22, CommPackage.ETB, 24, 13, 14}, new byte[]{15, 16, 17, 18, 7, 8}, new byte[]{9, 10, 11, 12, 1, 2}};

    /* renamed from: v */
    public static final String[] f140460v = {"\rABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8", "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001e\ufffbÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8"};

    /* renamed from: d */
    public static int m156643d(byte[] bArr, byte[] bArr2) {
        int iM156641b = 0;
        for (int i11 = 0; i11 < bArr2.length; i11++) {
            iM156641b += m156641b(bArr2[i11], bArr) << ((bArr2.length - i11) - 1);
        }
        return iM156641b;
    }

    /* renamed from: a */
    public static C33704d m156640a(byte[] bArr, int i11) throws FormatException {
        String strM156647h;
        StringBuilder sb2 = new StringBuilder(144);
        if (i11 == 2 || i11 == 3) {
            if (i11 == 2) {
                int iM156645f = m156645f(bArr);
                int iM156646g = m156646g(bArr);
                if (iM156646g > 10) {
                    throw FormatException.getFormatInstance();
                }
                strM156647h = new DecimalFormat("0000000000".substring(0, iM156646g)).format(iM156645f);
            } else {
                strM156647h = m156647h(bArr);
            }
            DecimalFormat decimalFormat = new DecimalFormat("000");
            String str = decimalFormat.format(m156642c(bArr));
            String str2 = decimalFormat.format(m156648i(bArr));
            sb2.append(m156644e(bArr, 10, 84));
            if (sb2.toString().startsWith("[)>\u001e01\u001d")) {
                sb2.insert(9, strM156647h + f140453o + str + f140453o + str2 + f140453o);
            } else {
                sb2.insert(0, strM156647h + f140453o + str + f140453o + str2 + f140453o);
            }
        } else if (i11 == 4) {
            sb2.append(m156644e(bArr, 1, 93));
        } else if (i11 == 5) {
            sb2.append(m156644e(bArr, 1, 77));
        }
        return new C33704d(bArr, sb2.toString(), null, String.valueOf(i11));
    }

    /* renamed from: b */
    public static int m156641b(int i11, byte[] bArr) {
        int i12 = i11 - 1;
        return ((1 << (5 - (i12 % 6))) & bArr[i12 / 6]) == 0 ? 0 : 1;
    }

    /* renamed from: c */
    public static int m156642c(byte[] bArr) {
        return m156643d(bArr, f140455q);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e */
    public static String m156644e(byte[] bArr, int i11, int i12) {
        StringBuilder sb2 = new StringBuilder();
        int i13 = i11;
        int i14 = 0;
        int i15 = -1;
        int i16 = 0;
        while (i13 < i11 + i12) {
            char cCharAt = f140460v[i14].charAt(bArr[i13]);
            switch (cCharAt) {
                case 65520:
                case 65521:
                case 65522:
                case 65523:
                case 65524:
                    i16 = i14;
                    i14 = cCharAt - f140439a;
                    i15 = 1;
                    break;
                case 65525:
                    i15 = 2;
                    i16 = i14;
                    i14 = 0;
                    break;
                case 65526:
                    i15 = 3;
                    i16 = i14;
                    i14 = 0;
                    break;
                case 65527:
                    i14 = 0;
                    i15 = -1;
                    break;
                case 65528:
                    i14 = 1;
                    i15 = -1;
                    break;
                case 65529:
                    i15 = -1;
                    break;
                case 65530:
                default:
                    sb2.append(cCharAt);
                    break;
                case 65531:
                    int i17 = (bArr[i13 + 1] << 24) + (bArr[i13 + 2] << 18) + (bArr[i13 + 3] << 12) + (bArr[i13 + 4] << 6);
                    i13 += 5;
                    sb2.append(new DecimalFormat("000000000").format(i17 + bArr[i13]));
                    break;
            }
            int i18 = i15 - 1;
            if (i15 == 0) {
                i14 = i16;
            }
            i13++;
            i15 = i18;
        }
        while (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == 65532) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* renamed from: f */
    public static int m156645f(byte[] bArr) {
        return m156643d(bArr, f140458t);
    }

    /* renamed from: g */
    public static int m156646g(byte[] bArr) {
        return m156643d(bArr, f140457s);
    }

    /* renamed from: h */
    public static String m156647h(byte[] bArr) {
        byte[][] bArr2 = f140459u;
        StringBuilder sb2 = new StringBuilder(bArr2.length);
        for (byte[] bArr3 : bArr2) {
            sb2.append(f140460v[0].charAt(m156643d(bArr, bArr3)));
        }
        return sb2.toString();
    }

    /* renamed from: i */
    public static int m156648i(byte[] bArr) {
        return m156643d(bArr, f140456r);
    }
}

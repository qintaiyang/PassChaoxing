package cn.com.chinatelecom.account.api.p068a;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import java.io.UnsupportedEncodingException;
import kotlin.p721io.encoding.Base64;

/* renamed from: cn.com.chinatelecom.account.api.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3226a {

    /* renamed from: a */
    private static char[] f4032a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: b */
    private static byte[] f4033b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.f133528k, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, CommPackage.ETB, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, ISO7816.INS_VERIFY_20, ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 35, ISO7816.INS_CHANGE_REF_DATA, 37, ISO7816.INS_DISABLE_VERIF_REQ, 39, 40, 41, 42, 43, ISO7816.INS_RESET_RETRY_CTR, 45, 46, InterfaceC3877j.a.f7824c0, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* renamed from: b */
    private static byte[] m5682b(String str) throws UnsupportedEncodingException {
        int i11;
        byte b11;
        int i12;
        byte b12;
        int i13;
        byte b13;
        int i14;
        byte b14;
        StringBuffer stringBuffer = new StringBuffer();
        byte[] bytes = str.getBytes("US-ASCII");
        int length = bytes.length;
        int i15 = 0;
        loop0: while (i15 < length) {
            while (true) {
                i11 = i15 + 1;
                b11 = f4033b[bytes[i15]];
                if (i11 >= length || b11 != -1) {
                    break;
                }
                i15 = i11;
            }
            if (b11 == -1) {
                break;
            }
            while (true) {
                i12 = i11 + 1;
                b12 = f4033b[bytes[i11]];
                if (i12 >= length || b12 != -1) {
                    break;
                }
                i11 = i12;
            }
            if (b12 == -1) {
                break;
            }
            stringBuffer.append((char) ((b11 << 2) | ((b12 & 48) >>> 4)));
            while (true) {
                i13 = i12 + 1;
                byte b15 = bytes[i12];
                if (b15 == 61) {
                    break loop0;
                }
                b13 = f4033b[b15];
                if (i13 >= length || b13 != -1) {
                    break;
                }
                i12 = i13;
            }
            if (b13 == -1) {
                break;
            }
            stringBuffer.append((char) (((b12 & 15) << 4) | ((b13 & 60) >>> 2)));
            while (true) {
                i14 = i13 + 1;
                byte b16 = bytes[i13];
                if (b16 == 61) {
                    break loop0;
                }
                b14 = f4033b[b16];
                if (i14 >= length || b14 != -1) {
                    break;
                }
                i13 = i14;
            }
            if (b14 == -1) {
                break;
            }
            stringBuffer.append((char) (b14 | ((b13 & 3) << 6)));
            i15 = i14;
        }
        return stringBuffer.toString().getBytes("iso8859-1");
    }

    /* renamed from: a */
    public static byte[] m5681a(String str) {
        try {
            return m5682b(str);
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return new byte[0];
        }
    }
}

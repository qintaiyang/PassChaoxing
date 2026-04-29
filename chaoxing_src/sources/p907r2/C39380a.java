package p907r2;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import java.io.UnsupportedEncodingException;
import kotlin.p721io.encoding.Base64;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C39380a {

    /* renamed from: a */
    public static char[] f143118a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: b */
    public static byte[] f143119b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.f133528k, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, CommPackage.ETB, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, ISO7816.INS_VERIFY_20, ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 35, ISO7816.INS_CHANGE_REF_DATA, 37, ISO7816.INS_DISABLE_VERIF_REQ, 39, 40, 41, 42, 43, ISO7816.INS_RESET_RETRY_CTR, 45, 46, InterfaceC3877j.a.f7824c0, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        if (r2 == (-1)) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0080, code lost:
    
        r0.append((char) (r2 | ((r6 & 3) << 6)));
        r2 = r5;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m160166a(String str) throws UnsupportedEncodingException {
        int i11;
        byte b11;
        int i12;
        byte b12;
        int i13;
        byte b13;
        StringBuffer stringBuffer = new StringBuffer();
        byte[] bytes = str.getBytes("US-ASCII");
        int length = bytes.length;
        int i14 = 0;
        loop0: while (i14 < length) {
            while (true) {
                i11 = i14 + 1;
                b11 = f143119b[bytes[i14]];
                if (i11 >= length || b11 != -1) {
                    break;
                }
                i14 = i11;
            }
            if (b11 == -1) {
                break;
            }
            while (true) {
                i12 = i11 + 1;
                b12 = f143119b[bytes[i11]];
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
                byte b14 = bytes[i12];
                if (b14 == 61) {
                    break loop0;
                }
                b13 = f143119b[b14];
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
                int i15 = i13 + 1;
                byte b15 = bytes[i13];
                if (b15 == 61) {
                    break loop0;
                }
                byte b16 = f143119b[b15];
                if (i15 >= length || b16 != -1) {
                    break;
                }
                i13 = i15;
            }
        }
        return stringBuffer.toString().getBytes("iso8859-1");
    }
}

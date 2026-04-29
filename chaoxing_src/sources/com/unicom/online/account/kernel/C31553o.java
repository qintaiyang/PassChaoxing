package com.unicom.online.account.kernel;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import java.io.ByteArrayOutputStream;
import kotlin.p721io.encoding.Base64;

/* renamed from: com.unicom.online.account.kernel.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31553o {

    /* renamed from: a */
    private static char[] f121088a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: b */
    private static byte[] f121089b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.f133528k, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, CommPackage.ETB, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, ISO7816.INS_VERIFY_20, ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 35, ISO7816.INS_CHANGE_REF_DATA, 37, ISO7816.INS_DISABLE_VERIF_REQ, 39, 40, 41, 42, 43, ISO7816.INS_RESET_RETRY_CTR, 45, 46, InterfaceC3877j.a.f7824c0, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* renamed from: a */
    public static String m127482a(String str) {
        return str.replaceAll("\\+", "%2B");
    }

    /* renamed from: a */
    public static String m127483a(byte[] bArr) {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            byte b11 = bArr[i11];
            int i13 = b11 & 255;
            if (i12 == length) {
                stringBuffer.append(f121088a[i13 >>> 2]);
                stringBuffer.append(f121088a[(b11 & 3) << 4]);
                str = "==";
            } else {
                int i14 = i11 + 2;
                byte b12 = bArr[i12];
                if (i14 == length) {
                    stringBuffer.append(f121088a[i13 >>> 2]);
                    stringBuffer.append(f121088a[((b11 & 3) << 4) | ((b12 & InterfaceC3877j.a.f7822b0) >>> 4)]);
                    stringBuffer.append(f121088a[(b12 & 15) << 2]);
                    str = "=";
                } else {
                    i11 += 3;
                    byte b13 = bArr[i14];
                    stringBuffer.append(f121088a[i13 >>> 2]);
                    stringBuffer.append(f121088a[((b11 & 3) << 4) | ((b12 & InterfaceC3877j.a.f7822b0) >>> 4)]);
                    stringBuffer.append(f121088a[((b12 & 15) << 2) | ((b13 & 192) >>> 6)]);
                    stringBuffer.append(f121088a[b13 & 63]);
                }
            }
            stringBuffer.append(str);
            break;
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
    
        if (r2 == (-1)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0078, code lost:
    
        r1.write(r2 | ((r5 & 3) << 6));
        r2 = r4;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m127484b(String str) {
        int i11;
        byte b11;
        int i12;
        byte b12;
        int i13;
        byte b13;
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        int i14 = 0;
        while (i14 < length) {
            while (true) {
                i11 = i14 + 1;
                b11 = f121089b[bytes[i14]];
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
                b12 = f121089b[bytes[i11]];
                if (i12 >= length || b12 != -1) {
                    break;
                }
                i11 = i12;
            }
            if (b12 == -1) {
                break;
            }
            byteArrayOutputStream.write((b11 << 2) | ((b12 & 48) >>> 4));
            while (true) {
                i13 = i12 + 1;
                byte b14 = bytes[i12];
                if (b14 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                b13 = f121089b[b14];
                if (i13 >= length || b13 != -1) {
                    break;
                }
                i12 = i13;
            }
            if (b13 == -1) {
                break;
            }
            byteArrayOutputStream.write(((b12 & 15) << 4) | ((b13 & 60) >>> 2));
            while (true) {
                int i15 = i13 + 1;
                byte b15 = bytes[i13];
                if (b15 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                byte b16 = f121089b[b15];
                if (i15 >= length || b16 != -1) {
                    break;
                }
                i13 = i15;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }
}

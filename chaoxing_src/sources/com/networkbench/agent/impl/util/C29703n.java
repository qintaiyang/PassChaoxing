package com.networkbench.agent.impl.util;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import java.io.ByteArrayOutputStream;
import kotlin.p721io.encoding.Base64;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29703n {

    /* renamed from: a */
    private static final char[] f112207a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: b */
    private static byte[] f112208b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.f133528k, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, CommPackage.ETB, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, ISO7816.INS_VERIFY_20, ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 35, ISO7816.INS_CHANGE_REF_DATA, 37, ISO7816.INS_DISABLE_VERIF_REQ, 39, 40, 41, 42, 43, ISO7816.INS_RESET_RETRY_CTR, 45, 46, InterfaceC3877j.a.f7824c0, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* renamed from: a */
    public static String m119807a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            int i12 = i11 + 1;
            byte b11 = bArr[i11];
            int i13 = b11 & 255;
            if (i12 == length) {
                char[] cArr = f112207a;
                stringBuffer.append(cArr[i13 >>> 2]);
                stringBuffer.append(cArr[(b11 & 3) << 4]);
                stringBuffer.append("==");
                break;
            }
            int i14 = i11 + 2;
            byte b12 = bArr[i12];
            if (i14 == length) {
                char[] cArr2 = f112207a;
                stringBuffer.append(cArr2[i13 >>> 2]);
                stringBuffer.append(cArr2[((b11 & 3) << 4) | ((b12 & InterfaceC3877j.a.f7822b0) >>> 4)]);
                stringBuffer.append(cArr2[(b12 & 15) << 2]);
                stringBuffer.append("=");
                break;
            }
            i11 += 3;
            byte b13 = bArr[i14];
            char[] cArr3 = f112207a;
            stringBuffer.append(cArr3[i13 >>> 2]);
            stringBuffer.append(cArr3[((b11 & 3) << 4) | ((b12 & InterfaceC3877j.a.f7822b0) >>> 4)]);
            stringBuffer.append(cArr3[((b12 & 15) << 2) | ((b13 & 192) >>> 6)]);
            stringBuffer.append(cArr3[b13 & 63]);
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static String m119809b(String str) {
        return str == null ? "" : m119807a(str.getBytes());
    }

    /* renamed from: c */
    public static String m119810c(String str) {
        return str == null ? "" : new String(m119808a(str));
    }

    private C29703n() {
    }

    /* renamed from: a */
    public static byte[] m119808a(String str) {
        int i11;
        byte b11;
        int i12;
        byte b12;
        int i13;
        byte b13;
        int i14;
        byte b14;
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        int i15 = 0;
        while (i15 < length) {
            while (true) {
                i11 = i15 + 1;
                b11 = f112208b[bytes[i15]];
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
                b12 = f112208b[bytes[i11]];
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
                byte b15 = bytes[i12];
                if (b15 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                b13 = f112208b[b15];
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
                i14 = i13 + 1;
                byte b16 = bytes[i13];
                if (b16 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                b14 = f112208b[b16];
                if (i14 >= length || b14 != -1) {
                    break;
                }
                i13 = i14;
            }
            if (b14 == -1) {
                break;
            }
            byteArrayOutputStream.write(b14 | ((b13 & 3) << 6));
            i15 = i14;
        }
        return byteArrayOutputStream.toByteArray();
    }
}

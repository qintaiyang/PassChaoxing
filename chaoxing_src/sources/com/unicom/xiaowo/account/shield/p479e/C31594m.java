package com.unicom.xiaowo.account.shield.p479e;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import java.io.ByteArrayOutputStream;
import kotlin.p721io.encoding.Base64;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.unicom.xiaowo.account.shield.e.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31594m {

    /* renamed from: a */
    private static char[] f121199a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: b */
    private static byte[] f121200b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.f133528k, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, CommPackage.ETB, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, ISO7816.INS_VERIFY_20, ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 35, ISO7816.INS_CHANGE_REF_DATA, 37, ISO7816.INS_DISABLE_VERIF_REQ, 39, 40, 41, 42, 43, ISO7816.INS_RESET_RETRY_CTR, 45, 46, InterfaceC3877j.a.f7824c0, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* renamed from: a */
    public static int[] m127614a(String str) {
        return m127615a(m127618c(str), false);
    }

    /* renamed from: a */
    public static byte[] m127610a(byte[] bArr) {
        return m127611a(bArr, m127614a(new String(m127617b("MkYxNEQwRjU1MEQyNEYxOENCQTU1MTlGNEZBMjI2QUU="))));
    }

    /* renamed from: b */
    public static byte[] m127617b(String str) {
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
                b11 = f121200b[bytes[i15]];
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
                b12 = f121200b[bytes[i11]];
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
                b13 = f121200b[b15];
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
                b14 = f121200b[b16];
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

    /* renamed from: c */
    private static byte[] m127618c(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        byte[] bytes = str.getBytes();
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            byte b11 = bytes[i12];
            if (b11 >= 48 && b11 <= 57) {
                bArr[i11] = (byte) ((b11 - 48) << 4);
            } else if (b11 >= 65 && b11 <= 90) {
                bArr[i11] = (byte) ((b11 - 55) << 4);
            }
            byte b12 = bytes[i12 + 1];
            if (b12 >= 48 && b12 <= 57) {
                bArr[i11] = (byte) (bArr[i11] + ((byte) (b12 - 48)));
            } else if (b12 >= 65 && b12 <= 90) {
                bArr[i11] = (byte) (bArr[i11] + ((byte) (b12 - 55)));
            }
        }
        return bArr;
    }

    /* renamed from: a */
    private static byte[] m127611a(byte[] bArr, int[] iArr) {
        return bArr.length == 0 ? bArr : m127613a(m127616a(m127615a(bArr, false), iArr), false);
    }

    /* renamed from: a */
    public static byte[] m127612a(int[] iArr) {
        return m127613a(m127616a(iArr, m127614a(new String(m127617b("MkYxNEQwRjU1MEQyNEYxOENCQTU1MTlGNEZBMjI2QUU=")))), false);
    }

    /* renamed from: a */
    private static int[] m127616a(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i11 = length - 1;
        if (i11 >= 1) {
            if (iArr2.length < 4) {
                int[] iArr3 = new int[4];
                System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
                iArr2 = iArr3;
            }
            int i12 = iArr[i11];
            int i13 = iArr[0];
            for (int i14 = ((52 / length) + 6) * (-1640531527); i14 != 0; i14 -= -1640531527) {
                int i15 = (i14 >>> 2) & 3;
                int i16 = i11;
                while (i16 > 0) {
                    int i17 = iArr[i16 - 1];
                    i13 = iArr[i16] - (((i13 ^ i14) + (i17 ^ iArr2[(i16 & 3) ^ i15])) ^ (((i17 >>> 5) ^ (i13 << 2)) + ((i13 >>> 3) ^ (i17 << 4))));
                    iArr[i16] = i13;
                    i16--;
                }
                int i18 = iArr[i11];
                i13 = iArr[0] - (((i13 ^ i14) + (iArr2[i15 ^ (i16 & 3)] ^ i18)) ^ (((i18 >>> 5) ^ (i13 << 2)) + ((i13 >>> 3) ^ (i18 << 4))));
                iArr[0] = i13;
            }
        }
        return iArr;
    }

    /* renamed from: a */
    private static int[] m127615a(byte[] bArr, boolean z11) {
        int[] iArr;
        int length = (bArr.length & 3) == 0 ? bArr.length >>> 2 : (bArr.length >>> 2) + 1;
        if (z11) {
            iArr = new int[length + 1];
            iArr[length] = bArr.length;
        } else {
            iArr = new int[length];
        }
        int length2 = bArr.length;
        for (int i11 = 0; i11 < length2; i11++) {
            int i12 = i11 >>> 2;
            iArr[i12] = iArr[i12] | ((bArr[i11] & 255) << ((i11 & 3) << 3));
        }
        return iArr;
    }

    /* renamed from: a */
    public static byte[] m127613a(int[] iArr, boolean z11) {
        int length = iArr.length << 2;
        if (z11) {
            int i11 = iArr[iArr.length - 1];
            if (i11 > length) {
                return null;
            }
            length = i11;
        }
        byte[] bArr = new byte[length];
        for (int i12 = 0; i12 < length; i12++) {
            bArr[i12] = (byte) ((iArr[i12 >>> 2] >>> ((i12 & 3) << 3)) & 255);
        }
        return bArr;
    }
}

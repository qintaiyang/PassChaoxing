package cn.com.chinatelecom.account.api.p035a;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import java.io.UnsupportedEncodingException;

/* renamed from: cn.com.chinatelecom.account.api.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2713a {

    /* renamed from: a */
    private static char[] f2331a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: b */
    private static byte[] f2332b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, InterfaceC3351j.a.f6103f0, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, JSONReader.f5906I, JSONReader.f5907J, 13, 14, 15, InterfaceC3351j.a.f6093a0, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, InterfaceC3351j.a.f6097c0, InterfaceC3351j.a.f6099d0, 49, 50, 51, -1, -1, -1, -1, -1};

    /* renamed from: b */
    private static byte[] m2391b(String str) throws UnsupportedEncodingException {
        int i9;
        byte b2;
        int i10;
        byte b10;
        int i11;
        byte b11;
        int i12;
        byte b12;
        StringBuffer stringBuffer = new StringBuffer();
        byte[] bytes = str.getBytes("US-ASCII");
        int length = bytes.length;
        int i13 = 0;
        loop0: while (i13 < length) {
            while (true) {
                i9 = i13 + 1;
                b2 = f2332b[bytes[i13]];
                if (i9 >= length || b2 != -1) {
                    break;
                }
                i13 = i9;
            }
            if (b2 == -1) {
                break;
            }
            while (true) {
                i10 = i9 + 1;
                b10 = f2332b[bytes[i9]];
                if (i10 >= length || b10 != -1) {
                    break;
                }
                i9 = i10;
            }
            if (b10 == -1) {
                break;
            }
            stringBuffer.append((char) ((b2 << 2) | ((b10 & InterfaceC3351j.a.f6099d0) >>> 4)));
            while (true) {
                i11 = i10 + 1;
                byte b13 = bytes[i10];
                if (b13 == 61) {
                    break loop0;
                }
                b11 = f2332b[b13];
                if (i11 >= length || b11 != -1) {
                    break;
                }
                i10 = i11;
            }
            if (b11 == -1) {
                break;
            }
            stringBuffer.append((char) (((b10 & 15) << 4) | ((b11 & 60) >>> 2)));
            while (true) {
                i12 = i11 + 1;
                byte b14 = bytes[i11];
                if (b14 == 61) {
                    break loop0;
                }
                b12 = f2332b[b14];
                if (i12 >= length || b12 != -1) {
                    break;
                }
                i11 = i12;
            }
            if (b12 == -1) {
                break;
            }
            stringBuffer.append((char) (b12 | ((b11 & 3) << 6)));
            i13 = i12;
        }
        return stringBuffer.toString().getBytes("iso8859-1");
    }

    /* renamed from: a */
    public static byte[] m2390a(String str) {
        try {
            return m2391b(str);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return new byte[0];
        }
    }
}

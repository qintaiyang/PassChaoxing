package p329r2;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import java.io.UnsupportedEncodingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6742a {

    /* renamed from: a */
    public static char[] f20303a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: b */
    public static byte[] f20304b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, InterfaceC3351j.a.f6103f0, 52, 53, 54, 55, InterfaceC3351j.a.f6101e0, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, JSONReader.f5906I, JSONReader.f5907J, 13, 14, 15, InterfaceC3351j.a.f6093a0, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, InterfaceC3351j.a.f6097c0, InterfaceC3351j.a.f6099d0, 49, 50, 51, -1, -1, -1, -1, -1};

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
    public static byte[] m22171a(String str) throws UnsupportedEncodingException {
        int i9;
        byte b2;
        int i10;
        byte b10;
        int i11;
        byte b11;
        StringBuffer stringBuffer = new StringBuffer();
        byte[] bytes = str.getBytes("US-ASCII");
        int length = bytes.length;
        int i12 = 0;
        loop0: while (i12 < length) {
            while (true) {
                i9 = i12 + 1;
                b2 = f20304b[bytes[i12]];
                if (i9 >= length || b2 != -1) {
                    break;
                }
                i12 = i9;
            }
            if (b2 == -1) {
                break;
            }
            while (true) {
                i10 = i9 + 1;
                b10 = f20304b[bytes[i9]];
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
                byte b12 = bytes[i10];
                if (b12 == 61) {
                    break loop0;
                }
                b11 = f20304b[b12];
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
                int i13 = i11 + 1;
                byte b13 = bytes[i11];
                if (b13 == 61) {
                    break loop0;
                }
                byte b14 = f20304b[b13];
                if (i13 >= length || b14 != -1) {
                    break;
                }
                i11 = i13;
            }
        }
        return stringBuffer.toString().getBytes("iso8859-1");
    }
}

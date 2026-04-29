package cn.com.chinatelecom.account.api.p038d;

import com.alibaba.fastjson2.InterfaceC3351j;

/* renamed from: cn.com.chinatelecom.account.api.d.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2744l {

    /* renamed from: a */
    private static final String f2504a = "l";

    /* renamed from: b */
    private static byte[] f2505b = {InterfaceC3351j.a.f6107h0, InterfaceC3351j.a.f6105g0, 94, 49, 69, 35, 50, 83};

    /* renamed from: a */
    public static String m2580a(byte[] bArr) {
        try {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            for (int i9 = 0; i9 < length; i9++) {
                bArr2[i9] = bArr[i9];
                for (byte b2 : f2505b) {
                    bArr2[i9] = (byte) (b2 ^ bArr2[i9]);
                }
            }
            return new String(bArr2);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }
}

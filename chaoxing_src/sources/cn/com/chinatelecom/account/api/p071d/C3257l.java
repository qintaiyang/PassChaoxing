package cn.com.chinatelecom.account.api.p071d;

import com.alibaba.fastjson2.InterfaceC3877j;

/* renamed from: cn.com.chinatelecom.account.api.d.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3257l {

    /* renamed from: a */
    private static final String f4205a = "l";

    /* renamed from: b */
    private static byte[] f4206b = {68, InterfaceC3877j.a.f7832g0, 94, 49, 69, 35, 50, 83};

    /* renamed from: a */
    public static String m5871a(byte[] bArr) {
        try {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            for (int i11 = 0; i11 < length; i11++) {
                bArr2[i11] = bArr[i11];
                for (byte b11 : f4206b) {
                    bArr2[i11] = (byte) (b11 ^ bArr2[i11]);
                }
            }
            return new String(bArr2);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }
}

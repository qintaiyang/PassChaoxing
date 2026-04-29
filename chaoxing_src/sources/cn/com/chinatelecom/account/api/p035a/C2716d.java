package cn.com.chinatelecom.account.api.p035a;

import com.alibaba.fastjson2.InterfaceC3351j;
import java.nio.charset.Charset;

/* renamed from: cn.com.chinatelecom.account.api.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2716d {

    /* renamed from: a */
    private static final String f2335a = "d";

    /* renamed from: b */
    private static final Charset f2336b = Charset.forName("UTF-8");

    /* renamed from: c */
    private static byte[] f2337c = {InterfaceC3351j.a.f6107h0, InterfaceC3351j.a.f6105g0, 94, 49, 50, 83};

    /* renamed from: a */
    public static String m2397a(byte[] bArr) {
        try {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            for (int i9 = 0; i9 < length; i9++) {
                bArr2[i9] = bArr[i9];
                for (byte b2 : f2337c) {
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

package cn.com.chinatelecom.account.api.p068a;

import com.alibaba.fastjson2.InterfaceC3877j;
import java.nio.charset.Charset;

/* renamed from: cn.com.chinatelecom.account.api.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3229d {

    /* renamed from: a */
    private static final String f4036a = "d";

    /* renamed from: b */
    private static final Charset f4037b = Charset.forName("UTF-8");

    /* renamed from: c */
    private static byte[] f4038c = {68, InterfaceC3877j.a.f7832g0, 94, 49, 50, 83};

    /* renamed from: a */
    public static String m5688a(byte[] bArr) {
        try {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            for (int i11 = 0; i11 < length; i11++) {
                bArr2[i11] = bArr[i11];
                for (byte b11 : f4038c) {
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

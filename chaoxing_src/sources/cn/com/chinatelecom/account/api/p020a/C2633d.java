package cn.com.chinatelecom.account.api.p020a;

import anet.channel.request.Request;
import java.nio.charset.Charset;

/* renamed from: cn.com.chinatelecom.account.api.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2633d {

    /* renamed from: a */
    private static final String f2093a = "d";

    /* renamed from: b */
    private static final Charset f2094b = Charset.forName(Request.DEFAULT_CHARSET);

    /* renamed from: c */
    private static byte[] f2095c = {68, 64, 94, 49, 50, 83};

    /* renamed from: a */
    public static String m2092a(byte[] bArr) {
        try {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                bArr2[i2] = bArr[i2];
                for (byte b2 : f2095c) {
                    bArr2[i2] = (byte) (b2 ^ bArr2[i2]);
                }
            }
            return new String(bArr2);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }
}

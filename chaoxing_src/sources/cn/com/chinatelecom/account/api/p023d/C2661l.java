package cn.com.chinatelecom.account.api.p023d;

/* renamed from: cn.com.chinatelecom.account.api.d.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2661l {

    /* renamed from: a */
    private static final String f2262a = "l";

    /* renamed from: b */
    private static byte[] f2263b = {68, 64, 94, 49, 69, 35, 50, 83};

    /* renamed from: a */
    public static String m2275a(byte[] bArr) {
        try {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                bArr2[i2] = bArr[i2];
                for (byte b2 : f2263b) {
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

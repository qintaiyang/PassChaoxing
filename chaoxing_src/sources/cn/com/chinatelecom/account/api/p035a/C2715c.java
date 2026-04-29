package cn.com.chinatelecom.account.api.p035a;

/* renamed from: cn.com.chinatelecom.account.api.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2715c {

    /* renamed from: a */
    private static final char[] f2334a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static String m2395a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < bArr.length; i9++) {
            char[] cArr = f2334a;
            sb.append(cArr[(bArr[i9] >> 4) & 15]);
            sb.append(cArr[bArr[i9] & 15]);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static byte[] m2396a(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            int iDigit = Character.digit(charArray[i10 + 1], 16) | (Character.digit(charArray[i10], 16) << 4);
            if (iDigit > 127) {
                iDigit -= 256;
            }
            bArr[i9] = (byte) iDigit;
        }
        return bArr;
    }
}

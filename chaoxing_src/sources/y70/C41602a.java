package y70;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41602a {

    /* renamed from: a */
    public static final String f151032a = "0123456789ABCDEF";

    /* renamed from: a */
    public static String m168442a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b11 : bArr) {
            int i11 = (b11 + 256) % 256;
            stringBuffer.append("0123456789ABCDEF".charAt((i11 / 16) & 15));
            stringBuffer.append("0123456789ABCDEF".charAt((i11 % 16) & 15));
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static int m168443b(char c11) {
        if (c11 >= '0' && c11 <= '9') {
            return c11 - '0';
        }
        if (c11 >= 'A' && c11 <= 'F') {
            return c11 - '7';
        }
        if (c11 >= 'a' && c11 <= 'f') {
            return c11 - 'W';
        }
        throw new IllegalArgumentException("Input string may only contain hex digits, but found '" + c11 + "'");
    }

    /* renamed from: c */
    public static byte[] m168444c(String str) {
        if (str == null) {
            str = "";
        } else if (str.length() % 2 != 0) {
            str = "0" + str;
        }
        byte[] bArr = new byte[str.length() / 2];
        int i11 = 0;
        int i12 = 0;
        while (i11 < str.length()) {
            int i13 = i11 + 1;
            char cCharAt = str.charAt(i11);
            i11 += 2;
            bArr[i12] = (byte) ((m168443b(cCharAt) * 16) + m168443b(str.charAt(i13)));
            i12++;
        }
        return bArr;
    }
}

package com.unicom.online.account.kernel;

/* renamed from: com.unicom.online.account.kernel.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31554p {

    /* renamed from: a */
    private static final char[] f121090a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    private static final char[] f121091b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static byte[] m127485a(String str) {
        if (str.length() % 2 == 0) {
            char[] charArray = str.toCharArray();
            byte[] bArr = new byte[str.length() / 2];
            int length = str.length();
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(charArray[i11]);
                sb2.append(charArray[i11 + 1]);
                bArr[i12] = Integer.valueOf(Integer.parseInt(sb2.toString(), 16) & 255).byteValue();
                i11 += 2;
                i12++;
            }
            return bArr;
        }
        throw new IllegalArgumentException();
    }
}

package com.baidu.p088b.p098f;

import java.io.ByteArrayOutputStream;

/* renamed from: com.baidu.b.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4094a {

    /* renamed from: a */
    private String f8425a;

    /* renamed from: b */
    private boolean f8426b;

    /* renamed from: c */
    private boolean f8427c;

    /* renamed from: a */
    private static int m9297a(int i9) {
        if (i9 == 1) {
            return 6;
        }
        if (i9 == 2) {
            return 4;
        }
        if (i9 == 3) {
            return 3;
        }
        if (i9 != 4) {
            return i9 != 5 ? -1 : 0;
        }
        return 1;
    }

    /* renamed from: a */
    public String m9298a(byte[] bArr) {
        int i9;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 < (bArr.length + 4) / 5; i10++) {
            short[] sArr = new short[5];
            int i11 = 5;
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = (i10 * 5) + i12;
                if (i13 < bArr.length) {
                    sArr[i12] = (short) (bArr[i13] & 255);
                } else {
                    sArr[i12] = 0;
                    i11--;
                }
            }
            int iM9297a = m9297a(i11);
            short s9 = sArr[0];
            short s10 = sArr[1];
            short s11 = sArr[2];
            short s12 = sArr[3];
            short s13 = sArr[4];
            int[] iArr = {(byte) ((s9 >> 3) & 31), (byte) (((s9 & 7) << 2) | ((s10 >> 6) & 3)), (byte) ((s10 >> 1) & 31), (byte) (((s10 & 1) << 4) | ((s11 >> 4) & 15)), (byte) (((s11 & 15) << 1) | ((s12 >> 7) & 1)), (byte) ((s12 >> 2) & 31), (byte) (((s13 >> 5) & 7) | ((s12 & 3) << 3)), (byte) (s13 & 31)};
            int i14 = 0;
            while (true) {
                i9 = 8 - iM9297a;
                if (i14 >= i9) {
                    break;
                }
                char cCharAt = this.f8425a.charAt(iArr[i14]);
                if (this.f8427c) {
                    cCharAt = Character.toLowerCase(cCharAt);
                }
                byteArrayOutputStream.write(cCharAt);
                i14++;
            }
            if (this.f8426b) {
                while (i9 < 8) {
                    byteArrayOutputStream.write(61);
                    i9++;
                }
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }

    public C4094a(String str, boolean z9, boolean z10) {
        this.f8425a = str;
        this.f8426b = z9;
        this.f8427c = z10;
    }
}

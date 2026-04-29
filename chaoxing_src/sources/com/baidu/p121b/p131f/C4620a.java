package com.baidu.p121b.p131f;

import java.io.ByteArrayOutputStream;

/* renamed from: com.baidu.b.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4620a {

    /* renamed from: a */
    private String f10152a;

    /* renamed from: b */
    private boolean f10153b;

    /* renamed from: c */
    private boolean f10154c;

    /* renamed from: a */
    private static int m12578a(int i11) {
        if (i11 == 1) {
            return 6;
        }
        if (i11 == 2) {
            return 4;
        }
        if (i11 == 3) {
            return 3;
        }
        if (i11 != 4) {
            return i11 != 5 ? -1 : 0;
        }
        return 1;
    }

    /* renamed from: a */
    public String m12579a(byte[] bArr) {
        int i11;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i12 = 0; i12 < (bArr.length + 4) / 5; i12++) {
            short[] sArr = new short[5];
            int i13 = 5;
            for (int i14 = 0; i14 < 5; i14++) {
                int i15 = (i12 * 5) + i14;
                if (i15 < bArr.length) {
                    sArr[i14] = (short) (bArr[i15] & 255);
                } else {
                    sArr[i14] = 0;
                    i13--;
                }
            }
            int iM12578a = m12578a(i13);
            short s11 = sArr[0];
            short s12 = sArr[1];
            short s13 = sArr[2];
            short s14 = sArr[3];
            short s15 = sArr[4];
            int[] iArr = {(byte) ((s11 >> 3) & 31), (byte) (((s11 & 7) << 2) | ((s12 >> 6) & 3)), (byte) ((s12 >> 1) & 31), (byte) (((s12 & 1) << 4) | ((s13 >> 4) & 15)), (byte) (((s13 & 15) << 1) | ((s14 >> 7) & 1)), (byte) ((s14 >> 2) & 31), (byte) (((s15 >> 5) & 7) | ((s14 & 3) << 3)), (byte) (s15 & 31)};
            int i16 = 0;
            while (true) {
                i11 = 8 - iM12578a;
                if (i16 >= i11) {
                    break;
                }
                char cCharAt = this.f10152a.charAt(iArr[i16]);
                if (this.f10154c) {
                    cCharAt = Character.toLowerCase(cCharAt);
                }
                byteArrayOutputStream.write(cCharAt);
                i16++;
            }
            if (this.f10153b) {
                while (i11 < 8) {
                    byteArrayOutputStream.write(61);
                    i11++;
                }
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }

    public C4620a(String str, boolean z11, boolean z12) {
        this.f10152a = str;
        this.f10153b = z11;
        this.f10154c = z12;
    }
}

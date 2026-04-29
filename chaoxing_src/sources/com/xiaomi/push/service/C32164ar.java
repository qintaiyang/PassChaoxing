package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.C31893ay;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.ar */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32164ar {

    /* renamed from: a */
    private static int f124055a = 8;

    /* renamed from: d */
    private int f124059d = -666;

    /* renamed from: a */
    private byte[] f124056a = new byte[256];

    /* renamed from: c */
    private int f124058c = 0;

    /* renamed from: b */
    private int f124057b = 0;

    /* renamed from: a */
    public static int m130871a(byte b11) {
        return b11 >= 0 ? b11 : b11 + 256;
    }

    /* renamed from: a */
    private void m130873a(int i11, byte[] bArr, boolean z11) {
        int length = bArr.length;
        for (int i12 = 0; i12 < 256; i12++) {
            this.f124056a[i12] = (byte) i12;
        }
        this.f124058c = 0;
        this.f124057b = 0;
        while (true) {
            int i13 = this.f124057b;
            if (i13 >= i11) {
                break;
            }
            int iM130871a = ((this.f124058c + m130871a(this.f124056a[i13])) + m130871a(bArr[this.f124057b % length])) % 256;
            this.f124058c = iM130871a;
            m130875a(this.f124056a, this.f124057b, iM130871a);
            this.f124057b++;
        }
        if (i11 != 256) {
            this.f124059d = ((this.f124058c + m130871a(this.f124056a[i11])) + m130871a(bArr[i11 % length])) % 256;
        }
        if (z11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("S_");
            int i14 = i11 - 1;
            sb2.append(i14);
            sb2.append(Constants.COLON_SEPARATOR);
            for (int i15 = 0; i15 <= i11; i15++) {
                sb2.append(" ");
                sb2.append(m130871a(this.f124056a[i15]));
            }
            sb2.append("   j_");
            sb2.append(i14);
            sb2.append("=");
            sb2.append(this.f124058c);
            sb2.append("   j_");
            sb2.append(i11);
            sb2.append("=");
            sb2.append(this.f124059d);
            sb2.append("   S_");
            sb2.append(i14);
            sb2.append("[j_");
            sb2.append(i14);
            sb2.append("]=");
            sb2.append(m130871a(this.f124056a[this.f124058c]));
            sb2.append("   S_");
            sb2.append(i14);
            sb2.append("[j_");
            sb2.append(i11);
            sb2.append("]=");
            sb2.append(m130871a(this.f124056a[this.f124059d]));
            if (this.f124056a[1] != 0) {
                sb2.append("   S[1]!=0");
            }
            AbstractC31818b.m128227a(sb2.toString());
        }
    }

    /* renamed from: a */
    private void m130874a(byte[] bArr) {
        m130873a(256, bArr, false);
    }

    /* renamed from: a */
    private void m130872a() {
        this.f124058c = 0;
        this.f124057b = 0;
    }

    /* renamed from: a */
    public byte m130880a() {
        int i11 = (this.f124057b + 1) % 256;
        this.f124057b = i11;
        int iM130871a = (this.f124058c + m130871a(this.f124056a[i11])) % 256;
        this.f124058c = iM130871a;
        m130875a(this.f124056a, this.f124057b, iM130871a);
        byte[] bArr = this.f124056a;
        return bArr[(m130871a(bArr[this.f124057b]) + m130871a(this.f124056a[this.f124058c])) % 256];
    }

    /* renamed from: a */
    private static void m130875a(byte[] bArr, int i11, int i12) {
        byte b11 = bArr[i11];
        bArr[i11] = bArr[i12];
        bArr[i12] = b11;
    }

    /* renamed from: a */
    public static byte[] m130878a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr2.length];
        C32164ar c32164ar = new C32164ar();
        c32164ar.m130874a(bArr);
        c32164ar.m130872a();
        for (int i11 = 0; i11 < bArr2.length; i11++) {
            bArr3[i11] = (byte) (bArr2[i11] ^ c32164ar.m130880a());
        }
        return bArr3;
    }

    /* renamed from: a */
    public static byte[] m130879a(byte[] bArr, byte[] bArr2, boolean z11, int i11, int i12) {
        byte[] bArr3;
        int i13;
        if (i11 >= 0 && i11 <= bArr2.length && i11 + i12 <= bArr2.length) {
            if (z11) {
                bArr3 = bArr2;
                i13 = i11;
            } else {
                bArr3 = new byte[i12];
                i13 = 0;
            }
            C32164ar c32164ar = new C32164ar();
            c32164ar.m130874a(bArr);
            c32164ar.m130872a();
            for (int i14 = 0; i14 < i12; i14++) {
                bArr3[i13 + i14] = (byte) (bArr2[i11 + i14] ^ c32164ar.m130880a());
            }
            return bArr3;
        }
        throw new IllegalArgumentException("start = " + i11 + " len = " + i12);
    }

    /* renamed from: a */
    public static byte[] m130877a(byte[] bArr, String str) {
        return m130878a(bArr, C31893ay.m128721a(str));
    }

    /* renamed from: a */
    public static byte[] m130876a(String str, String str2) {
        byte[] bArrM128721a = C31893ay.m128721a(str);
        byte[] bytes = str2.getBytes();
        byte[] bArr = new byte[bArrM128721a.length + 1 + bytes.length];
        for (int i11 = 0; i11 < bArrM128721a.length; i11++) {
            bArr[i11] = bArrM128721a[i11];
        }
        bArr[bArrM128721a.length] = 95;
        for (int i12 = 0; i12 < bytes.length; i12++) {
            bArr[bArrM128721a.length + 1 + i12] = bytes[i12];
        }
        return bArr;
    }
}

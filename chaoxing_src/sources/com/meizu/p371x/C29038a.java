package com.meizu.p371x;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C29038a {

    /* renamed from: a */
    private static final byte[] f109361a = {65, 66, 67, 68, 69, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7836i0, InterfaceC3877j.a.f7838j0, 73, InterfaceC3877j.a.f7850p0, 75, 76, 77, 78, ASN1.TAG_ApplIdentifier, 80, ASN1.TAG_ApplPath, 82, 83, 84, 85, 86, 87, 88, 89, 90, ASN1.TAG_ApplTemplate, 98, ISO7816.SW1_63, 100, 101, 102, 103, 104, InterfaceC3877j.a.f7856s0, 106, 107, 108, InterfaceC3877j.a.f7858t0, 110, 111, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7866x0, InterfaceC3877j.a.f7868y0, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, InterfaceC3877j.a.f7824c0};

    /* renamed from: b */
    private static final byte[] f109362b = {65, 66, 67, 68, 69, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7836i0, InterfaceC3877j.a.f7838j0, 73, InterfaceC3877j.a.f7850p0, 75, 76, 77, 78, ASN1.TAG_ApplIdentifier, 80, ASN1.TAG_ApplPath, 82, 83, 84, 85, 86, 87, 88, 89, 90, ASN1.TAG_ApplTemplate, 98, ISO7816.SW1_63, 100, 101, 102, 103, 104, InterfaceC3877j.a.f7856s0, 106, 107, 108, InterfaceC3877j.a.f7858t0, 110, 111, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7866x0, InterfaceC3877j.a.f7868y0, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* renamed from: a */
    public static byte[] m116421a(String str) {
        int i11;
        char cCharAt;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i12 = (int) ((length * 6) / 8);
        byte[] bArr = new byte[i12];
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            char cCharAt2 = str.charAt(i16);
            if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                i11 = cCharAt2 - 'A';
            } else if (cCharAt2 >= 'a' && cCharAt2 <= 'z') {
                i11 = cCharAt2 - 'G';
            } else if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                i11 = cCharAt2 + 4;
            } else if (cCharAt2 != '+' && cCharAt2 != '-') {
                if (cCharAt2 != '/' && cCharAt2 != '_') {
                    if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                        return null;
                    }
                } else {
                    i11 = 63;
                }
            } else {
                i11 = 62;
            }
            i15 = (i15 << 6) | ((byte) i11);
            i13++;
            if (i13 % 4 == 0) {
                bArr[i14] = (byte) (i15 >> 16);
                int i17 = i14 + 2;
                bArr[i14 + 1] = (byte) (i15 >> 8);
                i14 += 3;
                bArr[i17] = (byte) i15;
            }
        }
        int i18 = i13 % 4;
        if (i18 == 1) {
            return null;
        }
        if (i18 == 2) {
            bArr[i14] = (byte) ((i15 << 12) >> 16);
            i14++;
        } else if (i18 == 3) {
            int i19 = i15 << 6;
            int i21 = i14 + 1;
            bArr[i14] = (byte) (i19 >> 16);
            i14 += 2;
            bArr[i21] = (byte) (i19 >> 8);
        }
        if (i14 == i12) {
            return bArr;
        }
        byte[] bArr2 = new byte[i14];
        System.arraycopy(bArr, 0, bArr2, 0, i14);
        return bArr2;
    }
}

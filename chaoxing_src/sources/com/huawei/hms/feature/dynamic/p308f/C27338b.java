package com.huawei.hms.feature.dynamic.p308f;

import com.alibaba.fastjson2.InterfaceC3877j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.feature.dynamic.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27338b {

    /* renamed from: a */
    public static final char[] f103019a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    public static final char[] f103020b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static char[] m109838a(byte[] bArr) {
        return m109839a(bArr, false);
    }

    /* renamed from: a */
    public static char[] m109839a(byte[] bArr, boolean z11) {
        return m109840a(bArr, z11 ? f103020b : f103019a);
    }

    /* renamed from: b */
    public static String m109841b(byte[] bArr, boolean z11) {
        return new String(m109839a(bArr, z11));
    }

    /* renamed from: a */
    public static char[] m109840a(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            cArr2[i11] = cArr[(b11 & InterfaceC3877j.a.f7822b0) >>> 4];
            i11 += 2;
            cArr2[i12] = cArr[b11 & 15];
        }
        return cArr2;
    }
}

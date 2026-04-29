package com.efs.sdk.memleaksdk.monitor.internal;

import java.nio.charset.Charset;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
final class C25678x {

    /* renamed from: a */
    public static final Charset f98191a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static void m105040a(long j11, long j12, long j13) {
        if ((j12 | j13) < 0 || j12 > j11 || j11 - j12 < j13) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j11), Long.valueOf(j12), Long.valueOf(j13)));
        }
    }

    /* renamed from: a */
    public static boolean m105041a(byte[] bArr, int i11, byte[] bArr2, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            if (bArr[i14 + i11] != bArr2[i14 + i12]) {
                return false;
            }
        }
        return true;
    }
}

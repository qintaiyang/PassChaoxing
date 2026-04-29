package com.meizu.p371x;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C29052o {

    /* renamed from: a */
    public static final Charset f109397a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static void m116482a(long j11, long j12, long j13) {
        if ((j12 | j13) < 0 || j12 > j11 || j11 - j12 < j13) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j11), Long.valueOf(j12), Long.valueOf(j13)));
        }
    }

    /* renamed from: a */
    public static void m116483a(Throwable th2) throws Throwable {
        m116485b(th2);
    }

    /* renamed from: a */
    public static boolean m116484a(byte[] bArr, int i11, byte[] bArr2, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            if (bArr[i14 + i11] != bArr2[i14 + i12]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private static <T extends Throwable> void m116485b(Throwable th2) throws Throwable {
        throw th2;
    }
}

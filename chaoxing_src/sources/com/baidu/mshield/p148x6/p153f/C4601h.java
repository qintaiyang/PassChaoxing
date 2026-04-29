package com.baidu.mshield.p148x6.p153f;

import com.baidu.mshield.p122b.p128f.C4518a;
import com.baidu.mshield.p122b.p128f.C4523f;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4601h {
    /* renamed from: a */
    public static String m12698a(int i9) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < i9; i10++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static byte[] m12700b(byte[] bArr, byte[] bArr2) {
        byte[] bArrM12046b = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM12046b = C4518a.m12046b(bArr, bArr2);
                    if (bArrM12046b == null) {
                        return bArrM12046b;
                    }
                    int length = bArrM12046b.length;
                    return bArrM12046b;
                }
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
        return bArrM12046b;
    }

    /* renamed from: c */
    public static byte[] m12701c(byte[] bArr, byte[] bArr2) {
        byte[] bArrM12064a = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM12064a = C4523f.m12064a(bArr, bArr2);
                    if (bArrM12064a == null) {
                        return bArrM12064a;
                    }
                    int length = bArrM12064a.length;
                    return bArrM12064a;
                }
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
        return bArrM12064a;
    }

    /* renamed from: d */
    public static byte[] m12702d(byte[] bArr, byte[] bArr2) {
        byte[] bArrM12065b = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM12065b = C4523f.m12065b(bArr, bArr2);
                    if (bArrM12065b == null) {
                        return bArrM12065b;
                    }
                    int length = bArrM12065b.length;
                    return bArrM12065b;
                }
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
        return bArrM12065b;
    }

    /* renamed from: a */
    public static byte[] m12699a(byte[] bArr, byte[] bArr2) {
        byte[] bArrM12045a = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM12045a = C4518a.m12045a(bArr, bArr2);
                    if (bArrM12045a == null) {
                        return bArrM12045a;
                    }
                    int length = bArrM12045a.length;
                    return bArrM12045a;
                }
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
        return bArrM12045a;
    }
}

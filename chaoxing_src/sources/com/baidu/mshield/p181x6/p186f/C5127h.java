package com.baidu.mshield.p181x6.p186f;

import com.baidu.mshield.p155b.p161f.C5044a;
import com.baidu.mshield.p155b.p161f.C5049f;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5127h {
    /* renamed from: a */
    public static String m15979a(int i11) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < i11; i12++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static byte[] m15981b(byte[] bArr, byte[] bArr2) {
        byte[] bArrM15327b = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM15327b = C5044a.m15327b(bArr, bArr2);
                    if (bArrM15327b == null) {
                        return bArrM15327b;
                    }
                    int length = bArrM15327b.length;
                    return bArrM15327b;
                }
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
        return bArrM15327b;
    }

    /* renamed from: c */
    public static byte[] m15982c(byte[] bArr, byte[] bArr2) {
        byte[] bArrM15345a = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM15345a = C5049f.m15345a(bArr, bArr2);
                    if (bArrM15345a == null) {
                        return bArrM15345a;
                    }
                    int length = bArrM15345a.length;
                    return bArrM15345a;
                }
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
        return bArrM15345a;
    }

    /* renamed from: d */
    public static byte[] m15983d(byte[] bArr, byte[] bArr2) {
        byte[] bArrM15346b = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM15346b = C5049f.m15346b(bArr, bArr2);
                    if (bArrM15346b == null) {
                        return bArrM15346b;
                    }
                    int length = bArrM15346b.length;
                    return bArrM15346b;
                }
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
        return bArrM15346b;
    }

    /* renamed from: a */
    public static byte[] m15980a(byte[] bArr, byte[] bArr2) {
        byte[] bArrM15326a = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    bArrM15326a = C5044a.m15326a(bArr, bArr2);
                    if (bArrM15326a == null) {
                        return bArrM15326a;
                    }
                    int length = bArrM15326a.length;
                    return bArrM15326a;
                }
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
        return bArrM15326a;
    }
}

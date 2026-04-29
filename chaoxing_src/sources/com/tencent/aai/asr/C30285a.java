package com.tencent.aai.asr;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.aai.asr.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30285a {

    /* renamed from: a */
    public static volatile C30285a f115238a;

    /* renamed from: b */
    public static long f115239b;

    /* renamed from: a */
    public int m122610a(short[] sArr, byte[] bArr) {
        synchronized (C30285a.class) {
            try {
                long j11 = f115239b;
                if (j11 == 0) {
                    return -1;
                }
                return QcloudAsrRealtimeUtilsNative.encode(j11, sArr, bArr);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static C30285a m122608a() {
        if (f115238a == null) {
            synchronized (C30285a.class) {
                try {
                    if (f115238a == null) {
                        f115238a = new C30285a();
                        long j11 = f115239b;
                        if (j11 != 0) {
                            QcloudAsrRealtimeUtilsNative.uninit(j11);
                        }
                        f115239b = QcloudAsrRealtimeUtilsNative.init(16000, 1);
                    }
                } finally {
                }
            }
        }
        return f115238a;
    }

    /* renamed from: b */
    public static void m122609b() {
        synchronized (C30285a.class) {
            try {
                if (f115238a != null) {
                    f115238a = null;
                    long j11 = f115239b;
                    if (j11 != 0) {
                        QcloudAsrRealtimeUtilsNative.uninit(j11);
                        f115239b = 0L;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

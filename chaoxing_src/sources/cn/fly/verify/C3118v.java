package cn.fly.verify;

import android.util.Log;
import cn.fly.tools.log.NLog;

/* renamed from: cn.fly.verify.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3118v {

    /* renamed from: a */
    private static NLog f5084a;

    /* renamed from: a */
    public static NLog m5855a(String str, int i9) {
        try {
            f5084a = NLog.getInstance(str, i9, "cn.fly.verify");
        } catch (Throwable th) {
            Log.d("[FlyVerify] ==>%s", "SLog init error", th);
        }
        return f5084a;
    }

    /* renamed from: a */
    public static void m5856a(String str) {
        NLog nLog = f5084a;
        if (nLog != null) {
            nLog.m4628d("[FlyVerify] ==>%s", str);
        }
    }

    /* renamed from: a */
    public static void m5857a(Throwable th) {
        NLog nLog = f5084a;
        if (nLog != null) {
            nLog.m4629d(th);
        }
    }

    /* renamed from: a */
    public static void m5858a(Throwable th, String str) {
        NLog nLog = f5084a;
        if (nLog != null) {
            nLog.m4630d(th, "[FlyVerify] ==>%s", str);
        }
    }
}

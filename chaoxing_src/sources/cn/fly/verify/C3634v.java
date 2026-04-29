package cn.fly.verify;

import android.util.Log;
import cn.fly.tools.log.NLog;

/* renamed from: cn.fly.verify.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3634v {

    /* renamed from: a */
    private static NLog f6791a;

    /* renamed from: a */
    public static NLog m9146a(String str, int i11) {
        try {
            f6791a = NLog.getInstance(str, i11, "cn.fly.verify");
        } catch (Throwable th2) {
            Log.d("[FlyVerify] ==>%s", "SLog init error", th2);
        }
        return f6791a;
    }

    /* renamed from: a */
    public static void m9147a(String str) {
        NLog nLog = f6791a;
        if (nLog != null) {
            nLog.m7919d("[FlyVerify] ==>%s", str);
        }
    }

    /* renamed from: a */
    public static void m9148a(Throwable th2) {
        NLog nLog = f6791a;
        if (nLog != null) {
            nLog.m7920d(th2);
        }
    }

    /* renamed from: a */
    public static void m9149a(Throwable th2, String str) {
        NLog nLog = f6791a;
        if (nLog != null) {
            nLog.m7921d(th2, "[FlyVerify] ==>%s", str);
        }
    }
}

package cn.fly.commons;

import android.os.Looper;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FlyMeta implements PublicMemberKeeper {
    public static <T> T get(FlyProduct flyProduct, String str, Class<T> cls) {
        return (T) get(flyProduct, str, cls, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T get(FlyProduct flyProduct, String str, Class<T> cls, T t11) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            FlyLog.getInstance().m7935w("WARNING: gt mta in main: key = " + str);
        }
        Object objM6969a = C3397x.m6969a(str, cls, flyProduct);
        T tM6968a = objM6969a;
        if (objM6969a == 0) {
            tM6968a = C3397x.m6968a(str);
        }
        if (tM6968a != null) {
            t11 = tM6968a;
        }
        FlyLog.getInstance().m7919d("MTA p: " + flyProduct + ", [" + str + ": " + t11 + "]", new Object[0]);
        return t11;
    }
}

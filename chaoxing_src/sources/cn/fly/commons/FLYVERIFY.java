package cn.fly.commons;

import android.os.Looper;
import cn.fly.FlySDK;
import cn.fly.tools.proguard.ClassKeeper;
import cn.fly.verify.C3580f;
import cn.fly.verify.C3589n;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FLYVERIFY implements FlyProduct, ClassKeeper {
    public static AtomicBoolean hasInit = new AtomicBoolean();

    @Override // cn.fly.commons.FlyProduct
    public int getSdkver() {
        return C3580f.f6571a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void config() {
        if (!FlySDK.isForb() && hasInit.compareAndSet(false, true)) {
            C3589n.m8927a();
        }
    }

    @Override // cn.fly.commons.FlyProduct
    public String getProductTag() {
        init();
        return "FLYVERIFY";
    }

    public void init() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try {
                new Thread() { // from class: cn.fly.commons.FLYVERIFY.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            FLYVERIFY.this.config();
                        } catch (Throwable unused) {
                        }
                    }
                }.start();
            } catch (Throwable unused) {
            }
        } else {
            config();
        }
    }
}

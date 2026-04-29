package cn.fly.tools.utils;

import android.text.TextUtils;
import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.tools.utils.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3525j extends Thread {
    public AbstractC3525j() {
    }

    /* renamed from: a */
    public abstract void mo6390a() throws Throwable;

    /* renamed from: a */
    public void mo7261a(Throwable th2) {
        FlyLog.getInstance().m7920d(th2);
    }

    public AbstractC3525j(String str) {
        if (TextUtils.isEmpty("M-")) {
            return;
        }
        setName("M-" + str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            mo6390a();
        } catch (Throwable th2) {
            mo7261a(th2);
        }
    }
}

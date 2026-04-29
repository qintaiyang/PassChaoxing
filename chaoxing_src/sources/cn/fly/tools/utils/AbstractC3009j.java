package cn.fly.tools.utils;

import android.text.TextUtils;
import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.tools.utils.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3009j extends Thread {
    public AbstractC3009j() {
    }

    /* renamed from: a */
    public abstract void mo3099a() throws Throwable;

    /* renamed from: a */
    public void mo3970a(Throwable th) {
        FlyLog.getInstance().m4629d(th);
    }

    public AbstractC3009j(String str) {
        if (TextUtils.isEmpty("M-")) {
            return;
        }
        setName("M-" + str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            mo3099a();
        } catch (Throwable th) {
            mo3970a(th);
        }
    }
}

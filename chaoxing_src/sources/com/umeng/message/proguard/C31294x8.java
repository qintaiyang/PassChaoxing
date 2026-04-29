package com.umeng.message.proguard;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.x8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31294x8 {

    /* renamed from: a */
    public Boolean f120365a;

    /* renamed from: b */
    public boolean f120366b;

    /* renamed from: c */
    public Handler f120367c;

    /* renamed from: a */
    public final void m126890a(int i11, String str, String str2) {
        Handler handlerM126889a;
        if (i11 < 4 || str2 == null || (handlerM126889a = m126889a()) == null) {
            return;
        }
        handlerM126889a.obtainMessage(1, new C31288x2(System.currentTimeMillis(), Process.myPid(), Thread.currentThread().getId(), i11, str, str2)).sendToTarget();
    }

    /* renamed from: b */
    public final boolean m126891b() {
        if (!AbstractC31273v9.f120311f) {
            return false;
        }
        if (this.f120365a == null) {
            this.f120365a = Boolean.valueOf(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126878a(false, "l_u_e"));
        }
        return this.f120365a.booleanValue();
    }

    /* renamed from: a */
    public final Handler m126889a() {
        Handler handler;
        Handler handler2 = this.f120367c;
        if (handler2 != null) {
            return handler2;
        }
        synchronized (this) {
            try {
                if (this.f120367c == null) {
                    try {
                        HandlerThread handlerThread = new HandlerThread("upush_log", 10);
                        handlerThread.start();
                        this.f120367c = new Handler(handlerThread.getLooper(), new C31293x7(this));
                    } catch (Throwable th2) {
                        UPLog.m126625e("Log", th2);
                    }
                }
                handler = this.f120367c;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return handler;
    }
}

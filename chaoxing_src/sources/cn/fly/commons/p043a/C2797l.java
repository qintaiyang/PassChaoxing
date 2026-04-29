package cn.fly.commons.p043a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import cn.fly.commons.C2804ac;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2857d;
import cn.fly.commons.C2875r;
import cn.fly.tools.FlyHandlerThread;
import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.commons.a.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2797l implements Handler.Callback {

    /* renamed from: a */
    private static C2797l f3033a = new C2797l();

    /* renamed from: b */
    private Handler f3034b;

    /* renamed from: a */
    public static C2797l m3049a() {
        return f3033a;
    }

    /* renamed from: b */
    public Handler m3059b() {
        return this.f3034b;
    }

    /* renamed from: c */
    public Looper m3061c() {
        Handler handler = this.f3034b;
        if (handler != null) {
            return handler.getLooper();
        }
        return null;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        AbstractRunnableC2788c abstractRunnableC2788c;
        try {
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
        if (message.arg2 != -1 && !C2811c.m3274e()) {
            Message messageObtain = Message.obtain();
            messageObtain.copyFrom(message);
            m3051a(messageObtain, 60000L);
            return false;
        }
        int i9 = message.what;
        if (i9 == 1003 || i9 == 1004 || i9 == 1006) {
            Runnable runnable = (Runnable) message.obj;
            if (runnable != null) {
                C2804ac.f3081b.execute(runnable);
            }
        } else if (i9 == 1002) {
            C2857d.b bVar = (C2857d.b) message.obj;
            if (bVar != null) {
                if (!bVar.f3331a) {
                    bVar.f3331a = true;
                }
                C2804ac.f3081b.execute(bVar);
                int i10 = message.arg1;
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 1002;
                messageObtain2.obj = bVar;
                messageObtain2.arg1 = i10;
                m3051a(messageObtain2, i10 * 1000);
            }
        } else if (i9 == 1005 || i9 == 1007) {
            Runnable runnable2 = (Runnable) message.obj;
            if (runnable2 != null) {
                C2804ac.f3080a.execute(runnable2);
            }
        } else if ((i9 >= 10000 || i9 < -10000) && (abstractRunnableC2788c = (AbstractRunnableC2788c) message.obj) != null) {
            abstractRunnableC2788c.m2996i();
        }
        return false;
    }

    /* renamed from: e */
    private boolean m3054e() {
        return this.f3034b != null;
    }

    /* renamed from: a */
    public <T extends AbstractRunnableC2788c> void m3056a(long j9, T t9, int i9) {
        m3057a(j9, t9, i9, true);
    }

    /* renamed from: b */
    public boolean m3060b(long j9, Runnable runnable) {
        return m3053b(1005, j9, runnable);
    }

    private C2797l() {
        String str;
        if (!TextUtils.isEmpty("M-")) {
            str = "M-H-" + m3050a("004Bgdidilig");
        } else {
            str = null;
        }
        this.f3034b = FlyHandlerThread.newHandler(str, this);
    }

    /* renamed from: b */
    private boolean m3053b(int i9, long j9, Runnable runnable) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i9;
        messageObtain.obj = runnable;
        m3051a(messageObtain, j9);
        return true;
    }

    /* renamed from: a */
    public <T extends AbstractRunnableC2788c> void m3057a(long j9, T t9, int i9, boolean z9) {
        if (m3054e()) {
            int iM3048a = m3048a((C2797l) t9);
            if (i9 == 1) {
                this.f3034b.removeMessages(iM3048a);
            } else if (i9 == 2 && this.f3034b.hasMessages(iM3048a)) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = iM3048a;
            messageObtain.obj = t9;
            if (!z9) {
                messageObtain.arg2 = -1;
            }
            m3051a(messageObtain, j9 * 1000);
        }
    }

    /* renamed from: c */
    public void m3062c(long j9, Runnable runnable) {
        if (!m3054e() || this.f3034b.hasMessages(PointerIconCompat.TYPE_CROSSHAIR)) {
            return;
        }
        m3053b(PointerIconCompat.TYPE_CROSSHAIR, j9, runnable);
    }

    /* renamed from: d */
    public void m3063d() {
        if (m3054e()) {
            this.f3034b.removeMessages(1002);
        }
    }

    /* renamed from: a */
    public boolean m3058a(long j9, Runnable runnable) {
        return m3052a(1003, j9 * 1000, runnable);
    }

    /* renamed from: a */
    public void m3055a(long j9, int i9, C2857d.b bVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1002;
        messageObtain.arg1 = i9;
        messageObtain.obj = bVar;
        m3051a(messageObtain, j9 * 1000);
    }

    /* renamed from: a */
    private boolean m3052a(int i9, long j9, Runnable runnable) {
        if (!m3054e()) {
            return true;
        }
        if (this.f3034b.hasMessages(i9)) {
            return false;
        }
        m3053b(i9, j9, runnable);
        return true;
    }

    /* renamed from: a */
    private <T extends AbstractRunnableC2788c> int m3048a(T t9) {
        int iM2999l = t9.m2999l();
        return iM2999l > 0 ? iM2999l + 10000 : iM2999l - 10000;
    }

    /* renamed from: a */
    private void m3051a(Message message, long j9) {
        if (m3054e()) {
            if (j9 > 0) {
                this.f3034b.sendMessageDelayed(message, j9);
            } else {
                this.f3034b.sendMessage(message);
            }
        }
    }

    /* renamed from: a */
    public static String m3050a(String str) {
        return C2875r.m3626a(str, 100);
    }
}

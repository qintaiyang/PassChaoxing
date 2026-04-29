package cn.fly.commons.p028a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import cn.fly.commons.C2721ac;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2774d;
import cn.fly.commons.C2792r;
import cn.fly.tools.FlyHandlerThread;
import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.commons.a.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2714l implements Handler.Callback {

    /* renamed from: a */
    private static C2714l f2791a = new C2714l();

    /* renamed from: b */
    private Handler f2792b;

    /* renamed from: a */
    public static C2714l m2749a() {
        return f2791a;
    }

    /* renamed from: b */
    public Handler m2759b() {
        return this.f2792b;
    }

    /* renamed from: c */
    public Looper m2761c() {
        Handler handler = this.f2792b;
        if (handler != null) {
            return handler.getLooper();
        }
        return null;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        AbstractRunnableC2705c abstractRunnableC2705c;
        try {
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        if (message.arg2 != -1 && !C2728c.m2986e()) {
            Message messageObtain = Message.obtain();
            messageObtain.copyFrom(message);
            m2751a(messageObtain, 60000L);
            return false;
        }
        int i2 = message.what;
        if (i2 == 1003 || i2 == 1004 || i2 == 1006) {
            Runnable runnable = (Runnable) message.obj;
            if (runnable != null) {
                C2721ac.f2839b.execute(runnable);
            }
        } else if (i2 == 1002) {
            C2774d.b bVar = (C2774d.b) message.obj;
            if (bVar != null) {
                if (!bVar.f3089a) {
                    bVar.f3089a = true;
                }
                C2721ac.f2839b.execute(bVar);
                int i3 = message.arg1;
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = PointerIconCompat.TYPE_HAND;
                messageObtain2.obj = bVar;
                messageObtain2.arg1 = i3;
                m2751a(messageObtain2, i3 * 1000);
            }
        } else if (i2 == 1005 || i2 == 1007) {
            Runnable runnable2 = (Runnable) message.obj;
            if (runnable2 != null) {
                C2721ac.f2838a.execute(runnable2);
            }
        } else if ((i2 >= 10000 || i2 < -10000) && (abstractRunnableC2705c = (AbstractRunnableC2705c) message.obj) != null) {
            abstractRunnableC2705c.m2691i();
        }
        return false;
    }

    /* renamed from: e */
    private boolean m2754e() {
        return this.f2792b != null;
    }

    /* renamed from: a */
    public <T extends AbstractRunnableC2705c> void m2756a(long j2, T t2, int i2) {
        m2757a(j2, t2, i2, true);
    }

    /* renamed from: b */
    public boolean m2760b(long j2, Runnable runnable) {
        return m2753b(1005, j2, runnable);
    }

    private C2714l() {
        String str;
        if (!TextUtils.isEmpty("M-")) {
            str = "M-H-" + m2750a("004Bgdidilig");
        } else {
            str = null;
        }
        this.f2792b = FlyHandlerThread.newHandler(str, this);
    }

    /* renamed from: b */
    private boolean m2753b(int i2, long j2, Runnable runnable) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        messageObtain.obj = runnable;
        m2751a(messageObtain, j2);
        return true;
    }

    /* renamed from: a */
    public <T extends AbstractRunnableC2705c> void m2757a(long j2, T t2, int i2, boolean z) {
        if (m2754e()) {
            int iM2748a = m2748a((C2714l) t2);
            if (i2 == 1) {
                this.f2792b.removeMessages(iM2748a);
            } else if (i2 == 2 && this.f2792b.hasMessages(iM2748a)) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = iM2748a;
            messageObtain.obj = t2;
            if (!z) {
                messageObtain.arg2 = -1;
            }
            m2751a(messageObtain, j2 * 1000);
        }
    }

    /* renamed from: c */
    public void m2762c(long j2, Runnable runnable) {
        if (!m2754e() || this.f2792b.hasMessages(PointerIconCompat.TYPE_CROSSHAIR)) {
            return;
        }
        m2753b(PointerIconCompat.TYPE_CROSSHAIR, j2, runnable);
    }

    /* renamed from: d */
    public void m2763d() {
        if (m2754e()) {
            this.f2792b.removeMessages(PointerIconCompat.TYPE_HAND);
        }
    }

    /* renamed from: a */
    public boolean m2758a(long j2, Runnable runnable) {
        return m2752a(PointerIconCompat.TYPE_HELP, j2 * 1000, runnable);
    }

    /* renamed from: a */
    public void m2755a(long j2, int i2, C2774d.b bVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = PointerIconCompat.TYPE_HAND;
        messageObtain.arg1 = i2;
        messageObtain.obj = bVar;
        m2751a(messageObtain, j2 * 1000);
    }

    /* renamed from: a */
    private boolean m2752a(int i2, long j2, Runnable runnable) {
        if (!m2754e()) {
            return true;
        }
        if (this.f2792b.hasMessages(i2)) {
            return false;
        }
        m2753b(i2, j2, runnable);
        return true;
    }

    /* renamed from: a */
    private <T extends AbstractRunnableC2705c> int m2748a(T t2) {
        int iM2694l = t2.m2694l();
        return iM2694l > 0 ? iM2694l + 10000 : iM2694l - 10000;
    }

    /* renamed from: a */
    private void m2751a(Message message, long j2) {
        if (m2754e()) {
            if (j2 > 0) {
                this.f2792b.sendMessageDelayed(message, j2);
            } else {
                this.f2792b.sendMessage(message);
            }
        }
    }

    /* renamed from: a */
    public static String m2750a(String str) {
        return C2792r.m3354a(str, 100);
    }
}

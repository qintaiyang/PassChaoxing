package cn.fly.commons.p076a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.fly.commons.C3320ac;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3373d;
import cn.fly.commons.C3391r;
import cn.fly.tools.FlyHandlerThread;
import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.commons.a.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3313l implements Handler.Callback {

    /* renamed from: a */
    private static C3313l f4740a = new C3313l();

    /* renamed from: b */
    private Handler f4741b;

    /* renamed from: a */
    public static C3313l m6340a() {
        return f4740a;
    }

    /* renamed from: b */
    public Handler m6350b() {
        return this.f4741b;
    }

    /* renamed from: c */
    public Looper m6352c() {
        Handler handler = this.f4741b;
        if (handler != null) {
            return handler.getLooper();
        }
        return null;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        AbstractRunnableC3304c abstractRunnableC3304c;
        try {
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
        if (message.arg2 != -1 && !C3327c.m6565e()) {
            Message messageObtain = Message.obtain();
            messageObtain.copyFrom(message);
            m6342a(messageObtain, 60000L);
            return false;
        }
        int i11 = message.what;
        if (i11 == 1003 || i11 == 1004 || i11 == 1006) {
            Runnable runnable = (Runnable) message.obj;
            if (runnable != null) {
                C3320ac.f4788b.execute(runnable);
            }
        } else if (i11 == 1002) {
            C3373d.b bVar = (C3373d.b) message.obj;
            if (bVar != null) {
                if (!bVar.f5038a) {
                    bVar.f5038a = true;
                }
                C3320ac.f4788b.execute(bVar);
                int i12 = message.arg1;
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 1002;
                messageObtain2.obj = bVar;
                messageObtain2.arg1 = i12;
                m6342a(messageObtain2, i12 * 1000);
            }
        } else if (i11 == 1005 || i11 == 1007) {
            Runnable runnable2 = (Runnable) message.obj;
            if (runnable2 != null) {
                C3320ac.f4787a.execute(runnable2);
            }
        } else if ((i11 >= 10000 || i11 < -10000) && (abstractRunnableC3304c = (AbstractRunnableC3304c) message.obj) != null) {
            abstractRunnableC3304c.m6287i();
        }
        return false;
    }

    /* renamed from: e */
    private boolean m6345e() {
        return this.f4741b != null;
    }

    /* renamed from: a */
    public <T extends AbstractRunnableC3304c> void m6347a(long j11, T t11, int i11) {
        m6348a(j11, t11, i11, true);
    }

    /* renamed from: b */
    public boolean m6351b(long j11, Runnable runnable) {
        return m6344b(1005, j11, runnable);
    }

    private C3313l() {
        String str;
        if (!TextUtils.isEmpty("M-")) {
            str = "M-H-" + m6341a("004Bgdidilig");
        } else {
            str = null;
        }
        this.f4741b = FlyHandlerThread.newHandler(str, this);
    }

    /* renamed from: b */
    private boolean m6344b(int i11, long j11, Runnable runnable) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i11;
        messageObtain.obj = runnable;
        m6342a(messageObtain, j11);
        return true;
    }

    /* renamed from: a */
    public <T extends AbstractRunnableC3304c> void m6348a(long j11, T t11, int i11, boolean z11) {
        if (m6345e()) {
            int iM6339a = m6339a((C3313l) t11);
            if (i11 == 1) {
                this.f4741b.removeMessages(iM6339a);
            } else if (i11 == 2 && this.f4741b.hasMessages(iM6339a)) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = iM6339a;
            messageObtain.obj = t11;
            if (!z11) {
                messageObtain.arg2 = -1;
            }
            m6342a(messageObtain, j11 * 1000);
        }
    }

    /* renamed from: c */
    public void m6353c(long j11, Runnable runnable) {
        if (!m6345e() || this.f4741b.hasMessages(1007)) {
            return;
        }
        m6344b(1007, j11, runnable);
    }

    /* renamed from: d */
    public void m6354d() {
        if (m6345e()) {
            this.f4741b.removeMessages(1002);
        }
    }

    /* renamed from: a */
    public boolean m6349a(long j11, Runnable runnable) {
        return m6343a(1003, j11 * 1000, runnable);
    }

    /* renamed from: a */
    public void m6346a(long j11, int i11, C3373d.b bVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1002;
        messageObtain.arg1 = i11;
        messageObtain.obj = bVar;
        m6342a(messageObtain, j11 * 1000);
    }

    /* renamed from: a */
    private boolean m6343a(int i11, long j11, Runnable runnable) {
        if (!m6345e()) {
            return true;
        }
        if (this.f4741b.hasMessages(i11)) {
            return false;
        }
        m6344b(i11, j11, runnable);
        return true;
    }

    /* renamed from: a */
    private <T extends AbstractRunnableC3304c> int m6339a(T t11) {
        int iM6290l = t11.m6290l();
        return iM6290l > 0 ? iM6290l + 10000 : iM6290l - 10000;
    }

    /* renamed from: a */
    private void m6342a(Message message, long j11) {
        if (m6345e()) {
            if (j11 > 0) {
                this.f4741b.sendMessageDelayed(message, j11);
            } else {
                this.f4741b.sendMessage(message);
            }
        }
    }

    /* renamed from: a */
    public static String m6341a(String str) {
        return C3391r.m6917a(str, 100);
    }
}

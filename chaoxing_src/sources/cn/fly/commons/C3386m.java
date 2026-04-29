package cn.fly.commons;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyHandlerThread;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.ActivityTracker;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: cn.fly.commons.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3386m {

    /* renamed from: a */
    private static C3386m f5107a;

    /* renamed from: c */
    private volatile Handler f5109c;

    /* renamed from: f */
    private volatile long f5112f;

    /* renamed from: b */
    private final HashSet<InterfaceC3385l> f5108b = new HashSet<>();

    /* renamed from: d */
    private String f5110d = null;

    /* renamed from: e */
    private volatile long f5111e = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m6892d() {
        ActivityTracker.getInstance(FlySDK.getContext()).addTracker(new ActivityTracker.Tracker() { // from class: cn.fly.commons.FBManager$2
            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onDestroyed(Activity activity) {
                if (this.f4661a.f5111e > 0) {
                    onStopped(activity);
                }
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onResumed(Activity activity) {
                try {
                    this.f4661a.f5112f = SystemClock.elapsedRealtime();
                    if (this.f4661a.f5111e == 0) {
                        this.f4661a.f5111e = SystemClock.elapsedRealtime();
                        if (this.f4661a.f5109c != null) {
                            this.f4661a.f5109c.sendEmptyMessage(1);
                        }
                    }
                    this.f4661a.f5110d = activity == null ? null : activity.toString();
                } catch (Throwable unused) {
                }
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onStopped(Activity activity) {
                try {
                    if (this.f4661a.f5110d != null) {
                        if (!this.f4661a.f5110d.equals(activity == null ? null : activity.toString())) {
                            return;
                        }
                    }
                    if (this.f4661a.f5109c != null) {
                        long jElapsedRealtime = this.f4661a.f5111e > 0 ? SystemClock.elapsedRealtime() - this.f4661a.f5111e : 0L;
                        Message message = new Message();
                        message.what = 2;
                        message.obj = Long.valueOf(jElapsedRealtime);
                        this.f4661a.f5109c.sendMessage(message);
                    }
                    this.f4661a.f5111e = 0L;
                    this.f4661a.f5110d = null;
                } catch (Throwable unused) {
                }
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onPaused(Activity activity) {
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onStarted(Activity activity) {
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onCreated(Activity activity, Bundle bundle) {
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onSaveInstanceState(Activity activity, Bundle bundle) {
            }
        });
    }

    /* renamed from: c */
    public long m6896c() {
        return this.f5112f;
    }

    private C3386m() {
        String str = null;
        this.f5112f = 0L;
        this.f5112f = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty("M-")) {
            str = "M-H-" + m6881a("004(iehljmjh");
        }
        this.f5109c = FlyHandlerThread.newHandler(str, new Handler.Callback() { // from class: cn.fly.commons.m.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i11 = message.what;
                if (i11 == 0) {
                    C3386m.this.f5111e = SystemClock.elapsedRealtime();
                    C3386m.this.m6886a(false);
                    C3386m.this.m6892d();
                } else if (i11 == 1) {
                    C3386m.this.m6886a(true);
                } else if (i11 == 2) {
                    C3386m.this.m6882a(((Long) message.obj).longValue(), true);
                } else if (i11 == 3) {
                    try {
                        InterfaceC3385l interfaceC3385l = (InterfaceC3385l) message.obj;
                        if (interfaceC3385l != null) {
                            C3386m.this.f5108b.add(interfaceC3385l);
                            interfaceC3385l.mo6315a(C3386m.this.f5111e > 0, true, 0L);
                        }
                    } catch (Throwable th2) {
                        FlyLog.getInstance().m7920d(th2);
                    }
                }
                return false;
            }
        });
    }

    /* renamed from: b */
    public boolean m6895b() {
        return this.f5111e == 0;
    }

    /* renamed from: a */
    public static synchronized C3386m m6879a() {
        try {
            if (f5107a == null) {
                C3386m c3386m = new C3386m();
                f5107a = c3386m;
                if (c3386m.f5109c != null) {
                    f5107a.f5109c.sendEmptyMessage(0);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f5107a;
    }

    /* renamed from: a */
    public void m6894a(InterfaceC3385l interfaceC3385l) {
        if (interfaceC3385l == null) {
            return;
        }
        synchronized (this.f5108b) {
            try {
                if (this.f5108b.contains(interfaceC3385l)) {
                    return;
                }
                if (this.f5109c != null) {
                    Message message = new Message();
                    message.what = 3;
                    message.obj = interfaceC3385l;
                    this.f5109c.sendMessage(message);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6886a(boolean z11) {
        if (z11) {
            m6887a(true, false, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6882a(long j11, boolean z11) {
        if (z11) {
            m6887a(false, false, j11);
        }
    }

    /* renamed from: a */
    private void m6887a(boolean z11, boolean z12, long j11) {
        synchronized (this.f5108b) {
            try {
                Iterator<InterfaceC3385l> it = this.f5108b.iterator();
                while (it.hasNext()) {
                    it.next().mo6315a(z11, z12, j11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static String m6881a(String str) {
        return C3391r.m6917a(str, 101);
    }
}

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
public class C2870m {

    /* renamed from: a */
    private static C2870m f3400a;

    /* renamed from: c */
    private volatile Handler f3402c;

    /* renamed from: f */
    private volatile long f3405f;

    /* renamed from: b */
    private final HashSet<InterfaceC2869l> f3401b = new HashSet<>();

    /* renamed from: d */
    private String f3403d = null;

    /* renamed from: e */
    private volatile long f3404e = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m3601d() {
        ActivityTracker.getInstance(FlySDK.getContext()).addTracker(new ActivityTracker.Tracker() { // from class: cn.fly.commons.FBManager$2
            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onDestroyed(Activity activity) {
                if (this.f2954a.f3404e > 0) {
                    onStopped(activity);
                }
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onResumed(Activity activity) {
                try {
                    this.f2954a.f3405f = SystemClock.elapsedRealtime();
                    if (this.f2954a.f3404e == 0) {
                        this.f2954a.f3404e = SystemClock.elapsedRealtime();
                        if (this.f2954a.f3402c != null) {
                            this.f2954a.f3402c.sendEmptyMessage(1);
                        }
                    }
                    this.f2954a.f3403d = activity == null ? null : activity.toString();
                } catch (Throwable unused) {
                }
            }

            @Override // cn.fly.tools.utils.ActivityTracker.Tracker
            public void onStopped(Activity activity) {
                try {
                    if (this.f2954a.f3403d != null) {
                        if (!this.f2954a.f3403d.equals(activity == null ? null : activity.toString())) {
                            return;
                        }
                    }
                    if (this.f2954a.f3402c != null) {
                        long jElapsedRealtime = this.f2954a.f3404e > 0 ? SystemClock.elapsedRealtime() - this.f2954a.f3404e : 0L;
                        Message message = new Message();
                        message.what = 2;
                        message.obj = Long.valueOf(jElapsedRealtime);
                        this.f2954a.f3402c.sendMessage(message);
                    }
                    this.f2954a.f3404e = 0L;
                    this.f2954a.f3403d = null;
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
    public long m3605c() {
        return this.f3405f;
    }

    private C2870m() {
        String str = null;
        this.f3405f = 0L;
        this.f3405f = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty("M-")) {
            str = "M-H-" + m3590a("004(iehljmjh");
        }
        this.f3402c = FlyHandlerThread.newHandler(str, new Handler.Callback() { // from class: cn.fly.commons.m.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i9 = message.what;
                if (i9 == 0) {
                    C2870m.this.f3404e = SystemClock.elapsedRealtime();
                    C2870m.this.m3595a(false);
                    C2870m.this.m3601d();
                } else if (i9 == 1) {
                    C2870m.this.m3595a(true);
                } else if (i9 == 2) {
                    C2870m.this.m3591a(((Long) message.obj).longValue(), true);
                } else if (i9 == 3) {
                    try {
                        InterfaceC2869l interfaceC2869l = (InterfaceC2869l) message.obj;
                        if (interfaceC2869l != null) {
                            C2870m.this.f3401b.add(interfaceC2869l);
                            interfaceC2869l.mo3024a(C2870m.this.f3404e > 0, true, 0L);
                        }
                    } catch (Throwable th) {
                        FlyLog.getInstance().m4629d(th);
                    }
                }
                return false;
            }
        });
    }

    /* renamed from: b */
    public boolean m3604b() {
        return this.f3404e == 0;
    }

    /* renamed from: a */
    public static synchronized C2870m m3588a() {
        try {
            if (f3400a == null) {
                C2870m c2870m = new C2870m();
                f3400a = c2870m;
                if (c2870m.f3402c != null) {
                    f3400a.f3402c.sendEmptyMessage(0);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3400a;
    }

    /* renamed from: a */
    public void m3603a(InterfaceC2869l interfaceC2869l) {
        if (interfaceC2869l == null) {
            return;
        }
        synchronized (this.f3401b) {
            try {
                if (this.f3401b.contains(interfaceC2869l)) {
                    return;
                }
                if (this.f3402c != null) {
                    Message message = new Message();
                    message.what = 3;
                    message.obj = interfaceC2869l;
                    this.f3402c.sendMessage(message);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3595a(boolean z9) {
        if (z9) {
            m3596a(true, false, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3591a(long j9, boolean z9) {
        if (z9) {
            m3596a(false, false, j9);
        }
    }

    /* renamed from: a */
    private void m3596a(boolean z9, boolean z10, long j9) {
        synchronized (this.f3401b) {
            try {
                Iterator<InterfaceC2869l> it = this.f3401b.iterator();
                while (it.hasNext()) {
                    it.next().mo3024a(z9, z10, j9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static String m3590a(String str) {
        return C2875r.m3626a(str, 101);
    }
}

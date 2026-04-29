package cn.fly.commons;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import cn.fly.FlySDK;
import cn.fly.tools.FlyHandlerThread;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.ActivityTracker;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: cn.fly.commons.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2787m {

    /* renamed from: a */
    private static C2787m f3158a;

    /* renamed from: c */
    private volatile Handler f3160c;

    /* renamed from: f */
    private volatile long f3163f;

    /* renamed from: b */
    private final HashSet<InterfaceC2786l> f3159b = new HashSet<>();

    /* renamed from: d */
    private String f3161d = null;

    /* renamed from: e */
    private volatile long f3162e = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m3329d() {
        ActivityTracker.getInstance(FlySDK.getContext()).addTracker(new ActivityTracker.Tracker() { // from class: cn.fly.commons.FBManager$2
            public void onDestroyed(Activity activity) {
                if (this.f2712a.f3162e > 0) {
                    onStopped(activity);
                }
            }

            public void onResumed(Activity activity) {
                try {
                    this.f2712a.f3163f = SystemClock.elapsedRealtime();
                    if (this.f2712a.f3162e == 0) {
                        this.f2712a.f3162e = SystemClock.elapsedRealtime();
                        if (this.f2712a.f3160c != null) {
                            this.f2712a.f3160c.sendEmptyMessage(1);
                        }
                    }
                    this.f2712a.f3161d = activity == null ? null : activity.toString();
                } catch (Throwable unused) {
                }
            }

            public void onStopped(Activity activity) {
                try {
                    if (this.f2712a.f3161d != null) {
                        if (!this.f2712a.f3161d.equals(activity == null ? null : activity.toString())) {
                            return;
                        }
                    }
                    if (this.f2712a.f3160c != null) {
                        long jElapsedRealtime = this.f2712a.f3162e > 0 ? SystemClock.elapsedRealtime() - this.f2712a.f3162e : 0L;
                        Message message = new Message();
                        message.what = 2;
                        message.obj = Long.valueOf(jElapsedRealtime);
                        this.f2712a.f3160c.sendMessage(message);
                    }
                    this.f2712a.f3162e = 0L;
                    this.f2712a.f3161d = null;
                } catch (Throwable unused) {
                }
            }

            public void onPaused(Activity activity) {
            }

            public void onStarted(Activity activity) {
            }

            public void onCreated(Activity activity, Bundle bundle) {
            }

            public void onSaveInstanceState(Activity activity, Bundle bundle) {
            }
        });
    }

    /* renamed from: c */
    public long m3333c() {
        return this.f3163f;
    }

    private C2787m() {
        String str = null;
        this.f3163f = 0L;
        this.f3163f = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty("M-")) {
            str = "M-H-" + m3318a("004(iehljmjh");
        }
        this.f3160c = FlyHandlerThread.newHandler(str, new Handler.Callback() { // from class: cn.fly.commons.m.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i2 = message.what;
                if (i2 == 0) {
                    C2787m.this.f3162e = SystemClock.elapsedRealtime();
                    C2787m.this.m3323a(false);
                    C2787m.this.m3329d();
                } else if (i2 == 1) {
                    C2787m.this.m3323a(true);
                } else if (i2 == 2) {
                    C2787m.this.m3319a(((Long) message.obj).longValue(), true);
                } else if (i2 == 3) {
                    try {
                        InterfaceC2786l interfaceC2786l = (InterfaceC2786l) message.obj;
                        if (interfaceC2786l != null) {
                            C2787m.this.f3159b.add(interfaceC2786l);
                            interfaceC2786l.mo2724a(C2787m.this.f3162e > 0, true, 0L);
                        }
                    } catch (Throwable th) {
                        FlyLog.getInstance().d(th);
                    }
                }
                return false;
            }
        });
    }

    /* renamed from: b */
    public boolean m3332b() {
        return this.f3162e == 0;
    }

    /* renamed from: a */
    public static synchronized C2787m m3316a() {
        try {
            if (f3158a == null) {
                C2787m c2787m = new C2787m();
                f3158a = c2787m;
                if (c2787m.f3160c != null) {
                    f3158a.f3160c.sendEmptyMessage(0);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3158a;
    }

    /* renamed from: a */
    public void m3331a(InterfaceC2786l interfaceC2786l) {
        if (interfaceC2786l == null) {
            return;
        }
        synchronized (this.f3159b) {
            try {
                if (this.f3159b.contains(interfaceC2786l)) {
                    return;
                }
                if (this.f3160c != null) {
                    Message message = new Message();
                    message.what = 3;
                    message.obj = interfaceC2786l;
                    this.f3160c.sendMessage(message);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3323a(boolean z) {
        if (z) {
            m3324a(true, false, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3319a(long j2, boolean z) {
        if (z) {
            m3324a(false, false, j2);
        }
    }

    /* renamed from: a */
    private void m3324a(boolean z, boolean z2, long j2) {
        synchronized (this.f3159b) {
            try {
                Iterator<InterfaceC2786l> it = this.f3159b.iterator();
                while (it.hasNext()) {
                    it.next().mo2724a(z, z2, j2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static String m3318a(String str) {
        return C2792r.m3354a(str, TypedValues.TYPE_TARGET);
    }
}

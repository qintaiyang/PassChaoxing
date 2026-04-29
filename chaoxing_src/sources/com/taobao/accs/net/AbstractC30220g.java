package com.taobao.accs.net;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;
import com.taobao.accs.client.GlobalConfig;
import com.taobao.accs.internal.AccsJobService;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30265t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.net.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30220g {

    /* renamed from: b */
    protected static volatile AbstractC30220g f114968b;

    /* renamed from: c */
    private static final int[] f114969c = {270, 360, 480};

    /* renamed from: a */
    protected Context f114970a;

    /* renamed from: d */
    private int f114971d;

    /* renamed from: e */
    private long f114972e;

    /* renamed from: f */
    private boolean f114973f = false;

    /* renamed from: g */
    private int[] f114974g = {0, 0, 0};

    /* renamed from: h */
    private boolean f114975h;

    /* renamed from: a */
    public static AbstractC30220g m122397a(Context context) {
        if (f114968b == null) {
            synchronized (AbstractC30220g.class) {
                try {
                    if (f114968b == null) {
                        if (GlobalConfig.isJobHeartbeatEnable() && m122398b(context)) {
                            ALog.m122468i("HeartbeatManager", "hb use job", new Object[0]);
                            f114968b = new C30219f(context);
                        } else {
                            ALog.m122468i("HeartbeatManager", "hb use alarm", new Object[0]);
                            f114968b = new C30218e(context);
                        }
                    }
                } finally {
                }
            }
        }
        return f114968b;
    }

    /* renamed from: b */
    private static boolean m122398b(Context context) {
        try {
            ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), AccsJobService.class.getName()), 0);
            if (serviceInfo != null) {
                if (serviceInfo.isEnabled()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: a */
    public abstract void mo122396a(int i11);

    /* renamed from: e */
    public void m122403e() {
        ALog.m122465d("HeartbeatManager", "onHeartbeatSucc", new Object[0]);
        if (System.currentTimeMillis() - this.f114972e <= 7199000) {
            this.f114973f = false;
            this.f114974g[this.f114971d] = 0;
            return;
        }
        int i11 = this.f114971d;
        if (i11 >= f114969c.length - 1 || this.f114974g[i11] > 2) {
            return;
        }
        ALog.m122465d("HeartbeatManager", "upgrade", new Object[0]);
        this.f114971d++;
        this.f114973f = true;
        this.f114972e = System.currentTimeMillis();
    }

    /* renamed from: f */
    public void m122404f() {
        this.f114971d = 0;
        this.f114972e = System.currentTimeMillis();
        ALog.m122465d("HeartbeatManager", "resetLevel", new Object[0]);
    }

    /* renamed from: c */
    public void m122401c() {
        this.f114972e = -1L;
        if (this.f114973f) {
            int[] iArr = this.f114974g;
            int i11 = this.f114971d;
            iArr[i11] = iArr[i11] + 1;
        }
        int i12 = this.f114971d;
        this.f114971d = i12 > 0 ? i12 - 1 : 0;
        ALog.m122465d("HeartbeatManager", "onNetworkTimeout", new Object[0]);
    }

    /* renamed from: d */
    public void m122402d() {
        this.f114972e = -1L;
        ALog.m122465d("HeartbeatManager", "onNetworkFail", new Object[0]);
    }

    public AbstractC30220g(Context context) {
        this.f114975h = true;
        try {
            this.f114970a = context;
            this.f114971d = 0;
            this.f114972e = System.currentTimeMillis();
            this.f114975h = C30265t.m122563a();
        } catch (Throwable th2) {
            ALog.m122466e("HeartbeatManager", "HeartbeatManager", th2, new Object[0]);
        }
    }

    /* renamed from: b */
    public int m122400b() {
        int i11 = this.f114975h ? f114969c[this.f114971d] : 270;
        this.f114975h = C30265t.m122563a();
        return i11;
    }

    /* renamed from: a */
    public synchronized void m122399a() {
        try {
            if (this.f114972e < 0) {
                this.f114972e = System.currentTimeMillis();
            }
            int iM122400b = m122400b();
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m122465d("HeartbeatManager", "set " + iM122400b, new Object[0]);
            }
            mo122396a(iM122400b);
        } finally {
        }
    }
}

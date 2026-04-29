package com.tencent.open.log;

import android.text.TextUtils;
import android.util.Log;
import com.tencent.connect.common.Constants;
import com.tencent.open.log.C30407d;
import com.tencent.open.utils.C30420h;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SLog implements TraceLevel {
    public static final String TAG = "openSDK_LOG";

    /* renamed from: c */
    private static boolean f115733c;
    public static SLog instance;

    /* renamed from: a */
    protected C30404a f115734a;

    /* renamed from: b */
    private Tracer f115735b;

    /* renamed from: d */
    public static final void m123114d(String str, String str2) {
        getInstance().m123127a(2, str, str2, null);
    }

    /* renamed from: e */
    public static final void m123116e(String str, String str2) {
        getInstance().m123127a(16, str, str2, null);
    }

    /* renamed from: i */
    public static final void m123118i(String str, String str2) {
        getInstance().m123127a(4, str, str2, null);
    }

    /* renamed from: u */
    public static final void m123120u(String str, String str2) {
        getInstance().m123127a(32, str, str2, null);
    }

    /* renamed from: v */
    public static final void m123122v(String str, String str2) {
        getInstance().m123127a(1, str, str2, null);
    }

    /* renamed from: w */
    public static final void m123124w(String str, String str2) {
        getInstance().m123127a(8, str, str2, null);
    }

    /* renamed from: a */
    public void m123127a(int i11, String str, String str2, Throwable th2) {
        if (f115733c) {
            String strM123216b = C30420h.m123216b();
            if (!TextUtils.isEmpty(strM123216b)) {
                String str3 = strM123216b + " SDK_VERSION:" + Constants.SDK_VERSION;
                if (this.f115734a == null) {
                    return;
                }
                C30408e.f115774a.m123130a(32, Thread.currentThread(), System.currentTimeMillis(), TAG, str3, null);
                this.f115734a.m123130a(32, Thread.currentThread(), System.currentTimeMillis(), TAG, str3, null);
                f115733c = false;
            }
        }
        C30408e.f115774a.m123130a(i11, Thread.currentThread(), System.currentTimeMillis(), str, str2, th2);
        if (C30407d.a.m123164a(C30406c.f115760b, i11)) {
            C30404a c30404a = this.f115734a;
            if (c30404a == null) {
                return;
            } else {
                c30404a.m123130a(i11, Thread.currentThread(), System.currentTimeMillis(), str, str2, th2);
            }
        }
        Tracer tracer = this.f115735b;
        if (tracer != null) {
            try {
                tracer.m123130a(i11, Thread.currentThread(), System.currentTimeMillis(), str, m123112a(str2), th2);
            } catch (Exception e11) {
                Log.e(str, "Exception", e11);
            }
        }
    }

    /* renamed from: c */
    private void m123113c() {
        this.f115734a = new C30404a(new C30405b(C30406c.f115771m, C30406c.f115765g, C30406c.f115766h, C30406c.f115761c, C30406c.f115767i, 10, C30406c.f115763e, C30406c.f115772n));
    }

    /* renamed from: d */
    public static final void m123115d(String str, String str2, Throwable th2) {
        getInstance().m123127a(2, str, str2, th2);
    }

    /* renamed from: e */
    public static final void m123117e(String str, String str2, Throwable th2) {
        getInstance().m123127a(16, str, str2, th2);
    }

    public static SLog getInstance() {
        if (instance == null) {
            synchronized (SLog.class) {
                try {
                    if (instance == null) {
                        SLog sLog = new SLog();
                        instance = sLog;
                        sLog.m123113c();
                        f115733c = true;
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    /* renamed from: i */
    public static final void m123119i(String str, String str2, Throwable th2) {
        getInstance().m123127a(4, str, str2, th2);
    }

    public static void release() {
        synchronized (SLog.class) {
            try {
                getInstance().m123126a();
                if (instance != null) {
                    instance = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: u */
    public static final void m123121u(String str, String str2, Throwable th2) {
        getInstance().m123127a(32, str, str2, th2);
    }

    /* renamed from: v */
    public static final void m123123v(String str, String str2, Throwable th2) {
        getInstance().m123127a(1, str, str2, th2);
    }

    /* renamed from: w */
    public static final void m123125w(String str, String str2, Throwable th2) {
        getInstance().m123127a(8, str, str2, th2);
    }

    /* renamed from: b */
    public void m123128b() {
        C30404a c30404a = this.f115734a;
        if (c30404a != null) {
            c30404a.m123142a();
        }
    }

    public void setCustomLogger(Tracer tracer) {
        this.f115735b = tracer;
    }

    private SLog() {
    }

    public static void flushLogs() {
        getInstance().m123128b();
    }

    /* renamed from: a */
    private String m123112a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return C30407d.m123162a(str) ? "xxxxxx" : str;
    }

    /* renamed from: a */
    public void m123126a() throws IOException {
        C30404a c30404a = this.f115734a;
        if (c30404a != null) {
            c30404a.m123142a();
            this.f115734a.m123144b();
            this.f115734a = null;
        }
    }
}

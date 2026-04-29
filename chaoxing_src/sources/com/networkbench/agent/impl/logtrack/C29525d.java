package com.networkbench.agent.impl.logtrack;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.logtrack.C29526e;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.concurrent.ConcurrentLinkedQueue;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.logtrack.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C29525d {

    /* renamed from: l */
    private static C29525d f111398l;

    /* renamed from: b */
    private String f111400b;

    /* renamed from: c */
    private String f111401c;

    /* renamed from: d */
    private long f111402d;

    /* renamed from: e */
    private long f111403e;

    /* renamed from: f */
    private long f111404f;

    /* renamed from: g */
    private long f111405g;

    /* renamed from: h */
    private String f111406h;

    /* renamed from: i */
    private String f111407i;

    /* renamed from: j */
    private C29528g f111408j;

    /* renamed from: a */
    private ConcurrentLinkedQueue<C29526e> f111399a = new ConcurrentLinkedQueue<>();

    /* renamed from: k */
    private SimpleDateFormat f111409k = new SimpleDateFormat(C37317b.f137893b);

    /* renamed from: a */
    public static C29525d m118724a(LoganConfig loganConfig) {
        if (f111398l == null) {
            synchronized (C29525d.class) {
                try {
                    if (f111398l == null) {
                        f111398l = new C29525d(loganConfig);
                    }
                } finally {
                }
            }
        }
        return f111398l;
    }

    /* renamed from: c */
    private void m118726c() {
        if (this.f111408j == null) {
            C29528g c29528g = new C29528g(this.f111399a, this.f111400b, this.f111401c, this.f111402d, this.f111403e, this.f111404f, this.f111406h, this.f111407i);
            this.f111408j = c29528g;
            c29528g.setName("logan-thread");
            this.f111408j.start();
        }
    }

    /* renamed from: b */
    public File m118731b() {
        return new File(this.f111401c);
    }

    private C29525d(LoganConfig loganConfig) {
        if (loganConfig.m118719a()) {
            this.f111401c = loganConfig.f111348b;
            this.f111400b = loganConfig.f111347a;
            this.f111402d = loganConfig.f111350d;
            this.f111404f = loganConfig.f111352f;
            this.f111403e = loganConfig.f111349c;
            this.f111405g = loganConfig.f111351e;
            this.f111406h = new String(loganConfig.f111353g);
            this.f111407i = new String(loganConfig.f111354h);
            m118726c();
            return;
        }
        throw new NullPointerException("config's param is invalid");
    }

    /* renamed from: a */
    private StackTraceElement m118725a(int i11) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length > i11) {
            return stackTrace[i11];
        }
        return null;
    }

    /* renamed from: a */
    public void m118728a(String str, int i11, EnumC29524c enumC29524c, String str2) {
        m118729a(str, i11, enumC29524c, str2, System.currentTimeMillis());
    }

    /* renamed from: a */
    public void m118729a(String str, int i11, EnumC29524c enumC29524c, String str2, long j11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C29526e c29526e = new C29526e();
        c29526e.f111410a = C29526e.a.WRITE;
        C29532k c29532k = new C29532k();
        String name = Thread.currentThread().getName();
        long id2 = Thread.currentThread().getId();
        boolean z11 = Looper.getMainLooper() == Looper.myLooper();
        c29532k.f111459a = str;
        c29532k.f111463e = j11;
        c29532k.f111464f = i11;
        c29532k.f111460b = z11;
        c29532k.f111461c = id2;
        c29532k.f111462d = name;
        if (str2 == null) {
            str2 = "";
        }
        c29532k.f111467i = str2;
        StackTraceElement stackTraceElementM118725a = m118725a(Logan.STACK_INVOKE_INDEX);
        if (stackTraceElementM118725a != null) {
            c29532k.f111465g = stackTraceElementM118725a.getFileName() == null ? "" : stackTraceElementM118725a.getFileName();
            c29532k.f111466h = stackTraceElementM118725a.getMethodName() != null ? stackTraceElementM118725a.getMethodName() : "";
            c29532k.f111468j = stackTraceElementM118725a.getLineNumber();
            c29532k.f111469k = enumC29524c.m118722a();
            if (Logan.f111339c) {
                Log.i("LoganControlCenter", "fileName:" + c29532k.f111465g + ", funcName:" + c29532k.f111466h + ", line:" + c29532k.f111468j + ", level:" + c29532k.f111469k);
            }
        }
        c29526e.f111411b = c29532k;
        if (this.f111399a.size() < this.f111405g) {
            this.f111399a.add(c29526e);
            C29528g c29528g = this.f111408j;
            if (c29528g != null) {
                c29528g.m118749d();
            }
        }
    }

    /* renamed from: a */
    public void m118730a(String[] strArr, SendLogRunnable sendLogRunnable) {
        if (TextUtils.isEmpty(this.f111401c) || strArr == null || strArr.length == 0) {
            return;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                long jM118723a = m118723a(str);
                if (jM118723a > 0) {
                    C29526e c29526e = new C29526e();
                    C29529h c29529h = new C29529h();
                    c29526e.f111410a = C29526e.a.SEND;
                    c29529h.f111449b = String.valueOf(jM118723a);
                    c29529h.f111451d = sendLogRunnable;
                    c29526e.f111412c = c29529h;
                    this.f111399a.add(c29526e);
                    C29528g c29528g = this.f111408j;
                    if (c29528g != null) {
                        c29528g.m118749d();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m118727a() {
        if (TextUtils.isEmpty(this.f111401c)) {
            return;
        }
        C29526e c29526e = new C29526e();
        c29526e.f111410a = C29526e.a.FLUSH;
        this.f111399a.add(c29526e);
        C29528g c29528g = this.f111408j;
        if (c29528g != null) {
            c29528g.m118749d();
        }
    }

    /* renamed from: a */
    private long m118723a(String str) {
        try {
            return this.f111409k.parse(str).getTime();
        } catch (ParseException e11) {
            e11.printStackTrace();
            return 0L;
        }
    }
}

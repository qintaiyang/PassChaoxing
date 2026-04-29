package com.alibaba.sdk.android.crashdefend;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.crashdefend.p056a.C3776a;
import com.alibaba.sdk.android.crashdefend.p056a.C3777b;
import com.alibaba.sdk.android.crashdefend.p057b.C3778a;
import com.alibaba.sdk.android.crashdefend.p058c.C3779a;
import com.alibaba.sdk.android.crashdefend.p058c.C3780b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* renamed from: com.alibaba.sdk.android.crashdefend.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3775a {

    /* renamed from: a */
    private static volatile C3775a f7275a;

    /* renamed from: b */
    private final Context f7276b;

    /* renamed from: d */
    private C3777b f7278d;

    /* renamed from: c */
    private final C3776a f7277c = new C3776a();

    /* renamed from: f */
    private final Map<String, String> f7280f = new HashMap();

    /* renamed from: g */
    private final int[] f7281g = new int[5];

    /* renamed from: h */
    private final List<C3777b> f7282h = new ArrayList();

    /* renamed from: e */
    private final ExecutorService f7279e = new C3778a().m8028a();

    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.crashdefend.a$a */
    public class a implements Runnable {

        /* renamed from: b */
        private C3777b f7285b;

        /* renamed from: c */
        private int f7286c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(C3777b c3777b, int i9) {
            this.f7285b = c3777b;
            this.f7286c = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i9;
            NBSRunnableInstrumentation.preRunMethod(this);
            do {
                try {
                    try {
                        Thread.sleep(1000L);
                        i9 = this.f7286c - 1;
                        this.f7286c = i9;
                    } catch (InterruptedException unused) {
                    } catch (Exception e10) {
                        Log.d("CrashDefend", e10.getMessage(), e10);
                    }
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } while (i9 > 0);
            if (i9 <= 0) {
                C3775a.this.m8025c(this.f7285b);
                C3779a.m8030a(C3775a.this.f7276b, C3775a.this.f7277c, C3775a.this.f7282h);
            }
        }
    }

    /* renamed from: a */
    public static C3775a m8015a(Context context) {
        if (f7275a == null) {
            synchronized (C3775a.class) {
                try {
                    if (f7275a == null) {
                        f7275a = new C3775a(context);
                    }
                } finally {
                }
            }
        }
        return f7275a;
    }

    /* renamed from: b */
    private synchronized C3777b m8021b(C3777b c3777b, CrashDefendCallback crashDefendCallback) {
        try {
            C3777b c3777b2 = null;
            if (this.f7282h.size() > 0) {
                Iterator<C3777b> it = this.f7282h.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C3777b next = it.next();
                    if (next != null && next.f7287a.equals(c3777b.f7287a)) {
                        if (!next.f7288b.equals(c3777b.f7288b)) {
                            next.f7288b = c3777b.f7288b;
                            next.f7289c = c3777b.f7289c;
                            next.f7291e = c3777b.f7291e;
                            next.f7290d = 0;
                            next.f7294h = 0;
                            next.f7295i = 0L;
                        }
                        if (next.f7296j) {
                            C3780b.m8038b("CrashDefend", "SDK " + c3777b.f7287a + " has been registered");
                            return null;
                        }
                        next.f7296j = true;
                        next.f7297k = crashDefendCallback;
                        next.f7292f = this.f7277c.f7283a;
                        c3777b2 = next;
                    }
                }
            }
            if (c3777b2 == null) {
                c3777b2 = (C3777b) c3777b.clone();
                c3777b2.f7296j = true;
                c3777b2.f7297k = crashDefendCallback;
                c3777b2.f7290d = 0;
                c3777b2.f7292f = this.f7277c.f7283a;
                this.f7282h.add(c3777b2);
            }
            return c3777b2;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m8025c(C3777b c3777b) {
        if (c3777b == null) {
            return;
        }
        c3777b.f7290d = 0;
        c3777b.f7294h = 0;
    }

    /* renamed from: d */
    private void m8026d(C3777b c3777b) {
        if (c3777b == null) {
            return;
        }
        this.f7279e.execute(new a(c3777b, c3777b.f7291e));
    }

    private C3775a(Context context) {
        this.f7276b = context.getApplicationContext();
        for (int i9 = 0; i9 < 5; i9++) {
            this.f7281g[i9] = (i9 * 5) + 5;
        }
        this.f7280f.put("sdkId", "crashdefend");
        this.f7280f.put("sdkVersion", "0.0.6");
        try {
            m8016a();
            m8022b();
        } catch (Exception e10) {
            Log.d("CrashDefend", e10.getMessage(), e10);
        }
    }

    /* renamed from: a */
    private void m8016a() {
        if (!C3779a.m8033b(this.f7276b, this.f7277c, this.f7282h)) {
            this.f7277c.f7283a = 1L;
        } else {
            this.f7277c.f7283a++;
        }
    }

    /* renamed from: b */
    private void m8022b() {
        String str;
        String str2;
        this.f7278d = null;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f7282h) {
            try {
                for (C3777b c3777b : this.f7282h) {
                    if (c3777b.f7290d >= c3777b.f7289c) {
                        arrayList.add(c3777b);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C3777b c3777b2 = (C3777b) it.next();
                    if (c3777b2.f7294h < 5) {
                        long j9 = this.f7277c.f7283a - this.f7281g[r3];
                        long j10 = (c3777b2.f7293g - j9) + 1;
                        C3780b.m8036a("CrashDefend", "after restart " + j10 + " times, sdk will be restore");
                        c3777b2.f7295i = j10;
                        if (c3777b2.f7293g < j9) {
                            this.f7278d = c3777b2;
                            break;
                        }
                    } else {
                        C3780b.m8038b("CrashDefend", "SDK " + c3777b2.f7287a + " has been closed");
                    }
                }
                C3777b c3777b3 = this.f7278d;
                if (c3777b3 == null) {
                    str = "CrashDefend";
                    str2 = "NO SDK restore";
                } else {
                    c3777b3.f7294h++;
                    str = "CrashDefend";
                    str2 = this.f7278d.f7287a + " will restore --- startSerialNumber:" + this.f7278d.f7293g + "   crashCount:" + this.f7278d.f7290d;
                }
                C3780b.m8038b(str, str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    private void m8023b(C3777b c3777b) {
        if (c3777b == null) {
            return;
        }
        m8026d(c3777b);
        CrashDefendCallback crashDefendCallback = c3777b.f7297k;
        if (crashDefendCallback != null) {
            crashDefendCallback.onSdkStart(c3777b.f7289c, c3777b.f7290d - 1, c3777b.f7294h);
        }
    }

    /* renamed from: a */
    private boolean m8018a(C3777b c3777b) {
        if (c3777b.f7290d >= c3777b.f7289c) {
            C3777b c3777b2 = this.f7278d;
            if (c3777b2 == null || !c3777b2.f7287a.equals(c3777b.f7287a)) {
                return false;
            }
            c3777b.f7290d = c3777b.f7289c - 1;
        }
        c3777b.f7293g = c3777b.f7292f;
        return true;
    }

    /* renamed from: a */
    private boolean m8019a(C3777b c3777b, CrashDefendCallback crashDefendCallback) {
        C3777b c3777bM8021b;
        StringBuilder sb;
        if (c3777b != null && crashDefendCallback != null) {
            try {
                if (TextUtils.isEmpty(c3777b.f7288b) || TextUtils.isEmpty(c3777b.f7287a) || (c3777bM8021b = m8021b(c3777b, crashDefendCallback)) == null) {
                    return false;
                }
                boolean zM8018a = m8018a(c3777bM8021b);
                c3777bM8021b.f7290d++;
                C3779a.m8030a(this.f7276b, this.f7277c, this.f7282h);
                if (zM8018a) {
                    m8023b(c3777bM8021b);
                    sb = new StringBuilder();
                    sb.append("START:");
                    sb.append(c3777bM8021b.f7287a);
                    sb.append(" --- limit:");
                    sb.append(c3777bM8021b.f7289c);
                    sb.append("  count:");
                    sb.append(c3777bM8021b.f7290d - 1);
                    sb.append("  restore:");
                    sb.append(c3777bM8021b.f7294h);
                    sb.append("  startSerialNumber:");
                    sb.append(c3777bM8021b.f7293g);
                    sb.append("  registerSerialNumber:");
                    sb.append(c3777bM8021b.f7292f);
                } else {
                    int i9 = c3777bM8021b.f7294h;
                    if (i9 >= 5) {
                        crashDefendCallback.onSdkClosed(i9);
                        sb = new StringBuilder();
                        sb.append("CLOSED: ");
                        sb.append(c3777bM8021b.f7287a);
                        sb.append(" --- restored ");
                        sb.append(c3777bM8021b.f7294h);
                        sb.append(", has more than retry limit, so closed it");
                    } else {
                        crashDefendCallback.onSdkStop(c3777bM8021b.f7289c, c3777bM8021b.f7290d - 1, i9, c3777bM8021b.f7295i);
                        sb = new StringBuilder();
                        sb.append("STOP:");
                        sb.append(c3777bM8021b.f7287a);
                        sb.append(" --- limit:");
                        sb.append(c3777bM8021b.f7289c);
                        sb.append("  count:");
                        sb.append(c3777bM8021b.f7290d - 1);
                        sb.append("  restore:");
                        sb.append(c3777bM8021b.f7294h);
                        sb.append("  startSerialNumber:");
                        sb.append(c3777bM8021b.f7293g);
                        sb.append("  registerSerialNumber:");
                        sb.append(c3777bM8021b.f7292f);
                    }
                }
                C3780b.m8038b("CrashDefend", sb.toString());
                return true;
            } catch (Exception e10) {
                Log.d("CrashDefend", e10.getMessage(), e10);
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m8027a(String str, String str2, int i9, int i10, CrashDefendCallback crashDefendCallback) {
        C3777b c3777b = new C3777b();
        c3777b.f7287a = str;
        c3777b.f7288b = str2;
        c3777b.f7289c = i9;
        c3777b.f7291e = i10;
        return m8019a(c3777b, crashDefendCallback);
    }
}

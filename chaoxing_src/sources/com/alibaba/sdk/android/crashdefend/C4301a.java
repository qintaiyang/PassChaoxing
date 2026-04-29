package com.alibaba.sdk.android.crashdefend;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.crashdefend.p089a.C4302a;
import com.alibaba.sdk.android.crashdefend.p089a.C4303b;
import com.alibaba.sdk.android.crashdefend.p090b.C4304a;
import com.alibaba.sdk.android.crashdefend.p091c.C4305a;
import com.alibaba.sdk.android.crashdefend.p091c.C4306b;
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
public class C4301a {

    /* renamed from: a */
    private static volatile C4301a f9002a;

    /* renamed from: b */
    private final Context f9003b;

    /* renamed from: d */
    private C4303b f9005d;

    /* renamed from: c */
    private final C4302a f9004c = new C4302a();

    /* renamed from: f */
    private final Map<String, String> f9007f = new HashMap();

    /* renamed from: g */
    private final int[] f9008g = new int[5];

    /* renamed from: h */
    private final List<C4303b> f9009h = new ArrayList();

    /* renamed from: e */
    private final ExecutorService f9006e = new C4304a().m11310a();

    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.crashdefend.a$a */
    public class a implements Runnable {

        /* renamed from: b */
        private C4303b f9012b;

        /* renamed from: c */
        private int f9013c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(C4303b c4303b, int i11) {
            this.f9012b = c4303b;
            this.f9013c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            NBSRunnableInstrumentation.preRunMethod(this);
            do {
                try {
                    try {
                        Thread.sleep(1000L);
                        i11 = this.f9013c - 1;
                        this.f9013c = i11;
                    } catch (InterruptedException unused) {
                    } catch (Exception e11) {
                        Log.d("CrashDefend", e11.getMessage(), e11);
                    }
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } while (i11 > 0);
            if (i11 <= 0) {
                C4301a.this.m11307c(this.f9012b);
                C4305a.m11312a(C4301a.this.f9003b, C4301a.this.f9004c, C4301a.this.f9009h);
            }
        }
    }

    /* renamed from: a */
    public static C4301a m11297a(Context context) {
        if (f9002a == null) {
            synchronized (C4301a.class) {
                try {
                    if (f9002a == null) {
                        f9002a = new C4301a(context);
                    }
                } finally {
                }
            }
        }
        return f9002a;
    }

    /* renamed from: b */
    private synchronized C4303b m11303b(C4303b c4303b, CrashDefendCallback crashDefendCallback) {
        try {
            C4303b c4303b2 = null;
            if (this.f9009h.size() > 0) {
                Iterator<C4303b> it = this.f9009h.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C4303b next = it.next();
                    if (next != null && next.f9014a.equals(c4303b.f9014a)) {
                        if (!next.f9015b.equals(c4303b.f9015b)) {
                            next.f9015b = c4303b.f9015b;
                            next.f9016c = c4303b.f9016c;
                            next.f9018e = c4303b.f9018e;
                            next.f9017d = 0;
                            next.f9021h = 0;
                            next.f9022i = 0L;
                        }
                        if (next.f9023j) {
                            C4306b.m11320b("CrashDefend", "SDK " + c4303b.f9014a + " has been registered");
                            return null;
                        }
                        next.f9023j = true;
                        next.f9024k = crashDefendCallback;
                        next.f9019f = this.f9004c.f9010a;
                        c4303b2 = next;
                    }
                }
            }
            if (c4303b2 == null) {
                c4303b2 = (C4303b) c4303b.clone();
                c4303b2.f9023j = true;
                c4303b2.f9024k = crashDefendCallback;
                c4303b2.f9017d = 0;
                c4303b2.f9019f = this.f9004c.f9010a;
                this.f9009h.add(c4303b2);
            }
            return c4303b2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m11307c(C4303b c4303b) {
        if (c4303b == null) {
            return;
        }
        c4303b.f9017d = 0;
        c4303b.f9021h = 0;
    }

    /* renamed from: d */
    private void m11308d(C4303b c4303b) {
        if (c4303b == null) {
            return;
        }
        this.f9006e.execute(new a(c4303b, c4303b.f9018e));
    }

    private C4301a(Context context) {
        this.f9003b = context.getApplicationContext();
        for (int i11 = 0; i11 < 5; i11++) {
            this.f9008g[i11] = (i11 * 5) + 5;
        }
        this.f9007f.put("sdkId", "crashdefend");
        this.f9007f.put("sdkVersion", "0.0.6");
        try {
            m11298a();
            m11304b();
        } catch (Exception e11) {
            Log.d("CrashDefend", e11.getMessage(), e11);
        }
    }

    /* renamed from: a */
    private void m11298a() {
        if (!C4305a.m11315b(this.f9003b, this.f9004c, this.f9009h)) {
            this.f9004c.f9010a = 1L;
        } else {
            this.f9004c.f9010a++;
        }
    }

    /* renamed from: b */
    private void m11304b() {
        String str;
        String str2;
        this.f9005d = null;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f9009h) {
            try {
                for (C4303b c4303b : this.f9009h) {
                    if (c4303b.f9017d >= c4303b.f9016c) {
                        arrayList.add(c4303b);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C4303b c4303b2 = (C4303b) it.next();
                    if (c4303b2.f9021h < 5) {
                        long j11 = this.f9004c.f9010a - this.f9008g[r3];
                        long j12 = (c4303b2.f9020g - j11) + 1;
                        C4306b.m11318a("CrashDefend", "after restart " + j12 + " times, sdk will be restore");
                        c4303b2.f9022i = j12;
                        if (c4303b2.f9020g < j11) {
                            this.f9005d = c4303b2;
                            break;
                        }
                    } else {
                        C4306b.m11320b("CrashDefend", "SDK " + c4303b2.f9014a + " has been closed");
                    }
                }
                C4303b c4303b3 = this.f9005d;
                if (c4303b3 == null) {
                    str = "CrashDefend";
                    str2 = "NO SDK restore";
                } else {
                    c4303b3.f9021h++;
                    str = "CrashDefend";
                    str2 = this.f9005d.f9014a + " will restore --- startSerialNumber:" + this.f9005d.f9020g + "   crashCount:" + this.f9005d.f9017d;
                }
                C4306b.m11320b(str, str2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    private void m11305b(C4303b c4303b) {
        if (c4303b == null) {
            return;
        }
        m11308d(c4303b);
        CrashDefendCallback crashDefendCallback = c4303b.f9024k;
        if (crashDefendCallback != null) {
            crashDefendCallback.onSdkStart(c4303b.f9016c, c4303b.f9017d - 1, c4303b.f9021h);
        }
    }

    /* renamed from: a */
    private boolean m11300a(C4303b c4303b) {
        if (c4303b.f9017d >= c4303b.f9016c) {
            C4303b c4303b2 = this.f9005d;
            if (c4303b2 == null || !c4303b2.f9014a.equals(c4303b.f9014a)) {
                return false;
            }
            c4303b.f9017d = c4303b.f9016c - 1;
        }
        c4303b.f9020g = c4303b.f9019f;
        return true;
    }

    /* renamed from: a */
    private boolean m11301a(C4303b c4303b, CrashDefendCallback crashDefendCallback) {
        C4303b c4303bM11303b;
        StringBuilder sb2;
        if (c4303b != null && crashDefendCallback != null) {
            try {
                if (TextUtils.isEmpty(c4303b.f9015b) || TextUtils.isEmpty(c4303b.f9014a) || (c4303bM11303b = m11303b(c4303b, crashDefendCallback)) == null) {
                    return false;
                }
                boolean zM11300a = m11300a(c4303bM11303b);
                c4303bM11303b.f9017d++;
                C4305a.m11312a(this.f9003b, this.f9004c, this.f9009h);
                if (zM11300a) {
                    m11305b(c4303bM11303b);
                    sb2 = new StringBuilder();
                    sb2.append("START:");
                    sb2.append(c4303bM11303b.f9014a);
                    sb2.append(" --- limit:");
                    sb2.append(c4303bM11303b.f9016c);
                    sb2.append("  count:");
                    sb2.append(c4303bM11303b.f9017d - 1);
                    sb2.append("  restore:");
                    sb2.append(c4303bM11303b.f9021h);
                    sb2.append("  startSerialNumber:");
                    sb2.append(c4303bM11303b.f9020g);
                    sb2.append("  registerSerialNumber:");
                    sb2.append(c4303bM11303b.f9019f);
                } else {
                    int i11 = c4303bM11303b.f9021h;
                    if (i11 >= 5) {
                        crashDefendCallback.onSdkClosed(i11);
                        sb2 = new StringBuilder();
                        sb2.append("CLOSED: ");
                        sb2.append(c4303bM11303b.f9014a);
                        sb2.append(" --- restored ");
                        sb2.append(c4303bM11303b.f9021h);
                        sb2.append(", has more than retry limit, so closed it");
                    } else {
                        crashDefendCallback.onSdkStop(c4303bM11303b.f9016c, c4303bM11303b.f9017d - 1, i11, c4303bM11303b.f9022i);
                        sb2 = new StringBuilder();
                        sb2.append("STOP:");
                        sb2.append(c4303bM11303b.f9014a);
                        sb2.append(" --- limit:");
                        sb2.append(c4303bM11303b.f9016c);
                        sb2.append("  count:");
                        sb2.append(c4303bM11303b.f9017d - 1);
                        sb2.append("  restore:");
                        sb2.append(c4303bM11303b.f9021h);
                        sb2.append("  startSerialNumber:");
                        sb2.append(c4303bM11303b.f9020g);
                        sb2.append("  registerSerialNumber:");
                        sb2.append(c4303bM11303b.f9019f);
                    }
                }
                C4306b.m11320b("CrashDefend", sb2.toString());
                return true;
            } catch (Exception e11) {
                Log.d("CrashDefend", e11.getMessage(), e11);
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m11309a(String str, String str2, int i11, int i12, CrashDefendCallback crashDefendCallback) {
        C4303b c4303b = new C4303b();
        c4303b.f9014a = str;
        c4303b.f9015b = str2;
        c4303b.f9016c = i11;
        c4303b.f9018e = i12;
        return m11301a(c4303b, crashDefendCallback);
    }
}

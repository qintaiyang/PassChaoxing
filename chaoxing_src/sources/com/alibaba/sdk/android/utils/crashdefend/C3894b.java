package com.alibaba.sdk.android.utils.crashdefend;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.utils.C3891a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.utils.crashdefend.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3894b {

    /* renamed from: b */
    private static C3894b f7748b;

    /* renamed from: a */
    private C3891a f7749a;

    /* renamed from: a */
    private C3895c f7751a;

    /* renamed from: a */
    private ExecutorService f7753a;
    private Context context;

    /* renamed from: a */
    private C3893a f7750a = new C3893a();

    /* renamed from: a */
    private final List<C3895c> f7752a = new ArrayList();

    /* renamed from: d */
    private Map<String, String> f7755d = new HashMap();

    /* renamed from: a */
    private final int[] f7754a = new int[5];

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.utils.crashdefend.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        private C3896d f7756a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(C3896d c3896d) {
            this.f7756a = c3896d;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3896d c3896d;
            int i9;
            NBSRunnableInstrumentation.preRunMethod(this);
            do {
                try {
                    try {
                        Thread.sleep(1000L);
                        c3896d = this.f7756a;
                        i9 = c3896d.f7768d - 1;
                        c3896d.f7768d = i9;
                    } catch (InterruptedException unused) {
                    } catch (Exception e10) {
                        Log.d("UtilsSDK", e10.getMessage(), e10);
                    }
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } while (i9 > 0);
            if (i9 <= 0) {
                C3894b.this.m8493b(c3896d.f7767b);
                C3897e.m8499a(C3894b.this.context, C3894b.this.f7750a, (List<C3895c>) C3894b.this.f7752a);
            }
        }
    }

    /* renamed from: b */
    public void m8496b(String str, String str2) {
    }

    /* renamed from: b */
    private void m8492b() {
        this.f7751a = null;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f7752a) {
            try {
                for (C3895c c3895c : this.f7752a) {
                    if (c3895c.crashCount >= c3895c.f7758a) {
                        arrayList.add(c3895c);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C3895c c3895c2 = (C3895c) it.next();
                    if (c3895c2.f7765c < 5) {
                        long j9 = this.f7750a.f7747a - this.f7754a[r3];
                        C3899g.m8505a("UtilsSDK", "after restart " + ((c3895c2.f7759a - j9) + 1) + " times, sdk will be restore");
                        if (c3895c2.f7759a < j9) {
                            this.f7751a = c3895c2;
                            break;
                        }
                    } else {
                        Log.i("UtilsSDK", "SDK " + c3895c2.f7761a + " has been closed");
                    }
                }
                C3895c c3895c3 = this.f7751a;
                if (c3895c3 == null) {
                    Log.i("UtilsSDK", "NO SDK restore");
                } else {
                    c3895c3.f7765c++;
                    Log.i("UtilsSDK", this.f7751a.f7761a + " will restore --- startSerialNumber:" + this.f7751a.f7759a + "   crashCount:" + this.f7751a.crashCount);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private C3894b(Context context, C3891a c3891a) {
        this.f7753a = null;
        this.context = context;
        this.f7749a = c3891a;
        this.f7753a = new C3898f().m8504a();
        for (int i9 = 0; i9 < 5; i9++) {
            this.f7754a[i9] = (i9 * 5) + 5;
        }
        this.f7755d.put("sdkId", "utils");
        this.f7755d.put("sdkVersion", "2.0.0");
        try {
            m8486a();
            m8492b();
        } catch (Exception e10) {
            Log.d("UtilsSDK", e10.getMessage(), e10);
        }
    }

    /* renamed from: a */
    public static synchronized C3894b m8483a(Context context, C3891a c3891a) {
        try {
            if (f7748b == null) {
                f7748b = new C3894b(context, c3891a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7748b;
    }

    /* renamed from: a */
    private void m8486a() {
        if (C3897e.m8501a(this.context, this.f7750a, this.f7752a)) {
            this.f7750a.f7747a++;
        } else {
            this.f7750a.f7747a = 1L;
        }
    }

    /* renamed from: a */
    public boolean m8495a(C3895c c3895c, SDKMessageCallback sDKMessageCallback) {
        C3895c c3895cM8484a;
        if (c3895c != null && sDKMessageCallback != null) {
            try {
                if (TextUtils.isEmpty(c3895c.f7764b) || TextUtils.isEmpty(c3895c.f7761a) || (c3895cM8484a = m8484a(c3895c, sDKMessageCallback)) == null) {
                    return false;
                }
                boolean zM8491a = m8491a(c3895cM8484a);
                int i9 = c3895cM8484a.crashCount;
                int i10 = c3895cM8484a.f7758a;
                if (i9 == i10) {
                    m8490a(c3895cM8484a.f7761a, c3895cM8484a.f7764b, i9, i10);
                }
                c3895cM8484a.crashCount++;
                C3897e.m8499a(this.context, this.f7750a, this.f7752a);
                if (zM8491a) {
                    m8488a(c3895cM8484a);
                    Log.i("UtilsSDK", "START:" + c3895cM8484a.f7761a + " --- limit:" + c3895cM8484a.f7758a + "  count:" + (c3895cM8484a.crashCount - 1) + "  restore:" + c3895cM8484a.f7765c + "  startSerialNumber:" + c3895cM8484a.f7759a + "  registerSerialNumber:" + c3895cM8484a.f7763b);
                } else {
                    sDKMessageCallback.crashDefendMessage(c3895cM8484a.f7758a, c3895cM8484a.crashCount - 1);
                    Log.i("UtilsSDK", "STOP:" + c3895cM8484a.f7761a + " --- limit:" + c3895cM8484a.f7758a + "  count:" + (c3895cM8484a.crashCount - 1) + "  restore:" + c3895cM8484a.f7765c + "  startSerialNumber:" + c3895cM8484a.f7759a + "  registerSerialNumber:" + c3895cM8484a.f7763b);
                }
                return true;
            } catch (Exception e10) {
                Log.d("UtilsSDK", e10.getMessage(), e10);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m8493b(C3895c c3895c) {
        if (c3895c == null) {
            return;
        }
        int i9 = c3895c.f7765c;
        if (i9 > 0) {
            m8494b(c3895c.f7761a, c3895c.f7764b, i9, 5);
        }
        c3895c.crashCount = 0;
        c3895c.f7765c = 0;
    }

    /* renamed from: b */
    private void m8494b(String str, String str2, int i9, int i10) {
        if (this.f7749a == null) {
            return;
        }
        HashMap map = new HashMap();
        map.putAll(this.f7755d);
        map.put("crashSdkId", str);
        map.put("crashSdkVer", str2);
        map.put("recoverCount", String.valueOf(i9));
        map.put("recoverThreshold", String.valueOf(i10));
        this.f7749a.sendCustomHit("utils_biz_recover", 0L, map);
    }

    /* renamed from: a */
    private C3895c m8484a(C3895c c3895c, SDKMessageCallback sDKMessageCallback) {
        synchronized (this.f7752a) {
            try {
                List<C3895c> list = this.f7752a;
                C3895c c3895c2 = null;
                if (list != null && list.size() > 0) {
                    Iterator<C3895c> it = this.f7752a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C3895c next = it.next();
                        if (next != null && next.f7761a.equals(c3895c.f7761a)) {
                            if (!next.f7764b.equals(c3895c.f7764b)) {
                                next.f7764b = c3895c.f7764b;
                                next.f7758a = c3895c.f7758a;
                                next.f7762b = c3895c.f7762b;
                                next.crashCount = 0;
                                next.f7765c = 0;
                            }
                            if (next.f7766c) {
                                Log.i("UtilsSDK", "SDK " + c3895c.f7761a + " has been registered");
                                return null;
                            }
                            next.f7766c = true;
                            next.f7760a = sDKMessageCallback;
                            next.f7763b = this.f7750a.f7747a;
                            c3895c2 = next;
                        }
                    }
                }
                if (c3895c2 == null) {
                    c3895c2 = (C3895c) c3895c.clone();
                    c3895c2.f7766c = true;
                    c3895c2.f7760a = sDKMessageCallback;
                    c3895c2.crashCount = 0;
                    c3895c2.f7763b = this.f7750a.f7747a;
                    this.f7752a.add(c3895c2);
                }
                return c3895c2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private boolean m8491a(C3895c c3895c) {
        if (c3895c.crashCount < c3895c.f7758a) {
            c3895c.f7759a = c3895c.f7763b;
            return true;
        }
        C3895c c3895c2 = this.f7751a;
        if (c3895c2 == null || !c3895c2.f7761a.equals(c3895c.f7761a)) {
            return false;
        }
        c3895c.crashCount = c3895c.f7758a - 1;
        c3895c.f7759a = c3895c.f7763b;
        return true;
    }

    /* renamed from: a */
    private void m8488a(C3895c c3895c) {
        if (c3895c == null) {
            return;
        }
        C3896d c3896d = new C3896d();
        c3896d.f7767b = c3895c;
        c3896d.f7768d = c3895c.f7762b;
        m8489a(c3896d);
        SDKMessageCallback sDKMessageCallback = c3895c.f7760a;
        if (sDKMessageCallback != null) {
            sDKMessageCallback.crashDefendMessage(c3895c.f7758a, c3895c.crashCount - 1);
        }
    }

    /* renamed from: a */
    private void m8489a(C3896d c3896d) {
        if (c3896d == null || c3896d.f7767b == null) {
            return;
        }
        this.f7753a.execute(new a(c3896d));
    }

    /* renamed from: a */
    private void m8490a(String str, String str2, int i9, int i10) {
        if (this.f7749a == null) {
            return;
        }
        HashMap map = new HashMap();
        map.putAll(this.f7755d);
        map.put("crashSdkId", str);
        map.put("crashSdkVer", str2);
        map.put("curCrashCount", String.valueOf(i9));
        map.put("crashThreshold", String.valueOf(i10));
        this.f7749a.sendCustomHit("utils_biz_crash", 0L, map);
    }
}

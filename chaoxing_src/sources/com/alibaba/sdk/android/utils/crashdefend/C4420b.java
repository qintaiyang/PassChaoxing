package com.alibaba.sdk.android.utils.crashdefend;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.utils.C4417a;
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
public class C4420b {

    /* renamed from: b */
    private static C4420b f9475b;

    /* renamed from: a */
    private C4417a f9476a;

    /* renamed from: a */
    private C4421c f9478a;

    /* renamed from: a */
    private ExecutorService f9480a;
    private Context context;

    /* renamed from: a */
    private C4419a f9477a = new C4419a();

    /* renamed from: a */
    private final List<C4421c> f9479a = new ArrayList();

    /* renamed from: d */
    private Map<String, String> f9482d = new HashMap();

    /* renamed from: a */
    private final int[] f9481a = new int[5];

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.utils.crashdefend.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        private C4422d f9483a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(C4422d c4422d) {
            this.f9483a = c4422d;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4422d c4422d;
            int i11;
            NBSRunnableInstrumentation.preRunMethod(this);
            do {
                try {
                    try {
                        Thread.sleep(1000L);
                        c4422d = this.f9483a;
                        i11 = c4422d.f9495d - 1;
                        c4422d.f9495d = i11;
                    } catch (InterruptedException unused) {
                    } catch (Exception e11) {
                        Log.d("UtilsSDK", e11.getMessage(), e11);
                    }
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } while (i11 > 0);
            if (i11 <= 0) {
                C4420b.this.m11775b(c4422d.f9494b);
                C4423e.m11781a(C4420b.this.context, C4420b.this.f9477a, (List<C4421c>) C4420b.this.f9479a);
            }
        }
    }

    /* renamed from: b */
    public void m11778b(String str, String str2) {
    }

    /* renamed from: b */
    private void m11774b() {
        this.f9478a = null;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f9479a) {
            try {
                for (C4421c c4421c : this.f9479a) {
                    if (c4421c.crashCount >= c4421c.f9485a) {
                        arrayList.add(c4421c);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C4421c c4421c2 = (C4421c) it.next();
                    if (c4421c2.f9492c < 5) {
                        long j11 = this.f9477a.f9474a - this.f9481a[r3];
                        C4425g.m11787a("UtilsSDK", "after restart " + ((c4421c2.f9486a - j11) + 1) + " times, sdk will be restore");
                        if (c4421c2.f9486a < j11) {
                            this.f9478a = c4421c2;
                            break;
                        }
                    } else {
                        Log.i("UtilsSDK", "SDK " + c4421c2.f9488a + " has been closed");
                    }
                }
                C4421c c4421c3 = this.f9478a;
                if (c4421c3 == null) {
                    Log.i("UtilsSDK", "NO SDK restore");
                } else {
                    c4421c3.f9492c++;
                    Log.i("UtilsSDK", this.f9478a.f9488a + " will restore --- startSerialNumber:" + this.f9478a.f9486a + "   crashCount:" + this.f9478a.crashCount);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private C4420b(Context context, C4417a c4417a) {
        this.f9480a = null;
        this.context = context;
        this.f9476a = c4417a;
        this.f9480a = new C4424f().m11786a();
        for (int i11 = 0; i11 < 5; i11++) {
            this.f9481a[i11] = (i11 * 5) + 5;
        }
        this.f9482d.put("sdkId", "utils");
        this.f9482d.put("sdkVersion", "2.0.0");
        try {
            m11768a();
            m11774b();
        } catch (Exception e11) {
            Log.d("UtilsSDK", e11.getMessage(), e11);
        }
    }

    /* renamed from: a */
    public static synchronized C4420b m11765a(Context context, C4417a c4417a) {
        try {
            if (f9475b == null) {
                f9475b = new C4420b(context, c4417a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f9475b;
    }

    /* renamed from: a */
    private void m11768a() {
        if (C4423e.m11783a(this.context, this.f9477a, this.f9479a)) {
            this.f9477a.f9474a++;
        } else {
            this.f9477a.f9474a = 1L;
        }
    }

    /* renamed from: a */
    public boolean m11777a(C4421c c4421c, SDKMessageCallback sDKMessageCallback) {
        C4421c c4421cM11766a;
        if (c4421c != null && sDKMessageCallback != null) {
            try {
                if (TextUtils.isEmpty(c4421c.f9491b) || TextUtils.isEmpty(c4421c.f9488a) || (c4421cM11766a = m11766a(c4421c, sDKMessageCallback)) == null) {
                    return false;
                }
                boolean zM11773a = m11773a(c4421cM11766a);
                int i11 = c4421cM11766a.crashCount;
                int i12 = c4421cM11766a.f9485a;
                if (i11 == i12) {
                    m11772a(c4421cM11766a.f9488a, c4421cM11766a.f9491b, i11, i12);
                }
                c4421cM11766a.crashCount++;
                C4423e.m11781a(this.context, this.f9477a, this.f9479a);
                if (zM11773a) {
                    m11770a(c4421cM11766a);
                    Log.i("UtilsSDK", "START:" + c4421cM11766a.f9488a + " --- limit:" + c4421cM11766a.f9485a + "  count:" + (c4421cM11766a.crashCount - 1) + "  restore:" + c4421cM11766a.f9492c + "  startSerialNumber:" + c4421cM11766a.f9486a + "  registerSerialNumber:" + c4421cM11766a.f9490b);
                } else {
                    sDKMessageCallback.crashDefendMessage(c4421cM11766a.f9485a, c4421cM11766a.crashCount - 1);
                    Log.i("UtilsSDK", "STOP:" + c4421cM11766a.f9488a + " --- limit:" + c4421cM11766a.f9485a + "  count:" + (c4421cM11766a.crashCount - 1) + "  restore:" + c4421cM11766a.f9492c + "  startSerialNumber:" + c4421cM11766a.f9486a + "  registerSerialNumber:" + c4421cM11766a.f9490b);
                }
                return true;
            } catch (Exception e11) {
                Log.d("UtilsSDK", e11.getMessage(), e11);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m11775b(C4421c c4421c) {
        if (c4421c == null) {
            return;
        }
        int i11 = c4421c.f9492c;
        if (i11 > 0) {
            m11776b(c4421c.f9488a, c4421c.f9491b, i11, 5);
        }
        c4421c.crashCount = 0;
        c4421c.f9492c = 0;
    }

    /* renamed from: b */
    private void m11776b(String str, String str2, int i11, int i12) {
        if (this.f9476a == null) {
            return;
        }
        HashMap map = new HashMap();
        map.putAll(this.f9482d);
        map.put("crashSdkId", str);
        map.put("crashSdkVer", str2);
        map.put("recoverCount", String.valueOf(i11));
        map.put("recoverThreshold", String.valueOf(i12));
        this.f9476a.sendCustomHit("utils_biz_recover", 0L, map);
    }

    /* renamed from: a */
    private C4421c m11766a(C4421c c4421c, SDKMessageCallback sDKMessageCallback) {
        synchronized (this.f9479a) {
            try {
                List<C4421c> list = this.f9479a;
                C4421c c4421c2 = null;
                if (list != null && list.size() > 0) {
                    Iterator<C4421c> it = this.f9479a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C4421c next = it.next();
                        if (next != null && next.f9488a.equals(c4421c.f9488a)) {
                            if (!next.f9491b.equals(c4421c.f9491b)) {
                                next.f9491b = c4421c.f9491b;
                                next.f9485a = c4421c.f9485a;
                                next.f9489b = c4421c.f9489b;
                                next.crashCount = 0;
                                next.f9492c = 0;
                            }
                            if (next.f9493c) {
                                Log.i("UtilsSDK", "SDK " + c4421c.f9488a + " has been registered");
                                return null;
                            }
                            next.f9493c = true;
                            next.f9487a = sDKMessageCallback;
                            next.f9490b = this.f9477a.f9474a;
                            c4421c2 = next;
                        }
                    }
                }
                if (c4421c2 == null) {
                    c4421c2 = (C4421c) c4421c.clone();
                    c4421c2.f9493c = true;
                    c4421c2.f9487a = sDKMessageCallback;
                    c4421c2.crashCount = 0;
                    c4421c2.f9490b = this.f9477a.f9474a;
                    this.f9479a.add(c4421c2);
                }
                return c4421c2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private boolean m11773a(C4421c c4421c) {
        if (c4421c.crashCount < c4421c.f9485a) {
            c4421c.f9486a = c4421c.f9490b;
            return true;
        }
        C4421c c4421c2 = this.f9478a;
        if (c4421c2 == null || !c4421c2.f9488a.equals(c4421c.f9488a)) {
            return false;
        }
        c4421c.crashCount = c4421c.f9485a - 1;
        c4421c.f9486a = c4421c.f9490b;
        return true;
    }

    /* renamed from: a */
    private void m11770a(C4421c c4421c) {
        if (c4421c == null) {
            return;
        }
        C4422d c4422d = new C4422d();
        c4422d.f9494b = c4421c;
        c4422d.f9495d = c4421c.f9489b;
        m11771a(c4422d);
        SDKMessageCallback sDKMessageCallback = c4421c.f9487a;
        if (sDKMessageCallback != null) {
            sDKMessageCallback.crashDefendMessage(c4421c.f9485a, c4421c.crashCount - 1);
        }
    }

    /* renamed from: a */
    private void m11771a(C4422d c4422d) {
        if (c4422d == null || c4422d.f9494b == null) {
            return;
        }
        this.f9480a.execute(new a(c4422d));
    }

    /* renamed from: a */
    private void m11772a(String str, String str2, int i11, int i12) {
        if (this.f9476a == null) {
            return;
        }
        HashMap map = new HashMap();
        map.putAll(this.f9482d);
        map.put("crashSdkId", str);
        map.put("crashSdkVer", str2);
        map.put("curCrashCount", String.valueOf(i11));
        map.put("crashThreshold", String.valueOf(i12));
        this.f9476a.sendCustomHit("utils_biz_crash", 0L, map);
    }
}

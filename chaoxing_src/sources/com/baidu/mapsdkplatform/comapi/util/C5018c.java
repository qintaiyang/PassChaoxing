package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5018c {

    /* renamed from: a */
    private static final ExecutorService f14210a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static int f14211b = -1;

    /* renamed from: c */
    private int f14212c;

    /* renamed from: d */
    private Context f14213d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.c$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f14214a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(String str) {
            this.f14214a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int unused = C5018c.f14211b = C5018c.this.f14213d.getSharedPreferences("ad_auth", 0).getInt(this.f14214a, 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.c$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f14216a;

        /* renamed from: b */
        final /* synthetic */ int f14217b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(String str, int i11) {
            this.f14216a = str;
            this.f14217b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C5018c.this.f14213d.getSharedPreferences("ad_auth", 0).edit().putInt(this.f14216a, this.f14217b).apply();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.c$c */
    public static class c {

        /* renamed from: a */
        private static final C5018c f14219a = new C5018c(null);
    }

    public /* synthetic */ C5018c(a aVar) {
        this();
    }

    /* renamed from: b */
    public void m15187b(int i11) {
        if (i11 == -1 && (i11 = m15182a("ad_key")) == -101) {
            return;
        }
        this.f14212c = i11;
        m15185a("ad_key", i11);
    }

    private C5018c() {
    }

    /* renamed from: c */
    public boolean m15189c() {
        int i11 = this.f14212c;
        return i11 >= 0 && (i11 & 65536) == 65536;
    }

    /* renamed from: d */
    public boolean m15190d() {
        int i11 = this.f14212c;
        return i11 >= 0 && (i11 & 1) == 1;
    }

    /* renamed from: e */
    public boolean m15191e() {
        int i11 = this.f14212c;
        return i11 >= 0 && (i11 & 1024) == 1024;
    }

    /* renamed from: a */
    public static C5018c m15184a() {
        return c.f14219a;
    }

    /* renamed from: a */
    public void m15186a(Context context) {
        this.f14213d = context;
    }

    /* renamed from: b */
    public boolean m15188b() {
        int i11 = this.f14212c;
        return i11 >= 0 && (i11 & 33554432) == 33554432;
    }

    /* renamed from: a */
    private int m15182a(String str) {
        if (this.f14213d == null) {
            return -101;
        }
        if (f14211b == -1) {
            f14210a.execute(new a(str));
        }
        return f14211b;
    }

    /* renamed from: a */
    private void m15185a(String str, int i11) {
        if (this.f14213d == null) {
            return;
        }
        f14211b = i11;
        f14210a.execute(new b(str, i11));
    }
}

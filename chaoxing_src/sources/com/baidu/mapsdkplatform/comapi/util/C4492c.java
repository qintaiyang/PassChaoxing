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
public class C4492c {

    /* renamed from: a */
    private static final ExecutorService f12483a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static int f12484b = -1;

    /* renamed from: c */
    private int f12485c;

    /* renamed from: d */
    private Context f12486d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.c$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f12487a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(String str) {
            this.f12487a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int unused = C4492c.f12484b = C4492c.this.f12486d.getSharedPreferences("ad_auth", 0).getInt(this.f12487a, 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.c$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f12489a;

        /* renamed from: b */
        final /* synthetic */ int f12490b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(String str, int i9) {
            this.f12489a = str;
            this.f12490b = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4492c.this.f12486d.getSharedPreferences("ad_auth", 0).edit().putInt(this.f12489a, this.f12490b).apply();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.c$c */
    public static class c {

        /* renamed from: a */
        private static final C4492c f12492a = new C4492c(null);
    }

    public /* synthetic */ C4492c(a aVar) {
        this();
    }

    /* renamed from: b */
    public void m11906b(int i9) {
        if (i9 == -1 && (i9 = m11901a("ad_key")) == -101) {
            return;
        }
        this.f12485c = i9;
        m11904a("ad_key", i9);
    }

    private C4492c() {
    }

    /* renamed from: c */
    public boolean m11908c() {
        int i9 = this.f12485c;
        return i9 >= 0 && (i9 & 65536) == 65536;
    }

    /* renamed from: d */
    public boolean m11909d() {
        int i9 = this.f12485c;
        return i9 >= 0 && (i9 & 1) == 1;
    }

    /* renamed from: e */
    public boolean m11910e() {
        int i9 = this.f12485c;
        return i9 >= 0 && (i9 & 1024) == 1024;
    }

    /* renamed from: a */
    public static C4492c m11903a() {
        return c.f12492a;
    }

    /* renamed from: a */
    public void m11905a(Context context) {
        this.f12486d = context;
    }

    /* renamed from: b */
    public boolean m11907b() {
        int i9 = this.f12485c;
        return i9 >= 0 && (i9 & 33554432) == 33554432;
    }

    /* renamed from: a */
    private int m11901a(String str) {
        if (this.f12486d == null) {
            return -101;
        }
        if (f12484b == -1) {
            f12483a.execute(new a(str));
        }
        return f12484b;
    }

    /* renamed from: a */
    private void m11904a(String str, int i9) {
        if (this.f12486d == null) {
            return;
        }
        f12484b = i9;
        f12483a.execute(new b(str, i9));
    }
}

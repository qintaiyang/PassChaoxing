package com.alibaba.sdk.android.httpdns.p065g;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.net.HttpDnsNetworkDetector;
import com.alibaba.sdk.android.httpdns.p074p.C3872c;
import com.bumptech.glide.manager.C5026f;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.g.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3807a {

    /* renamed from: a */
    private Context f7435a;

    /* renamed from: a */
    private String f7436a;

    /* renamed from: a */
    private final ArrayList<c> f7437a;

    /* renamed from: a */
    private final ExecutorService f7438a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.g.a$a */
    public class a extends BroadcastReceiver {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.alibaba.sdk.android.httpdns.g.a$a$a, reason: collision with other inner class name */
        public class RunnableC7974a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Context f7440a;

            /* renamed from: a */
            final /* synthetic */ Intent f7441a;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC7974a(Intent intent, Context context) {
                this.f7441a = intent;
                this.f7440a = context;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                if (a.this.isInitialStickyBroadcast()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(this.f7441a.getAction()) && C3807a.m8187b(this.f7440a)) {
                    String strM8180a = C3807a.this.m8180a();
                    HttpDnsNetworkDetector.getInstance().cleanCache(!strM8180a.equals("None_Network"));
                    if (!strM8180a.equals("None_Network") && !strM8180a.equalsIgnoreCase(C3807a.this.f7436a)) {
                        Iterator it = C3807a.this.f7437a.iterator();
                        while (it.hasNext()) {
                            ((c) it.next()).mo8171a(strM8180a);
                        }
                    }
                    if (!strM8180a.equals("None_Network")) {
                        C3807a.this.f7436a = strM8180a;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                C3807a.this.f7438a.execute(new RunnableC7974a(intent, context));
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.g.a$b */
    public static class b {

        /* renamed from: a */
        private static final C3807a f7443a = new C3807a(null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.g.a$c */
    public interface c {
        /* renamed from: a */
        void mo8171a(String str);
    }

    private C3807a() {
        this.f7436a = "None_Network";
        this.f7437a = new ArrayList<>();
        this.f7438a = C3872c.m8438a("network");
    }

    /* renamed from: a */
    private static int m8178a(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid());
    }

    public /* synthetic */ C3807a(a aVar) {
        this();
    }

    /* renamed from: a */
    public static C3807a m8179a() {
        return b.f7443a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m8187b(Context context) {
        try {
            return m8178a(context, C5026f.f14646b) == 0;
        } catch (Throwable th) {
            HttpDnsLog.m8386b("check network info permission fail", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m8180a() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f7435a.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
                String typeName = activeNetworkInfo.getTypeName();
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8381a("[detectCurrentNetwork] - Network name:" + typeName + " subType name: " + activeNetworkInfo.getSubtypeName());
                }
                return typeName == null ? "None_Network" : typeName;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return "None_Network";
    }

    /* renamed from: a */
    public void m8188a(Context context) {
        if (context == null) {
            throw new IllegalStateException("Context can't be null");
        }
        if (this.f7435a != null) {
            return;
        }
        this.f7435a = context.getApplicationContext();
        a aVar = new a();
        try {
            if (m8187b(this.f7435a)) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                this.f7435a.registerReceiver(aVar, intentFilter);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m8189a(c cVar) {
        this.f7437a.add(cVar);
    }
}

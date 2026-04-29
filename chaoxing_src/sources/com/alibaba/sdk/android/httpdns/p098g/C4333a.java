package com.alibaba.sdk.android.httpdns.p098g;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.net.HttpDnsNetworkDetector;
import com.alibaba.sdk.android.httpdns.p107p.C4398c;
import com.bumptech.glide.manager.C5552f;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.cloud.stream.tts.core.p444ws.Constant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.g.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4333a {

    /* renamed from: a */
    private Context f9162a;

    /* renamed from: a */
    private String f9163a;

    /* renamed from: a */
    private final ArrayList<c> f9164a;

    /* renamed from: a */
    private final ExecutorService f9165a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.g.a$a */
    public class a extends BroadcastReceiver {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.alibaba.sdk.android.httpdns.g.a$a$a, reason: collision with other inner class name */
        public class RunnableC42041a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Context f9167a;

            /* renamed from: a */
            final /* synthetic */ Intent f9168a;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42041a(Intent intent, Context context) {
                this.f9168a = intent;
                this.f9167a = context;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (a.this.isInitialStickyBroadcast()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(this.f9168a.getAction()) && C4333a.m11469b(this.f9167a)) {
                    String strM11462a = C4333a.this.m11462a();
                    HttpDnsNetworkDetector.getInstance().cleanCache(!strM11462a.equals("None_Network"));
                    if (!strM11462a.equals("None_Network") && !strM11462a.equalsIgnoreCase(C4333a.this.f9163a)) {
                        Iterator it = C4333a.this.f9164a.iterator();
                        while (it.hasNext()) {
                            ((c) it.next()).mo11453a(strM11462a);
                        }
                    }
                    if (!strM11462a.equals("None_Network")) {
                        C4333a.this.f9163a = strM11462a;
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
                C4333a.this.f9165a.execute(new RunnableC42041a(intent, context));
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.g.a$b */
    public static class b {

        /* renamed from: a */
        private static final C4333a f9170a = new C4333a(null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.g.a$c */
    public interface c {
        /* renamed from: a */
        void mo11453a(String str);
    }

    private C4333a() {
        this.f9163a = "None_Network";
        this.f9164a = new ArrayList<>();
        this.f9165a = C4398c.m11720a(Constant.NETWORK_KEY);
    }

    /* renamed from: a */
    private static int m11460a(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid());
    }

    public /* synthetic */ C4333a(a aVar) {
        this();
    }

    /* renamed from: a */
    public static C4333a m11461a() {
        return b.f9170a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m11469b(Context context) {
        try {
            return m11460a(context, C5552f.f16373b) == 0;
        } catch (Throwable th2) {
            HttpDnsLog.m11668b("check network info permission fail", th2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m11462a() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f9162a.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
                String typeName = activeNetworkInfo.getTypeName();
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11663a("[detectCurrentNetwork] - Network name:" + typeName + " subType name: " + activeNetworkInfo.getSubtypeName());
                }
                return typeName == null ? "None_Network" : typeName;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return "None_Network";
    }

    /* renamed from: a */
    public void m11470a(Context context) {
        if (context == null) {
            throw new IllegalStateException("Context can't be null");
        }
        if (this.f9162a != null) {
            return;
        }
        this.f9162a = context.getApplicationContext();
        a aVar = new a();
        try {
            if (m11469b(this.f9162a)) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                this.f9162a.registerReceiver(aVar, intentFilter);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m11471a(c cVar) {
        this.f9164a.add(cVar);
    }
}

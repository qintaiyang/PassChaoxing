package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.manager.InterfaceC5549c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import p058c4.C3109g;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5567u {

    /* renamed from: d */
    public static volatile C5567u f16410d = null;

    /* renamed from: e */
    public static final String f16411e = "ConnectivityMonitor";

    /* renamed from: a */
    public final c f16412a;

    /* renamed from: b */
    @GuardedBy("this")
    public final Set<InterfaceC5549c.a> f16413b = new HashSet();

    /* renamed from: c */
    @GuardedBy("this")
    public boolean f16414c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.u$a */
    public class a implements C3109g.b<ConnectivityManager> {

        /* renamed from: a */
        public final /* synthetic */ Context f16415a;

        public a(Context context) {
            this.f16415a = context;
        }

        @Override // p058c4.C3109g.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f16415a.getSystemService("connectivity");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.u$b */
    public class b implements InterfaceC5549c.a {
        public b() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC5549c.a
        /* renamed from: a */
        public void mo17599a(boolean z11) {
            ArrayList arrayList;
            C3116n.m5085b();
            synchronized (C5567u.this) {
                arrayList = new ArrayList(C5567u.this.f16413b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC5549c.a) it.next()).mo17599a(z11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.u$c */
    public interface c {
        boolean register();

        void unregister();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(24)
    /* renamed from: com.bumptech.glide.manager.u$d */
    public static final class d implements c {

        /* renamed from: a */
        public boolean f16418a;

        /* renamed from: b */
        public final InterfaceC5549c.a f16419b;

        /* renamed from: c */
        public final C3109g.b<ConnectivityManager> f16420c;

        /* renamed from: d */
        public final ConnectivityManager.NetworkCallback f16421d = new a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.manager.u$d$a */
        public class a extends ConnectivityManager.NetworkCallback {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.bumptech.glide.manager.u$d$a$a, reason: collision with other inner class name */
            public class RunnableC42051a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                final /* synthetic */ boolean val$newState;

                public RunnableC42051a(boolean z11) {
                    this.val$newState = z11;
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    a.this.m18216a(this.val$newState);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@NonNull Network network) {
                m18217b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@NonNull Network network) {
                m18217b(false);
            }

            public a() {
            }

            /* renamed from: b */
            public final void m18217b(boolean z11) {
                C3116n.m5107x(new RunnableC42051a(z11));
            }

            /* renamed from: a */
            public void m18216a(boolean z11) {
                C3116n.m5085b();
                d dVar = d.this;
                boolean z12 = dVar.f16418a;
                dVar.f16418a = z11;
                if (z12 != z11) {
                    dVar.f16419b.mo17599a(z11);
                }
            }
        }

        @Override // com.bumptech.glide.manager.C5567u.c
        @SuppressLint({"MissingPermission"})
        public boolean register() {
            this.f16418a = this.f16420c.get().getActiveNetwork() != null;
            try {
                this.f16420c.get().registerDefaultNetworkCallback(this.f16421d);
                return true;
            } catch (RuntimeException e11) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e11);
                }
                return false;
            }
        }

        @Override // com.bumptech.glide.manager.C5567u.c
        public void unregister() {
            this.f16420c.get().unregisterNetworkCallback(this.f16421d);
        }

        public d(C3109g.b<ConnectivityManager> bVar, InterfaceC5549c.a aVar) {
            this.f16420c = bVar;
            this.f16419b = aVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.u$e */
    public static final class e implements c {

        /* renamed from: g */
        public static final Executor f16423g = AsyncTask.SERIAL_EXECUTOR;

        /* renamed from: a */
        public final Context f16424a;

        /* renamed from: b */
        public final InterfaceC5549c.a f16425b;

        /* renamed from: c */
        public final C3109g.b<ConnectivityManager> f16426c;

        /* renamed from: d */
        public volatile boolean f16427d;

        /* renamed from: e */
        public volatile boolean f16428e;

        /* renamed from: f */
        public final BroadcastReceiver f16429f = new a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.manager.u$e$a */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(@NonNull Context context, Intent intent) {
                e.this.m18220c();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.bumptech.glide.manager.u$e$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                e eVar = e.this;
                eVar.f16427d = eVar.m18218a();
                try {
                    e eVar2 = e.this;
                    eVar2.f16424a.registerReceiver(eVar2.f16429f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    e.this.f16428e = true;
                } catch (SecurityException e11) {
                    if (Log.isLoggable("ConnectivityMonitor", 5)) {
                        Log.w("ConnectivityMonitor", "Failed to register", e11);
                    }
                    e.this.f16428e = false;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.bumptech.glide.manager.u$e$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!e.this.f16428e) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                e.this.f16428e = false;
                e eVar = e.this;
                eVar.f16424a.unregisterReceiver(eVar.f16429f);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.bumptech.glide.manager.u$e$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                boolean z11 = e.this.f16427d;
                e eVar = e.this;
                eVar.f16427d = eVar.m18218a();
                if (z11 != e.this.f16427d) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + e.this.f16427d);
                    }
                    e eVar2 = e.this;
                    eVar2.m18219b(eVar2.f16427d);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.bumptech.glide.manager.u$e$e, reason: collision with other inner class name */
        public class RunnableC42052e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$isConnected;

            public RunnableC42052e(boolean z11) {
                this.val$isConnected = z11;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                e.this.f16425b.mo17599a(this.val$isConnected);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @SuppressLint({"MissingPermission"})
        /* renamed from: a */
        public boolean m18218a() {
            try {
                NetworkInfo activeNetworkInfo = this.f16426c.get().getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            } catch (RuntimeException e11) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e11);
                }
                return true;
            }
        }

        /* renamed from: b */
        public void m18219b(boolean z11) {
            C3116n.m5107x(new RunnableC42052e(z11));
        }

        /* renamed from: c */
        public void m18220c() {
            f16423g.execute(new d());
        }

        @Override // com.bumptech.glide.manager.C5567u.c
        public boolean register() {
            f16423g.execute(new b());
            return true;
        }

        @Override // com.bumptech.glide.manager.C5567u.c
        public void unregister() {
            f16423g.execute(new c());
        }

        public e(Context context, C3109g.b<ConnectivityManager> bVar, InterfaceC5549c.a aVar) {
            this.f16424a = context.getApplicationContext();
            this.f16426c = bVar;
            this.f16425b = aVar;
        }
    }

    @VisibleForTesting
    /* renamed from: e */
    public static void m18210e() {
        f16410d = null;
    }

    /* renamed from: d */
    public synchronized void m18213d(InterfaceC5549c.a aVar) {
        this.f16413b.add(aVar);
        m18211b();
    }

    /* renamed from: f */
    public synchronized void m18214f(InterfaceC5549c.a aVar) {
        this.f16413b.remove(aVar);
        m18212c();
    }

    /* renamed from: a */
    public static C5567u m18209a(@NonNull Context context) {
        if (f16410d == null) {
            synchronized (C5567u.class) {
                try {
                    if (f16410d == null) {
                        f16410d = new C5567u(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f16410d;
    }

    @GuardedBy("this")
    /* renamed from: b */
    public final void m18211b() {
        if (this.f16414c || this.f16413b.isEmpty()) {
            return;
        }
        this.f16414c = this.f16412a.register();
    }

    @GuardedBy("this")
    /* renamed from: c */
    public final void m18212c() {
        if (this.f16414c && this.f16413b.isEmpty()) {
            this.f16412a.unregister();
            this.f16414c = false;
        }
    }

    public C5567u(@NonNull Context context) {
        c eVar;
        C3109g.b bVarM5060a = C3109g.m5060a(new a(context));
        b bVar = new b();
        if (Build.VERSION.SDK_INT >= 24) {
            eVar = new d(bVarM5060a, bVar);
        } else {
            eVar = new e(context, bVarM5060a, bVar);
        }
        this.f16412a = eVar;
    }
}

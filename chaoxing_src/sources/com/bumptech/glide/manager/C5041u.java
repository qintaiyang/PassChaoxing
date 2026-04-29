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
import com.bumptech.glide.manager.InterfaceC5023c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import p028c4.C2664g;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5041u {

    /* renamed from: d */
    public static volatile C5041u f14683d = null;

    /* renamed from: e */
    public static final String f14684e = "ConnectivityMonitor";

    /* renamed from: a */
    public final c f14685a;

    /* renamed from: b */
    @GuardedBy("this")
    public final Set<InterfaceC5023c.a> f14686b = new HashSet();

    /* renamed from: c */
    @GuardedBy("this")
    public boolean f14687c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.u$a */
    public class a implements C2664g.b<ConnectivityManager> {

        /* renamed from: a */
        public final /* synthetic */ Context f14688a;

        public a(Context context) {
            this.f14688a = context;
        }

        @Override // p028c4.C2664g.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f14688a.getSystemService("connectivity");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.u$b */
    public class b implements InterfaceC5023c.a {
        public b() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC5023c.a
        /* renamed from: a */
        public void mo14329a(boolean z9) {
            ArrayList arrayList;
            C2671n.m2154b();
            synchronized (C5041u.this) {
                arrayList = new ArrayList(C5041u.this.f14686b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC5023c.a) it.next()).mo14329a(z9);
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
        public boolean f14691a;

        /* renamed from: b */
        public final InterfaceC5023c.a f14692b;

        /* renamed from: c */
        public final C2664g.b<ConnectivityManager> f14693c;

        /* renamed from: d */
        public final ConnectivityManager.NetworkCallback f14694d = new a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.manager.u$d$a */
        public class a extends ConnectivityManager.NetworkCallback {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.bumptech.glide.manager.u$d$a$a, reason: collision with other inner class name */
            public class RunnableC7984a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                final /* synthetic */ boolean val$newState;

                public RunnableC7984a(boolean z9) {
                    this.val$newState = z9;
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    a.this.m14946a(this.val$newState);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@NonNull Network network) {
                m14947b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@NonNull Network network) {
                m14947b(false);
            }

            public a() {
            }

            /* renamed from: b */
            public final void m14947b(boolean z9) {
                C2671n.m2176x(new RunnableC7984a(z9));
            }

            /* renamed from: a */
            public void m14946a(boolean z9) {
                C2671n.m2154b();
                d dVar = d.this;
                boolean z10 = dVar.f14691a;
                dVar.f14691a = z9;
                if (z10 != z9) {
                    dVar.f14692b.mo14329a(z9);
                }
            }
        }

        @Override // com.bumptech.glide.manager.C5041u.c
        @SuppressLint({"MissingPermission"})
        public boolean register() {
            this.f14691a = this.f14693c.get().getActiveNetwork() != null;
            try {
                this.f14693c.get().registerDefaultNetworkCallback(this.f14694d);
                return true;
            } catch (RuntimeException e10) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e10);
                }
                return false;
            }
        }

        @Override // com.bumptech.glide.manager.C5041u.c
        public void unregister() {
            this.f14693c.get().unregisterNetworkCallback(this.f14694d);
        }

        public d(C2664g.b<ConnectivityManager> bVar, InterfaceC5023c.a aVar) {
            this.f14693c = bVar;
            this.f14692b = aVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.u$e */
    public static final class e implements c {

        /* renamed from: g */
        public static final Executor f14696g = AsyncTask.SERIAL_EXECUTOR;

        /* renamed from: a */
        public final Context f14697a;

        /* renamed from: b */
        public final InterfaceC5023c.a f14698b;

        /* renamed from: c */
        public final C2664g.b<ConnectivityManager> f14699c;

        /* renamed from: d */
        public volatile boolean f14700d;

        /* renamed from: e */
        public volatile boolean f14701e;

        /* renamed from: f */
        public final BroadcastReceiver f14702f = new a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.bumptech.glide.manager.u$e$a */
        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(@NonNull Context context, Intent intent) {
                e.this.m14950c();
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
                eVar.f14700d = eVar.m14948a();
                try {
                    e eVar2 = e.this;
                    eVar2.f14697a.registerReceiver(eVar2.f14702f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    e.this.f14701e = true;
                } catch (SecurityException e10) {
                    if (Log.isLoggable("ConnectivityMonitor", 5)) {
                        Log.w("ConnectivityMonitor", "Failed to register", e10);
                    }
                    e.this.f14701e = false;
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
                if (!e.this.f14701e) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                e.this.f14701e = false;
                e eVar = e.this;
                eVar.f14697a.unregisterReceiver(eVar.f14702f);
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
                boolean z9 = e.this.f14700d;
                e eVar = e.this;
                eVar.f14700d = eVar.m14948a();
                if (z9 != e.this.f14700d) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + e.this.f14700d);
                    }
                    e eVar2 = e.this;
                    eVar2.m14949b(eVar2.f14700d);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.bumptech.glide.manager.u$e$e, reason: collision with other inner class name */
        public class RunnableC7985e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$isConnected;

            public RunnableC7985e(boolean z9) {
                this.val$isConnected = z9;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                e.this.f14698b.mo14329a(this.val$isConnected);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @SuppressLint({"MissingPermission"})
        /* renamed from: a */
        public boolean m14948a() {
            try {
                NetworkInfo activeNetworkInfo = this.f14699c.get().getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            } catch (RuntimeException e10) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e10);
                }
                return true;
            }
        }

        /* renamed from: b */
        public void m14949b(boolean z9) {
            C2671n.m2176x(new RunnableC7985e(z9));
        }

        /* renamed from: c */
        public void m14950c() {
            f14696g.execute(new d());
        }

        @Override // com.bumptech.glide.manager.C5041u.c
        public boolean register() {
            f14696g.execute(new b());
            return true;
        }

        @Override // com.bumptech.glide.manager.C5041u.c
        public void unregister() {
            f14696g.execute(new c());
        }

        public e(Context context, C2664g.b<ConnectivityManager> bVar, InterfaceC5023c.a aVar) {
            this.f14697a = context.getApplicationContext();
            this.f14699c = bVar;
            this.f14698b = aVar;
        }
    }

    @VisibleForTesting
    /* renamed from: e */
    public static void m14940e() {
        f14683d = null;
    }

    /* renamed from: d */
    public synchronized void m14943d(InterfaceC5023c.a aVar) {
        this.f14686b.add(aVar);
        m14941b();
    }

    /* renamed from: f */
    public synchronized void m14944f(InterfaceC5023c.a aVar) {
        this.f14686b.remove(aVar);
        m14942c();
    }

    /* renamed from: a */
    public static C5041u m14939a(@NonNull Context context) {
        if (f14683d == null) {
            synchronized (C5041u.class) {
                try {
                    if (f14683d == null) {
                        f14683d = new C5041u(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f14683d;
    }

    @GuardedBy("this")
    /* renamed from: b */
    public final void m14941b() {
        if (this.f14687c || this.f14686b.isEmpty()) {
            return;
        }
        this.f14687c = this.f14685a.register();
    }

    @GuardedBy("this")
    /* renamed from: c */
    public final void m14942c() {
        if (this.f14687c && this.f14686b.isEmpty()) {
            this.f14685a.unregister();
            this.f14687c = false;
        }
    }

    public C5041u(@NonNull Context context) {
        c eVar;
        C2664g.b bVarM2129a = C2664g.m2129a(new a(context));
        b bVar = new b();
        if (Build.VERSION.SDK_INT >= 24) {
            eVar = new d(bVarM2129a, bVar);
        } else {
            eVar = new e(context, bVarM2129a, bVar);
        }
        this.f14685a = eVar;
    }
}

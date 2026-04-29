package com.chaoxing.mobile.group;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NetWorkChangeReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public Handler f46573a = new Handler();

    /* renamed from: b */
    public InterfaceC13556b f46574b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.NetWorkChangeReceiver$a */
    public class RunnableC13555a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public RunnableC13555a(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C33960f.m137142r(this.val$context) && !C33960f.m137136l(this.val$context)) {
                Context context = this.val$context;
                C6518a.m23606k(context, context.getString(C8207R.string.net_connection_closed_message)).m23623s();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NetWorkChangeReceiver$b */
    public interface InterfaceC13556b {
        /* renamed from: a */
        void mo52201a();
    }

    /* renamed from: a */
    public void m52200a(InterfaceC13556b onNetChangeListener) {
        this.f46574b = onNetChangeListener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
        NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
        if (networkInfo == null || !networkInfo.isConnected()) {
            if (networkInfo2 == null || !networkInfo2.isConnected()) {
                this.f46573a.postDelayed(new RunnableC13555a(context), 1500L);
            }
        }
    }
}

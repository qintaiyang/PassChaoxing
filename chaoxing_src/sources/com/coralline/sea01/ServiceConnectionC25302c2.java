package com.coralline.sea01;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.c2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class ServiceConnectionC25302c2 implements ServiceConnection {

    /* renamed from: c */
    public static final ThreadPoolExecutor f96331c = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());

    /* renamed from: a */
    public boolean f96332a = false;

    /* renamed from: b */
    public final LinkedBlockingQueue<IBinder> f96333b = new LinkedBlockingQueue<>(1);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.coralline.sea01.c2$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ IBinder f96334a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(IBinder iBinder) {
            this.f96334a = iBinder;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Log.d("PPSSerivceConnection", "onServiceConnected " + System.currentTimeMillis());
                ServiceConnectionC25302c2.this.f96333b.offer(this.f96334a);
            } catch (Throwable th2) {
                StringBuilder sbM103473a = C25291a.m103473a("onServiceConnected  ");
                sbM103473a.append(th2.getClass().getSimpleName());
                Log.w("PPSSerivceConnection", sbM103473a.toString());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public IBinder m103492a() {
        if (this.f96332a) {
            throw new IllegalStateException();
        }
        this.f96332a = true;
        return this.f96333b.take();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.d("PPSSerivceConnection", "onServiceConnected");
        f96331c.execute(new a(iBinder));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        StringBuilder sbM103473a = C25291a.m103473a("onServiceDisconnected ");
        sbM103473a.append(System.currentTimeMillis());
        Log.d("PPSSerivceConnection", sbM103473a.toString());
    }
}

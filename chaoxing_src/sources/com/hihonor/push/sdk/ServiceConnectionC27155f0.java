package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.sdk.C27197z;
import com.hihonor.push.sdk.InterfaceC27142b0;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ServiceConnectionC27155f0 implements ServiceConnection {

    /* renamed from: e */
    public static final Object f102254e = new Object();

    /* renamed from: a */
    public final RemoteServiceBean f102255a;

    /* renamed from: b */
    public a f102256b;

    /* renamed from: c */
    public Handler f102257c = null;

    /* renamed from: d */
    public boolean f102258d = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hihonor.push.sdk.f0$a */
    public interface a {
    }

    /* renamed from: a */
    public final void m109291a(int i11) {
        a aVar = this.f102256b;
        if (aVar != null) {
            C27145c0 c27145c0 = (C27145c0) aVar;
            c27145c0.f102241a.f102244a.set(i11 == HonorPushErrorEnum.ERROR_SERVICE_TIME_OUT.statusCode ? 2 : 1);
            c27145c0.f102241a.m109288a(i11);
            c27145c0.f102241a.f102245b = null;
        }
    }

    /* renamed from: b */
    public void m109292b() {
        try {
            Log.i("AIDLSrvConnection", "trying to unbind service from " + this);
            C27169l.f102282e.m109299a().unbindService(this);
        } catch (Exception e11) {
            e11.getMessage();
        }
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        Log.i("AIDLSrvConnection", "enter onNullBinding, than unBind.");
        if (this.f102258d) {
            this.f102258d = false;
            return;
        }
        m109292b();
        m109290a();
        a aVar = this.f102256b;
        if (aVar != null) {
            C27145c0 c27145c0 = (C27145c0) aVar;
            c27145c0.f102241a.f102244a.set(1);
            c27145c0.f102241a.m109288a(8002005);
            c27145c0.f102241a.f102245b = null;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.i("AIDLSrvConnection", "enter onServiceConnected.");
        m109290a();
        a aVar = this.f102256b;
        if (aVar != null) {
            C27145c0 c27145c0 = (C27145c0) aVar;
            c27145c0.f102241a.f102245b = IPushInvoke.Stub.asInterface(iBinder);
            if (c27145c0.f102241a.f102245b == null) {
                c27145c0.f102241a.f102247d.m109292b();
                c27145c0.f102241a.f102244a.set(1);
                c27145c0.f102241a.m109288a(8002001);
                return;
            }
            c27145c0.f102241a.f102244a.set(3);
            InterfaceC27142b0.a aVar2 = c27145c0.f102241a.f102246c;
            if (aVar2 != null) {
                C27197z.a aVar3 = (C27197z.a) aVar2;
                if (Looper.myLooper() == C27197z.this.f102341a.getLooper()) {
                    aVar3.m109313b();
                } else {
                    C27197z.this.f102341a.post(new RunnableC27193x(aVar3));
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.i("AIDLSrvConnection", "enter onServiceDisconnected.");
        a aVar = this.f102256b;
        if (aVar != null) {
            C27145c0 c27145c0 = (C27145c0) aVar;
            c27145c0.f102241a.f102244a.set(1);
            c27145c0.f102241a.m109288a(8002002);
            c27145c0.f102241a.f102245b = null;
        }
    }

    public ServiceConnectionC27155f0(RemoteServiceBean remoteServiceBean) {
        this.f102255a = remoteServiceBean;
    }

    /* renamed from: a */
    public final void m109290a() {
        synchronized (f102254e) {
            try {
                Handler handler = this.f102257c;
                if (handler != null) {
                    handler.removeMessages(1001);
                    this.f102257c = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

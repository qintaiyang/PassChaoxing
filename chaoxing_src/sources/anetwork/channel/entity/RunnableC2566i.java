package anetwork.channel.entity;

import android.os.RemoteException;
import anet.channel.bytes.ByteArray;
import anetwork.channel.aidl.DefaultProgressEvent;
import anetwork.channel.aidl.InterfaceC2544g;
import anetwork.channel.aidl.adapter.BinderC2531d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.entity.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2566i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f1899a;

    /* renamed from: b */
    final /* synthetic */ ByteArray f1900b;

    /* renamed from: c */
    final /* synthetic */ int f1901c;

    /* renamed from: d */
    final /* synthetic */ InterfaceC2544g f1902d;

    /* renamed from: e */
    final /* synthetic */ C2564g f1903e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2566i(C2564g c2564g, int i9, ByteArray byteArray, int i10, InterfaceC2544g interfaceC2544g) {
        this.f1903e = c2564g;
        this.f1899a = i9;
        this.f1900b = byteArray;
        this.f1901c = i10;
        this.f1902d = interfaceC2544g;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            if (!this.f1903e.f1893d) {
                this.f1902d.mo1752h(new DefaultProgressEvent(this.f1899a, this.f1900b.getDataLength(), this.f1901c, this.f1900b.getBuffer()));
            } else {
                try {
                    if (this.f1903e.f1892c == null) {
                        this.f1903e.f1892c = new BinderC2531d();
                        this.f1903e.f1892c.m1743k(this.f1903e.f1894e, this.f1901c);
                        this.f1903e.f1892c.m1746r(this.f1900b);
                        this.f1902d.mo1750b(this.f1903e.f1892c);
                    } else {
                        this.f1903e.f1892c.m1746r(this.f1900b);
                    }
                } catch (Exception unused) {
                    if (this.f1903e.f1892c != null) {
                        this.f1903e.f1892c.close();
                    }
                }
            }
        } catch (RemoteException unused2) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}

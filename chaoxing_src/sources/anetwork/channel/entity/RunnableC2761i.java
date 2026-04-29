package anetwork.channel.entity;

import android.os.RemoteException;
import anet.channel.bytes.ByteArray;
import anetwork.channel.aidl.DefaultProgressEvent;
import anetwork.channel.aidl.InterfaceC2739g;
import anetwork.channel.aidl.adapter.BinderC2726d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.entity.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2761i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f2629a;

    /* renamed from: b */
    final /* synthetic */ ByteArray f2630b;

    /* renamed from: c */
    final /* synthetic */ int f2631c;

    /* renamed from: d */
    final /* synthetic */ InterfaceC2739g f2632d;

    /* renamed from: e */
    final /* synthetic */ C2759g f2633e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2761i(C2759g c2759g, int i11, ByteArray byteArray, int i12, InterfaceC2739g interfaceC2739g) {
        this.f2633e = c2759g;
        this.f2629a = i11;
        this.f2630b = byteArray;
        this.f2631c = i12;
        this.f2632d = interfaceC2739g;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            if (!this.f2633e.f2623d) {
                this.f2632d.mo2688h(new DefaultProgressEvent(this.f2629a, this.f2630b.getDataLength(), this.f2631c, this.f2630b.getBuffer()));
            } else {
                try {
                    if (this.f2633e.f2622c == null) {
                        this.f2633e.f2622c = new BinderC2726d();
                        this.f2633e.f2622c.m2679k(this.f2633e.f2624e, this.f2631c);
                        this.f2633e.f2622c.m2682r(this.f2630b);
                        this.f2632d.mo2686b(this.f2633e.f2622c);
                    } else {
                        this.f2633e.f2622c.m2682r(this.f2630b);
                    }
                } catch (Exception unused) {
                    if (this.f2633e.f2622c != null) {
                        this.f2633e.f2622c.close();
                    }
                }
            }
        } catch (RemoteException unused2) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}

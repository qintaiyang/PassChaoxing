package anetwork.channel.entity;

import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2739g;
import anetwork.channel.aidl.ParcelableHeader;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.entity.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2760h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ InterfaceC2739g f2625a;

    /* renamed from: b */
    final /* synthetic */ int f2626b;

    /* renamed from: c */
    final /* synthetic */ Map f2627c;

    /* renamed from: d */
    final /* synthetic */ C2759g f2628d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2760h(C2759g c2759g, InterfaceC2739g interfaceC2739g, int i11, Map map) {
        this.f2628d = c2759g;
        this.f2625a = interfaceC2739g;
        this.f2626b = i11;
        this.f2627c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f2625a.mo2687d(this.f2626b, new ParcelableHeader(this.f2626b, this.f2627c));
        } catch (RemoteException unused) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}

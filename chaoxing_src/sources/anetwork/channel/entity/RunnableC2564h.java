package anetwork.channel.entity;

import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2543g;
import anetwork.channel.aidl.ParcelableHeader;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.entity.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2564h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ InterfaceC2543g f1895a;

    /* renamed from: b */
    final /* synthetic */ int f1896b;

    /* renamed from: c */
    final /* synthetic */ Map f1897c;

    /* renamed from: d */
    final /* synthetic */ C2563g f1898d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2564h(C2563g c2563g, InterfaceC2543g interfaceC2543g, int i2, Map map) {
        this.f1898d = c2563g;
        this.f1895a = interfaceC2543g;
        this.f1896b = i2;
        this.f1897c = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            this.f1895a.mo1751d(this.f1896b, new ParcelableHeader(this.f1896b, this.f1897c));
        } catch (RemoteException unused) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}

package anetwork.channel.entity;

import android.os.RemoteException;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.InterfaceC2739g;
import anetwork.channel.aidl.adapter.BinderC2726d;
import java.util.List;
import java.util.Map;
import p904r.InterfaceC39358a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2759g implements InterfaceC39358a {

    /* renamed from: a */
    public InterfaceC2739g f2620a;

    /* renamed from: b */
    public String f2621b;

    /* renamed from: c */
    public BinderC2726d f2622c = null;

    /* renamed from: d */
    public boolean f2623d;

    /* renamed from: e */
    public C2763k f2624e;

    @Override // p904r.InterfaceC39358a
    /* renamed from: b */
    public void mo2803b(DefaultFinishEvent defaultFinishEvent) {
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("anet.Repeater", "[onFinish] ", this.f2621b, new Object[0]);
        }
        InterfaceC2739g interfaceC2739g = this.f2620a;
        if (interfaceC2739g != null) {
            RunnableC2762j runnableC2762j = new RunnableC2762j(this, defaultFinishEvent, interfaceC2739g);
            RequestStatistic requestStatistic = defaultFinishEvent.f2455rs;
            if (requestStatistic != null) {
                requestStatistic.rspCbDispatch = System.currentTimeMillis();
            }
            m2804d(runnableC2762j);
        }
        this.f2620a = null;
    }

    @Override // p904r.InterfaceC39358a
    public void onResponseCode(int i11, Map<String, List<String>> map) {
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("anet.Repeater", "[onResponseCode]", this.f2621b, new Object[0]);
        }
        InterfaceC2739g interfaceC2739g = this.f2620a;
        if (interfaceC2739g != null) {
            m2804d(new RunnableC2760h(this, interfaceC2739g, i11, map));
        }
    }

    @Override // p904r.InterfaceC39358a
    /* renamed from: a */
    public void mo2802a(int i11, int i12, ByteArray byteArray) {
        InterfaceC2739g interfaceC2739g = this.f2620a;
        if (interfaceC2739g != null) {
            m2804d(new RunnableC2761i(this, i11, byteArray, i12, interfaceC2739g));
        }
    }

    /* renamed from: d */
    public final void m2804d(Runnable runnable) {
        if (this.f2624e.m2813h()) {
            runnable.run();
        } else {
            String str = this.f2621b;
            C2757e.m2796b(str != null ? str.hashCode() : hashCode(), runnable);
        }
    }

    /* renamed from: e */
    public void m2805e(String str) {
        this.f2621b = str;
    }

    public C2759g(InterfaceC2739g interfaceC2739g, C2763k c2763k) {
        this.f2623d = false;
        this.f2620a = interfaceC2739g;
        this.f2624e = c2763k;
        if (interfaceC2739g != null) {
            try {
                if ((interfaceC2739g.mo2685A() & 8) != 0) {
                    this.f2623d = true;
                }
            } catch (RemoteException unused) {
            }
        }
    }
}

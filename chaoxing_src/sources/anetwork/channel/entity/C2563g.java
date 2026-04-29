package anetwork.channel.entity;

import android.os.RemoteException;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.InterfaceC2543g;
import anetwork.channel.aidl.adapter.BinderC2530d;
import java.util.List;
import java.util.Map;
import p055r.InterfaceC2901a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2563g implements InterfaceC2901a {

    /* renamed from: a */
    public InterfaceC2543g f1890a;

    /* renamed from: b */
    public String f1891b;

    /* renamed from: c */
    public BinderC2530d f1892c = null;

    /* renamed from: d */
    public boolean f1893d;

    /* renamed from: e */
    public C2567k f1894e;

    @Override // p055r.InterfaceC2901a
    /* renamed from: b */
    public void mo1867b(DefaultFinishEvent defaultFinishEvent) {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.Repeater", "[onFinish] ", this.f1891b, new Object[0]);
        }
        InterfaceC2543g interfaceC2543g = this.f1890a;
        if (interfaceC2543g != null) {
            RunnableC2566j runnableC2566j = new RunnableC2566j(this, defaultFinishEvent, interfaceC2543g);
            RequestStatistic requestStatistic = defaultFinishEvent.f1725rs;
            if (requestStatistic != null) {
                requestStatistic.rspCbDispatch = System.currentTimeMillis();
            }
            m1868d(runnableC2566j);
        }
        this.f1890a = null;
    }

    @Override // p055r.InterfaceC2901a
    public void onResponseCode(int i2, Map<String, List<String>> map) {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.Repeater", "[onResponseCode]", this.f1891b, new Object[0]);
        }
        InterfaceC2543g interfaceC2543g = this.f1890a;
        if (interfaceC2543g != null) {
            m1868d(new RunnableC2564h(this, interfaceC2543g, i2, map));
        }
    }

    @Override // p055r.InterfaceC2901a
    /* renamed from: a */
    public void mo1866a(int i2, int i3, ByteArray byteArray) {
        InterfaceC2543g interfaceC2543g = this.f1890a;
        if (interfaceC2543g != null) {
            m1868d(new RunnableC2565i(this, i2, byteArray, i3, interfaceC2543g));
        }
    }

    /* renamed from: d */
    public final void m1868d(Runnable runnable) {
        if (this.f1894e.m1877h()) {
            runnable.run();
        } else {
            String str = this.f1891b;
            C2561e.m1860b(str != null ? str.hashCode() : hashCode(), runnable);
        }
    }

    /* renamed from: e */
    public void m1869e(String str) {
        this.f1891b = str;
    }

    public C2563g(InterfaceC2543g interfaceC2543g, C2567k c2567k) {
        this.f1893d = false;
        this.f1890a = interfaceC2543g;
        this.f1894e = c2567k;
        if (interfaceC2543g != null) {
            try {
                if ((interfaceC2543g.mo1749A() & 8) != 0) {
                    this.f1893d = true;
                }
            } catch (RemoteException unused) {
            }
        }
    }
}

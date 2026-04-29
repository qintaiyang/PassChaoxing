package anetwork.channel.entity;

import android.os.RemoteException;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.InterfaceC2544g;
import anetwork.channel.aidl.adapter.BinderC2531d;
import java.util.List;
import java.util.Map;
import p326r.InterfaceC6725a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2564g implements InterfaceC6725a {

    /* renamed from: a */
    public InterfaceC2544g f1890a;

    /* renamed from: b */
    public String f1891b;

    /* renamed from: c */
    public BinderC2531d f1892c = null;

    /* renamed from: d */
    public boolean f1893d;

    /* renamed from: e */
    public C2568k f1894e;

    @Override // p326r.InterfaceC6725a
    /* renamed from: b */
    public void mo1867b(DefaultFinishEvent defaultFinishEvent) {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.Repeater", "[onFinish] ", this.f1891b, new Object[0]);
        }
        InterfaceC2544g interfaceC2544g = this.f1890a;
        if (interfaceC2544g != null) {
            RunnableC2567j runnableC2567j = new RunnableC2567j(this, defaultFinishEvent, interfaceC2544g);
            RequestStatistic requestStatistic = defaultFinishEvent.f1725rs;
            if (requestStatistic != null) {
                requestStatistic.rspCbDispatch = System.currentTimeMillis();
            }
            m1868d(runnableC2567j);
        }
        this.f1890a = null;
    }

    @Override // p326r.InterfaceC6725a
    public void onResponseCode(int i9, Map<String, List<String>> map) {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.Repeater", "[onResponseCode]", this.f1891b, new Object[0]);
        }
        InterfaceC2544g interfaceC2544g = this.f1890a;
        if (interfaceC2544g != null) {
            m1868d(new RunnableC2565h(this, interfaceC2544g, i9, map));
        }
    }

    @Override // p326r.InterfaceC6725a
    /* renamed from: a */
    public void mo1866a(int i9, int i10, ByteArray byteArray) {
        InterfaceC2544g interfaceC2544g = this.f1890a;
        if (interfaceC2544g != null) {
            m1868d(new RunnableC2566i(this, i9, byteArray, i10, interfaceC2544g));
        }
    }

    /* renamed from: d */
    public final void m1868d(Runnable runnable) {
        if (this.f1894e.m1877h()) {
            runnable.run();
        } else {
            String str = this.f1891b;
            C2562e.m1860b(str != null ? str.hashCode() : hashCode(), runnable);
        }
    }

    /* renamed from: e */
    public void m1869e(String str) {
        this.f1891b = str;
    }

    public C2564g(InterfaceC2544g interfaceC2544g, C2568k c2568k) {
        this.f1893d = false;
        this.f1890a = interfaceC2544g;
        this.f1894e = c2568k;
        if (interfaceC2544g != null) {
            try {
                if ((interfaceC2544g.mo1749A() & 8) != 0) {
                    this.f1893d = true;
                }
            } catch (RemoteException unused) {
            }
        }
    }
}

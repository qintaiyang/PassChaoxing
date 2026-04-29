package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.util.ErrorConstant;
import anetwork.channel.aidl.InterfaceC2526a;
import anetwork.channel.aidl.InterfaceC2541e;
import anetwork.channel.aidl.InterfaceC2542f;
import anetwork.channel.entity.C2567k;
import anetwork.channel.statist.StatisticData;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p050m.C2887d;
import p050m.C2888e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2527a extends InterfaceC2526a.a implements C2887d.a, C2887d.b, C2887d.d {

    /* renamed from: h */
    public BinderC2530d f1749h;

    /* renamed from: i */
    public int f1750i;

    /* renamed from: j */
    public String f1751j;

    /* renamed from: k */
    public Map<String, List<String>> f1752k;

    /* renamed from: l */
    public StatisticData f1753l;

    /* renamed from: m */
    public CountDownLatch f1754m = new CountDownLatch(1);

    /* renamed from: n */
    public CountDownLatch f1755n = new CountDownLatch(1);

    /* renamed from: o */
    public InterfaceC2541e f1756o;

    /* renamed from: p */
    public C2567k f1757p;

    public BinderC2527a(int i2) {
        this.f1750i = i2;
        this.f1751j = ErrorConstant.getErrMsg(i2);
    }

    @Override // p050m.C2887d.b
    /* renamed from: a */
    public void mo1736a(InterfaceC2542f interfaceC2542f, Object obj) {
        this.f1749h = (BinderC2530d) interfaceC2542f;
        this.f1755n.countDown();
    }

    @Override // anetwork.channel.aidl.InterfaceC2526a
    public void cancel() throws RemoteException {
        InterfaceC2541e interfaceC2541e = this.f1756o;
        if (interfaceC2541e != null) {
            interfaceC2541e.cancel(true);
        }
    }

    @Override // p050m.C2887d.d
    /* renamed from: g */
    public boolean mo1737g(int i2, Map<String, List<String>> map, Object obj) {
        this.f1750i = i2;
        this.f1751j = ErrorConstant.getErrMsg(i2);
        this.f1752k = map;
        this.f1754m.countDown();
        return false;
    }

    @Override // anetwork.channel.aidl.InterfaceC2526a
    public Map<String, List<String>> getConnHeadFields() throws RemoteException {
        m1741u(this.f1754m);
        return this.f1752k;
    }

    @Override // anetwork.channel.aidl.InterfaceC2526a
    public String getDesc() throws RemoteException {
        m1741u(this.f1754m);
        return this.f1751j;
    }

    @Override // anetwork.channel.aidl.InterfaceC2526a
    public InterfaceC2542f getInputStream() throws RemoteException {
        m1741u(this.f1755n);
        return this.f1749h;
    }

    @Override // anetwork.channel.aidl.InterfaceC2526a
    public StatisticData getStatisticData() {
        return this.f1753l;
    }

    @Override // anetwork.channel.aidl.InterfaceC2526a
    public int getStatusCode() throws RemoteException {
        m1741u(this.f1754m);
        return this.f1750i;
    }

    /* renamed from: s */
    public final RemoteException m1739s(String str) {
        return new RemoteException(str);
    }

    /* renamed from: t */
    public void m1740t(InterfaceC2541e interfaceC2541e) {
        this.f1756o = interfaceC2541e;
    }

    /* renamed from: u */
    public final void m1741u(CountDownLatch countDownLatch) throws RemoteException {
        try {
            if (countDownLatch.await(this.f1757p.m1874e() + 1000, TimeUnit.MILLISECONDS)) {
                return;
            }
            InterfaceC2541e interfaceC2541e = this.f1756o;
            if (interfaceC2541e != null) {
                interfaceC2541e.cancel(true);
            }
            throw m1739s("wait time out");
        } catch (InterruptedException unused) {
            throw m1739s("thread interrupt");
        }
    }

    @Override // p050m.C2887d.a
    /* renamed from: k */
    public void mo1738k(C2888e.a aVar, Object obj) {
        String errMsg;
        this.f1750i = aVar.getHttpCode();
        if (aVar.getDesc() != null) {
            errMsg = aVar.getDesc();
        } else {
            errMsg = ErrorConstant.getErrMsg(this.f1750i);
        }
        this.f1751j = errMsg;
        this.f1753l = aVar.getStatisticData();
        BinderC2530d binderC2530d = this.f1749h;
        if (binderC2530d != null) {
            binderC2530d.m1747s();
        }
        this.f1755n.countDown();
        this.f1754m.countDown();
    }

    public BinderC2527a(C2567k c2567k) {
        this.f1757p = c2567k;
    }
}

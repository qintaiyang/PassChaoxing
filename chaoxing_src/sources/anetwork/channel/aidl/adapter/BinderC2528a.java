package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.util.ErrorConstant;
import anetwork.channel.aidl.InterfaceC2527a;
import anetwork.channel.aidl.InterfaceC2542e;
import anetwork.channel.aidl.InterfaceC2543f;
import anetwork.channel.entity.C2568k;
import anetwork.channel.statist.StatisticData;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p271m.C6199d;
import p271m.C6200e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2528a extends InterfaceC2527a.a implements C6199d.a, C6199d.b, C6199d.d {

    /* renamed from: h */
    public BinderC2531d f1749h;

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
    public InterfaceC2542e f1756o;

    /* renamed from: p */
    public C2568k f1757p;

    public BinderC2528a(int i9) {
        this.f1750i = i9;
        this.f1751j = ErrorConstant.getErrMsg(i9);
    }

    @Override // p271m.C6199d.b
    /* renamed from: a */
    public void mo1736a(InterfaceC2543f interfaceC2543f, Object obj) {
        this.f1749h = (BinderC2531d) interfaceC2543f;
        this.f1755n.countDown();
    }

    @Override // anetwork.channel.aidl.InterfaceC2527a
    public void cancel() throws RemoteException {
        InterfaceC2542e interfaceC2542e = this.f1756o;
        if (interfaceC2542e != null) {
            interfaceC2542e.cancel(true);
        }
    }

    @Override // p271m.C6199d.d
    /* renamed from: g */
    public boolean mo1737g(int i9, Map<String, List<String>> map, Object obj) {
        this.f1750i = i9;
        this.f1751j = ErrorConstant.getErrMsg(i9);
        this.f1752k = map;
        this.f1754m.countDown();
        return false;
    }

    @Override // anetwork.channel.aidl.InterfaceC2527a
    public Map<String, List<String>> getConnHeadFields() throws RemoteException {
        m1741u(this.f1754m);
        return this.f1752k;
    }

    @Override // anetwork.channel.aidl.InterfaceC2527a
    public String getDesc() throws RemoteException {
        m1741u(this.f1754m);
        return this.f1751j;
    }

    @Override // anetwork.channel.aidl.InterfaceC2527a
    public InterfaceC2543f getInputStream() throws RemoteException {
        m1741u(this.f1755n);
        return this.f1749h;
    }

    @Override // anetwork.channel.aidl.InterfaceC2527a
    public StatisticData getStatisticData() {
        return this.f1753l;
    }

    @Override // anetwork.channel.aidl.InterfaceC2527a
    public int getStatusCode() throws RemoteException {
        m1741u(this.f1754m);
        return this.f1750i;
    }

    /* renamed from: s */
    public final RemoteException m1739s(String str) {
        return new RemoteException(str);
    }

    /* renamed from: t */
    public void m1740t(InterfaceC2542e interfaceC2542e) {
        this.f1756o = interfaceC2542e;
    }

    /* renamed from: u */
    public final void m1741u(CountDownLatch countDownLatch) throws RemoteException {
        try {
            if (countDownLatch.await(this.f1757p.m1874e() + 1000, TimeUnit.MILLISECONDS)) {
                return;
            }
            InterfaceC2542e interfaceC2542e = this.f1756o;
            if (interfaceC2542e != null) {
                interfaceC2542e.cancel(true);
            }
            throw m1739s("wait time out");
        } catch (InterruptedException unused) {
            throw m1739s("thread interrupt");
        }
    }

    @Override // p271m.C6199d.a
    /* renamed from: k */
    public void mo1738k(C6200e.a aVar, Object obj) {
        String errMsg;
        this.f1750i = aVar.getHttpCode();
        if (aVar.getDesc() != null) {
            errMsg = aVar.getDesc();
        } else {
            errMsg = ErrorConstant.getErrMsg(this.f1750i);
        }
        this.f1751j = errMsg;
        this.f1753l = aVar.getStatisticData();
        BinderC2531d binderC2531d = this.f1749h;
        if (binderC2531d != null) {
            binderC2531d.m1747s();
        }
        this.f1755n.countDown();
        this.f1754m.countDown();
    }

    public BinderC2528a(C2568k c2568k) {
        this.f1757p = c2568k;
    }
}

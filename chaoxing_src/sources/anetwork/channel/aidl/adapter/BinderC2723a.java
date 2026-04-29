package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.util.ErrorConstant;
import anetwork.channel.aidl.InterfaceC2722a;
import anetwork.channel.aidl.InterfaceC2737e;
import anetwork.channel.aidl.InterfaceC2738f;
import anetwork.channel.entity.C2763k;
import anetwork.channel.statist.StatisticData;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p754m.C37580d;
import p754m.C37581e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2723a extends InterfaceC2722a.a implements C37580d.a, C37580d.b, C37580d.d {

    /* renamed from: h */
    public BinderC2726d f2479h;

    /* renamed from: i */
    public int f2480i;

    /* renamed from: j */
    public String f2481j;

    /* renamed from: k */
    public Map<String, List<String>> f2482k;

    /* renamed from: l */
    public StatisticData f2483l;

    /* renamed from: m */
    public CountDownLatch f2484m = new CountDownLatch(1);

    /* renamed from: n */
    public CountDownLatch f2485n = new CountDownLatch(1);

    /* renamed from: o */
    public InterfaceC2737e f2486o;

    /* renamed from: p */
    public C2763k f2487p;

    public BinderC2723a(int i11) {
        this.f2480i = i11;
        this.f2481j = ErrorConstant.getErrMsg(i11);
    }

    @Override // p754m.C37580d.b
    /* renamed from: a */
    public void mo2672a(InterfaceC2738f interfaceC2738f, Object obj) {
        this.f2479h = (BinderC2726d) interfaceC2738f;
        this.f2485n.countDown();
    }

    @Override // anetwork.channel.aidl.InterfaceC2722a
    public void cancel() throws RemoteException {
        InterfaceC2737e interfaceC2737e = this.f2486o;
        if (interfaceC2737e != null) {
            interfaceC2737e.cancel(true);
        }
    }

    @Override // p754m.C37580d.d
    /* renamed from: g */
    public boolean mo2673g(int i11, Map<String, List<String>> map, Object obj) {
        this.f2480i = i11;
        this.f2481j = ErrorConstant.getErrMsg(i11);
        this.f2482k = map;
        this.f2484m.countDown();
        return false;
    }

    @Override // anetwork.channel.aidl.InterfaceC2722a
    public Map<String, List<String>> getConnHeadFields() throws RemoteException {
        m2677u(this.f2484m);
        return this.f2482k;
    }

    @Override // anetwork.channel.aidl.InterfaceC2722a
    public String getDesc() throws RemoteException {
        m2677u(this.f2484m);
        return this.f2481j;
    }

    @Override // anetwork.channel.aidl.InterfaceC2722a
    public InterfaceC2738f getInputStream() throws RemoteException {
        m2677u(this.f2485n);
        return this.f2479h;
    }

    @Override // anetwork.channel.aidl.InterfaceC2722a
    public StatisticData getStatisticData() {
        return this.f2483l;
    }

    @Override // anetwork.channel.aidl.InterfaceC2722a
    public int getStatusCode() throws RemoteException {
        m2677u(this.f2484m);
        return this.f2480i;
    }

    /* renamed from: s */
    public final RemoteException m2675s(String str) {
        return new RemoteException(str);
    }

    /* renamed from: t */
    public void m2676t(InterfaceC2737e interfaceC2737e) {
        this.f2486o = interfaceC2737e;
    }

    /* renamed from: u */
    public final void m2677u(CountDownLatch countDownLatch) throws RemoteException {
        try {
            if (countDownLatch.await(this.f2487p.m2810e() + 1000, TimeUnit.MILLISECONDS)) {
                return;
            }
            InterfaceC2737e interfaceC2737e = this.f2486o;
            if (interfaceC2737e != null) {
                interfaceC2737e.cancel(true);
            }
            throw m2675s("wait time out");
        } catch (InterruptedException unused) {
            throw m2675s("thread interrupt");
        }
    }

    @Override // p754m.C37580d.a
    /* renamed from: k */
    public void mo2674k(C37581e.a aVar, Object obj) {
        String errMsg;
        this.f2480i = aVar.getHttpCode();
        if (aVar.getDesc() != null) {
            errMsg = aVar.getDesc();
        } else {
            errMsg = ErrorConstant.getErrMsg(this.f2480i);
        }
        this.f2481j = errMsg;
        this.f2483l = aVar.getStatisticData();
        BinderC2726d binderC2726d = this.f2479h;
        if (binderC2726d != null) {
            binderC2726d.m2683s();
        }
        this.f2485n.countDown();
        this.f2484m.countDown();
    }

    public BinderC2723a(C2763k c2763k) {
        this.f2487p = c2763k;
    }
}

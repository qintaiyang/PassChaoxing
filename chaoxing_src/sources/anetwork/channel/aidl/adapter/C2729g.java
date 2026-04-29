package anetwork.channel.aidl.adapter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.fulltrace.C2642a;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.InterfaceC2722a;
import anetwork.channel.aidl.InterfaceC2734b;
import anetwork.channel.aidl.InterfaceC2740h;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableRequest;
import java.util.concurrent.Future;
import p754m.InterfaceC37579c;
import p754m.InterfaceC37582f;
import p754m.InterfaceC37584h;
import p754m.InterfaceC37585i;
import p796o.C38032b;
import p845p.BinderC38851b;
import p868q.BinderC39156b;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2729g implements InterfaceC37579c {

    /* renamed from: d */
    public static String f2511d = "anet.NetworkProxy";

    /* renamed from: e */
    public static final int f2512e = 0;

    /* renamed from: f */
    public static final int f2513f = 1;

    /* renamed from: a */
    public volatile InterfaceC2740h f2514a = null;

    /* renamed from: b */
    public int f2515b;

    /* renamed from: c */
    public Context f2516c;

    /* renamed from: g */
    public final synchronized void m2701g(int i11) {
        try {
            if (this.f2514a != null) {
                return;
            }
            if (ALog.isPrintLog(2)) {
                ALog.m2655i(f2511d, "[tryGetRemoteNetworkInstance] type=" + i11, null, new Object[0]);
            }
            InterfaceC2734b interfaceC2734bM2702a = C2731i.m2702a();
            if (interfaceC2734bM2702a != null) {
                try {
                    this.f2514a = interfaceC2734bM2702a.get(i11);
                } catch (Throwable th2) {
                    m2700f(th2, "[tryGetRemoteNetworkInstance]get RemoteNetwork Delegate failed.");
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // p754m.InterfaceC37579c
    /* renamed from: a */
    public InterfaceC2722a mo2695a(InterfaceC37584h interfaceC37584h, Object obj) {
        ALog.m2655i(f2511d, "networkProxy getConnection", interfaceC37584h.mo2779k(), new Object[0]);
        m2699e(interfaceC37584h);
        m2698d(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC37584h);
        if (parcelableRequest.url == null) {
            return new BinderC2723a(-102);
        }
        try {
            return this.f2514a.mo2711e(parcelableRequest);
        } catch (Throwable th2) {
            m2700f(th2, "[getConnection]call getConnection method failed.");
            return new BinderC2723a(-103);
        }
    }

    @Override // p754m.InterfaceC37579c
    /* renamed from: b */
    public Future<InterfaceC37585i> mo2696b(InterfaceC37584h interfaceC37584h, Object obj, Handler handler, InterfaceC37582f interfaceC37582f) {
        ALog.m2655i(f2511d, "networkProxy asyncSend", interfaceC37584h.mo2779k(), new Object[0]);
        m2699e(interfaceC37584h);
        m2698d(Looper.myLooper() != Looper.getMainLooper());
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC37584h);
        BinderC2727e binderC2727e = (interfaceC37582f == null && handler == null) ? null : new BinderC2727e(interfaceC37582f, handler, obj);
        if (parcelableRequest.url == null) {
            if (binderC2727e != null) {
                try {
                    binderC2727e.mo2689m(new DefaultFinishEvent(-102));
                } catch (RemoteException unused) {
                }
            }
            return new FutureC2728f(new NetworkResponse(-102));
        }
        try {
            return new FutureC2728f(this.f2514a.mo2710c(parcelableRequest, binderC2727e));
        } catch (Throwable th2) {
            if (binderC2727e != null) {
                try {
                    binderC2727e.mo2689m(new DefaultFinishEvent(-102));
                } catch (RemoteException unused2) {
                }
            }
            m2700f(th2, "[asyncSend]call asyncSend exception");
            return new FutureC2728f(new NetworkResponse(-103));
        }
    }

    @Override // p754m.InterfaceC37579c
    /* renamed from: c */
    public InterfaceC37585i mo2697c(InterfaceC37584h interfaceC37584h, Object obj) {
        ALog.m2655i(f2511d, "networkProxy syncSend", interfaceC37584h.mo2779k(), new Object[0]);
        m2699e(interfaceC37584h);
        m2698d(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC37584h);
        if (parcelableRequest.url == null) {
            return new NetworkResponse(-102);
        }
        try {
            return this.f2514a.mo2712p(parcelableRequest);
        } catch (Throwable th2) {
            m2700f(th2, "[syncSend]call syncSend method failed.");
            return new NetworkResponse(-103);
        }
    }

    /* renamed from: d */
    public final void m2698d(boolean z11) {
        if (this.f2514a != null) {
            return;
        }
        if (C38032b.m156689p()) {
            boolean zIsTargetProcess = GlobalAppRuntimeInfo.isTargetProcess();
            if (C38032b.m156682i() && zIsTargetProcess) {
                C2731i.m2704c(this.f2516c, false);
                if (C2731i.f2522c && this.f2514a == null) {
                    this.f2514a = this.f2515b == 1 ? new BinderC38851b(this.f2516c) : new BinderC39156b(this.f2516c);
                    ALog.m2655i(f2511d, "[initDelegateInstance] getNetworkInstance when binding service", null, new Object[0]);
                    return;
                } else {
                    m2701g(this.f2515b);
                    if (this.f2514a != null) {
                        return;
                    }
                }
            } else {
                C2731i.m2704c(this.f2516c, z11);
                m2701g(this.f2515b);
                if (this.f2514a != null) {
                    return;
                }
            }
            if (C38032b.m156680g() && zIsTargetProcess && C2731i.f2521b) {
                synchronized (this) {
                    try {
                        if (this.f2514a == null) {
                            this.f2514a = this.f2515b == 1 ? new BinderC38851b(this.f2516c) : new BinderC39156b(this.f2516c);
                            ALog.m2654e(f2511d, "[initDelegateInstance] getNetworkInstance when bindService failed.", null, new Object[0]);
                            return;
                        }
                    } finally {
                    }
                }
            }
        }
        synchronized (this) {
            try {
                if (this.f2514a == null) {
                    if (ALog.isPrintLog(2)) {
                        ALog.m2655i(f2511d, "[getLocalNetworkInstance]", null, new Object[0]);
                    }
                    this.f2514a = new BinderC39156b(this.f2516c);
                }
            } finally {
            }
        }
    }

    /* renamed from: e */
    public final void m2699e(InterfaceC37584h interfaceC37584h) {
        if (interfaceC37584h == null) {
            return;
        }
        interfaceC37584h.mo2785q(C40111a.f146205o, String.valueOf(System.currentTimeMillis()));
        String strMo2766A = interfaceC37584h.mo2766A(C40111a.f146206p);
        if (TextUtils.isEmpty(strMo2766A)) {
            strMo2766A = C2642a.m2455a().createRequest();
        }
        interfaceC37584h.mo2785q(C40111a.f146206p, strMo2766A);
        interfaceC37584h.mo2785q(C40111a.f146207q, GlobalAppRuntimeInfo.getCurrentProcess());
    }

    /* renamed from: f */
    public final void m2700f(Throwable th2, String str) {
        ALog.m2653e(f2511d, null, str, th2, new Object[0]);
        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-103, null, "rt");
        exceptionStatistic.exceptionStack = th2.toString();
        AppMonitor.getInstance().commitStat(exceptionStatistic);
    }

    public C2729g(Context context, int i11) {
        this.f2516c = context;
        this.f2515b = i11;
    }
}

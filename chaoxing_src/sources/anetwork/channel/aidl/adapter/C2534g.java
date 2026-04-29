package anetwork.channel.aidl.adapter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.fulltrace.C2447a;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.InterfaceC2527a;
import anetwork.channel.aidl.InterfaceC2539b;
import anetwork.channel.aidl.InterfaceC2545h;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableRequest;
import java.util.concurrent.Future;
import p271m.InterfaceC6198c;
import p271m.InterfaceC6201f;
import p271m.InterfaceC6203h;
import p271m.InterfaceC6204i;
import p291o.C6301b;
import p306p.BinderC6580b;
import p316q.BinderC6665b;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2534g implements InterfaceC6198c {

    /* renamed from: d */
    public static String f1781d = "anet.NetworkProxy";

    /* renamed from: e */
    public static final int f1782e = 0;

    /* renamed from: f */
    public static final int f1783f = 1;

    /* renamed from: a */
    public volatile InterfaceC2545h f1784a = null;

    /* renamed from: b */
    public int f1785b;

    /* renamed from: c */
    public Context f1786c;

    /* renamed from: g */
    public final synchronized void m1765g(int i9) {
        try {
            if (this.f1784a != null) {
                return;
            }
            if (ALog.isPrintLog(2)) {
                ALog.m1719i(f1781d, "[tryGetRemoteNetworkInstance] type=" + i9, null, new Object[0]);
            }
            InterfaceC2539b interfaceC2539bM1766a = C2536i.m1766a();
            if (interfaceC2539bM1766a != null) {
                try {
                    this.f1784a = interfaceC2539bM1766a.get(i9);
                } catch (Throwable th) {
                    m1764f(th, "[tryGetRemoteNetworkInstance]get RemoteNetwork Delegate failed.");
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p271m.InterfaceC6198c
    /* renamed from: a */
    public InterfaceC2527a mo1759a(InterfaceC6203h interfaceC6203h, Object obj) {
        ALog.m1719i(f1781d, "networkProxy getConnection", interfaceC6203h.mo1843k(), new Object[0]);
        m1763e(interfaceC6203h);
        m1762d(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC6203h);
        if (parcelableRequest.url == null) {
            return new BinderC2528a(-102);
        }
        try {
            return this.f1784a.mo1775e(parcelableRequest);
        } catch (Throwable th) {
            m1764f(th, "[getConnection]call getConnection method failed.");
            return new BinderC2528a(-103);
        }
    }

    @Override // p271m.InterfaceC6198c
    /* renamed from: b */
    public Future<InterfaceC6204i> mo1760b(InterfaceC6203h interfaceC6203h, Object obj, Handler handler, InterfaceC6201f interfaceC6201f) {
        ALog.m1719i(f1781d, "networkProxy asyncSend", interfaceC6203h.mo1843k(), new Object[0]);
        m1763e(interfaceC6203h);
        m1762d(Looper.myLooper() != Looper.getMainLooper());
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC6203h);
        BinderC2532e binderC2532e = (interfaceC6201f == null && handler == null) ? null : new BinderC2532e(interfaceC6201f, handler, obj);
        if (parcelableRequest.url == null) {
            if (binderC2532e != null) {
                try {
                    binderC2532e.mo1753m(new DefaultFinishEvent(-102));
                } catch (RemoteException unused) {
                }
            }
            return new FutureC2533f(new NetworkResponse(-102));
        }
        try {
            return new FutureC2533f(this.f1784a.mo1774c(parcelableRequest, binderC2532e));
        } catch (Throwable th) {
            if (binderC2532e != null) {
                try {
                    binderC2532e.mo1753m(new DefaultFinishEvent(-102));
                } catch (RemoteException unused2) {
                }
            }
            m1764f(th, "[asyncSend]call asyncSend exception");
            return new FutureC2533f(new NetworkResponse(-103));
        }
    }

    @Override // p271m.InterfaceC6198c
    /* renamed from: c */
    public InterfaceC6204i mo1761c(InterfaceC6203h interfaceC6203h, Object obj) {
        ALog.m1719i(f1781d, "networkProxy syncSend", interfaceC6203h.mo1843k(), new Object[0]);
        m1763e(interfaceC6203h);
        m1762d(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC6203h);
        if (parcelableRequest.url == null) {
            return new NetworkResponse(-102);
        }
        try {
            return this.f1784a.mo1776p(parcelableRequest);
        } catch (Throwable th) {
            m1764f(th, "[syncSend]call syncSend method failed.");
            return new NetworkResponse(-103);
        }
    }

    /* renamed from: d */
    public final void m1762d(boolean z9) {
        if (this.f1784a != null) {
            return;
        }
        if (C6301b.m21040p()) {
            boolean zIsTargetProcess = GlobalAppRuntimeInfo.isTargetProcess();
            if (C6301b.m21033i() && zIsTargetProcess) {
                C2536i.m1768c(this.f1786c, false);
                if (C2536i.f1792c && this.f1784a == null) {
                    this.f1784a = this.f1785b == 1 ? new BinderC6580b(this.f1786c) : new BinderC6665b(this.f1786c);
                    ALog.m1719i(f1781d, "[initDelegateInstance] getNetworkInstance when binding service", null, new Object[0]);
                    return;
                } else {
                    m1765g(this.f1785b);
                    if (this.f1784a != null) {
                        return;
                    }
                }
            } else {
                C2536i.m1768c(this.f1786c, z9);
                m1765g(this.f1785b);
                if (this.f1784a != null) {
                    return;
                }
            }
            if (C6301b.m21031g() && zIsTargetProcess && C2536i.f1791b) {
                synchronized (this) {
                    try {
                        if (this.f1784a == null) {
                            this.f1784a = this.f1785b == 1 ? new BinderC6580b(this.f1786c) : new BinderC6665b(this.f1786c);
                            ALog.m1718e(f1781d, "[initDelegateInstance] getNetworkInstance when bindService failed.", null, new Object[0]);
                            return;
                        }
                    } finally {
                    }
                }
            }
        }
        synchronized (this) {
            try {
                if (this.f1784a == null) {
                    if (ALog.isPrintLog(2)) {
                        ALog.m1719i(f1781d, "[getLocalNetworkInstance]", null, new Object[0]);
                    }
                    this.f1784a = new BinderC6665b(this.f1786c);
                }
            } finally {
            }
        }
    }

    /* renamed from: e */
    public final void m1763e(InterfaceC6203h interfaceC6203h) {
        if (interfaceC6203h == null) {
            return;
        }
        interfaceC6203h.mo1849q(C7227a.f22675o, String.valueOf(System.currentTimeMillis()));
        String strMo1830A = interfaceC6203h.mo1830A(C7227a.f22676p);
        if (TextUtils.isEmpty(strMo1830A)) {
            strMo1830A = C2447a.m1519a().createRequest();
        }
        interfaceC6203h.mo1849q(C7227a.f22676p, strMo1830A);
        interfaceC6203h.mo1849q(C7227a.f22677q, GlobalAppRuntimeInfo.getCurrentProcess());
    }

    /* renamed from: f */
    public final void m1764f(Throwable th, String str) {
        ALog.m1717e(f1781d, null, str, th, new Object[0]);
        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-103, null, "rt");
        exceptionStatistic.exceptionStack = th.toString();
        AppMonitor.getInstance().commitStat(exceptionStatistic);
    }

    public C2534g(Context context, int i9) {
        this.f1786c = context;
        this.f1785b = i9;
    }
}

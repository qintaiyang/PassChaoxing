package anetwork.channel.aidl.adapter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.fulltrace.C2446a;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.InterfaceC2526a;
import anetwork.channel.aidl.InterfaceC2538b;
import anetwork.channel.aidl.InterfaceC2544h;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableRequest;
import java.util.concurrent.Future;
import p050m.InterfaceC2886c;
import p050m.InterfaceC2889f;
import p050m.InterfaceC2891h;
import p050m.InterfaceC2892i;
import p052o.C2896b;
import p053p.BinderC2898b;
import p054q.BinderC2900b;
import p057t.C2905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2533g implements InterfaceC2886c {

    /* renamed from: d */
    public static String f1781d = "anet.NetworkProxy";

    /* renamed from: e */
    public static final int f1782e = 0;

    /* renamed from: f */
    public static final int f1783f = 1;

    /* renamed from: a */
    public volatile InterfaceC2544h f1784a = null;

    /* renamed from: b */
    public int f1785b;

    /* renamed from: c */
    public Context f1786c;

    /* renamed from: g */
    public final synchronized void m1765g(int i2) {
        try {
            if (this.f1784a != null) {
                return;
            }
            if (ALog.isPrintLog(2)) {
                ALog.m1719i(f1781d, "[tryGetRemoteNetworkInstance] type=" + i2, null, new Object[0]);
            }
            InterfaceC2538b interfaceC2538bM1766a = C2535i.m1766a();
            if (interfaceC2538bM1766a != null) {
                try {
                    this.f1784a = interfaceC2538bM1766a.get(i2);
                } catch (Throwable th) {
                    m1764f(th, "[tryGetRemoteNetworkInstance]get RemoteNetwork Delegate failed.");
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p050m.InterfaceC2886c
    /* renamed from: a */
    public InterfaceC2526a mo1759a(InterfaceC2891h interfaceC2891h, Object obj) {
        ALog.m1719i(f1781d, "networkProxy getConnection", interfaceC2891h.mo1843k(), new Object[0]);
        m1763e(interfaceC2891h);
        m1762d(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC2891h);
        if (parcelableRequest.url == null) {
            return new BinderC2527a(-102);
        }
        try {
            return this.f1784a.mo1775e(parcelableRequest);
        } catch (Throwable th) {
            m1764f(th, "[getConnection]call getConnection method failed.");
            return new BinderC2527a(-103);
        }
    }

    @Override // p050m.InterfaceC2886c
    /* renamed from: b */
    public Future<InterfaceC2892i> mo1760b(InterfaceC2891h interfaceC2891h, Object obj, Handler handler, InterfaceC2889f interfaceC2889f) {
        ALog.m1719i(f1781d, "networkProxy asyncSend", interfaceC2891h.mo1843k(), new Object[0]);
        m1763e(interfaceC2891h);
        m1762d(Looper.myLooper() != Looper.getMainLooper());
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC2891h);
        BinderC2531e binderC2531e = (interfaceC2889f == null && handler == null) ? null : new BinderC2531e(interfaceC2889f, handler, obj);
        if (parcelableRequest.url == null) {
            if (binderC2531e != null) {
                try {
                    binderC2531e.mo1753m(new DefaultFinishEvent(-102));
                } catch (RemoteException unused) {
                }
            }
            return new FutureC2532f(new NetworkResponse(-102));
        }
        try {
            return new FutureC2532f(this.f1784a.mo1774c(parcelableRequest, binderC2531e));
        } catch (Throwable th) {
            if (binderC2531e != null) {
                try {
                    binderC2531e.mo1753m(new DefaultFinishEvent(-102));
                } catch (RemoteException unused2) {
                }
            }
            m1764f(th, "[asyncSend]call asyncSend exception");
            return new FutureC2532f(new NetworkResponse(-103));
        }
    }

    @Override // p050m.InterfaceC2886c
    /* renamed from: c */
    public InterfaceC2892i mo1761c(InterfaceC2891h interfaceC2891h, Object obj) {
        ALog.m1719i(f1781d, "networkProxy syncSend", interfaceC2891h.mo1843k(), new Object[0]);
        m1763e(interfaceC2891h);
        m1762d(true);
        ParcelableRequest parcelableRequest = new ParcelableRequest(interfaceC2891h);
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
    public final void m1762d(boolean z) {
        if (this.f1784a != null) {
            return;
        }
        if (C2896b.m4206p()) {
            boolean zIsTargetProcess = GlobalAppRuntimeInfo.isTargetProcess();
            if (C2896b.m4199i() && zIsTargetProcess) {
                C2535i.m1768c(this.f1786c, false);
                if (C2535i.f1792c && this.f1784a == null) {
                    this.f1784a = this.f1785b == 1 ? new BinderC2898b(this.f1786c) : new BinderC2900b(this.f1786c);
                    ALog.m1719i(f1781d, "[initDelegateInstance] getNetworkInstance when binding service", null, new Object[0]);
                    return;
                } else {
                    m1765g(this.f1785b);
                    if (this.f1784a != null) {
                        return;
                    }
                }
            } else {
                C2535i.m1768c(this.f1786c, z);
                m1765g(this.f1785b);
                if (this.f1784a != null) {
                    return;
                }
            }
            if (C2896b.m4197g() && zIsTargetProcess && C2535i.f1791b) {
                synchronized (this) {
                    try {
                        if (this.f1784a == null) {
                            this.f1784a = this.f1785b == 1 ? new BinderC2898b(this.f1786c) : new BinderC2900b(this.f1786c);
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
                    this.f1784a = new BinderC2900b(this.f1786c);
                }
            } finally {
            }
        }
    }

    /* renamed from: e */
    public final void m1763e(InterfaceC2891h interfaceC2891h) {
        if (interfaceC2891h == null) {
            return;
        }
        interfaceC2891h.mo1849q(C2905a.f3886o, String.valueOf(System.currentTimeMillis()));
        String strMo1830A = interfaceC2891h.mo1830A(C2905a.f3887p);
        if (TextUtils.isEmpty(strMo1830A)) {
            strMo1830A = C2446a.m1519a().createRequest();
        }
        interfaceC2891h.mo1849q(C2905a.f3887p, strMo1830A);
        interfaceC2891h.mo1849q(C2905a.f3888q, GlobalAppRuntimeInfo.getCurrentProcess());
    }

    /* renamed from: f */
    public final void m1764f(Throwable th, String str) {
        ALog.m1717e(f1781d, null, str, th, new Object[0]);
        ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-103, null, "rt");
        exceptionStatistic.exceptionStack = th.toString();
        AppMonitor.getInstance().commitStat(exceptionStatistic);
    }

    public C2533g(Context context, int i2) {
        this.f1786c = context;
        this.f1785b = i2;
    }
}

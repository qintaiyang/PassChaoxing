package anetwork.channel.aidl.adapter;

import android.os.Handler;
import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.DefaultProgressEvent;
import anetwork.channel.aidl.InterfaceC2542f;
import anetwork.channel.aidl.InterfaceC2543g;
import anetwork.channel.aidl.ParcelableHeader;
import p050m.C2887d;
import p050m.InterfaceC2889f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2531e extends InterfaceC2543g.a {

    /* renamed from: k */
    public static final String f1774k = "anet.ParcelableNetworkListenerWrapper";

    /* renamed from: g */
    public InterfaceC2889f f1775g;

    /* renamed from: h */
    public Handler f1776h;

    /* renamed from: i */
    public Object f1777i;

    /* renamed from: j */
    public byte f1778j;

    /* renamed from: r */
    public final void m1755r(byte b2, Object obj) {
        try {
            if (b2 == 4) {
                ParcelableHeader parcelableHeader = (ParcelableHeader) obj;
                ((C2887d.d) this.f1775g).mo1737g(parcelableHeader.getResponseCode(), parcelableHeader.getHeader(), this.f1777i);
                if (ALog.isPrintLog(1)) {
                    ALog.m1716d(f1774k, "[onResponseCode]" + parcelableHeader, null, new Object[0]);
                    return;
                }
                return;
            }
            if (b2 == 2) {
                DefaultProgressEvent defaultProgressEvent = (DefaultProgressEvent) obj;
                if (defaultProgressEvent != null) {
                    defaultProgressEvent.setContext(this.f1777i);
                }
                ((C2887d.c) this.f1775g).m4163n(defaultProgressEvent, this.f1777i);
                if (ALog.isPrintLog(1)) {
                    ALog.m1716d(f1774k, "[onDataReceived]" + defaultProgressEvent, null, new Object[0]);
                    return;
                }
                return;
            }
            if (b2 != 1) {
                if (b2 == 8) {
                    ((C2887d.b) this.f1775g).mo1736a((InterfaceC2542f) obj, this.f1777i);
                    if (ALog.isPrintLog(1)) {
                        ALog.m1716d(f1774k, "[onInputStreamReceived]", null, new Object[0]);
                        return;
                    }
                    return;
                }
                return;
            }
            DefaultFinishEvent defaultFinishEvent = (DefaultFinishEvent) obj;
            if (defaultFinishEvent != null) {
                defaultFinishEvent.setContext(this.f1777i);
            }
            ((C2887d.a) this.f1775g).mo1738k(defaultFinishEvent, this.f1777i);
            if (ALog.isPrintLog(1)) {
                ALog.m1716d(f1774k, "[onFinished]" + defaultFinishEvent, null, new Object[0]);
            }
        } catch (Exception unused) {
            ALog.m1718e(f1774k, "dispatchCallback error", null, new Object[0]);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2543g
    /* renamed from: A */
    public byte mo1749A() throws RemoteException {
        return this.f1778j;
    }

    @Override // anetwork.channel.aidl.InterfaceC2543g
    /* renamed from: b */
    public void mo1750b(InterfaceC2542f interfaceC2542f) throws RemoteException {
        if ((this.f1778j & 8) != 0) {
            m1754n((byte) 8, interfaceC2542f);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2543g
    /* renamed from: d */
    public boolean mo1751d(int i2, ParcelableHeader parcelableHeader) throws RemoteException {
        if ((this.f1778j & 4) == 0) {
            return false;
        }
        m1754n((byte) 4, parcelableHeader);
        return false;
    }

    @Override // anetwork.channel.aidl.InterfaceC2543g
    /* renamed from: h */
    public void mo1752h(DefaultProgressEvent defaultProgressEvent) throws RemoteException {
        if ((this.f1778j & 2) != 0) {
            m1754n((byte) 2, defaultProgressEvent);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2543g
    /* renamed from: m */
    public void mo1753m(DefaultFinishEvent defaultFinishEvent) throws RemoteException {
        if ((this.f1778j & 1) != 0) {
            m1754n((byte) 1, defaultFinishEvent);
        }
        this.f1775g = null;
        this.f1777i = null;
        this.f1776h = null;
    }

    /* renamed from: n */
    public final void m1754n(byte b2, Object obj) {
        Handler handler = this.f1776h;
        if (handler == null) {
            m1755r(b2, obj);
        } else {
            handler.post(new RunnableC2534h(this, b2, obj));
        }
    }

    /* renamed from: s */
    public InterfaceC2889f m1756s() {
        return this.f1775g;
    }

    public BinderC2531e(InterfaceC2889f interfaceC2889f, Handler handler, Object obj) {
        this.f1778j = (byte) 0;
        this.f1775g = interfaceC2889f;
        if (interfaceC2889f != null) {
            if (C2887d.a.class.isAssignableFrom(interfaceC2889f.getClass())) {
                this.f1778j = (byte) (this.f1778j | 1);
            }
            if (C2887d.c.class.isAssignableFrom(interfaceC2889f.getClass())) {
                this.f1778j = (byte) (this.f1778j | 2);
            }
            if (C2887d.d.class.isAssignableFrom(interfaceC2889f.getClass())) {
                this.f1778j = (byte) (this.f1778j | 4);
            }
            if (C2887d.b.class.isAssignableFrom(interfaceC2889f.getClass())) {
                this.f1778j = (byte) (this.f1778j | 8);
            }
        }
        this.f1776h = handler;
        this.f1777i = obj;
    }
}

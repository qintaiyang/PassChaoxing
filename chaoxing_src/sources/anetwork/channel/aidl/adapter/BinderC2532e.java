package anetwork.channel.aidl.adapter;

import android.os.Handler;
import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.DefaultProgressEvent;
import anetwork.channel.aidl.InterfaceC2543f;
import anetwork.channel.aidl.InterfaceC2544g;
import anetwork.channel.aidl.ParcelableHeader;
import p271m.C6199d;
import p271m.InterfaceC6201f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2532e extends InterfaceC2544g.a {

    /* renamed from: k */
    public static final String f1774k = "anet.ParcelableNetworkListenerWrapper";

    /* renamed from: g */
    public InterfaceC6201f f1775g;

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
                ((C6199d.d) this.f1775g).mo1737g(parcelableHeader.getResponseCode(), parcelableHeader.getHeader(), this.f1777i);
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
                ((C6199d.c) this.f1775g).m20626n(defaultProgressEvent, this.f1777i);
                if (ALog.isPrintLog(1)) {
                    ALog.m1716d(f1774k, "[onDataReceived]" + defaultProgressEvent, null, new Object[0]);
                    return;
                }
                return;
            }
            if (b2 != 1) {
                if (b2 == 8) {
                    ((C6199d.b) this.f1775g).mo1736a((InterfaceC2543f) obj, this.f1777i);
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
            ((C6199d.a) this.f1775g).mo1738k(defaultFinishEvent, this.f1777i);
            if (ALog.isPrintLog(1)) {
                ALog.m1716d(f1774k, "[onFinished]" + defaultFinishEvent, null, new Object[0]);
            }
        } catch (Exception unused) {
            ALog.m1718e(f1774k, "dispatchCallback error", null, new Object[0]);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2544g
    /* renamed from: A */
    public byte mo1749A() throws RemoteException {
        return this.f1778j;
    }

    @Override // anetwork.channel.aidl.InterfaceC2544g
    /* renamed from: b */
    public void mo1750b(InterfaceC2543f interfaceC2543f) throws RemoteException {
        if ((this.f1778j & 8) != 0) {
            m1754n((byte) 8, interfaceC2543f);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2544g
    /* renamed from: d */
    public boolean mo1751d(int i9, ParcelableHeader parcelableHeader) throws RemoteException {
        if ((this.f1778j & 4) == 0) {
            return false;
        }
        m1754n((byte) 4, parcelableHeader);
        return false;
    }

    @Override // anetwork.channel.aidl.InterfaceC2544g
    /* renamed from: h */
    public void mo1752h(DefaultProgressEvent defaultProgressEvent) throws RemoteException {
        if ((this.f1778j & 2) != 0) {
            m1754n((byte) 2, defaultProgressEvent);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2544g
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
            handler.post(new RunnableC2535h(this, b2, obj));
        }
    }

    /* renamed from: s */
    public InterfaceC6201f m1756s() {
        return this.f1775g;
    }

    public BinderC2532e(InterfaceC6201f interfaceC6201f, Handler handler, Object obj) {
        this.f1778j = (byte) 0;
        this.f1775g = interfaceC6201f;
        if (interfaceC6201f != null) {
            if (C6199d.a.class.isAssignableFrom(interfaceC6201f.getClass())) {
                this.f1778j = (byte) (this.f1778j | 1);
            }
            if (C6199d.c.class.isAssignableFrom(interfaceC6201f.getClass())) {
                this.f1778j = (byte) (this.f1778j | 2);
            }
            if (C6199d.d.class.isAssignableFrom(interfaceC6201f.getClass())) {
                this.f1778j = (byte) (this.f1778j | 4);
            }
            if (C6199d.b.class.isAssignableFrom(interfaceC6201f.getClass())) {
                this.f1778j = (byte) (this.f1778j | 8);
            }
        }
        this.f1776h = handler;
        this.f1777i = obj;
    }
}

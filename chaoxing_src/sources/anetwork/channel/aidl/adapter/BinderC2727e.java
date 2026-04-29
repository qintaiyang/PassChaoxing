package anetwork.channel.aidl.adapter;

import android.os.Handler;
import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.DefaultProgressEvent;
import anetwork.channel.aidl.InterfaceC2738f;
import anetwork.channel.aidl.InterfaceC2739g;
import anetwork.channel.aidl.ParcelableHeader;
import p754m.C37580d;
import p754m.InterfaceC37582f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2727e extends InterfaceC2739g.a {

    /* renamed from: k */
    public static final String f2504k = "anet.ParcelableNetworkListenerWrapper";

    /* renamed from: g */
    public InterfaceC37582f f2505g;

    /* renamed from: h */
    public Handler f2506h;

    /* renamed from: i */
    public Object f2507i;

    /* renamed from: j */
    public byte f2508j;

    /* renamed from: r */
    public final void m2691r(byte b11, Object obj) {
        try {
            if (b11 == 4) {
                ParcelableHeader parcelableHeader = (ParcelableHeader) obj;
                ((C37580d.d) this.f2505g).mo2673g(parcelableHeader.getResponseCode(), parcelableHeader.getHeader(), this.f2507i);
                if (ALog.isPrintLog(1)) {
                    ALog.m2652d(f2504k, "[onResponseCode]" + parcelableHeader, null, new Object[0]);
                    return;
                }
                return;
            }
            if (b11 == 2) {
                DefaultProgressEvent defaultProgressEvent = (DefaultProgressEvent) obj;
                if (defaultProgressEvent != null) {
                    defaultProgressEvent.setContext(this.f2507i);
                }
                ((C37580d.c) this.f2505g).m154508n(defaultProgressEvent, this.f2507i);
                if (ALog.isPrintLog(1)) {
                    ALog.m2652d(f2504k, "[onDataReceived]" + defaultProgressEvent, null, new Object[0]);
                    return;
                }
                return;
            }
            if (b11 != 1) {
                if (b11 == 8) {
                    ((C37580d.b) this.f2505g).mo2672a((InterfaceC2738f) obj, this.f2507i);
                    if (ALog.isPrintLog(1)) {
                        ALog.m2652d(f2504k, "[onInputStreamReceived]", null, new Object[0]);
                        return;
                    }
                    return;
                }
                return;
            }
            DefaultFinishEvent defaultFinishEvent = (DefaultFinishEvent) obj;
            if (defaultFinishEvent != null) {
                defaultFinishEvent.setContext(this.f2507i);
            }
            ((C37580d.a) this.f2505g).mo2674k(defaultFinishEvent, this.f2507i);
            if (ALog.isPrintLog(1)) {
                ALog.m2652d(f2504k, "[onFinished]" + defaultFinishEvent, null, new Object[0]);
            }
        } catch (Exception unused) {
            ALog.m2654e(f2504k, "dispatchCallback error", null, new Object[0]);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2739g
    /* renamed from: A */
    public byte mo2685A() throws RemoteException {
        return this.f2508j;
    }

    @Override // anetwork.channel.aidl.InterfaceC2739g
    /* renamed from: b */
    public void mo2686b(InterfaceC2738f interfaceC2738f) throws RemoteException {
        if ((this.f2508j & 8) != 0) {
            m2690n((byte) 8, interfaceC2738f);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2739g
    /* renamed from: d */
    public boolean mo2687d(int i11, ParcelableHeader parcelableHeader) throws RemoteException {
        if ((this.f2508j & 4) == 0) {
            return false;
        }
        m2690n((byte) 4, parcelableHeader);
        return false;
    }

    @Override // anetwork.channel.aidl.InterfaceC2739g
    /* renamed from: h */
    public void mo2688h(DefaultProgressEvent defaultProgressEvent) throws RemoteException {
        if ((this.f2508j & 2) != 0) {
            m2690n((byte) 2, defaultProgressEvent);
        }
    }

    @Override // anetwork.channel.aidl.InterfaceC2739g
    /* renamed from: m */
    public void mo2689m(DefaultFinishEvent defaultFinishEvent) throws RemoteException {
        if ((this.f2508j & 1) != 0) {
            m2690n((byte) 1, defaultFinishEvent);
        }
        this.f2505g = null;
        this.f2507i = null;
        this.f2506h = null;
    }

    /* renamed from: n */
    public final void m2690n(byte b11, Object obj) {
        Handler handler = this.f2506h;
        if (handler == null) {
            m2691r(b11, obj);
        } else {
            handler.post(new RunnableC2730h(this, b11, obj));
        }
    }

    /* renamed from: s */
    public InterfaceC37582f m2692s() {
        return this.f2505g;
    }

    public BinderC2727e(InterfaceC37582f interfaceC37582f, Handler handler, Object obj) {
        this.f2508j = (byte) 0;
        this.f2505g = interfaceC37582f;
        if (interfaceC37582f != null) {
            if (C37580d.a.class.isAssignableFrom(interfaceC37582f.getClass())) {
                this.f2508j = (byte) (this.f2508j | 1);
            }
            if (C37580d.c.class.isAssignableFrom(interfaceC37582f.getClass())) {
                this.f2508j = (byte) (this.f2508j | 2);
            }
            if (C37580d.d.class.isAssignableFrom(interfaceC37582f.getClass())) {
                this.f2508j = (byte) (this.f2508j | 4);
            }
            if (C37580d.b.class.isAssignableFrom(interfaceC37582f.getClass())) {
                this.f2508j = (byte) (this.f2508j | 8);
            }
        }
        this.f2506h = handler;
        this.f2507i = obj;
    }
}

package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2736d;
import p754m.InterfaceC37578b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2724b extends InterfaceC2736d.a {

    /* renamed from: e */
    public static final String f2488e = "anet.ParcelableBodyHandlerWrapper";

    /* renamed from: d */
    public InterfaceC37578b f2489d;

    @Override // anetwork.channel.aidl.InterfaceC2736d
    public boolean isCompleted() throws RemoteException {
        InterfaceC37578b interfaceC37578b = this.f2489d;
        if (interfaceC37578b != null) {
            return interfaceC37578b.isCompleted();
        }
        return true;
    }

    @Override // anetwork.channel.aidl.InterfaceC2736d
    public int read(byte[] bArr) throws RemoteException {
        InterfaceC37578b interfaceC37578b = this.f2489d;
        if (interfaceC37578b != null) {
            return interfaceC37578b.read(bArr);
        }
        return 0;
    }

    public String toString() {
        return super.toString() + " handle:" + this.f2489d;
    }

    public BinderC2724b(InterfaceC37578b interfaceC37578b) {
        this.f2489d = interfaceC37578b;
    }
}

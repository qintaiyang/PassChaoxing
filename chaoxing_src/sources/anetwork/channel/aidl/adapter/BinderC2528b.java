package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2540d;
import p050m.InterfaceC2885b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2528b extends InterfaceC2540d.a {

    /* renamed from: e */
    public static final String f1758e = "anet.ParcelableBodyHandlerWrapper";

    /* renamed from: d */
    public InterfaceC2885b f1759d;

    @Override // anetwork.channel.aidl.InterfaceC2540d
    public boolean isCompleted() throws RemoteException {
        InterfaceC2885b interfaceC2885b = this.f1759d;
        if (interfaceC2885b != null) {
            return interfaceC2885b.isCompleted();
        }
        return true;
    }

    @Override // anetwork.channel.aidl.InterfaceC2540d
    public int read(byte[] bArr) throws RemoteException {
        InterfaceC2885b interfaceC2885b = this.f1759d;
        if (interfaceC2885b != null) {
            return interfaceC2885b.read(bArr);
        }
        return 0;
    }

    public String toString() {
        return super.toString() + " handle:" + this.f1759d;
    }

    public BinderC2528b(InterfaceC2885b interfaceC2885b) {
        this.f1759d = interfaceC2885b;
    }
}

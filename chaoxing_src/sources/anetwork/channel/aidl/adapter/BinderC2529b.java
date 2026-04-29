package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2541d;
import p271m.InterfaceC6197b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2529b extends InterfaceC2541d.a {

    /* renamed from: e */
    public static final String f1758e = "anet.ParcelableBodyHandlerWrapper";

    /* renamed from: d */
    public InterfaceC6197b f1759d;

    @Override // anetwork.channel.aidl.InterfaceC2541d
    public boolean isCompleted() throws RemoteException {
        InterfaceC6197b interfaceC6197b = this.f1759d;
        if (interfaceC6197b != null) {
            return interfaceC6197b.isCompleted();
        }
        return true;
    }

    @Override // anetwork.channel.aidl.InterfaceC2541d
    public int read(byte[] bArr) throws RemoteException {
        InterfaceC6197b interfaceC6197b = this.f1759d;
        if (interfaceC6197b != null) {
            return interfaceC6197b.read(bArr);
        }
        return 0;
    }

    public String toString() {
        return super.toString() + " handle:" + this.f1759d;
    }

    public BinderC2529b(InterfaceC6197b interfaceC6197b) {
        this.f1759d = interfaceC6197b;
    }
}

package anetwork.channel.aidl;

import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2539b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2540c extends InterfaceC2539b.a {

    /* renamed from: c */
    public final /* synthetic */ NetworkService f1799c;

    @Override // anetwork.channel.aidl.InterfaceC2539b
    public InterfaceC2545h get(int i9) throws RemoteException {
        return i9 == 1 ? this.f1799c.f1738b : this.f1799c.f1739c;
    }

    public BinderC2540c(NetworkService networkService) {
        this.f1799c = networkService;
    }
}

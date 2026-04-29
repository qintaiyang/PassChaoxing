package anetwork.channel.aidl;

import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2538b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2539c extends InterfaceC2538b.a {

    /* renamed from: c */
    public final /* synthetic */ NetworkService f1799c;

    @Override // anetwork.channel.aidl.InterfaceC2538b
    public InterfaceC2544h get(int i2) throws RemoteException {
        return i2 == 1 ? this.f1799c.f1738b : this.f1799c.f1739c;
    }

    public BinderC2539c(NetworkService networkService) {
        this.f1799c = networkService;
    }
}

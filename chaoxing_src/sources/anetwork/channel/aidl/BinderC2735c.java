package anetwork.channel.aidl;

import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2734b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2735c extends InterfaceC2734b.a {

    /* renamed from: c */
    public final /* synthetic */ NetworkService f2529c;

    @Override // anetwork.channel.aidl.InterfaceC2734b
    public InterfaceC2740h get(int i11) throws RemoteException {
        return i11 == 1 ? this.f2529c.f2468b : this.f2529c.f2469c;
    }

    public BinderC2735c(NetworkService networkService) {
        this.f2529c = networkService;
    }
}

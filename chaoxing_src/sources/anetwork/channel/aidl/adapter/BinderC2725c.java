package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anetwork.channel.aidl.InterfaceC2737e;
import anetwork.channel.aidl.NetworkResponse;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p754m.InterfaceC37585i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2725c extends InterfaceC2737e.a {

    /* renamed from: h */
    public static final String f2490h = "anet.ParcelableFutureResponse";

    /* renamed from: f */
    public Future<InterfaceC37585i> f2491f;

    /* renamed from: g */
    public NetworkResponse f2492g;

    @Override // anetwork.channel.aidl.InterfaceC2737e
    public boolean cancel(boolean z11) throws RemoteException {
        Future<InterfaceC37585i> future = this.f2491f;
        if (future == null) {
            return true;
        }
        return future.cancel(z11);
    }

    @Override // anetwork.channel.aidl.InterfaceC2737e
    public boolean isCancelled() throws RemoteException {
        Future<InterfaceC37585i> future = this.f2491f;
        if (future == null) {
            return true;
        }
        return future.isCancelled();
    }

    @Override // anetwork.channel.aidl.InterfaceC2737e
    public boolean isDone() throws RemoteException {
        Future<InterfaceC37585i> future = this.f2491f;
        if (future == null) {
            return true;
        }
        return future.isDone();
    }

    @Override // anetwork.channel.aidl.InterfaceC2737e
    /* renamed from: q */
    public NetworkResponse mo2678q(long j11) throws RemoteException {
        Future<InterfaceC37585i> future = this.f2491f;
        if (future == null) {
            NetworkResponse networkResponse = this.f2492g;
            return networkResponse != null ? networkResponse : new NetworkResponse(ErrorConstant.ERROR_REQUEST_FAIL);
        }
        try {
            return (NetworkResponse) future.get(j11, TimeUnit.MILLISECONDS);
        } catch (Exception e11) {
            if ("NO SUPPORT".equalsIgnoreCase(e11.getMessage())) {
                ALog.m2653e(f2490h, "[get]有listener将不支持future.get()方法，如有需要请listener传入null", null, e11, new Object[0]);
            }
            return new NetworkResponse(ErrorConstant.ERROR_REQUEST_FAIL);
        }
    }

    public BinderC2725c(Future<InterfaceC37585i> future) {
        this.f2491f = future;
    }
}

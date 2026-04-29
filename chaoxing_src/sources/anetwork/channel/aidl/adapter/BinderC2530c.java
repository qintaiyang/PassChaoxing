package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anetwork.channel.aidl.InterfaceC2542e;
import anetwork.channel.aidl.NetworkResponse;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p271m.InterfaceC6204i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2530c extends InterfaceC2542e.a {

    /* renamed from: h */
    public static final String f1760h = "anet.ParcelableFutureResponse";

    /* renamed from: f */
    public Future<InterfaceC6204i> f1761f;

    /* renamed from: g */
    public NetworkResponse f1762g;

    @Override // anetwork.channel.aidl.InterfaceC2542e
    public boolean cancel(boolean z9) throws RemoteException {
        Future<InterfaceC6204i> future = this.f1761f;
        if (future == null) {
            return true;
        }
        return future.cancel(z9);
    }

    @Override // anetwork.channel.aidl.InterfaceC2542e
    public boolean isCancelled() throws RemoteException {
        Future<InterfaceC6204i> future = this.f1761f;
        if (future == null) {
            return true;
        }
        return future.isCancelled();
    }

    @Override // anetwork.channel.aidl.InterfaceC2542e
    public boolean isDone() throws RemoteException {
        Future<InterfaceC6204i> future = this.f1761f;
        if (future == null) {
            return true;
        }
        return future.isDone();
    }

    @Override // anetwork.channel.aidl.InterfaceC2542e
    /* renamed from: q */
    public NetworkResponse mo1742q(long j9) throws RemoteException {
        Future<InterfaceC6204i> future = this.f1761f;
        if (future == null) {
            NetworkResponse networkResponse = this.f1762g;
            return networkResponse != null ? networkResponse : new NetworkResponse(ErrorConstant.ERROR_REQUEST_FAIL);
        }
        try {
            return (NetworkResponse) future.get(j9, TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            if ("NO SUPPORT".equalsIgnoreCase(e10.getMessage())) {
                ALog.m1717e(f1760h, "[get]有listener将不支持future.get()方法，如有需要请listener传入null", null, e10, new Object[0]);
            }
            return new NetworkResponse(ErrorConstant.ERROR_REQUEST_FAIL);
        }
    }

    public BinderC2530c(Future<InterfaceC6204i> future) {
        this.f1761f = future;
    }
}

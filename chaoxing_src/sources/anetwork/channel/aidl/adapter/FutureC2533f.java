package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC2542e;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p271m.InterfaceC6204i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FutureC2533f implements Future<InterfaceC6204i> {

    /* renamed from: a */
    public InterfaceC2542e f1779a;

    /* renamed from: b */
    public InterfaceC6204i f1780b;

    public FutureC2533f(InterfaceC2542e interfaceC2542e) {
        this.f1779a = interfaceC2542e;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC6204i get() throws ExecutionException, InterruptedException {
        InterfaceC6204i interfaceC6204i = this.f1780b;
        if (interfaceC6204i != null) {
            return interfaceC6204i;
        }
        InterfaceC2542e interfaceC2542e = this.f1779a;
        if (interfaceC2542e != null) {
            try {
                return interfaceC2542e.mo1742q(20000L);
            } catch (RemoteException e10) {
                ALog.m1720w("anet.FutureResponse", "[get]", null, e10, new Object[0]);
            }
        }
        return null;
    }

    /* renamed from: b */
    public InterfaceC6204i m1758b(long j9) throws ExecutionException, InterruptedException, TimeoutException {
        InterfaceC6204i interfaceC6204i = this.f1780b;
        if (interfaceC6204i != null) {
            return interfaceC6204i;
        }
        InterfaceC2542e interfaceC2542e = this.f1779a;
        if (interfaceC2542e != null) {
            try {
                return interfaceC2542e.mo1742q(j9);
            } catch (RemoteException e10) {
                ALog.m1720w("anet.FutureResponse", "[get(long timeout, TimeUnit unit)]", null, e10, new Object[0]);
            }
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z9) {
        InterfaceC2542e interfaceC2542e = this.f1779a;
        if (interfaceC2542e == null) {
            return false;
        }
        try {
            return interfaceC2542e.cancel(z9);
        } catch (RemoteException e10) {
            ALog.m1720w("anet.FutureResponse", "[cancel]", null, e10, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public /* synthetic */ InterfaceC6204i get(long j9, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m1758b(j9);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        try {
            return this.f1779a.isCancelled();
        } catch (RemoteException e10) {
            ALog.m1720w("anet.FutureResponse", "[isCancelled]", null, e10, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        try {
            return this.f1779a.isDone();
        } catch (RemoteException e10) {
            ALog.m1720w("anet.FutureResponse", "[isDone]", null, e10, new Object[0]);
            return true;
        }
    }

    public FutureC2533f(InterfaceC6204i interfaceC6204i) {
        this.f1780b = interfaceC6204i;
    }
}

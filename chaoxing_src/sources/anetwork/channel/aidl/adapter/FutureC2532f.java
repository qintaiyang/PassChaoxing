package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC2541e;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p050m.InterfaceC2892i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FutureC2532f implements Future<InterfaceC2892i> {

    /* renamed from: a */
    public InterfaceC2541e f1779a;

    /* renamed from: b */
    public InterfaceC2892i f1780b;

    public FutureC2532f(InterfaceC2541e interfaceC2541e) {
        this.f1779a = interfaceC2541e;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC2892i get() throws ExecutionException, InterruptedException {
        InterfaceC2892i interfaceC2892i = this.f1780b;
        if (interfaceC2892i != null) {
            return interfaceC2892i;
        }
        InterfaceC2541e interfaceC2541e = this.f1779a;
        if (interfaceC2541e != null) {
            try {
                return interfaceC2541e.mo1742q(20000L);
            } catch (RemoteException e2) {
                ALog.m1720w("anet.FutureResponse", "[get]", null, e2, new Object[0]);
            }
        }
        return null;
    }

    /* renamed from: b */
    public InterfaceC2892i m1758b(long j2) throws ExecutionException, InterruptedException, TimeoutException {
        InterfaceC2892i interfaceC2892i = this.f1780b;
        if (interfaceC2892i != null) {
            return interfaceC2892i;
        }
        InterfaceC2541e interfaceC2541e = this.f1779a;
        if (interfaceC2541e != null) {
            try {
                return interfaceC2541e.mo1742q(j2);
            } catch (RemoteException e2) {
                ALog.m1720w("anet.FutureResponse", "[get(long timeout, TimeUnit unit)]", null, e2, new Object[0]);
            }
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        InterfaceC2541e interfaceC2541e = this.f1779a;
        if (interfaceC2541e == null) {
            return false;
        }
        try {
            return interfaceC2541e.cancel(z);
        } catch (RemoteException e2) {
            ALog.m1720w("anet.FutureResponse", "[cancel]", null, e2, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public /* synthetic */ InterfaceC2892i get(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m1758b(j2);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        try {
            return this.f1779a.isCancelled();
        } catch (RemoteException e2) {
            ALog.m1720w("anet.FutureResponse", "[isCancelled]", null, e2, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        try {
            return this.f1779a.isDone();
        } catch (RemoteException e2) {
            ALog.m1720w("anet.FutureResponse", "[isDone]", null, e2, new Object[0]);
            return true;
        }
    }

    public FutureC2532f(InterfaceC2892i interfaceC2892i) {
        this.f1780b = interfaceC2892i;
    }
}

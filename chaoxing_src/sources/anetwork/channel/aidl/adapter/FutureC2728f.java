package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC2737e;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p754m.InterfaceC37585i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FutureC2728f implements Future<InterfaceC37585i> {

    /* renamed from: a */
    public InterfaceC2737e f2509a;

    /* renamed from: b */
    public InterfaceC37585i f2510b;

    public FutureC2728f(InterfaceC2737e interfaceC2737e) {
        this.f2509a = interfaceC2737e;
    }

    @Override // java.util.concurrent.Future
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC37585i get() throws ExecutionException, InterruptedException {
        InterfaceC37585i interfaceC37585i = this.f2510b;
        if (interfaceC37585i != null) {
            return interfaceC37585i;
        }
        InterfaceC2737e interfaceC2737e = this.f2509a;
        if (interfaceC2737e != null) {
            try {
                return interfaceC2737e.mo2678q(20000L);
            } catch (RemoteException e11) {
                ALog.m2656w("anet.FutureResponse", "[get]", null, e11, new Object[0]);
            }
        }
        return null;
    }

    /* renamed from: b */
    public InterfaceC37585i m2694b(long j11) throws ExecutionException, InterruptedException, TimeoutException {
        InterfaceC37585i interfaceC37585i = this.f2510b;
        if (interfaceC37585i != null) {
            return interfaceC37585i;
        }
        InterfaceC2737e interfaceC2737e = this.f2509a;
        if (interfaceC2737e != null) {
            try {
                return interfaceC2737e.mo2678q(j11);
            } catch (RemoteException e11) {
                ALog.m2656w("anet.FutureResponse", "[get(long timeout, TimeUnit unit)]", null, e11, new Object[0]);
            }
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        InterfaceC2737e interfaceC2737e = this.f2509a;
        if (interfaceC2737e == null) {
            return false;
        }
        try {
            return interfaceC2737e.cancel(z11);
        } catch (RemoteException e11) {
            ALog.m2656w("anet.FutureResponse", "[cancel]", null, e11, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public /* synthetic */ InterfaceC37585i get(long j11, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m2694b(j11);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        try {
            return this.f2509a.isCancelled();
        } catch (RemoteException e11) {
            ALog.m2656w("anet.FutureResponse", "[isCancelled]", null, e11, new Object[0]);
            return false;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        try {
            return this.f2509a.isDone();
        } catch (RemoteException e11) {
            ALog.m2656w("anet.FutureResponse", "[isDone]", null, e11, new Object[0]);
            return true;
        }
    }

    public FutureC2728f(InterfaceC37585i interfaceC37585i) {
        this.f2510b = interfaceC37585i;
    }
}

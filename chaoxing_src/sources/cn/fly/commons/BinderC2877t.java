package cn.fly.commons;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import cn.fly.tools.FlyLog;
import java.util.concurrent.CountDownLatch;

/* renamed from: cn.fly.commons.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BinderC2877t extends Binder implements IInterface {

    /* renamed from: a */
    private CountDownLatch f3425a;

    /* renamed from: b */
    private volatile String f3426b;

    /* renamed from: c */
    private volatile boolean f3427c = false;

    /* renamed from: d */
    private final String f3428d;

    /* renamed from: a */
    public void m3653a(int i9, long j9, boolean z9, float f10, double d10, String str) {
    }

    @Override // android.os.Binder
    public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        if (i9 == 1) {
            parcel.enforceInterface(this.f3428d);
            m3653a(parcel.readInt(), parcel.readLong(), parcel.readInt() > 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
        } else {
            if (i9 != 2) {
                if (i9 != 1598968902) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                parcel2.writeString(this.f3428d);
                return true;
            }
            parcel.enforceInterface(this.f3428d);
            m3654a(parcel.readInt(), parcel.readInt() > 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
        }
        parcel2.writeNoException();
        return true;
    }

    /* renamed from: a */
    public String m3652a() {
        return this.f3426b;
    }

    /* renamed from: b */
    public boolean m3655b() {
        return this.f3427c;
    }

    @Override // android.os.Binder, android.os.IBinder
    public String getInterfaceDescriptor() {
        return this.f3428d;
    }

    public BinderC2877t() {
        String strM3681b = C2881x.m3681b("043bXcjceck;g3ch-gOcj3d cjcickRbfRcjcfcbeh@eEciccchNbe,ckcjLcYchcbckddfgecddekdc9cff'ei4cb7dg");
        this.f3428d = strM3681b;
        attachInterface(this, strM3681b);
    }

    /* renamed from: a */
    public BinderC2877t m3651a(CountDownLatch countDownLatch) {
        this.f3425a = countDownLatch;
        return this;
    }

    /* renamed from: a */
    public void m3654a(int i9, Bundle bundle) {
        try {
            if (bundle.containsKey(C2881x.m3681b("010VcjDcOcgchcbcgde[fcGdi"))) {
                this.f3426b = bundle.getString(C2881x.m3681b("010LcjCcXcgchcbcgde)fc?di"));
            } else if (bundle.containsKey(C2881x.m3681b("017@cjFc$cgchcbcg6fEchcechUhTcgehXhche"))) {
                this.f3427c = bundle.getBoolean(C2881x.m3681b("017@cj4cLcgchcbcg*f*chcechBh+cgehRhche"));
            }
            CountDownLatch countDownLatch = this.f3425a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}

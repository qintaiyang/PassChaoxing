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
public class BinderC3393t extends Binder implements IInterface {

    /* renamed from: a */
    private CountDownLatch f5132a;

    /* renamed from: b */
    private volatile String f5133b;

    /* renamed from: c */
    private volatile boolean f5134c = false;

    /* renamed from: d */
    private final String f5135d;

    /* renamed from: a */
    public void m6944a(int i11, long j11, boolean z11, float f11, double d11, String str) {
    }

    @Override // android.os.Binder
    public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 1) {
            parcel.enforceInterface(this.f5135d);
            m6944a(parcel.readInt(), parcel.readLong(), parcel.readInt() > 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
        } else {
            if (i11 != 2) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString(this.f5135d);
                return true;
            }
            parcel.enforceInterface(this.f5135d);
            m6945a(parcel.readInt(), parcel.readInt() > 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
        }
        parcel2.writeNoException();
        return true;
    }

    /* renamed from: a */
    public String m6943a() {
        return this.f5133b;
    }

    /* renamed from: b */
    public boolean m6946b() {
        return this.f5134c;
    }

    @Override // android.os.Binder, android.os.IBinder
    public String getInterfaceDescriptor() {
        return this.f5135d;
    }

    public BinderC3393t() {
        String strM6972b = C3397x.m6972b("043bXcjceck;g3ch-gOcj3d cjcickRbfRcjcfcbeh@eEciccchNbe,ckcjLcYchcbckddfgecddekdc9cff'ei4cb7dg");
        this.f5135d = strM6972b;
        attachInterface(this, strM6972b);
    }

    /* renamed from: a */
    public BinderC3393t m6942a(CountDownLatch countDownLatch) {
        this.f5132a = countDownLatch;
        return this;
    }

    /* renamed from: a */
    public void m6945a(int i11, Bundle bundle) {
        try {
            if (bundle.containsKey(C3397x.m6972b("010VcjDcOcgchcbcgde[fcGdi"))) {
                this.f5133b = bundle.getString(C3397x.m6972b("010LcjCcXcgchcbcgde)fc?di"));
            } else if (bundle.containsKey(C3397x.m6972b("017@cjFc$cgchcbcg6fEchcechUhTcgehXhche"))) {
                this.f5134c = bundle.getBoolean(C3397x.m6972b("017@cj4cLcgchcbcg*f*chcechBh+cgehRhche"));
            }
            CountDownLatch countDownLatch = this.f5132a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}

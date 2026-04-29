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
public class BinderC2794t extends Binder implements IInterface {

    /* renamed from: a */
    private CountDownLatch f3183a;

    /* renamed from: b */
    private volatile String f3184b;

    /* renamed from: c */
    private volatile boolean f3185c = false;

    /* renamed from: d */
    private final String f3186d;

    /* renamed from: a */
    public void m3382a(int i2, long j2, boolean z, float f2, double d2, String str) {
    }

    @Override // android.os.Binder
    public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        if (i2 == 1) {
            parcel.enforceInterface(this.f3186d);
            m3382a(parcel.readInt(), parcel.readLong(), parcel.readInt() > 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
        } else {
            if (i2 != 2) {
                if (i2 != 1598968902) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                parcel2.writeString(this.f3186d);
                return true;
            }
            parcel.enforceInterface(this.f3186d);
            m3383a(parcel.readInt(), parcel.readInt() > 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
        }
        parcel2.writeNoException();
        return true;
    }

    /* renamed from: a */
    public String m3381a() {
        return this.f3184b;
    }

    /* renamed from: b */
    public boolean m3384b() {
        return this.f3185c;
    }

    @Override // android.os.Binder, android.os.IBinder
    public String getInterfaceDescriptor() {
        return this.f3186d;
    }

    public BinderC2794t() {
        String strM3412b = C2798x.m3412b("043bXcjceck;g3ch-gOcj3d cjcickRbfRcjcfcbeh@eEciccchNbe,ckcjLcYchcbckddfgecddekdc9cff'ei4cb7dg");
        this.f3186d = strM3412b;
        attachInterface(this, strM3412b);
    }

    /* renamed from: a */
    public BinderC2794t m3380a(CountDownLatch countDownLatch) {
        this.f3183a = countDownLatch;
        return this;
    }

    /* renamed from: a */
    public void m3383a(int i2, Bundle bundle) {
        try {
            if (bundle.containsKey(C2798x.m3412b("010VcjDcOcgchcbcgde[fcGdi"))) {
                this.f3184b = bundle.getString(C2798x.m3412b("010LcjCcXcgchcbcgde)fc?di"));
            } else if (bundle.containsKey(C2798x.m3412b("017@cjFc$cgchcbcg6fEchcechUhTcgehXhche"))) {
                this.f3185c = bundle.getBoolean(C2798x.m3412b("017@cj4cLcgchcbcg*f*chcechBh+cgehRhche"));
            }
            CountDownLatch countDownLatch = this.f3183a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}

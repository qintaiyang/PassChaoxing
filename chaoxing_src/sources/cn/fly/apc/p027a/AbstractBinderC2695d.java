package cn.fly.apc.p027a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import cn.fly.commons.C2798x;

/* renamed from: cn.fly.apc.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractBinderC2695d extends Binder implements IInterface {

    /* renamed from: a */
    private static final String f2697a = C2798x.m3412b("031b9cjceckcecjeeckDcib'ckchceBifCckddecchcb[f5dd_dheOcideLcbe");

    /* renamed from: cn.fly.apc.a.d$a */
    public static class a extends AbstractBinderC2695d {

        /* renamed from: a */
        private IBinder f2698a;

        @Override // cn.fly.apc.p027a.AbstractBinderC2695d, android.os.IInterface
        public IBinder asBinder() {
            return this.f2698a;
        }

        public a(IBinder iBinder) {
            this.f2698a = iBinder;
        }

        @Override // cn.fly.apc.p027a.AbstractBinderC2695d
        /* renamed from: a */
        public C2696e mo2576a(C2696e c2696e) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(AbstractBinderC2695d.f2697a);
                if (c2696e != null) {
                    c2696e.m2596a(parcelObtain, 0);
                } else {
                    parcelObtain.writeInt(0);
                }
                this.f2698a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                C2696e c2696eM2595a = C2696e.m2595a(parcelObtain2);
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return c2696eM2595a;
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }

        @Override // android.os.Binder, android.os.IBinder
        public String getInterfaceDescriptor() {
            return AbstractBinderC2695d.f2697a;
        }
    }

    /* renamed from: a */
    public abstract C2696e mo2576a(C2696e c2696e) throws RemoteException;

    /* renamed from: a */
    public static AbstractBinderC2695d m2593a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f2697a);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof AbstractBinderC2695d)) ? new a(iBinder) : (AbstractBinderC2695d) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
        String str = f2697a;
        if (i2 != 1) {
            if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            parcel2.writeString(str);
            return true;
        }
        parcel.enforceInterface(str);
        C2696e c2696eMo2576a = mo2576a(C2696e.m2595a(parcel));
        parcel2.writeNoException();
        if (c2696eMo2576a != null) {
            c2696eMo2576a.m2596a(parcel2, 1);
        } else {
            parcel2.writeInt(0);
        }
        return true;
    }

    public AbstractBinderC2695d() {
        attachInterface(this, f2697a);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}

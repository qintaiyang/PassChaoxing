package cn.fly.apc.p042a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import cn.fly.commons.C2881x;

/* renamed from: cn.fly.apc.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractBinderC2778d extends Binder implements IInterface {

    /* renamed from: a */
    private static final String f2939a = C2881x.m3681b("031b9cjceckcecjeeckDcib'ckchceBifCckddecchcb[f5dd_dheOcideLcbe");

    /* renamed from: cn.fly.apc.a.d$a */
    public static class a extends AbstractBinderC2778d {

        /* renamed from: a */
        private IBinder f2940a;

        @Override // cn.fly.apc.p042a.AbstractBinderC2778d, android.os.IInterface
        public IBinder asBinder() {
            return this.f2940a;
        }

        public a(IBinder iBinder) {
            this.f2940a = iBinder;
        }

        @Override // cn.fly.apc.p042a.AbstractBinderC2778d
        /* renamed from: a */
        public C2779e mo2881a(C2779e c2779e) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(AbstractBinderC2778d.f2939a);
                if (c2779e != null) {
                    c2779e.m2901a(parcelObtain, 0);
                } else {
                    parcelObtain.writeInt(0);
                }
                this.f2940a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                C2779e c2779eM2900a = C2779e.m2900a(parcelObtain2);
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return c2779eM2900a;
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }

        @Override // android.os.Binder, android.os.IBinder
        public String getInterfaceDescriptor() {
            return AbstractBinderC2778d.f2939a;
        }
    }

    /* renamed from: a */
    public abstract C2779e mo2881a(C2779e c2779e) throws RemoteException;

    /* renamed from: a */
    public static AbstractBinderC2778d m2898a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f2939a);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof AbstractBinderC2778d)) ? new a(iBinder) : (AbstractBinderC2778d) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        String str = f2939a;
        if (i9 != 1) {
            if (i9 != 1598968902) {
                return super.onTransact(i9, parcel, parcel2, i10);
            }
            parcel2.writeString(str);
            return true;
        }
        parcel.enforceInterface(str);
        C2779e c2779eMo2881a = mo2881a(C2779e.m2900a(parcel));
        parcel2.writeNoException();
        if (c2779eMo2881a != null) {
            c2779eMo2881a.m2901a(parcel2, 1);
        } else {
            parcel2.writeInt(0);
        }
        return true;
    }

    public AbstractBinderC2778d() {
        attachInterface(this, f2939a);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}

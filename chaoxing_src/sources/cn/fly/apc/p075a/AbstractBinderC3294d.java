package cn.fly.apc.p075a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import cn.fly.commons.C3397x;

/* renamed from: cn.fly.apc.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class AbstractBinderC3294d extends Binder implements IInterface {

    /* renamed from: a */
    private static final String f4646a = C3397x.m6972b("031b9cjceckcecjeeckDcib'ckchceBifCckddecchcb[f5dd_dheOcideLcbe");

    /* renamed from: cn.fly.apc.a.d$a */
    public static class a extends AbstractBinderC3294d {

        /* renamed from: a */
        private IBinder f4647a;

        @Override // cn.fly.apc.p075a.AbstractBinderC3294d, android.os.IInterface
        public IBinder asBinder() {
            return this.f4647a;
        }

        public a(IBinder iBinder) {
            this.f4647a = iBinder;
        }

        @Override // cn.fly.apc.p075a.AbstractBinderC3294d
        /* renamed from: a */
        public C3295e mo6172a(C3295e c3295e) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(AbstractBinderC3294d.f4646a);
                if (c3295e != null) {
                    c3295e.m6192a(parcelObtain, 0);
                } else {
                    parcelObtain.writeInt(0);
                }
                this.f4647a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                C3295e c3295eM6191a = C3295e.m6191a(parcelObtain2);
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return c3295eM6191a;
            } catch (Throwable th2) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th2;
            }
        }

        @Override // android.os.Binder, android.os.IBinder
        public String getInterfaceDescriptor() {
            return AbstractBinderC3294d.f4646a;
        }
    }

    /* renamed from: a */
    public abstract C3295e mo6172a(C3295e c3295e) throws RemoteException;

    /* renamed from: a */
    public static AbstractBinderC3294d m6189a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f4646a);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof AbstractBinderC3294d)) ? new a(iBinder) : (AbstractBinderC3294d) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        String str = f4646a;
        if (i11 != 1) {
            if (i11 != 1598968902) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            parcel2.writeString(str);
            return true;
        }
        parcel.enforceInterface(str);
        C3295e c3295eMo6172a = mo6172a(C3295e.m6191a(parcel));
        parcel2.writeNoException();
        if (c3295eMo6172a != null) {
            c3295eMo6172a.m6192a(parcel2, 1);
        } else {
            parcel2.writeInt(0);
        }
        return true;
    }

    public AbstractBinderC3294d() {
        attachInterface(this, f4646a);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}

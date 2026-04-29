package kz;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: kz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC37279a extends IInterface {

    /* renamed from: kz.a$b */
    public static abstract class b extends Binder implements InterfaceC37279a {

        /* renamed from: a */
        public static final String f137609a = "com.mcs.aidl.IMcsSdkService";

        /* renamed from: b */
        public static final int f137610b = 1;

        /* renamed from: kz.a$b$a */
        public static class a implements InterfaceC37279a {

            /* renamed from: b */
            public static InterfaceC37279a f137611b;

            /* renamed from: a */
            public IBinder f137612a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f137612a;
            }

            /* renamed from: g */
            public String m153243g() {
                return b.f137609a;
            }

            public a(IBinder iBinder) {
                this.f137612a = iBinder;
            }

            @Override // kz.InterfaceC37279a
            /* renamed from: j */
            public void mo153239j(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f137609a);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f137612a.transact(1, parcelObtain, parcelObtain2, 0) && b.m153241k() != null) {
                        b.m153241k().mo153239j(bundle);
                    } else {
                        parcelObtain2.readException();
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC37279a m153240g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f137609a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC37279a)) ? new a(iBinder) : (InterfaceC37279a) iInterfaceQueryLocalInterface;
        }

        /* renamed from: k */
        public static InterfaceC37279a m153241k() {
            return a.f137611b;
        }

        /* renamed from: n */
        public static boolean m153242n(InterfaceC37279a interfaceC37279a) {
            if (a.f137611b != null || interfaceC37279a == null) {
                return false;
            }
            a.f137611b = interfaceC37279a;
            return true;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 != 1) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString(f137609a);
                return true;
            }
            parcel.enforceInterface(f137609a);
            mo153239j(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        public b() {
            attachInterface(this, f137609a);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* renamed from: j */
    void mo153239j(Bundle bundle);

    /* renamed from: kz.a$a */
    public static class a implements InterfaceC37279a {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // kz.InterfaceC37279a
        /* renamed from: j */
        public void mo153239j(Bundle bundle) {
        }
    }
}

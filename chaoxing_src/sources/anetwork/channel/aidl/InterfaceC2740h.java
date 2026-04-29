package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2722a;
import anetwork.channel.aidl.InterfaceC2737e;
import anetwork.channel.aidl.InterfaceC2739g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2740h extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.h$a */
    public static abstract class a extends Binder implements InterfaceC2740h {

        /* renamed from: a */
        public static final String f2556a = "anetwork.channel.aidl.RemoteNetwork";

        /* renamed from: b */
        public static final int f2557b = 1;

        /* renamed from: c */
        public static final int f2558c = 2;

        /* renamed from: d */
        public static final int f2559d = 3;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.h$a$a, reason: collision with other inner class name */
        public static class C42009a implements InterfaceC2740h {

            /* renamed from: a */
            public IBinder f2560a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2560a;
            }

            public C42009a(IBinder iBinder) {
                this.f2560a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2740h
            /* renamed from: c */
            public InterfaceC2737e mo2710c(ParcelableRequest parcelableRequest, InterfaceC2739g interfaceC2739g) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2556a);
                    if (parcelableRequest != null) {
                        parcelObtain.writeInt(1);
                        parcelableRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (interfaceC2739g != null) {
                        iBinderAsBinder = interfaceC2739g.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.f2560a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    InterfaceC2737e interfaceC2737eM2707g = InterfaceC2737e.a.m2707g(parcelObtain2.readStrongBinder());
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return interfaceC2737eM2707g;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2740h
            /* renamed from: e */
            public InterfaceC2722a mo2711e(ParcelableRequest parcelableRequest) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2556a);
                    if (parcelableRequest != null) {
                        parcelObtain.writeInt(1);
                        parcelableRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f2560a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    InterfaceC2722a interfaceC2722aM2671r = InterfaceC2722a.a.m2671r(parcelObtain2.readStrongBinder());
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return interfaceC2722aM2671r;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2740h
            /* renamed from: p */
            public NetworkResponse mo2712p(ParcelableRequest parcelableRequest) throws RemoteException {
                NetworkResponse networkResponseCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2556a);
                    if (parcelableRequest != null) {
                        parcelObtain.writeInt(1);
                        parcelableRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f2560a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        networkResponseCreateFromParcel = NetworkResponse.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        networkResponseCreateFromParcel = null;
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return networkResponseCreateFromParcel;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC2740h m2713g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f2556a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2740h)) ? new C42009a(iBinder) : (InterfaceC2740h) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 == 1) {
                parcel.enforceInterface(f2556a);
                NetworkResponse networkResponseMo2712p = mo2712p(parcel.readInt() != 0 ? ParcelableRequest.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                if (networkResponseMo2712p != null) {
                    parcel2.writeInt(1);
                    networkResponseMo2712p.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i11 == 2) {
                parcel.enforceInterface(f2556a);
                InterfaceC2737e interfaceC2737eMo2710c = mo2710c(parcel.readInt() != 0 ? ParcelableRequest.CREATOR.createFromParcel(parcel) : null, InterfaceC2739g.a.m2709g(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeStrongBinder(interfaceC2737eMo2710c != null ? interfaceC2737eMo2710c.asBinder() : null);
                return true;
            }
            if (i11 != 3) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString(f2556a);
                return true;
            }
            parcel.enforceInterface(f2556a);
            InterfaceC2722a interfaceC2722aMo2711e = mo2711e(parcel.readInt() != 0 ? ParcelableRequest.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            parcel2.writeStrongBinder(interfaceC2722aMo2711e != null ? interfaceC2722aMo2711e.asBinder() : null);
            return true;
        }

        public a() {
            attachInterface(this, f2556a);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* renamed from: c */
    InterfaceC2737e mo2710c(ParcelableRequest parcelableRequest, InterfaceC2739g interfaceC2739g) throws RemoteException;

    /* renamed from: e */
    InterfaceC2722a mo2711e(ParcelableRequest parcelableRequest) throws RemoteException;

    /* renamed from: p */
    NetworkResponse mo2712p(ParcelableRequest parcelableRequest) throws RemoteException;
}

package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2526a;
import anetwork.channel.aidl.InterfaceC2541e;
import anetwork.channel.aidl.InterfaceC2543g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2544h extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.h$a */
    public static abstract class a extends Binder implements InterfaceC2544h {

        /* renamed from: a */
        public static final String f1826a = "anetwork.channel.aidl.RemoteNetwork";

        /* renamed from: b */
        public static final int f1827b = 1;

        /* renamed from: c */
        public static final int f1828c = 2;

        /* renamed from: d */
        public static final int f1829d = 3;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.h$a$a, reason: collision with other inner class name */
        public static class C2922a implements InterfaceC2544h {

            /* renamed from: a */
            public IBinder f1830a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1830a;
            }

            public C2922a(IBinder iBinder) {
                this.f1830a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2544h
            /* renamed from: c */
            public InterfaceC2541e mo1774c(ParcelableRequest parcelableRequest, InterfaceC2543g interfaceC2543g) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1826a);
                    if (parcelableRequest != null) {
                        parcelObtain.writeInt(1);
                        parcelableRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (interfaceC2543g != null) {
                        iBinderAsBinder = interfaceC2543g.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.f1830a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    InterfaceC2541e interfaceC2541eM1771g = InterfaceC2541e.a.m1771g(parcelObtain2.readStrongBinder());
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return interfaceC2541eM1771g;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2544h
            /* renamed from: e */
            public InterfaceC2526a mo1775e(ParcelableRequest parcelableRequest) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1826a);
                    if (parcelableRequest != null) {
                        parcelObtain.writeInt(1);
                        parcelableRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f1830a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    InterfaceC2526a interfaceC2526aM1735r = InterfaceC2526a.a.m1735r(parcelObtain2.readStrongBinder());
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return interfaceC2526aM1735r;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2544h
            /* renamed from: p */
            public NetworkResponse mo1776p(ParcelableRequest parcelableRequest) throws RemoteException {
                NetworkResponse networkResponseCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1826a);
                    if (parcelableRequest != null) {
                        parcelObtain.writeInt(1);
                        parcelableRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f1830a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        networkResponseCreateFromParcel = NetworkResponse.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        networkResponseCreateFromParcel = null;
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return networkResponseCreateFromParcel;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC2544h m1777g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f1826a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2544h)) ? new C2922a(iBinder) : (InterfaceC2544h) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1) {
                parcel.enforceInterface(f1826a);
                NetworkResponse networkResponseMo1776p = mo1776p(parcel.readInt() != 0 ? ParcelableRequest.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                if (networkResponseMo1776p != null) {
                    parcel2.writeInt(1);
                    networkResponseMo1776p.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i2 == 2) {
                parcel.enforceInterface(f1826a);
                InterfaceC2541e interfaceC2541eMo1774c = mo1774c(parcel.readInt() != 0 ? ParcelableRequest.CREATOR.createFromParcel(parcel) : null, InterfaceC2543g.a.m1773g(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeStrongBinder(interfaceC2541eMo1774c != null ? interfaceC2541eMo1774c.asBinder() : null);
                return true;
            }
            if (i2 != 3) {
                if (i2 != 1598968902) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                parcel2.writeString(f1826a);
                return true;
            }
            parcel.enforceInterface(f1826a);
            InterfaceC2526a interfaceC2526aMo1775e = mo1775e(parcel.readInt() != 0 ? ParcelableRequest.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            parcel2.writeStrongBinder(interfaceC2526aMo1775e != null ? interfaceC2526aMo1775e.asBinder() : null);
            return true;
        }

        public a() {
            attachInterface(this, f1826a);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* renamed from: c */
    InterfaceC2541e mo1774c(ParcelableRequest parcelableRequest, InterfaceC2543g interfaceC2543g) throws RemoteException;

    /* renamed from: e */
    InterfaceC2526a mo1775e(ParcelableRequest parcelableRequest) throws RemoteException;

    /* renamed from: p */
    NetworkResponse mo1776p(ParcelableRequest parcelableRequest) throws RemoteException;
}

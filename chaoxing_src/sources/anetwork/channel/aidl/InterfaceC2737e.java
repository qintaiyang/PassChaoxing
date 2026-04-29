package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2737e extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.e$a */
    public static abstract class a extends Binder implements InterfaceC2737e {

        /* renamed from: a */
        public static final String f2534a = "anetwork.channel.aidl.ParcelableFuture";

        /* renamed from: b */
        public static final int f2535b = 1;

        /* renamed from: c */
        public static final int f2536c = 2;

        /* renamed from: d */
        public static final int f2537d = 3;

        /* renamed from: e */
        public static final int f2538e = 4;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.e$a$a, reason: collision with other inner class name */
        public static class C42006a implements InterfaceC2737e {

            /* renamed from: a */
            public IBinder f2539a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2539a;
            }

            public C42006a(IBinder iBinder) {
                this.f2539a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2737e
            public boolean cancel(boolean z11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2534a);
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    boolean z12 = false;
                    this.f2539a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z12 = true;
                    }
                    return z12;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2737e
            public boolean isCancelled() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2534a);
                    boolean z11 = false;
                    this.f2539a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z11 = true;
                    }
                    return z11;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2737e
            public boolean isDone() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2534a);
                    boolean z11 = false;
                    this.f2539a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z11 = true;
                    }
                    return z11;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2737e
            /* renamed from: q */
            public NetworkResponse mo2678q(long j11) throws RemoteException {
                NetworkResponse networkResponseCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2534a);
                    parcelObtain.writeLong(j11);
                    this.f2539a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        networkResponseCreateFromParcel = NetworkResponse.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        networkResponseCreateFromParcel = null;
                    }
                    return networkResponseCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 == 1) {
                parcel.enforceInterface(f2534a);
                boolean zCancel = cancel(parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeInt(zCancel ? 1 : 0);
                return true;
            }
            if (i11 == 2) {
                parcel.enforceInterface(f2534a);
                boolean zIsCancelled = isCancelled();
                parcel2.writeNoException();
                parcel2.writeInt(zIsCancelled ? 1 : 0);
                return true;
            }
            if (i11 == 3) {
                parcel.enforceInterface(f2534a);
                boolean zIsDone = isDone();
                parcel2.writeNoException();
                parcel2.writeInt(zIsDone ? 1 : 0);
                return true;
            }
            if (i11 != 4) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString(f2534a);
                return true;
            }
            parcel.enforceInterface(f2534a);
            NetworkResponse networkResponseMo2678q = mo2678q(parcel.readLong());
            parcel2.writeNoException();
            if (networkResponseMo2678q != null) {
                parcel2.writeInt(1);
                networkResponseMo2678q.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }

        /* renamed from: g */
        public static InterfaceC2737e m2707g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f2534a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2737e)) ? new C42006a(iBinder) : (InterfaceC2737e) iInterfaceQueryLocalInterface;
        }

        public a() {
            attachInterface(this, f2534a);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    boolean cancel(boolean z11) throws RemoteException;

    boolean isCancelled() throws RemoteException;

    boolean isDone() throws RemoteException;

    /* renamed from: q */
    NetworkResponse mo2678q(long j11) throws RemoteException;
}

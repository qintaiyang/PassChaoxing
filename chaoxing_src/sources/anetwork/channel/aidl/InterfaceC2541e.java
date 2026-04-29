package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2541e extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.e$a */
    public static abstract class a extends Binder implements InterfaceC2541e {

        /* renamed from: a */
        public static final String f1804a = "anetwork.channel.aidl.ParcelableFuture";

        /* renamed from: b */
        public static final int f1805b = 1;

        /* renamed from: c */
        public static final int f1806c = 2;

        /* renamed from: d */
        public static final int f1807d = 3;

        /* renamed from: e */
        public static final int f1808e = 4;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.e$a$a, reason: collision with other inner class name */
        public static class C2919a implements InterfaceC2541e {

            /* renamed from: a */
            public IBinder f1809a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1809a;
            }

            public C2919a(IBinder iBinder) {
                this.f1809a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2541e
            public boolean cancel(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1804a);
                    parcelObtain.writeInt(z ? 1 : 0);
                    boolean z2 = false;
                    this.f1809a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z2 = true;
                    }
                    return z2;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2541e
            public boolean isCancelled() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1804a);
                    boolean z = false;
                    this.f1809a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2541e
            public boolean isDone() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1804a);
                    boolean z = false;
                    this.f1809a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2541e
            /* renamed from: q */
            public NetworkResponse mo1742q(long j2) throws RemoteException {
                NetworkResponse networkResponseCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1804a);
                    parcelObtain.writeLong(j2);
                    this.f1809a.transact(4, parcelObtain, parcelObtain2, 0);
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
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1) {
                parcel.enforceInterface(f1804a);
                boolean zCancel = cancel(parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeInt(zCancel ? 1 : 0);
                return true;
            }
            if (i2 == 2) {
                parcel.enforceInterface(f1804a);
                boolean zIsCancelled = isCancelled();
                parcel2.writeNoException();
                parcel2.writeInt(zIsCancelled ? 1 : 0);
                return true;
            }
            if (i2 == 3) {
                parcel.enforceInterface(f1804a);
                boolean zIsDone = isDone();
                parcel2.writeNoException();
                parcel2.writeInt(zIsDone ? 1 : 0);
                return true;
            }
            if (i2 != 4) {
                if (i2 != 1598968902) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                parcel2.writeString(f1804a);
                return true;
            }
            parcel.enforceInterface(f1804a);
            NetworkResponse networkResponseMo1742q = mo1742q(parcel.readLong());
            parcel2.writeNoException();
            if (networkResponseMo1742q != null) {
                parcel2.writeInt(1);
                networkResponseMo1742q.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }

        /* renamed from: g */
        public static InterfaceC2541e m1771g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f1804a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2541e)) ? new C2919a(iBinder) : (InterfaceC2541e) iInterfaceQueryLocalInterface;
        }

        public a() {
            attachInterface(this, f1804a);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    boolean cancel(boolean z) throws RemoteException;

    boolean isCancelled() throws RemoteException;

    boolean isDone() throws RemoteException;

    /* renamed from: q */
    NetworkResponse mo1742q(long j2) throws RemoteException;
}

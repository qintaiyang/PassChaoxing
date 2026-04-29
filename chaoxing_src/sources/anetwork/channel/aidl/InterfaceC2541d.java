package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2541d extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.d$a */
    public static abstract class a extends Binder implements InterfaceC2541d {

        /* renamed from: a */
        public static final String f1800a = "anetwork.channel.aidl.ParcelableBodyHandler";

        /* renamed from: b */
        public static final int f1801b = 1;

        /* renamed from: c */
        public static final int f1802c = 2;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.d$a$a, reason: collision with other inner class name */
        public static class C7942a implements InterfaceC2541d {

            /* renamed from: a */
            public IBinder f1803a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1803a;
            }

            public C7942a(IBinder iBinder) {
                this.f1803a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2541d
            public boolean isCompleted() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1800a);
                    boolean z9 = false;
                    this.f1803a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z9 = true;
                    }
                    return z9;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2541d
            public int read(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1800a);
                    parcelObtain.writeByteArray(bArr);
                    this.f1803a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i9 = parcelObtain2.readInt();
                    parcelObtain2.readByteArray(bArr);
                    return i9;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC2541d m1770g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f1800a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2541d)) ? new C7942a(iBinder) : (InterfaceC2541d) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 == 1) {
                parcel.enforceInterface(f1800a);
                byte[] bArrCreateByteArray = parcel.createByteArray();
                int i11 = read(bArrCreateByteArray);
                parcel2.writeNoException();
                parcel2.writeInt(i11);
                parcel2.writeByteArray(bArrCreateByteArray);
                return true;
            }
            if (i9 != 2) {
                if (i9 != 1598968902) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                parcel2.writeString(f1800a);
                return true;
            }
            parcel.enforceInterface(f1800a);
            boolean zIsCompleted = isCompleted();
            parcel2.writeNoException();
            parcel2.writeInt(zIsCompleted ? 1 : 0);
            return true;
        }

        public a() {
            attachInterface(this, f1800a);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    boolean isCompleted() throws RemoteException;

    int read(byte[] bArr) throws RemoteException;
}

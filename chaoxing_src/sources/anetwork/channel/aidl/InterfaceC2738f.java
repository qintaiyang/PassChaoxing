package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2738f extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.f$a */
    public static abstract class a extends Binder implements InterfaceC2738f {

        /* renamed from: a */
        public static final String f2540a = "anetwork.channel.aidl.ParcelableInputStream";

        /* renamed from: b */
        public static final int f2541b = 1;

        /* renamed from: c */
        public static final int f2542c = 2;

        /* renamed from: d */
        public static final int f2543d = 3;

        /* renamed from: e */
        public static final int f2544e = 4;

        /* renamed from: f */
        public static final int f2545f = 5;

        /* renamed from: g */
        public static final int f2546g = 6;

        /* renamed from: h */
        public static final int f2547h = 7;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.f$a$a, reason: collision with other inner class name */
        public static class C42007a implements InterfaceC2738f {

            /* renamed from: a */
            public IBinder f2548a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2548a;
            }

            public C42007a(IBinder iBinder) {
                this.f2548a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2738f
            public int available() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2540a);
                    this.f2548a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2738f
            public void close() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2540a);
                    this.f2548a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2738f
            /* renamed from: l */
            public int mo2680l(byte[] bArr, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2540a);
                    if (bArr == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(bArr.length);
                    }
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f2548a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i13 = parcelObtain2.readInt();
                    parcelObtain2.readByteArray(bArr);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i13;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2738f
            public int length() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2540a);
                    this.f2548a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2738f
            public int read(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2540a);
                    if (bArr == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(bArr.length);
                    }
                    this.f2548a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i11 = parcelObtain2.readInt();
                    parcelObtain2.readByteArray(bArr);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i11;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2738f
            public int readByte() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2540a);
                    this.f2548a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2738f
            public long skip(int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2540a);
                    parcelObtain.writeInt(i11);
                    this.f2548a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC2738f m2708g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f2540a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2738f)) ? new C42007a(iBinder) : (InterfaceC2738f) iInterfaceQueryLocalInterface;
        }

        public a() {
            attachInterface(this, f2540a);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 != 1598968902) {
                byte[] bArr = null;
                switch (i11) {
                    case 1:
                        parcel.enforceInterface(f2540a);
                        int iAvailable = available();
                        parcel2.writeNoException();
                        parcel2.writeInt(iAvailable);
                        return true;
                    case 2:
                        parcel.enforceInterface(f2540a);
                        close();
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(f2540a);
                        int i13 = readByte();
                        parcel2.writeNoException();
                        parcel2.writeInt(i13);
                        return true;
                    case 4:
                        parcel.enforceInterface(f2540a);
                        int i14 = parcel.readInt();
                        if (i14 >= 0) {
                            bArr = new byte[i14];
                        }
                        int iMo2680l = mo2680l(bArr, parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(iMo2680l);
                        parcel2.writeByteArray(bArr);
                        return true;
                    case 5:
                        parcel.enforceInterface(f2540a);
                        int i15 = parcel.readInt();
                        if (i15 >= 0) {
                            bArr = new byte[i15];
                        }
                        int i16 = read(bArr);
                        parcel2.writeNoException();
                        parcel2.writeInt(i16);
                        parcel2.writeByteArray(bArr);
                        return true;
                    case 6:
                        parcel.enforceInterface(f2540a);
                        long jSkip = skip(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeLong(jSkip);
                        return true;
                    case 7:
                        parcel.enforceInterface(f2540a);
                        int length = length();
                        parcel2.writeNoException();
                        parcel2.writeInt(length);
                        return true;
                    default:
                        return super.onTransact(i11, parcel, parcel2, i12);
                }
            }
            parcel2.writeString(f2540a);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    int available() throws RemoteException;

    void close() throws RemoteException;

    /* renamed from: l */
    int mo2680l(byte[] bArr, int i11, int i12) throws RemoteException;

    int length() throws RemoteException;

    int read(byte[] bArr) throws RemoteException;

    int readByte() throws RemoteException;

    long skip(int i11) throws RemoteException;
}

package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2542f extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.f$a */
    public static abstract class a extends Binder implements InterfaceC2542f {

        /* renamed from: a */
        public static final String f1810a = "anetwork.channel.aidl.ParcelableInputStream";

        /* renamed from: b */
        public static final int f1811b = 1;

        /* renamed from: c */
        public static final int f1812c = 2;

        /* renamed from: d */
        public static final int f1813d = 3;

        /* renamed from: e */
        public static final int f1814e = 4;

        /* renamed from: f */
        public static final int f1815f = 5;

        /* renamed from: g */
        public static final int f1816g = 6;

        /* renamed from: h */
        public static final int f1817h = 7;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.f$a$a, reason: collision with other inner class name */
        public static class C2920a implements InterfaceC2542f {

            /* renamed from: a */
            public IBinder f1818a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1818a;
            }

            public C2920a(IBinder iBinder) {
                this.f1818a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2542f
            public int available() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1810a);
                    this.f1818a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2542f
            public void close() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1810a);
                    this.f1818a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2542f
            /* renamed from: l */
            public int mo1744l(byte[] bArr, int i2, int i3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1810a);
                    if (bArr == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(bArr.length);
                    }
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    this.f1818a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i4 = parcelObtain2.readInt();
                    parcelObtain2.readByteArray(bArr);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i4;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2542f
            public int length() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1810a);
                    this.f1818a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2542f
            public int read(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1810a);
                    if (bArr == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(bArr.length);
                    }
                    this.f1818a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    int i2 = parcelObtain2.readInt();
                    parcelObtain2.readByteArray(bArr);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i2;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2542f
            public int readByte() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1810a);
                    this.f1818a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2542f
            public long skip(int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1810a);
                    parcelObtain.writeInt(i2);
                    this.f1818a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC2542f m1772g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f1810a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2542f)) ? new C2920a(iBinder) : (InterfaceC2542f) iInterfaceQueryLocalInterface;
        }

        public a() {
            attachInterface(this, f1810a);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 != 1598968902) {
                byte[] bArr = null;
                switch (i2) {
                    case 1:
                        parcel.enforceInterface(f1810a);
                        int iAvailable = available();
                        parcel2.writeNoException();
                        parcel2.writeInt(iAvailable);
                        return true;
                    case 2:
                        parcel.enforceInterface(f1810a);
                        close();
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(f1810a);
                        int i4 = readByte();
                        parcel2.writeNoException();
                        parcel2.writeInt(i4);
                        return true;
                    case 4:
                        parcel.enforceInterface(f1810a);
                        int i5 = parcel.readInt();
                        if (i5 >= 0) {
                            bArr = new byte[i5];
                        }
                        int iMo1744l = mo1744l(bArr, parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(iMo1744l);
                        parcel2.writeByteArray(bArr);
                        return true;
                    case 5:
                        parcel.enforceInterface(f1810a);
                        int i6 = parcel.readInt();
                        if (i6 >= 0) {
                            bArr = new byte[i6];
                        }
                        int i7 = read(bArr);
                        parcel2.writeNoException();
                        parcel2.writeInt(i7);
                        parcel2.writeByteArray(bArr);
                        return true;
                    case 6:
                        parcel.enforceInterface(f1810a);
                        long jSkip = skip(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeLong(jSkip);
                        return true;
                    case 7:
                        parcel.enforceInterface(f1810a);
                        int length = length();
                        parcel2.writeNoException();
                        parcel2.writeInt(length);
                        return true;
                    default:
                        return super.onTransact(i2, parcel, parcel2, i3);
                }
            }
            parcel2.writeString(f1810a);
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
    int mo1744l(byte[] bArr, int i2, int i3) throws RemoteException;

    int length() throws RemoteException;

    int read(byte[] bArr) throws RemoteException;

    int readByte() throws RemoteException;

    long skip(int i2) throws RemoteException;
}

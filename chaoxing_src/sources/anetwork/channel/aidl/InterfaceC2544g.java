package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2543f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2544g extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.g$a */
    public static abstract class a extends Binder implements InterfaceC2544g {

        /* renamed from: a */
        public static final String f1819a = "anetwork.channel.aidl.ParcelableNetworkListener";

        /* renamed from: b */
        public static final int f1820b = 1;

        /* renamed from: c */
        public static final int f1821c = 2;

        /* renamed from: d */
        public static final int f1822d = 3;

        /* renamed from: e */
        public static final int f1823e = 4;

        /* renamed from: f */
        public static final int f1824f = 5;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.g$a$a, reason: collision with other inner class name */
        public static class C7945a implements InterfaceC2544g {

            /* renamed from: a */
            public IBinder f1825a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1825a;
            }

            public C7945a(IBinder iBinder) {
                this.f1825a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2544g
            /* renamed from: A */
            public byte mo1749A() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1819a);
                    this.f1825a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readByte();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2544g
            /* renamed from: b */
            public void mo1750b(InterfaceC2543f interfaceC2543f) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1819a);
                    if (interfaceC2543f != null) {
                        iBinderAsBinder = interfaceC2543f.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.f1825a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2544g
            /* renamed from: d */
            public boolean mo1751d(int i9, ParcelableHeader parcelableHeader) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1819a);
                    parcelObtain.writeInt(i9);
                    boolean z9 = true;
                    if (parcelableHeader != null) {
                        parcelObtain.writeInt(1);
                        parcelableHeader.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f1825a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() == 0) {
                        z9 = false;
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z9;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2544g
            /* renamed from: h */
            public void mo1752h(DefaultProgressEvent defaultProgressEvent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1819a);
                    if (defaultProgressEvent != null) {
                        parcelObtain.writeInt(1);
                        defaultProgressEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f1825a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2544g
            /* renamed from: m */
            public void mo1753m(DefaultFinishEvent defaultFinishEvent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1819a);
                    if (defaultFinishEvent != null) {
                        parcelObtain.writeInt(1);
                        defaultFinishEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f1825a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 == 1) {
                parcel.enforceInterface(f1819a);
                mo1752h(parcel.readInt() != 0 ? DefaultProgressEvent.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i9 == 2) {
                parcel.enforceInterface(f1819a);
                mo1753m(parcel.readInt() != 0 ? DefaultFinishEvent.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i9 == 3) {
                parcel.enforceInterface(f1819a);
                boolean zMo1751d = mo1751d(parcel.readInt(), parcel.readInt() != 0 ? ParcelableHeader.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zMo1751d ? 1 : 0);
                return true;
            }
            if (i9 == 4) {
                parcel.enforceInterface(f1819a);
                mo1750b(InterfaceC2543f.a.m1772g(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i9 != 5) {
                if (i9 != 1598968902) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                parcel2.writeString(f1819a);
                return true;
            }
            parcel.enforceInterface(f1819a);
            byte bMo1749A = mo1749A();
            parcel2.writeNoException();
            parcel2.writeByte(bMo1749A);
            return true;
        }

        /* renamed from: g */
        public static InterfaceC2544g m1773g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f1819a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2544g)) ? new C7945a(iBinder) : (InterfaceC2544g) iInterfaceQueryLocalInterface;
        }

        public a() {
            attachInterface(this, f1819a);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* renamed from: A */
    byte mo1749A() throws RemoteException;

    /* renamed from: b */
    void mo1750b(InterfaceC2543f interfaceC2543f) throws RemoteException;

    /* renamed from: d */
    boolean mo1751d(int i9, ParcelableHeader parcelableHeader) throws RemoteException;

    /* renamed from: h */
    void mo1752h(DefaultProgressEvent defaultProgressEvent) throws RemoteException;

    /* renamed from: m */
    void mo1753m(DefaultFinishEvent defaultFinishEvent) throws RemoteException;
}

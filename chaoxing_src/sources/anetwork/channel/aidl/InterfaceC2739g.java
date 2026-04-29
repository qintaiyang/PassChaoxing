package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2738f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2739g extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.g$a */
    public static abstract class a extends Binder implements InterfaceC2739g {

        /* renamed from: a */
        public static final String f2549a = "anetwork.channel.aidl.ParcelableNetworkListener";

        /* renamed from: b */
        public static final int f2550b = 1;

        /* renamed from: c */
        public static final int f2551c = 2;

        /* renamed from: d */
        public static final int f2552d = 3;

        /* renamed from: e */
        public static final int f2553e = 4;

        /* renamed from: f */
        public static final int f2554f = 5;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.g$a$a, reason: collision with other inner class name */
        public static class C42008a implements InterfaceC2739g {

            /* renamed from: a */
            public IBinder f2555a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2555a;
            }

            public C42008a(IBinder iBinder) {
                this.f2555a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2739g
            /* renamed from: A */
            public byte mo2685A() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2549a);
                    this.f2555a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readByte();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2739g
            /* renamed from: b */
            public void mo2686b(InterfaceC2738f interfaceC2738f) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2549a);
                    if (interfaceC2738f != null) {
                        iBinderAsBinder = interfaceC2738f.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.f2555a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2739g
            /* renamed from: d */
            public boolean mo2687d(int i11, ParcelableHeader parcelableHeader) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2549a);
                    parcelObtain.writeInt(i11);
                    boolean z11 = true;
                    if (parcelableHeader != null) {
                        parcelObtain.writeInt(1);
                        parcelableHeader.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f2555a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() == 0) {
                        z11 = false;
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z11;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2739g
            /* renamed from: h */
            public void mo2688h(DefaultProgressEvent defaultProgressEvent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2549a);
                    if (defaultProgressEvent != null) {
                        parcelObtain.writeInt(1);
                        defaultProgressEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f2555a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // anetwork.channel.aidl.InterfaceC2739g
            /* renamed from: m */
            public void mo2689m(DefaultFinishEvent defaultFinishEvent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2549a);
                    if (defaultFinishEvent != null) {
                        parcelObtain.writeInt(1);
                        defaultFinishEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f2555a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 == 1) {
                parcel.enforceInterface(f2549a);
                mo2688h(parcel.readInt() != 0 ? DefaultProgressEvent.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 2) {
                parcel.enforceInterface(f2549a);
                mo2689m(parcel.readInt() != 0 ? DefaultFinishEvent.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 3) {
                parcel.enforceInterface(f2549a);
                boolean zMo2687d = mo2687d(parcel.readInt(), parcel.readInt() != 0 ? ParcelableHeader.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zMo2687d ? 1 : 0);
                return true;
            }
            if (i11 == 4) {
                parcel.enforceInterface(f2549a);
                mo2686b(InterfaceC2738f.a.m2708g(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i11 != 5) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString(f2549a);
                return true;
            }
            parcel.enforceInterface(f2549a);
            byte bMo2685A = mo2685A();
            parcel2.writeNoException();
            parcel2.writeByte(bMo2685A);
            return true;
        }

        /* renamed from: g */
        public static InterfaceC2739g m2709g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f2549a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2739g)) ? new C42008a(iBinder) : (InterfaceC2739g) iInterfaceQueryLocalInterface;
        }

        public a() {
            attachInterface(this, f2549a);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* renamed from: A */
    byte mo2685A() throws RemoteException;

    /* renamed from: b */
    void mo2686b(InterfaceC2738f interfaceC2738f) throws RemoteException;

    /* renamed from: d */
    boolean mo2687d(int i11, ParcelableHeader parcelableHeader) throws RemoteException;

    /* renamed from: h */
    void mo2688h(DefaultProgressEvent defaultProgressEvent) throws RemoteException;

    /* renamed from: m */
    void mo2689m(DefaultFinishEvent defaultFinishEvent) throws RemoteException;
}

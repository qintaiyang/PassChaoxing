package org.repackage.com.zui.deviceidservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface IDeviceidInterface extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Stub extends Binder implements IDeviceidInterface {

        /* renamed from: a */
        static final int f141484a = 1;

        /* renamed from: b */
        static final int f141485b = 2;

        /* renamed from: c */
        static final int f141486c = 3;

        /* renamed from: d */
        static final int f141487d = 4;

        /* renamed from: e */
        static final int f141488e = 5;

        /* renamed from: f */
        static final int f141489f = 6;

        /* renamed from: g */
        private static final String f141490g = "org.repackage.com.zui.deviceidservice.IDeviceidInterface";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Proxy implements IDeviceidInterface {

            /* renamed from: a */
            private IBinder f141491a;

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: a */
            public String mo158298a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f141490g);
                    this.f141491a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: b */
            public String mo158300b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f141490g);
                    this.f141491a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: c */
            public boolean mo158302c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f141490g);
                    this.f141491a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f141491a;
            }

            /* renamed from: d */
            public String m158305d() {
                return Stub.f141490g;
            }

            public Proxy(IBinder iBinder) {
                this.f141491a = iBinder;
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: a */
            public String mo158299a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f141490g);
                    parcelObtain.writeString(str);
                    this.f141491a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: b */
            public String mo158301b(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f141490g);
                    parcelObtain.writeString(str);
                    this.f141491a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* renamed from: c */
            public boolean mo158303c(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f141490g);
                    parcelObtain.writeString(str);
                    this.f141491a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static IDeviceidInterface m158304a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f141490g);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDeviceidInterface)) ? new Proxy(iBinder) : (IDeviceidInterface) iInterfaceQueryLocalInterface;
        }

        public Stub() {
            attachInterface(this, f141490g);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 != 1598968902) {
                switch (i11) {
                    case 1:
                        parcel.enforceInterface(f141490g);
                        String strMo158298a = mo158298a();
                        parcel2.writeNoException();
                        parcel2.writeString(strMo158298a);
                        return true;
                    case 2:
                        parcel.enforceInterface(f141490g);
                        String strMo158300b = mo158300b();
                        parcel2.writeNoException();
                        parcel2.writeString(strMo158300b);
                        return true;
                    case 3:
                        parcel.enforceInterface(f141490g);
                        boolean zMo158302c = mo158302c();
                        parcel2.writeNoException();
                        parcel2.writeInt(zMo158302c ? 1 : 0);
                        return true;
                    case 4:
                        parcel.enforceInterface(f141490g);
                        String strMo158299a = mo158299a(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo158299a);
                        return true;
                    case 5:
                        parcel.enforceInterface(f141490g);
                        String strMo158301b = mo158301b(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo158301b);
                        return true;
                    case 6:
                        parcel.enforceInterface(f141490g);
                        boolean zMo158303c = mo158303c(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(zMo158303c ? 1 : 0);
                        return true;
                    default:
                        return super.onTransact(i11, parcel, parcel2, i12);
                }
            }
            parcel2.writeString(f141490g);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* renamed from: a */
    String mo158298a() throws RemoteException;

    /* renamed from: a */
    String mo158299a(String str) throws RemoteException;

    /* renamed from: b */
    String mo158300b() throws RemoteException;

    /* renamed from: b */
    String mo158301b(String str) throws RemoteException;

    /* renamed from: c */
    boolean mo158302c() throws RemoteException;

    /* renamed from: c */
    boolean mo158303c(String str) throws RemoteException;
}

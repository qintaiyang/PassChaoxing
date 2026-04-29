package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC30811d extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.d$a */
    public static class a implements InterfaceC30811d {
        @Override // com.umeng.analytics.pro.InterfaceC30811d
        /* renamed from: a */
        public String mo125562a() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30811d
        /* renamed from: b */
        public String mo125564b(String str) throws RemoteException {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30811d
        /* renamed from: a */
        public String mo125563a(String str) throws RemoteException {
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.d$b */
    public static abstract class b extends Binder implements InterfaceC30811d {

        /* renamed from: a */
        static final int f118217a = 1;

        /* renamed from: b */
        static final int f118218b = 2;

        /* renamed from: c */
        static final int f118219c = 3;

        /* renamed from: d */
        private static final String f118220d = "com.samsung.android.deviceidservice.IDeviceIdService";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.umeng.analytics.pro.d$b$a */
        public static class a implements InterfaceC30811d {

            /* renamed from: a */
            public static InterfaceC30811d f118221a;

            /* renamed from: b */
            private IBinder f118222b;

            @Override // com.umeng.analytics.pro.InterfaceC30811d
            /* renamed from: a */
            public String mo125562a() throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f118220d);
                    if (this.f118222b.transact(1, parcelObtain, parcelObtain2, 0) || b.m125567b() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.m125567b().mo125562a();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            /* renamed from: b */
            public String m125568b() {
                return b.f118220d;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f118222b;
            }

            @Override // com.umeng.analytics.pro.InterfaceC30811d
            /* renamed from: b */
            public String mo125564b(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f118220d);
                    parcelObtain.writeString(str);
                    if (this.f118222b.transact(3, parcelObtain, parcelObtain2, 0) || b.m125567b() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.m125567b().mo125564b(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public a(IBinder iBinder) {
                this.f118222b = iBinder;
            }

            @Override // com.umeng.analytics.pro.InterfaceC30811d
            /* renamed from: a */
            public String mo125563a(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f118220d);
                    parcelObtain.writeString(str);
                    if (!this.f118222b.transact(2, parcelObtain, parcelObtain2, 0) && b.m125567b() != null) {
                        string = b.m125567b().mo125563a(str);
                    } else {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static InterfaceC30811d m125565a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f118220d);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC30811d)) ? new a(iBinder) : (InterfaceC30811d) iInterfaceQueryLocalInterface;
        }

        /* renamed from: b */
        public static InterfaceC30811d m125567b() {
            return a.f118221a;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 == 1) {
                parcel.enforceInterface(f118220d);
                String strMo125562a = mo125562a();
                parcel2.writeNoException();
                parcel2.writeString(strMo125562a);
                return true;
            }
            if (i11 == 2) {
                parcel.enforceInterface(f118220d);
                String strMo125563a = mo125563a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMo125563a);
                return true;
            }
            if (i11 != 3) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString(f118220d);
                return true;
            }
            parcel.enforceInterface(f118220d);
            String strMo125564b = mo125564b(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo125564b);
            return true;
        }

        public b() {
            attachInterface(this, f118220d);
        }

        /* renamed from: a */
        public static boolean m125566a(InterfaceC30811d interfaceC30811d) {
            if (a.f118221a != null || interfaceC30811d == null) {
                return false;
            }
            a.f118221a = interfaceC30811d;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* renamed from: a */
    String mo125562a() throws RemoteException;

    /* renamed from: a */
    String mo125563a(String str) throws RemoteException;

    /* renamed from: b */
    String mo125564b(String str) throws RemoteException;
}

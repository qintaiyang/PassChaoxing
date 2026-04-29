package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC30730a extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.a$a */
    public static class a implements InterfaceC30730a {
        @Override // com.umeng.analytics.pro.InterfaceC30730a
        /* renamed from: a */
        public String mo125077a(String str) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30730a
        /* renamed from: b */
        public String mo125079b() throws RemoteException {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30730a
        /* renamed from: c */
        public String mo125081c(String str) throws RemoteException {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30730a
        /* renamed from: d */
        public String mo125082d(String str) throws RemoteException {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30730a
        /* renamed from: e */
        public String mo125083e(String str) throws RemoteException {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30730a
        /* renamed from: a */
        public boolean mo125078a() throws RemoteException {
            return false;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30730a
        /* renamed from: b */
        public String mo125080b(String str) throws RemoteException {
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.a$b */
    public static abstract class b extends Binder implements InterfaceC30730a {

        /* renamed from: a */
        static final int f117702a = 1;

        /* renamed from: b */
        static final int f117703b = 2;

        /* renamed from: c */
        static final int f117704c = 3;

        /* renamed from: d */
        static final int f117705d = 4;

        /* renamed from: e */
        static final int f117706e = 5;

        /* renamed from: f */
        static final int f117707f = 6;

        /* renamed from: g */
        static final int f117708g = 7;

        /* renamed from: h */
        private static final String f117709h = "com.coolpad.deviceidsupport.IDeviceIdManager";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.umeng.analytics.pro.a$b$a */
        public static class a implements InterfaceC30730a {

            /* renamed from: a */
            public static InterfaceC30730a f117710a;

            /* renamed from: b */
            private IBinder f117711b;

            @Override // com.umeng.analytics.pro.InterfaceC30730a
            /* renamed from: a */
            public String mo125077a(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f117709h);
                    parcelObtain.writeString(str);
                    if (this.f117711b.transact(1, parcelObtain, parcelObtain2, 0) || b.m125086c() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.m125086c().mo125077a(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.InterfaceC30730a
            /* renamed from: b */
            public String mo125080b(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f117709h);
                    parcelObtain.writeString(str);
                    if (this.f117711b.transact(2, parcelObtain, parcelObtain2, 0) || b.m125086c() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.m125086c().mo125080b(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            /* renamed from: c */
            public String m125087c() {
                return b.f117709h;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f117711b;
            }

            @Override // com.umeng.analytics.pro.InterfaceC30730a
            /* renamed from: c */
            public String mo125081c(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f117709h);
                    parcelObtain.writeString(str);
                    if (this.f117711b.transact(3, parcelObtain, parcelObtain2, 0) || b.m125086c() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.m125086c().mo125081c(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public a(IBinder iBinder) {
                this.f117711b = iBinder;
            }

            @Override // com.umeng.analytics.pro.InterfaceC30730a
            /* renamed from: d */
            public String mo125082d(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f117709h);
                    parcelObtain.writeString(str);
                    if (!this.f117711b.transact(4, parcelObtain, parcelObtain2, 0) && b.m125086c() != null) {
                        string = b.m125086c().mo125082d(str);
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

            @Override // com.umeng.analytics.pro.InterfaceC30730a
            /* renamed from: e */
            public String mo125083e(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f117709h);
                    parcelObtain.writeString(str);
                    if (!this.f117711b.transact(5, parcelObtain, parcelObtain2, 0) && b.m125086c() != null) {
                        string = b.m125086c().mo125083e(str);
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

            @Override // com.umeng.analytics.pro.InterfaceC30730a
            /* renamed from: a */
            public boolean mo125078a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f117709h);
                    if (!this.f117711b.transact(6, parcelObtain, parcelObtain2, 0) && b.m125086c() != null) {
                        return b.m125086c().mo125078a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.InterfaceC30730a
            /* renamed from: b */
            public String mo125079b() throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f117709h);
                    if (!this.f117711b.transact(7, parcelObtain, parcelObtain2, 0) && b.m125086c() != null) {
                        string = b.m125086c().mo125079b();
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
        public static InterfaceC30730a m125084a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f117709h);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC30730a)) ? new a(iBinder) : (InterfaceC30730a) iInterfaceQueryLocalInterface;
        }

        /* renamed from: c */
        public static InterfaceC30730a m125086c() {
            return a.f117710a;
        }

        public b() {
            attachInterface(this, f117709h);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 != 1598968902) {
                switch (i11) {
                    case 1:
                        parcel.enforceInterface(f117709h);
                        String strMo125077a = mo125077a(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo125077a);
                        return true;
                    case 2:
                        parcel.enforceInterface(f117709h);
                        String strMo125080b = mo125080b(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo125080b);
                        return true;
                    case 3:
                        parcel.enforceInterface(f117709h);
                        String strMo125081c = mo125081c(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo125081c);
                        return true;
                    case 4:
                        parcel.enforceInterface(f117709h);
                        String strMo125082d = mo125082d(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo125082d);
                        return true;
                    case 5:
                        parcel.enforceInterface(f117709h);
                        String strMo125083e = mo125083e(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strMo125083e);
                        return true;
                    case 6:
                        parcel.enforceInterface(f117709h);
                        boolean zMo125078a = mo125078a();
                        parcel2.writeNoException();
                        parcel2.writeInt(zMo125078a ? 1 : 0);
                        return true;
                    case 7:
                        parcel.enforceInterface(f117709h);
                        String strMo125079b = mo125079b();
                        parcel2.writeNoException();
                        parcel2.writeString(strMo125079b);
                        return true;
                    default:
                        return super.onTransact(i11, parcel, parcel2, i12);
                }
            }
            parcel2.writeString(f117709h);
            return true;
        }

        /* renamed from: a */
        public static boolean m125085a(InterfaceC30730a interfaceC30730a) {
            if (a.f117710a != null || interfaceC30730a == null) {
                return false;
            }
            a.f117710a = interfaceC30730a;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* renamed from: a */
    String mo125077a(String str) throws RemoteException;

    /* renamed from: a */
    boolean mo125078a() throws RemoteException;

    /* renamed from: b */
    String mo125079b() throws RemoteException;

    /* renamed from: b */
    String mo125080b(String str) throws RemoteException;

    /* renamed from: c */
    String mo125081c(String str) throws RemoteException;

    /* renamed from: d */
    String mo125082d(String str) throws RemoteException;

    /* renamed from: e */
    String mo125083e(String str) throws RemoteException;
}

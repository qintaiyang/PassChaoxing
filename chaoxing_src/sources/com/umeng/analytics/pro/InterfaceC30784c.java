package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.umeng.analytics.pro.InterfaceC30757b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC30784c extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.c$a */
    public static class a implements InterfaceC30784c {
        @Override // com.umeng.analytics.pro.InterfaceC30784c
        /* renamed from: a */
        public void mo125390a(int i11, long j11, boolean z11, float f11, double d11, String str) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30784c
        /* renamed from: a */
        public void mo125391a(InterfaceC30757b interfaceC30757b) throws RemoteException {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30784c
        /* renamed from: b */
        public void mo125392b(InterfaceC30757b interfaceC30757b) throws RemoteException {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.c$b */
    public static abstract class b extends Binder implements InterfaceC30784c {

        /* renamed from: a */
        static final int f118139a = 1;

        /* renamed from: b */
        static final int f118140b = 2;

        /* renamed from: c */
        static final int f118141c = 3;

        /* renamed from: d */
        private static final String f118142d = "com.hihonor.cloudservice.oaid.IOAIDService";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.umeng.analytics.pro.c$b$a */
        public static class a implements InterfaceC30784c {

            /* renamed from: a */
            public static InterfaceC30784c f118143a;

            /* renamed from: b */
            private IBinder f118144b;

            /* renamed from: a */
            public String m125396a() {
                return b.f118142d;
            }

            @Override // com.umeng.analytics.pro.InterfaceC30784c
            /* renamed from: a */
            public void mo125390a(int i11, long j11, boolean z11, float f11, double d11, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f118142d);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeLong(j11);
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    parcelObtain.writeFloat(f11);
                    parcelObtain.writeDouble(d11);
                    parcelObtain.writeString(str);
                    if (this.f118144b.transact(1, parcelObtain, parcelObtain2, 0) || b.m125393a() == null) {
                        parcelObtain2.readException();
                    } else {
                        b.m125393a().mo125390a(i11, j11, z11, f11, d11, str);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f118144b;
            }

            public a(IBinder iBinder) {
                this.f118144b = iBinder;
            }

            @Override // com.umeng.analytics.pro.InterfaceC30784c
            /* renamed from: b */
            public void mo125392b(InterfaceC30757b interfaceC30757b) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f118142d);
                    if (interfaceC30757b != null) {
                        iBinderAsBinder = interfaceC30757b.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    if (!this.f118144b.transact(3, parcelObtain, parcelObtain2, 0) && b.m125393a() != null) {
                        b.m125393a().mo125392b(interfaceC30757b);
                    } else {
                        parcelObtain2.readException();
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.umeng.analytics.pro.InterfaceC30784c
            /* renamed from: a */
            public void mo125391a(InterfaceC30757b interfaceC30757b) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f118142d);
                    parcelObtain.writeStrongBinder(interfaceC30757b != null ? interfaceC30757b.asBinder() : null);
                    if (!this.f118144b.transact(2, parcelObtain, parcelObtain2, 0) && b.m125393a() != null) {
                        b.m125393a().mo125391a(interfaceC30757b);
                    } else {
                        parcelObtain2.readException();
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        /* renamed from: a */
        public static InterfaceC30784c m125394a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f118142d);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC30784c)) ? new a(iBinder) : (InterfaceC30784c) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 == 1) {
                parcel.enforceInterface(f118142d);
                mo125390a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 2) {
                parcel.enforceInterface(f118142d);
                mo125391a(InterfaceC30757b.b.m125213a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i11 != 3) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString(f118142d);
                return true;
            }
            parcel.enforceInterface(f118142d);
            mo125392b(InterfaceC30757b.b.m125213a(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        public b() {
            attachInterface(this, f118142d);
        }

        /* renamed from: a */
        public static boolean m125395a(InterfaceC30784c interfaceC30784c) {
            if (a.f118143a != null || interfaceC30784c == null) {
                return false;
            }
            a.f118143a = interfaceC30784c;
            return true;
        }

        /* renamed from: a */
        public static InterfaceC30784c m125393a() {
            return a.f118143a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* renamed from: a */
    void mo125390a(int i11, long j11, boolean z11, float f11, double d11, String str) throws RemoteException;

    /* renamed from: a */
    void mo125391a(InterfaceC30757b interfaceC30757b) throws RemoteException;

    /* renamed from: b */
    void mo125392b(InterfaceC30757b interfaceC30757b) throws RemoteException;
}

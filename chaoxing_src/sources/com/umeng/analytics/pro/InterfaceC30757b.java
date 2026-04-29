package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC30757b extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.b$a */
    public static class a implements InterfaceC30757b {
        @Override // com.umeng.analytics.pro.InterfaceC30757b
        /* renamed from: a */
        public void mo125210a(int i11, long j11, boolean z11, float f11, double d11, String str) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC30757b
        /* renamed from: a */
        public void mo125211a(int i11, Bundle bundle) throws RemoteException {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.b$b */
    public static abstract class b extends Binder implements InterfaceC30757b {

        /* renamed from: a */
        static final int f117831a = 1;

        /* renamed from: b */
        static final int f117832b = 2;

        /* renamed from: c */
        private static final String f117833c = "com.hihonor.cloudservice.oaid.IOAIDCallBack";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.umeng.analytics.pro.b$b$a */
        public static class a implements InterfaceC30757b {

            /* renamed from: a */
            public static InterfaceC30757b f117834a;

            /* renamed from: b */
            private IBinder f117835b;

            /* renamed from: a */
            public String m125215a() {
                return b.f117833c;
            }

            @Override // com.umeng.analytics.pro.InterfaceC30757b
            /* renamed from: a */
            public void mo125210a(int i11, long j11, boolean z11, float f11, double d11, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f117833c);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeLong(j11);
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    parcelObtain.writeFloat(f11);
                    parcelObtain.writeDouble(d11);
                    parcelObtain.writeString(str);
                    if (this.f117835b.transact(1, parcelObtain, parcelObtain2, 0) || b.m125212a() == null) {
                        parcelObtain2.readException();
                    } else {
                        b.m125212a().mo125210a(i11, j11, z11, f11, d11, str);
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
                return this.f117835b;
            }

            public a(IBinder iBinder) {
                this.f117835b = iBinder;
            }

            @Override // com.umeng.analytics.pro.InterfaceC30757b
            /* renamed from: a */
            public void mo125211a(int i11, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f117833c);
                    parcelObtain.writeInt(i11);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f117835b.transact(2, parcelObtain, parcelObtain2, 0) && b.m125212a() != null) {
                        b.m125212a().mo125211a(i11, bundle);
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
        public static InterfaceC30757b m125213a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f117833c);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC30757b)) ? new a(iBinder) : (InterfaceC30757b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 == 1) {
                parcel.enforceInterface(f117833c);
                mo125210a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i11 != 2) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString(f117833c);
                return true;
            }
            parcel.enforceInterface(f117833c);
            mo125211a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        public b() {
            attachInterface(this, f117833c);
        }

        /* renamed from: a */
        public static boolean m125214a(InterfaceC30757b interfaceC30757b) {
            if (a.f117834a != null || interfaceC30757b == null) {
                return false;
            }
            a.f117834a = interfaceC30757b;
            return true;
        }

        /* renamed from: a */
        public static InterfaceC30757b m125212a() {
            return a.f117834a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* renamed from: a */
    void mo125210a(int i11, long j11, boolean z11, float f11, double d11, String str) throws RemoteException;

    /* renamed from: a */
    void mo125211a(int i11, Bundle bundle) throws RemoteException;
}

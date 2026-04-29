package com.baidu.mapframework.open.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapframework.open.aidl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC4963a extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapframework.open.aidl.a$a */
    public static abstract class a extends Binder implements InterfaceC4963a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapframework.open.aidl.a$a$a, reason: collision with other inner class name */
        public static class C42045a implements InterfaceC4963a {

            /* renamed from: a */
            public static InterfaceC4963a f13831a;

            /* renamed from: b */
            private IBinder f13832b;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f13832b;
            }

            public C42045a(IBinder iBinder) {
                this.f13832b = iBinder;
            }

            @Override // com.baidu.mapframework.open.aidl.InterfaceC4963a
            /* renamed from: a */
            public void mo14780a(InterfaceC4964b interfaceC4964b) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.baidu.mapframework.open.aidl.IMapOpenService");
                    if (interfaceC4964b != null) {
                        iBinderAsBinder = interfaceC4964b.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    if (!this.f13832b.transact(1, parcelObtain, parcelObtain2, 0) && a.m14781a() != null) {
                        a.m14781a().mo14780a(interfaceC4964b);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        /* renamed from: a */
        public static InterfaceC4963a m14781a() {
            return C42045a.f13831a;
        }

        /* renamed from: b */
        public static InterfaceC4963a m14782b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.baidu.mapframework.open.aidl.IMapOpenService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4963a)) ? new C42045a(iBinder) : (InterfaceC4963a) iInterfaceQueryLocalInterface;
        }
    }

    /* renamed from: a */
    void mo14780a(InterfaceC4964b interfaceC4964b) throws RemoteException;
}

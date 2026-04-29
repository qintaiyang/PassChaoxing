package com.baidu.mapframework.open.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapframework.open.aidl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC4437a extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapframework.open.aidl.a$a */
    public static abstract class a extends Binder implements InterfaceC4437a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapframework.open.aidl.a$a$a, reason: collision with other inner class name */
        public static class C7978a implements InterfaceC4437a {

            /* renamed from: a */
            public static InterfaceC4437a f12104a;

            /* renamed from: b */
            private IBinder f12105b;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f12105b;
            }

            public C7978a(IBinder iBinder) {
                this.f12105b = iBinder;
            }

            @Override // com.baidu.mapframework.open.aidl.InterfaceC4437a
            /* renamed from: a */
            public void mo11499a(InterfaceC4438b interfaceC4438b) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.baidu.mapframework.open.aidl.IMapOpenService");
                    if (interfaceC4438b != null) {
                        iBinderAsBinder = interfaceC4438b.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    if (!this.f12105b.transact(1, parcelObtain, parcelObtain2, 0) && a.m11500a() != null) {
                        a.m11500a().mo11499a(interfaceC4438b);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        /* renamed from: a */
        public static InterfaceC4437a m11500a() {
            return C7978a.f12104a;
        }

        /* renamed from: b */
        public static InterfaceC4437a m11501b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.baidu.mapframework.open.aidl.IMapOpenService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4437a)) ? new C7978a(iBinder) : (InterfaceC4437a) iInterfaceQueryLocalInterface;
        }
    }

    /* renamed from: a */
    void mo11499a(InterfaceC4438b interfaceC4438b) throws RemoteException;
}

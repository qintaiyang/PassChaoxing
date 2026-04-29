package com.baidu.mapframework.open.aidl;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface IComOpenClient extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapframework.open.aidl.IComOpenClient$a */
    public static abstract class AbstractBinderC4962a extends Binder implements IComOpenClient {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapframework.open.aidl.IComOpenClient$a$a */
        public static class a implements IComOpenClient {

            /* renamed from: a */
            public static IComOpenClient f13829a;

            /* renamed from: b */
            private IBinder f13830b;

            @Override // com.baidu.mapframework.open.aidl.IComOpenClient
            /* renamed from: a */
            public String mo14776a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.baidu.mapframework.open.aidl.IComOpenClient");
                    parcelObtain.writeString(str);
                    if (!this.f13830b.transact(1, parcelObtain, parcelObtain2, 0) && AbstractBinderC4962a.m14778a() != null) {
                        return AbstractBinderC4962a.m14778a().mo14776a(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f13830b;
            }

            public a(IBinder iBinder) {
                this.f13830b = iBinder;
            }

            @Override // com.baidu.mapframework.open.aidl.IComOpenClient
            /* renamed from: a */
            public boolean mo14777a(String str, String str2, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.baidu.mapframework.open.aidl.IComOpenClient");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f13830b.transact(2, parcelObtain, parcelObtain2, 0) && AbstractBinderC4962a.m14778a() != null) {
                        boolean zMo14777a = AbstractBinderC4962a.m14778a().mo14777a(str, str2, bundle);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zMo14777a;
                    }
                    parcelObtain2.readException();
                    boolean z11 = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z11;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        /* renamed from: a */
        public static IComOpenClient m14778a() {
            return a.f13829a;
        }

        /* renamed from: b */
        public static IComOpenClient m14779b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.baidu.mapframework.open.aidl.IComOpenClient");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IComOpenClient)) ? new a(iBinder) : (IComOpenClient) iInterfaceQueryLocalInterface;
        }
    }

    /* renamed from: a */
    String mo14776a(String str) throws RemoteException;

    /* renamed from: a */
    boolean mo14777a(String str, String str2, Bundle bundle) throws RemoteException;
}

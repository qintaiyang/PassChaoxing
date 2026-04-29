package com.coralline.sea01;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC25347q1 extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.q1$a */
    public static abstract class a extends Binder implements InterfaceC25347q1 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.coralline.sea01.q1$a$a, reason: collision with other inner class name */
        public static class C42186a implements InterfaceC25347q1 {

            /* renamed from: b */
            public static InterfaceC25347q1 f96468b;

            /* renamed from: a */
            public IBinder f96469a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f96469a;
            }

            public C42186a(IBinder iBinder) {
                this.f96469a = iBinder;
            }

            @Override // com.coralline.sea01.InterfaceC25347q1
            /* renamed from: a */
            public String mo103501a(String str, String str2, String str3) {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.f96469a.transact(1, parcelObtain, parcelObtain2, 0) && a.m103600a() != null) {
                        string = a.m103600a().mo103501a(str, str2, str3);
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
        public static InterfaceC25347q1 m103600a() {
            return C42186a.f96468b;
        }

        /* renamed from: a */
        public static InterfaceC25347q1 m103601a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC25347q1)) ? new C42186a(iBinder) : (InterfaceC25347q1) iInterfaceQueryLocalInterface;
        }
    }

    /* renamed from: a */
    String mo103501a(String str, String str2, String str3);
}

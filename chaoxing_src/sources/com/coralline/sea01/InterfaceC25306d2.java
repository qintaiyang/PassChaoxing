package com.coralline.sea01;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.coralline.sea01.InterfaceC25347q1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.d2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC25306d2 extends InterfaceC25347q1 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.d2$a */
    public static abstract class a extends InterfaceC25347q1.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.coralline.sea01.d2$a$a, reason: collision with other inner class name */
        public static class C42180a implements InterfaceC25306d2 {

            /* renamed from: b */
            public static InterfaceC25347q1 f96342b;

            /* renamed from: a */
            public IBinder f96343a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f96343a;
            }

            public C42180a(IBinder iBinder) {
                this.f96343a = iBinder;
            }

            @Override // com.coralline.sea01.InterfaceC25347q1
            /* renamed from: a */
            public String mo103501a(String str, String str2, String str3) {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.stdid.IStdID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    if (!this.f96343a.transact(1, parcelObtain, parcelObtain2, 0) && a.m103500a() != null) {
                        string = a.m103500a().mo103501a(str, str2, str3);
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
        public static InterfaceC25306d2 m103499a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC25306d2)) ? new C42180a(iBinder) : (InterfaceC25306d2) iInterfaceQueryLocalInterface;
        }

        /* renamed from: a */
        public static InterfaceC25347q1 m103500a() {
            return C42180a.f96342b;
        }
    }
}

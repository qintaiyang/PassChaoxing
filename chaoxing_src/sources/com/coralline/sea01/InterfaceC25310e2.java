package com.coralline.sea01;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC25310e2 extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.e2$a */
    public static abstract class a extends Binder implements InterfaceC25310e2 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.coralline.sea01.e2$a$a, reason: collision with other inner class name */
        public static class C42181a implements InterfaceC25310e2 {

            /* renamed from: b */
            public static InterfaceC25310e2 f96350b;

            /* renamed from: a */
            public IBinder f96351a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f96351a;
            }

            public C42181a(IBinder iBinder) {
                this.f96351a = iBinder;
            }

            /* renamed from: a */
            public String m103508a() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
                    if (!this.f96351a.transact(1, parcelObtain, parcelObtain2, 0) && a.m103506a() != null) {
                        string = ((C42181a) a.m103506a()).m103508a();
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
        public static InterfaceC25310e2 m103506a() {
            return C42181a.f96350b;
        }

        /* renamed from: a */
        public static InterfaceC25310e2 m103507a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.samsung.android.deviceidservice.IDeviceIdService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC25310e2)) ? new C42181a(iBinder) : (InterfaceC25310e2) iInterfaceQueryLocalInterface;
        }
    }
}

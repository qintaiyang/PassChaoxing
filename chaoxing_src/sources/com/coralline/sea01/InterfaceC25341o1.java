package com.coralline.sea01;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC25341o1 extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.o1$a */
    public static abstract class a extends Binder implements InterfaceC25341o1 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.coralline.sea01.o1$a$a, reason: collision with other inner class name */
        public static class C42184a implements InterfaceC25341o1 {

            /* renamed from: b */
            public static InterfaceC25341o1 f96448b;

            /* renamed from: a */
            public IBinder f96449a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f96449a;
            }

            public C42184a(IBinder iBinder) {
                this.f96449a = iBinder;
            }

            /* renamed from: a */
            public String m103588a() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
                    if (!this.f96449a.transact(3, parcelObtain, parcelObtain2, 0) && a.m103586a() != null) {
                        string = ((C42184a) a.m103586a()).m103588a();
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
        public static InterfaceC25341o1 m103586a() {
            return C42184a.f96448b;
        }

        /* renamed from: a */
        public static InterfaceC25341o1 m103587a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.creator.IdsSupplier");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC25341o1)) ? new C42184a(iBinder) : (InterfaceC25341o1) iInterfaceQueryLocalInterface;
        }
    }
}

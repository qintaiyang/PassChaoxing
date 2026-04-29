package com.coralline.sea01;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.f2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC25314f2 extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.f2$a */
    public static abstract class a extends Binder implements InterfaceC25314f2 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.coralline.sea01.f2$a$a, reason: collision with other inner class name */
        public static class C42182a implements InterfaceC25314f2 {

            /* renamed from: b */
            public static InterfaceC25314f2 f96358b;

            /* renamed from: a */
            public IBinder f96359a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f96359a;
            }

            public C42182a(IBinder iBinder) {
                this.f96359a = iBinder;
            }

            /* renamed from: a */
            public String m103514a() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                    if (!this.f96359a.transact(1, parcelObtain, parcelObtain2, 0) && a.m103512a() != null) {
                        string = ((C42182a) f96358b).m103514a();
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

            /* renamed from: b */
            public boolean m103515b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                    boolean z11 = false;
                    if (!this.f96359a.transact(3, parcelObtain, parcelObtain2, 0) && a.m103512a() != null) {
                        return ((C42182a) f96358b).m103515b();
                    }
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        z11 = true;
                    }
                    return z11;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static InterfaceC25314f2 m103512a() {
            return C42182a.f96358b;
        }

        /* renamed from: a */
        public static InterfaceC25314f2 m103513a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.zui.deviceidservice.IDeviceidInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC25314f2)) ? new C42182a(iBinder) : (InterfaceC25314f2) iInterfaceQueryLocalInterface;
        }
    }
}

package com.coralline.sea01;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25294a2 implements InterfaceC25298b2 {

    /* renamed from: a */
    public IBinder f96305a;

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f96305a;
    }

    public C25294a2(IBinder iBinder) {
        this.f96305a = iBinder;
    }

    /* renamed from: a */
    public String m103475a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            this.f96305a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    /* renamed from: b */
    public boolean m103476b() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            boolean z11 = false;
            this.f96305a.transact(2, parcelObtain, parcelObtain2, 0);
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

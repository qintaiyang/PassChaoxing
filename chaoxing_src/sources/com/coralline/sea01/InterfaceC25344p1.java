package com.coralline.sea01;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.asus.msa.SupplementaryDID.IDidAidlInterface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC25344p1 extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.p1$a */
    public static abstract class a extends Binder implements InterfaceC25344p1 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.coralline.sea01.p1$a$a, reason: collision with other inner class name */
        public static class C42185a implements InterfaceC25344p1 {

            /* renamed from: b */
            public static InterfaceC25344p1 f96462b;

            /* renamed from: a */
            public IBinder f96463a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f96463a;
            }

            public C42185a(IBinder iBinder) {
                this.f96463a = iBinder;
            }

            /* renamed from: a */
            public String m103598a() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDidAidlInterface.Stub.DESCRIPTOR);
                    if (!this.f96463a.transact(3, parcelObtain, parcelObtain2, 0) && a.m103596a() != null) {
                        string = ((C42185a) f96462b).m103598a();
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
            public boolean m103599b() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDidAidlInterface.Stub.DESCRIPTOR);
                    boolean z11 = false;
                    if (!this.f96463a.transact(1, parcelObtain, parcelObtain2, 0) && a.m103596a() != null) {
                        return ((C42185a) f96462b).m103599b();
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
        public static InterfaceC25344p1 m103596a() {
            return C42185a.f96462b;
        }

        /* renamed from: a */
        public static InterfaceC25344p1 m103597a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IDidAidlInterface.Stub.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC25344p1)) ? new C42185a(iBinder) : (InterfaceC25344p1) iInterfaceQueryLocalInterface;
        }
    }
}

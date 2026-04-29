package com.coralline.sea01;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.coralline.sea01.InterfaceC25353s1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25356t1 implements InterfaceC25359u1 {

    /* renamed from: a */
    public IBinder f96509a;

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f96509a;
    }

    public C25356t1(IBinder iBinder) {
        this.f96509a = iBinder;
    }

    /* renamed from: a */
    public void m103648a(InterfaceC25353s1 interfaceC25353s1) {
        InterfaceC25353s1.a aVar;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
            if (interfaceC25353s1 != null) {
                aVar = (InterfaceC25353s1.a) interfaceC25353s1;
            } else {
                aVar = null;
            }
            parcelObtain.writeStrongBinder(aVar);
            this.f96509a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } catch (RemoteException unused) {
        } catch (Throwable th2) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th2;
        }
        parcelObtain2.recycle();
        parcelObtain.recycle();
    }

    /* renamed from: b */
    public void m103649b(InterfaceC25353s1 interfaceC25353s1) {
        InterfaceC25353s1.a aVar;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
            if (interfaceC25353s1 != null) {
                aVar = (InterfaceC25353s1.a) interfaceC25353s1;
            } else {
                aVar = null;
            }
            parcelObtain.writeStrongBinder(aVar);
            this.f96509a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } catch (RemoteException unused) {
        } catch (Throwable th2) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th2;
        }
        parcelObtain2.recycle();
        parcelObtain.recycle();
    }
}

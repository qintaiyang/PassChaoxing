package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2544h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2538b extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.b$a */
    public static abstract class a extends Binder implements InterfaceC2538b {

        /* renamed from: a */
        public static final String f1796a = "anetwork.channel.aidl.IRemoteNetworkGetter";

        /* renamed from: b */
        public static final int f1797b = 1;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.b$a$a, reason: collision with other inner class name */
        public static class C2917a implements InterfaceC2538b {

            /* renamed from: a */
            public IBinder f1798a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1798a;
            }

            public C2917a(IBinder iBinder) {
                this.f1798a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2538b
            public InterfaceC2544h get(int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1796a);
                    parcelObtain.writeInt(i2);
                    this.f1798a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return InterfaceC2544h.a.m1777g(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC2538b m1769g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f1796a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2538b)) ? new C2917a(iBinder) : (InterfaceC2538b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 != 1) {
                if (i2 != 1598968902) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                parcel2.writeString(f1796a);
                return true;
            }
            parcel.enforceInterface(f1796a);
            InterfaceC2544h interfaceC2544h = get(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(interfaceC2544h != null ? interfaceC2544h.asBinder() : null);
            return true;
        }

        public a() {
            attachInterface(this, f1796a);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    InterfaceC2544h get(int i2) throws RemoteException;
}

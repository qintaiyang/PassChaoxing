package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2545h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2539b extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.b$a */
    public static abstract class a extends Binder implements InterfaceC2539b {

        /* renamed from: a */
        public static final String f1796a = "anetwork.channel.aidl.IRemoteNetworkGetter";

        /* renamed from: b */
        public static final int f1797b = 1;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.b$a$a, reason: collision with other inner class name */
        public static class C7941a implements InterfaceC2539b {

            /* renamed from: a */
            public IBinder f1798a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1798a;
            }

            public C7941a(IBinder iBinder) {
                this.f1798a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2539b
            public InterfaceC2545h get(int i9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f1796a);
                    parcelObtain.writeInt(i9);
                    this.f1798a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return InterfaceC2545h.a.m1777g(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC2539b m1769g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f1796a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2539b)) ? new C7941a(iBinder) : (InterfaceC2539b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 != 1) {
                if (i9 != 1598968902) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                parcel2.writeString(f1796a);
                return true;
            }
            parcel.enforceInterface(f1796a);
            InterfaceC2545h interfaceC2545h = get(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(interfaceC2545h != null ? interfaceC2545h.asBinder() : null);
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

    InterfaceC2545h get(int i9) throws RemoteException;
}

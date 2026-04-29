package anetwork.channel.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import anetwork.channel.aidl.InterfaceC2740h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2734b extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.aidl.b$a */
    public static abstract class a extends Binder implements InterfaceC2734b {

        /* renamed from: a */
        public static final String f2526a = "anetwork.channel.aidl.IRemoteNetworkGetter";

        /* renamed from: b */
        public static final int f2527b = 1;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: anetwork.channel.aidl.b$a$a, reason: collision with other inner class name */
        public static class C42004a implements InterfaceC2734b {

            /* renamed from: a */
            public IBinder f2528a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2528a;
            }

            public C42004a(IBinder iBinder) {
                this.f2528a = iBinder;
            }

            @Override // anetwork.channel.aidl.InterfaceC2734b
            public InterfaceC2740h get(int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a.f2526a);
                    parcelObtain.writeInt(i11);
                    this.f2528a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return InterfaceC2740h.a.m2713g(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC2734b m2705g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f2526a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2734b)) ? new C42004a(iBinder) : (InterfaceC2734b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 != 1) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString(f2526a);
                return true;
            }
            parcel.enforceInterface(f2526a);
            InterfaceC2740h interfaceC2740h = get(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(interfaceC2740h != null ? interfaceC2740h.asBinder() : null);
            return true;
        }

        public a() {
            attachInterface(this, f2526a);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    InterfaceC2740h get(int i11) throws RemoteException;
}

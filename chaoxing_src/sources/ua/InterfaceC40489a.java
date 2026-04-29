package ua;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ua.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC40489a extends IInterface {

    /* renamed from: R0 */
    public static final String f147800R0 = "com.chaoxing.conference.INotification";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ua.a$b */
    public static abstract class b extends Binder implements InterfaceC40489a {

        /* renamed from: a */
        public static final int f147801a = 1;

        /* renamed from: b */
        public static final int f147802b = 2;

        /* renamed from: c */
        public static final int f147803c = 3;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: ua.a$b$a */
        public static class a implements InterfaceC40489a {

            /* renamed from: a */
            public IBinder f147804a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f147804a;
            }

            /* renamed from: g */
            public String m164610g() {
                return InterfaceC40489a.f147800R0;
            }

            public a(IBinder remote) {
                this.f147804a = remote;
            }

            @Override // ua.InterfaceC40489a
            public void onError(int error) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40489a.f147800R0);
                    parcelObtain.writeInt(error);
                    this.f147804a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ua.InterfaceC40489a
            public void onTokenWillExpire() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40489a.f147800R0);
                    this.f147804a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ua.InterfaceC40489a
            /* renamed from: x */
            public void mo164608x() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40489a.f147800R0);
                    this.f147804a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC40489a m164609g(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(InterfaceC40489a.f147800R0);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC40489a)) ? new a(obj) : (InterfaceC40489a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(InterfaceC40489a.f147800R0);
            }
            if (code == 1598968902) {
                reply.writeString(InterfaceC40489a.f147800R0);
                return true;
            }
            if (code == 1) {
                onError(data.readInt());
                reply.writeNoException();
            } else if (code == 2) {
                onTokenWillExpire();
                reply.writeNoException();
            } else {
                if (code != 3) {
                    return super.onTransact(code, data, reply, flags);
                }
                mo164608x();
                reply.writeNoException();
            }
            return true;
        }

        public b() {
            attachInterface(this, InterfaceC40489a.f147800R0);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    void onError(int error) throws RemoteException;

    void onTokenWillExpire() throws RemoteException;

    /* renamed from: x */
    void mo164608x() throws RemoteException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ua.a$a */
    public static class a implements InterfaceC40489a {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // ua.InterfaceC40489a
        public void onError(int error) throws RemoteException {
        }

        @Override // ua.InterfaceC40489a
        public void onTokenWillExpire() throws RemoteException {
        }

        @Override // ua.InterfaceC40489a
        /* renamed from: x */
        public void mo164608x() throws RemoteException {
        }
    }
}

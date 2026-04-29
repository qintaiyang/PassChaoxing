package ua;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import ua.InterfaceC40489a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ua.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC40491c extends IInterface {

    /* renamed from: T0 */
    public static final String f147811T0 = "com.chaoxing.conference.IScreenSharing";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ua.c$b */
    public static abstract class b extends Binder implements InterfaceC40491c {

        /* renamed from: a */
        public static final int f147812a = 1;

        /* renamed from: b */
        public static final int f147813b = 2;

        /* renamed from: c */
        public static final int f147814c = 3;

        /* renamed from: d */
        public static final int f147815d = 4;

        /* renamed from: e */
        public static final int f147816e = 5;

        /* renamed from: f */
        public static final int f147817f = 6;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: ua.c$b$a */
        public static class a implements InterfaceC40491c {

            /* renamed from: a */
            public IBinder f147818a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f147818a;
            }

            /* renamed from: g */
            public String m164628g() {
                return InterfaceC40491c.f147811T0;
            }

            public a(IBinder remote) {
                this.f147818a = remote;
            }

            @Override // ua.InterfaceC40491c
            /* renamed from: B */
            public void mo164621B(InterfaceC40489a callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40491c.f147811T0);
                    parcelObtain.writeStrongInterface(callback);
                    this.f147818a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ua.InterfaceC40491c
            /* renamed from: C */
            public void mo164622C(String token) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40491c.f147811T0);
                    parcelObtain.writeString(token);
                    this.f147818a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ua.InterfaceC40491c
            /* renamed from: D */
            public void mo164623D() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40491c.f147811T0);
                    this.f147818a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ua.InterfaceC40491c
            /* renamed from: E */
            public void mo164624E(InterfaceC40489a callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40491c.f147811T0);
                    parcelObtain.writeStrongInterface(callback);
                    this.f147818a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ua.InterfaceC40491c
            /* renamed from: w */
            public void mo164625w() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40491c.f147811T0);
                    this.f147818a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ua.InterfaceC40491c
            /* renamed from: z */
            public void mo164626z() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40491c.f147811T0);
                    this.f147818a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC40491c m164627g(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(InterfaceC40491c.f147811T0);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC40491c)) ? new a(obj) : (InterfaceC40491c) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(InterfaceC40491c.f147811T0);
            }
            if (code == 1598968902) {
                reply.writeString(InterfaceC40491c.f147811T0);
                return true;
            }
            switch (code) {
                case 1:
                    mo164624E(InterfaceC40489a.b.m164609g(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 2:
                    mo164621B(InterfaceC40489a.b.m164609g(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 3:
                    mo164625w();
                    reply.writeNoException();
                    return true;
                case 4:
                    mo164623D();
                    reply.writeNoException();
                    return true;
                case 5:
                    mo164622C(data.readString());
                    reply.writeNoException();
                    return true;
                case 6:
                    mo164626z();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        public b() {
            attachInterface(this, InterfaceC40491c.f147811T0);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* renamed from: B */
    void mo164621B(InterfaceC40489a callback) throws RemoteException;

    /* renamed from: C */
    void mo164622C(String token) throws RemoteException;

    /* renamed from: D */
    void mo164623D() throws RemoteException;

    /* renamed from: E */
    void mo164624E(InterfaceC40489a callback) throws RemoteException;

    /* renamed from: w */
    void mo164625w() throws RemoteException;

    /* renamed from: z */
    void mo164626z() throws RemoteException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ua.c$a */
    public static class a implements InterfaceC40491c {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // ua.InterfaceC40491c
        /* renamed from: B */
        public void mo164621B(InterfaceC40489a callback) throws RemoteException {
        }

        @Override // ua.InterfaceC40491c
        /* renamed from: C */
        public void mo164622C(String token) throws RemoteException {
        }

        @Override // ua.InterfaceC40491c
        /* renamed from: E */
        public void mo164624E(InterfaceC40489a callback) throws RemoteException {
        }

        @Override // ua.InterfaceC40491c
        /* renamed from: D */
        public void mo164623D() throws RemoteException {
        }

        @Override // ua.InterfaceC40491c
        /* renamed from: w */
        public void mo164625w() throws RemoteException {
        }

        @Override // ua.InterfaceC40491c
        /* renamed from: z */
        public void mo164626z() throws RemoteException {
        }
    }
}

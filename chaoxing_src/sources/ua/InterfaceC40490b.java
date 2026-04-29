package ua;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ua.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC40490b extends IInterface {

    /* renamed from: S0 */
    public static final String f147805S0 = "com.chaoxing.conference.IRemoteService";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ua.b$b */
    public static abstract class b extends Binder implements InterfaceC40490b {

        /* renamed from: a */
        public static final int f147806a = 1;

        /* renamed from: b */
        public static final int f147807b = 2;

        /* renamed from: c */
        public static final int f147808c = 3;

        /* renamed from: d */
        public static final int f147809d = 4;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: ua.b$b$a */
        public static class a implements InterfaceC40490b {

            /* renamed from: a */
            public IBinder f147810a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f147810a;
            }

            /* renamed from: g */
            public String m164616g() {
                return InterfaceC40490b.f147805S0;
            }

            public a(IBinder remote) {
                this.f147810a = remote;
            }

            @Override // ua.InterfaceC40490b
            /* renamed from: F */
            public void mo164611F() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40490b.f147805S0);
                    this.f147810a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ua.InterfaceC40490b
            /* renamed from: f */
            public void mo164612f(int width, int height, int stride, int size, ParcelFileDescriptor fileDescriptor) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40490b.f147805S0);
                    parcelObtain.writeInt(width);
                    parcelObtain.writeInt(height);
                    parcelObtain.writeInt(stride);
                    parcelObtain.writeInt(size);
                    c.m164620d(parcelObtain, fileDescriptor, 0);
                    this.f147810a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ua.InterfaceC40490b
            /* renamed from: i */
            public void mo164613i(int uid, String appid, String token, String channel, int orientationMode, int width, int height, int fps) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40490b.f147805S0);
                    parcelObtain.writeInt(uid);
                    parcelObtain.writeString(appid);
                    parcelObtain.writeString(token);
                    parcelObtain.writeString(channel);
                    parcelObtain.writeInt(orientationMode);
                    parcelObtain.writeInt(width);
                    parcelObtain.writeInt(height);
                    parcelObtain.writeInt(fps);
                    this.f147810a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // ua.InterfaceC40490b
            /* renamed from: o */
            public void mo164614o(int samplerate, int channels, int size, ParcelFileDescriptor fileDescriptor) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC40490b.f147805S0);
                    parcelObtain.writeInt(samplerate);
                    parcelObtain.writeInt(channels);
                    parcelObtain.writeInt(size);
                    c.m164620d(parcelObtain, fileDescriptor, 0);
                    this.f147810a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC40490b m164615g(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(InterfaceC40490b.f147805S0);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC40490b)) ? new a(obj) : (InterfaceC40490b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(InterfaceC40490b.f147805S0);
            }
            if (code == 1598968902) {
                reply.writeString(InterfaceC40490b.f147805S0);
                return true;
            }
            if (code == 1) {
                mo164613i(data.readInt(), data.readString(), data.readString(), data.readString(), data.readInt(), data.readInt(), data.readInt(), data.readInt());
                reply.writeNoException();
            } else if (code == 2) {
                mo164611F();
                reply.writeNoException();
            } else if (code == 3) {
                mo164614o(data.readInt(), data.readInt(), data.readInt(), (ParcelFileDescriptor) c.m164619c(data, ParcelFileDescriptor.CREATOR));
                reply.writeNoException();
            } else {
                if (code != 4) {
                    return super.onTransact(code, data, reply, flags);
                }
                mo164612f(data.readInt(), data.readInt(), data.readInt(), data.readInt(), (ParcelFileDescriptor) c.m164619c(data, ParcelFileDescriptor.CREATOR));
                reply.writeNoException();
            }
            return true;
        }

        public b() {
            attachInterface(this, InterfaceC40490b.f147805S0);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ua.b$c */
    public static class c {
        /* renamed from: d */
        public static <T extends Parcelable> void m164620d(Parcel parcel, T value, int parcelableFlags) {
            if (value == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                value.writeToParcel(parcel, parcelableFlags);
            }
        }

        /* renamed from: c */
        public static <T> T m164619c(Parcel parcel, Parcelable.Creator<T> c11) {
            if (parcel.readInt() != 0) {
                return c11.createFromParcel(parcel);
            }
            return null;
        }
    }

    /* renamed from: F */
    void mo164611F() throws RemoteException;

    /* renamed from: f */
    void mo164612f(int width, int height, int stride, int size, ParcelFileDescriptor fileDescriptor) throws RemoteException;

    /* renamed from: i */
    void mo164613i(int uid, String appid, String token, String channel, int orientationMode, int width, int height, int fps) throws RemoteException;

    /* renamed from: o */
    void mo164614o(int samplerate, int channels, int size, ParcelFileDescriptor fileDescriptor) throws RemoteException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ua.b$a */
    public static class a implements InterfaceC40490b {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // ua.InterfaceC40490b
        /* renamed from: F */
        public void mo164611F() throws RemoteException {
        }

        @Override // ua.InterfaceC40490b
        /* renamed from: o */
        public void mo164614o(int samplerate, int channels, int size, ParcelFileDescriptor fileDescriptor) throws RemoteException {
        }

        @Override // ua.InterfaceC40490b
        /* renamed from: i */
        public void mo164613i(int uid, String appid, String token, String channel, int orientationMode, int width, int height, int fps) throws RemoteException {
        }

        @Override // ua.InterfaceC40490b
        /* renamed from: f */
        public void mo164612f(int width, int height, int stride, int size, ParcelFileDescriptor fileDescriptor) throws RemoteException {
        }
    }
}

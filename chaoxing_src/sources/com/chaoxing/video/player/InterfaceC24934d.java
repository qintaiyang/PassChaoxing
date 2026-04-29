package com.chaoxing.video.player;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC24934d extends IInterface {

    /* renamed from: p0 */
    public static final String f94971p0 = "com.chaoxing.video.player.IMediaPlayerControler";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.d$a */
    public static class a implements InterfaceC24934d {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.chaoxing.video.player.InterfaceC24934d
        public boolean isPlaying() throws RemoteException {
            return false;
        }

        @Override // com.chaoxing.video.player.InterfaceC24934d
        /* renamed from: y */
        public String mo101972y() throws RemoteException {
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.d$b */
    public static abstract class b extends Binder implements InterfaceC24934d {

        /* renamed from: a */
        public static final int f94972a = 1;

        /* renamed from: b */
        public static final int f94973b = 2;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.video.player.d$b$a */
        public static class a implements InterfaceC24934d {

            /* renamed from: a */
            public IBinder f94974a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f94974a;
            }

            /* renamed from: g */
            public String m102072g() {
                return InterfaceC24934d.f94971p0;
            }

            public a(IBinder remote) {
                this.f94974a = remote;
            }

            @Override // com.chaoxing.video.player.InterfaceC24934d
            public boolean isPlaying() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC24934d.f94971p0);
                    boolean z11 = false;
                    this.f94974a.transact(1, parcelObtain, parcelObtain2, 0);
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

            @Override // com.chaoxing.video.player.InterfaceC24934d
            /* renamed from: y */
            public String mo101972y() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC24934d.f94971p0);
                    this.f94974a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: g */
        public static InterfaceC24934d m102071g(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(InterfaceC24934d.f94971p0);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC24934d)) ? new a(obj) : (InterfaceC24934d) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(InterfaceC24934d.f94971p0);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(InterfaceC24934d.f94971p0);
                return true;
            }
            if (i11 == 1) {
                boolean zIsPlaying = isPlaying();
                parcel2.writeNoException();
                parcel2.writeInt(zIsPlaying ? 1 : 0);
            } else {
                if (i11 != 2) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                String strMo101972y = mo101972y();
                parcel2.writeNoException();
                parcel2.writeString(strMo101972y);
            }
            return true;
        }

        public b() {
            attachInterface(this, InterfaceC24934d.f94971p0);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    boolean isPlaying() throws RemoteException;

    /* renamed from: y */
    String mo101972y() throws RemoteException;
}

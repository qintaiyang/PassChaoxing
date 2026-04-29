package com.rongkecloud.android.lps;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface LPSServiceAIDL extends IInterface {
    public static final String DESCRIPTOR = "com.rongkecloud.android.lps.LPSServiceAIDL";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Stub extends Binder implements LPSServiceAIDL {
        static final int TRANSACTION_connect = 1;
        static final int TRANSACTION_disconnect = 2;
        static final int TRANSACTION_getConnectState = 4;
        static final int TRANSACTION_setDebug = 3;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Proxy implements LPSServiceAIDL {
            private IBinder mRemote;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return LPSServiceAIDL.DESCRIPTOR;
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.rongkecloud.android.lps.LPSServiceAIDL
            public void connect(String str, String str2, String str3, String str4, String str5, String str6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(LPSServiceAIDL.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeString(str6);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.rongkecloud.android.lps.LPSServiceAIDL
            public void disconnect(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(LPSServiceAIDL.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.rongkecloud.android.lps.LPSServiceAIDL
            public int getConnectState(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(LPSServiceAIDL.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.rongkecloud.android.lps.LPSServiceAIDL
            public void setDebug(boolean z11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(LPSServiceAIDL.DESCRIPTOR);
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static LPSServiceAIDL asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(LPSServiceAIDL.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof LPSServiceAIDL)) ? new Proxy(iBinder) : (LPSServiceAIDL) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(LPSServiceAIDL.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(LPSServiceAIDL.DESCRIPTOR);
                return true;
            }
            if (i11 == 1) {
                connect(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
            } else if (i11 == 2) {
                disconnect(parcel.readString());
                parcel2.writeNoException();
            } else if (i11 == 3) {
                setDebug(parcel.readInt() != 0);
                parcel2.writeNoException();
            } else {
                if (i11 != 4) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                int connectState = getConnectState(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(connectState);
            }
            return true;
        }

        public Stub() {
            attachInterface(this, LPSServiceAIDL.DESCRIPTOR);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    void connect(String str, String str2, String str3, String str4, String str5, String str6) throws RemoteException;

    void disconnect(String str) throws RemoteException;

    int getConnectState(String str) throws RemoteException;

    void setDebug(boolean z11) throws RemoteException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Default implements LPSServiceAIDL {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.rongkecloud.android.lps.LPSServiceAIDL
        public int getConnectState(String str) throws RemoteException {
            return 0;
        }

        @Override // com.rongkecloud.android.lps.LPSServiceAIDL
        public void disconnect(String str) throws RemoteException {
        }

        @Override // com.rongkecloud.android.lps.LPSServiceAIDL
        public void setDebug(boolean z11) throws RemoteException {
        }

        @Override // com.rongkecloud.android.lps.LPSServiceAIDL
        public void connect(String str, String str2, String str3, String str4, String str5, String str6) throws RemoteException {
        }
    }
}

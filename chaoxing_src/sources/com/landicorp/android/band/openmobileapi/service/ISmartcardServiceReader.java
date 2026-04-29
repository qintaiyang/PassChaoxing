package com.landicorp.android.band.openmobileapi.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface ISmartcardServiceReader extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Stub extends Binder implements ISmartcardServiceReader {
        private static final String DESCRIPTOR = "com.landicorp.android.band.openmobileapi.service.ISmartcardServiceReader";
        static final int TRANSACTION_closeSessions = 3;
        static final int TRANSACTION_isSecureElementPresent = 1;
        static final int TRANSACTION_openSession = 2;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Proxy implements ISmartcardServiceReader {
            private IBinder mRemote;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceReader
            public void closeSessions(SmartcardError smartcardError) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        smartcardError.readFromParcel(parcelObtain2);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceReader
            public boolean isSecureElementPresent() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z11 = false;
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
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

            @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceReader
            public ISmartcardServiceSession openSession(SmartcardError smartcardError) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    ISmartcardServiceSession iSmartcardServiceSessionAsInterface = ISmartcardServiceSession.Stub.asInterface(parcelObtain2.readStrongBinder());
                    if (parcelObtain2.readInt() != 0) {
                        smartcardError.readFromParcel(parcelObtain2);
                    }
                    return iSmartcardServiceSessionAsInterface;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static ISmartcardServiceReader asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISmartcardServiceReader)) ? new Proxy(iBinder) : (ISmartcardServiceReader) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                boolean zIsSecureElementPresent = isSecureElementPresent();
                parcel2.writeNoException();
                parcel2.writeInt(zIsSecureElementPresent ? 1 : 0);
                return true;
            }
            if (i11 == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                SmartcardError smartcardError = new SmartcardError();
                ISmartcardServiceSession iSmartcardServiceSessionOpenSession = openSession(smartcardError);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(iSmartcardServiceSessionOpenSession != null ? iSmartcardServiceSessionOpenSession.asBinder() : null);
                parcel2.writeInt(1);
                smartcardError.writeToParcel(parcel2, 1);
                return true;
            }
            if (i11 != 3) {
                if (i11 != 1598968902) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            SmartcardError smartcardError2 = new SmartcardError();
            closeSessions(smartcardError2);
            parcel2.writeNoException();
            parcel2.writeInt(1);
            smartcardError2.writeToParcel(parcel2, 1);
            return true;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    void closeSessions(SmartcardError smartcardError) throws RemoteException;

    boolean isSecureElementPresent() throws RemoteException;

    ISmartcardServiceSession openSession(SmartcardError smartcardError) throws RemoteException;
}

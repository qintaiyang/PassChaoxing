package com.landicorp.android.band.openmobileapi.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface ITerminalService extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Stub extends Binder implements ITerminalService {
        private static final String DESCRIPTOR = "com.landicorp.android.band.openmobileapi.service.ITerminalService";
        static final int TRANSACTION_getAtr = 4;
        static final int TRANSACTION_getSeStateChangedAction = 7;
        static final int TRANSACTION_initSE = 8;
        static final int TRANSACTION_internalCloseLogicalChannel = 2;
        static final int TRANSACTION_internalOpenLogicalChannel = 1;
        static final int TRANSACTION_internalTransmit = 3;
        static final int TRANSACTION_isCardPresent = 5;
        static final int TRANSACTION_simIOExchange = 6;
        static final int TRANSACTION_uninitSE = 9;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Proxy implements ITerminalService {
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

            @Override // com.landicorp.android.band.openmobileapi.service.ITerminalService
            public byte[] getAtr() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createByteArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.landicorp.android.band.openmobileapi.service.ITerminalService
            public String getSeStateChangedAction() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.landicorp.android.band.openmobileapi.service.ITerminalService
            public byte[] initSE() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createByteArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.landicorp.android.band.openmobileapi.service.ITerminalService
            public void internalCloseLogicalChannel(int i11, SmartcardError smartcardError) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        smartcardError.readFromParcel(parcelObtain2);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.landicorp.android.band.openmobileapi.service.ITerminalService
            public OpenLogicalChannelResponse internalOpenLogicalChannel(byte[] bArr, byte b11, SmartcardError smartcardError) throws RemoteException {
                OpenLogicalChannelResponse openLogicalChannelResponseCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeByte(b11);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        openLogicalChannelResponseCreateFromParcel = OpenLogicalChannelResponse.CREATOR.createFromParcel(parcelObtain2);
                    } else {
                        openLogicalChannelResponseCreateFromParcel = null;
                    }
                    if (parcelObtain2.readInt() != 0) {
                        smartcardError.readFromParcel(parcelObtain2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return openLogicalChannelResponseCreateFromParcel;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.landicorp.android.band.openmobileapi.service.ITerminalService
            public byte[] internalTransmit(byte[] bArr, SmartcardError smartcardError) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    byte[] bArrCreateByteArray = parcelObtain2.createByteArray();
                    if (parcelObtain2.readInt() != 0) {
                        smartcardError.readFromParcel(parcelObtain2);
                    }
                    return bArrCreateByteArray;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.landicorp.android.band.openmobileapi.service.ITerminalService
            public boolean isCardPresent() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z11 = false;
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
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

            @Override // com.landicorp.android.band.openmobileapi.service.ITerminalService
            public byte[] simIOExchange(int i11, String str, byte[] bArr, SmartcardError smartcardError) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeString(str);
                    parcelObtain.writeByteArray(bArr);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    byte[] bArrCreateByteArray = parcelObtain2.createByteArray();
                    if (parcelObtain2.readInt() != 0) {
                        smartcardError.readFromParcel(parcelObtain2);
                    }
                    return bArrCreateByteArray;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.landicorp.android.band.openmobileapi.service.ITerminalService
            public void uninitSE() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static ITerminalService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ITerminalService)) ? new Proxy(iBinder) : (ITerminalService) iInterfaceQueryLocalInterface;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 != 1598968902) {
                switch (i11) {
                    case 1:
                        parcel.enforceInterface(DESCRIPTOR);
                        byte[] bArrCreateByteArray = parcel.createByteArray();
                        byte b11 = parcel.readByte();
                        SmartcardError smartcardError = new SmartcardError();
                        OpenLogicalChannelResponse openLogicalChannelResponseInternalOpenLogicalChannel = internalOpenLogicalChannel(bArrCreateByteArray, b11, smartcardError);
                        parcel2.writeNoException();
                        if (openLogicalChannelResponseInternalOpenLogicalChannel != null) {
                            parcel2.writeInt(1);
                            openLogicalChannelResponseInternalOpenLogicalChannel.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        parcel2.writeInt(1);
                        smartcardError.writeToParcel(parcel2, 1);
                        return true;
                    case 2:
                        parcel.enforceInterface(DESCRIPTOR);
                        int i13 = parcel.readInt();
                        SmartcardError smartcardError2 = new SmartcardError();
                        internalCloseLogicalChannel(i13, smartcardError2);
                        parcel2.writeNoException();
                        parcel2.writeInt(1);
                        smartcardError2.writeToParcel(parcel2, 1);
                        return true;
                    case 3:
                        parcel.enforceInterface(DESCRIPTOR);
                        byte[] bArrCreateByteArray2 = parcel.createByteArray();
                        SmartcardError smartcardError3 = new SmartcardError();
                        byte[] bArrInternalTransmit = internalTransmit(bArrCreateByteArray2, smartcardError3);
                        parcel2.writeNoException();
                        parcel2.writeByteArray(bArrInternalTransmit);
                        parcel2.writeInt(1);
                        smartcardError3.writeToParcel(parcel2, 1);
                        return true;
                    case 4:
                        parcel.enforceInterface(DESCRIPTOR);
                        byte[] atr = getAtr();
                        parcel2.writeNoException();
                        parcel2.writeByteArray(atr);
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean zIsCardPresent = isCardPresent();
                        parcel2.writeNoException();
                        parcel2.writeInt(zIsCardPresent ? 1 : 0);
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        int i14 = parcel.readInt();
                        String string = parcel.readString();
                        byte[] bArrCreateByteArray3 = parcel.createByteArray();
                        SmartcardError smartcardError4 = new SmartcardError();
                        byte[] bArrSimIOExchange = simIOExchange(i14, string, bArrCreateByteArray3, smartcardError4);
                        parcel2.writeNoException();
                        parcel2.writeByteArray(bArrSimIOExchange);
                        parcel2.writeInt(1);
                        smartcardError4.writeToParcel(parcel2, 1);
                        return true;
                    case 7:
                        parcel.enforceInterface(DESCRIPTOR);
                        String seStateChangedAction = getSeStateChangedAction();
                        parcel2.writeNoException();
                        parcel2.writeString(seStateChangedAction);
                        return true;
                    case 8:
                        parcel.enforceInterface(DESCRIPTOR);
                        byte[] bArrInitSE = initSE();
                        parcel2.writeNoException();
                        parcel2.writeByteArray(bArrInitSE);
                        return true;
                    case 9:
                        parcel.enforceInterface(DESCRIPTOR);
                        uninitSE();
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i11, parcel, parcel2, i12);
                }
            }
            parcel2.writeString(DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    byte[] getAtr() throws RemoteException;

    String getSeStateChangedAction() throws RemoteException;

    byte[] initSE() throws RemoteException;

    void internalCloseLogicalChannel(int i11, SmartcardError smartcardError) throws RemoteException;

    OpenLogicalChannelResponse internalOpenLogicalChannel(byte[] bArr, byte b11, SmartcardError smartcardError) throws RemoteException;

    byte[] internalTransmit(byte[] bArr, SmartcardError smartcardError) throws RemoteException;

    boolean isCardPresent() throws RemoteException;

    byte[] simIOExchange(int i11, String str, byte[] bArr, SmartcardError smartcardError) throws RemoteException;

    void uninitSE() throws RemoteException;
}

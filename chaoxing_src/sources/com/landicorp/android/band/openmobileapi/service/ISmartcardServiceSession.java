package com.landicorp.android.band.openmobileapi.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceCallback;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceChannel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface ISmartcardServiceSession extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Stub extends Binder implements ISmartcardServiceSession {
        private static final String DESCRIPTOR = "com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession";
        static final int TRANSACTION_close = 2;
        static final int TRANSACTION_closeChannels = 3;
        static final int TRANSACTION_getAtr = 1;
        static final int TRANSACTION_isClosed = 4;
        static final int TRANSACTION_openBasicChannel = 5;
        static final int TRANSACTION_openLogicalChannel = 6;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Proxy implements ISmartcardServiceSession {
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

            @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
            public void close(SmartcardError smartcardError) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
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

            @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
            public void closeChannels(SmartcardError smartcardError) throws RemoteException {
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

            @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
            public byte[] getAtr() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createByteArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
            public boolean isClosed() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z11 = false;
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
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

            @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
            public ISmartcardServiceChannel openBasicChannel(byte[] bArr, byte b11, ISmartcardServiceCallback iSmartcardServiceCallback, SmartcardError smartcardError) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeByte(b11);
                    if (iSmartcardServiceCallback != null) {
                        iBinderAsBinder = iSmartcardServiceCallback.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    ISmartcardServiceChannel iSmartcardServiceChannelAsInterface = ISmartcardServiceChannel.Stub.asInterface(parcelObtain2.readStrongBinder());
                    if (parcelObtain2.readInt() != 0) {
                        smartcardError.readFromParcel(parcelObtain2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return iSmartcardServiceChannelAsInterface;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.landicorp.android.band.openmobileapi.service.ISmartcardServiceSession
            public ISmartcardServiceChannel openLogicalChannel(byte[] bArr, byte b11, ISmartcardServiceCallback iSmartcardServiceCallback, SmartcardError smartcardError) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeByte(b11);
                    if (iSmartcardServiceCallback != null) {
                        iBinderAsBinder = iSmartcardServiceCallback.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    ISmartcardServiceChannel iSmartcardServiceChannelAsInterface = ISmartcardServiceChannel.Stub.asInterface(parcelObtain2.readStrongBinder());
                    if (parcelObtain2.readInt() != 0) {
                        smartcardError.readFromParcel(parcelObtain2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return iSmartcardServiceChannelAsInterface;
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        public static ISmartcardServiceSession asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISmartcardServiceSession)) ? new Proxy(iBinder) : (ISmartcardServiceSession) iInterfaceQueryLocalInterface;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 != 1598968902) {
                IBinder iBinderAsBinder = null;
                switch (i11) {
                    case 1:
                        parcel.enforceInterface(DESCRIPTOR);
                        byte[] atr = getAtr();
                        parcel2.writeNoException();
                        parcel2.writeByteArray(atr);
                        return true;
                    case 2:
                        parcel.enforceInterface(DESCRIPTOR);
                        SmartcardError smartcardError = new SmartcardError();
                        close(smartcardError);
                        parcel2.writeNoException();
                        parcel2.writeInt(1);
                        smartcardError.writeToParcel(parcel2, 1);
                        return true;
                    case 3:
                        parcel.enforceInterface(DESCRIPTOR);
                        SmartcardError smartcardError2 = new SmartcardError();
                        closeChannels(smartcardError2);
                        parcel2.writeNoException();
                        parcel2.writeInt(1);
                        smartcardError2.writeToParcel(parcel2, 1);
                        return true;
                    case 4:
                        parcel.enforceInterface(DESCRIPTOR);
                        boolean zIsClosed = isClosed();
                        parcel2.writeNoException();
                        parcel2.writeInt(zIsClosed ? 1 : 0);
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        byte[] bArrCreateByteArray = parcel.createByteArray();
                        byte b11 = parcel.readByte();
                        ISmartcardServiceCallback iSmartcardServiceCallbackAsInterface = ISmartcardServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                        SmartcardError smartcardError3 = new SmartcardError();
                        ISmartcardServiceChannel iSmartcardServiceChannelOpenBasicChannel = openBasicChannel(bArrCreateByteArray, b11, iSmartcardServiceCallbackAsInterface, smartcardError3);
                        parcel2.writeNoException();
                        if (iSmartcardServiceChannelOpenBasicChannel != null) {
                            iBinderAsBinder = iSmartcardServiceChannelOpenBasicChannel.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinderAsBinder);
                        parcel2.writeInt(1);
                        smartcardError3.writeToParcel(parcel2, 1);
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        byte[] bArrCreateByteArray2 = parcel.createByteArray();
                        byte b12 = parcel.readByte();
                        ISmartcardServiceCallback iSmartcardServiceCallbackAsInterface2 = ISmartcardServiceCallback.Stub.asInterface(parcel.readStrongBinder());
                        SmartcardError smartcardError4 = new SmartcardError();
                        ISmartcardServiceChannel iSmartcardServiceChannelOpenLogicalChannel = openLogicalChannel(bArrCreateByteArray2, b12, iSmartcardServiceCallbackAsInterface2, smartcardError4);
                        parcel2.writeNoException();
                        if (iSmartcardServiceChannelOpenLogicalChannel != null) {
                            iBinderAsBinder = iSmartcardServiceChannelOpenLogicalChannel.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinderAsBinder);
                        parcel2.writeInt(1);
                        smartcardError4.writeToParcel(parcel2, 1);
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

    void close(SmartcardError smartcardError) throws RemoteException;

    void closeChannels(SmartcardError smartcardError) throws RemoteException;

    byte[] getAtr() throws RemoteException;

    boolean isClosed() throws RemoteException;

    ISmartcardServiceChannel openBasicChannel(byte[] bArr, byte b11, ISmartcardServiceCallback iSmartcardServiceCallback, SmartcardError smartcardError) throws RemoteException;

    ISmartcardServiceChannel openLogicalChannel(byte[] bArr, byte b11, ISmartcardServiceCallback iSmartcardServiceCallback, SmartcardError smartcardError) throws RemoteException;
}

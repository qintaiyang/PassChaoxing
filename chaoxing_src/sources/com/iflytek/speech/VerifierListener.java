package com.iflytek.speech;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface VerifierListener extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Stub extends Binder implements VerifierListener {
        private static final String DESCRIPTOR = "com.iflytek.speech.VerifierListener";
        static final int TRANSACTION_onBeginOfSpeech = 2;
        static final int TRANSACTION_onCancel = 6;
        static final int TRANSACTION_onEnd = 5;
        static final int TRANSACTION_onEndOfSpeech = 3;
        static final int TRANSACTION_onError = 7;
        static final int TRANSACTION_onRegister = 4;
        static final int TRANSACTION_onVolumeChanged = 1;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Proxy implements VerifierListener {
            public static VerifierListener sDefaultImpl;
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

            @Override // com.iflytek.speech.VerifierListener
            public void onBeginOfSpeech() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(2, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onBeginOfSpeech();
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.iflytek.speech.VerifierListener
            public void onCancel() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(6, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onCancel();
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.iflytek.speech.VerifierListener
            public void onEnd(VerifierResult verifierResult, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (verifierResult != null) {
                        parcelObtain.writeInt(1);
                        verifierResult.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i11);
                    if (!this.mRemote.transact(5, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onEnd(verifierResult, i11);
                        parcelObtain.recycle();
                    } else {
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.iflytek.speech.VerifierListener
            public void onEndOfSpeech() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(3, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onEndOfSpeech();
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.iflytek.speech.VerifierListener
            public void onError(int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i11);
                    if (!this.mRemote.transact(7, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onError(i11);
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.iflytek.speech.VerifierListener
            public void onRegister(VerifierResult verifierResult) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (verifierResult != null) {
                        parcelObtain.writeInt(1);
                        verifierResult.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(4, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onRegister(verifierResult);
                        parcelObtain.recycle();
                    } else {
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.iflytek.speech.VerifierListener
            public void onVolumeChanged(int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i11);
                    if (!this.mRemote.transact(1, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onVolumeChanged(i11);
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static VerifierListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof VerifierListener)) ? new Proxy(iBinder) : (VerifierListener) iInterfaceQueryLocalInterface;
        }

        public static VerifierListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(VerifierListener verifierListener) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (verifierListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = verifierListener;
            return true;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 != 1598968902) {
                VerifierResult verifierResultCreateFromParcel = null;
                switch (i11) {
                    case 1:
                        parcel.enforceInterface(DESCRIPTOR);
                        onVolumeChanged(parcel.readInt());
                        return true;
                    case 2:
                        parcel.enforceInterface(DESCRIPTOR);
                        onBeginOfSpeech();
                        return true;
                    case 3:
                        parcel.enforceInterface(DESCRIPTOR);
                        onEndOfSpeech();
                        return true;
                    case 4:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            verifierResultCreateFromParcel = VerifierResult.CREATOR.createFromParcel(parcel);
                        }
                        onRegister(verifierResultCreateFromParcel);
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        if (parcel.readInt() != 0) {
                            verifierResultCreateFromParcel = VerifierResult.CREATOR.createFromParcel(parcel);
                        }
                        onEnd(verifierResultCreateFromParcel, parcel.readInt());
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        onCancel();
                        return true;
                    case 7:
                        parcel.enforceInterface(DESCRIPTOR);
                        onError(parcel.readInt());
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

    void onBeginOfSpeech() throws RemoteException;

    void onCancel() throws RemoteException;

    void onEnd(VerifierResult verifierResult, int i11) throws RemoteException;

    void onEndOfSpeech() throws RemoteException;

    void onError(int i11) throws RemoteException;

    void onRegister(VerifierResult verifierResult) throws RemoteException;

    void onVolumeChanged(int i11) throws RemoteException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Default implements VerifierListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.iflytek.speech.VerifierListener
        public void onBeginOfSpeech() throws RemoteException {
        }

        @Override // com.iflytek.speech.VerifierListener
        public void onCancel() throws RemoteException {
        }

        @Override // com.iflytek.speech.VerifierListener
        public void onEndOfSpeech() throws RemoteException {
        }

        @Override // com.iflytek.speech.VerifierListener
        public void onError(int i11) throws RemoteException {
        }

        @Override // com.iflytek.speech.VerifierListener
        public void onRegister(VerifierResult verifierResult) throws RemoteException {
        }

        @Override // com.iflytek.speech.VerifierListener
        public void onVolumeChanged(int i11) throws RemoteException {
        }

        @Override // com.iflytek.speech.VerifierListener
        public void onEnd(VerifierResult verifierResult, int i11) throws RemoteException {
        }
    }
}

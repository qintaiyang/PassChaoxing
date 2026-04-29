package com.iflytek.speech;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface SpeechUnderstanderListener extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Stub extends Binder implements SpeechUnderstanderListener {
        private static final String DESCRIPTOR = "com.iflytek.speech.SpeechUnderstanderListener";
        static final int TRANSACTION_onBeginOfSpeech = 2;
        static final int TRANSACTION_onEndOfSpeech = 3;
        static final int TRANSACTION_onError = 5;
        static final int TRANSACTION_onEvent = 6;
        static final int TRANSACTION_onResult = 4;
        static final int TRANSACTION_onVolumeChanged = 1;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Proxy implements SpeechUnderstanderListener {
            public static SpeechUnderstanderListener sDefaultImpl;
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

            @Override // com.iflytek.speech.SpeechUnderstanderListener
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

            @Override // com.iflytek.speech.SpeechUnderstanderListener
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

            @Override // com.iflytek.speech.SpeechUnderstanderListener
            public void onError(int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i11);
                    if (!this.mRemote.transact(5, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onError(i11);
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.iflytek.speech.SpeechUnderstanderListener
            public void onEvent(int i11, int i12, int i13, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeInt(i13);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(6, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onEvent(i11, i12, i13, bundle);
                        parcelObtain.recycle();
                    } else {
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.iflytek.speech.SpeechUnderstanderListener
            public void onResult(UnderstanderResult understanderResult) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (understanderResult != null) {
                        parcelObtain.writeInt(1);
                        understanderResult.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(4, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onResult(understanderResult);
                        parcelObtain.recycle();
                    } else {
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.iflytek.speech.SpeechUnderstanderListener
            public void onVolumeChanged(int i11, byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.mRemote.transact(1, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onVolumeChanged(i11, bArr);
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static SpeechUnderstanderListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof SpeechUnderstanderListener)) ? new Proxy(iBinder) : (SpeechUnderstanderListener) iInterfaceQueryLocalInterface;
        }

        public static SpeechUnderstanderListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(SpeechUnderstanderListener speechUnderstanderListener) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (speechUnderstanderListener == null) {
                return false;
            }
            Proxy.sDefaultImpl = speechUnderstanderListener;
            return true;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 != 1598968902) {
                UnderstanderResult understanderResultCreateFromParcel = null;
                Bundle bundle = null;
                switch (i11) {
                    case 1:
                        parcel.enforceInterface(DESCRIPTOR);
                        onVolumeChanged(parcel.readInt(), parcel.createByteArray());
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
                            understanderResultCreateFromParcel = UnderstanderResult.CREATOR.createFromParcel(parcel);
                        }
                        onResult(understanderResultCreateFromParcel);
                        return true;
                    case 5:
                        parcel.enforceInterface(DESCRIPTOR);
                        onError(parcel.readInt());
                        return true;
                    case 6:
                        parcel.enforceInterface(DESCRIPTOR);
                        int i13 = parcel.readInt();
                        int i14 = parcel.readInt();
                        int i15 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        onEvent(i13, i14, i15, bundle);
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

    void onEndOfSpeech() throws RemoteException;

    void onError(int i11) throws RemoteException;

    void onEvent(int i11, int i12, int i13, Bundle bundle) throws RemoteException;

    void onResult(UnderstanderResult understanderResult) throws RemoteException;

    void onVolumeChanged(int i11, byte[] bArr) throws RemoteException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Default implements SpeechUnderstanderListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.iflytek.speech.SpeechUnderstanderListener
        public void onBeginOfSpeech() throws RemoteException {
        }

        @Override // com.iflytek.speech.SpeechUnderstanderListener
        public void onEndOfSpeech() throws RemoteException {
        }

        @Override // com.iflytek.speech.SpeechUnderstanderListener
        public void onError(int i11) throws RemoteException {
        }

        @Override // com.iflytek.speech.SpeechUnderstanderListener
        public void onResult(UnderstanderResult understanderResult) throws RemoteException {
        }

        @Override // com.iflytek.speech.SpeechUnderstanderListener
        public void onVolumeChanged(int i11, byte[] bArr) throws RemoteException {
        }

        @Override // com.iflytek.speech.SpeechUnderstanderListener
        public void onEvent(int i11, int i12, int i13, Bundle bundle) throws RemoteException {
        }
    }
}

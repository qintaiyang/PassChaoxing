package com.iflytek.speech.aidl;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.iflytek.speech.SpeechUnderstanderListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface ISpeechUnderstander extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Stub extends Binder implements ISpeechUnderstander {
        private static final String DESCRIPTOR = "com.iflytek.speech.aidl.ISpeechUnderstander";
        static final int TRANSACTION_cancel = 3;
        static final int TRANSACTION_isUnderstanding = 4;
        static final int TRANSACTION_startUnderstanding = 1;
        static final int TRANSACTION_stopUnderstanding = 2;
        static final int TRANSACTION_writeAudio = 5;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Proxy implements ISpeechUnderstander {
            public static ISpeechUnderstander sDefaultImpl;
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

            @Override // com.iflytek.speech.aidl.ISpeechUnderstander
            public void cancel(SpeechUnderstanderListener speechUnderstanderListener) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (speechUnderstanderListener != null) {
                        iBinderAsBinder = speechUnderstanderListener.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().cancel(speechUnderstanderListener);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.iflytek.speech.aidl.ISpeechUnderstander
            public boolean isUnderstanding() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    boolean z11 = false;
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isUnderstanding();
                    }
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

            @Override // com.iflytek.speech.aidl.ISpeechUnderstander
            public void startUnderstanding(Intent intent, SpeechUnderstanderListener speechUnderstanderListener) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (speechUnderstanderListener != null) {
                        iBinderAsBinder = speechUnderstanderListener.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().startUnderstanding(intent, speechUnderstanderListener);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.iflytek.speech.aidl.ISpeechUnderstander
            public void stopUnderstanding(SpeechUnderstanderListener speechUnderstanderListener) throws RemoteException {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (speechUnderstanderListener != null) {
                        iBinderAsBinder = speechUnderstanderListener.asBinder();
                    } else {
                        iBinderAsBinder = null;
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().stopUnderstanding(speechUnderstanderListener);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.iflytek.speech.aidl.ISpeechUnderstander
            public void writeAudio(Intent intent, byte[] bArr, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (intent != null) {
                        parcelObtain.writeInt(1);
                        intent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().writeAudio(intent, bArr, i11, i12);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        public static ISpeechUnderstander asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISpeechUnderstander)) ? new Proxy(iBinder) : (ISpeechUnderstander) iInterfaceQueryLocalInterface;
        }

        public static ISpeechUnderstander getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ISpeechUnderstander iSpeechUnderstander) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iSpeechUnderstander == null) {
                return false;
            }
            Proxy.sDefaultImpl = iSpeechUnderstander;
            return true;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 != 1598968902) {
                Intent intent = null;
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                if (i11 != 5) {
                                    return super.onTransact(i11, parcel, parcel2, i12);
                                }
                                parcel.enforceInterface(DESCRIPTOR);
                                if (parcel.readInt() != 0) {
                                    intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                                }
                                writeAudio(intent, parcel.createByteArray(), parcel.readInt(), parcel.readInt());
                                parcel2.writeNoException();
                                return true;
                            }
                            parcel.enforceInterface(DESCRIPTOR);
                            boolean zIsUnderstanding = isUnderstanding();
                            parcel2.writeNoException();
                            parcel2.writeInt(zIsUnderstanding ? 1 : 0);
                            return true;
                        }
                        parcel.enforceInterface(DESCRIPTOR);
                        cancel(SpeechUnderstanderListener.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    }
                    parcel.enforceInterface(DESCRIPTOR);
                    stopUnderstanding(SpeechUnderstanderListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                }
                parcel.enforceInterface(DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                }
                startUnderstanding(intent, SpeechUnderstanderListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeString(DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    void cancel(SpeechUnderstanderListener speechUnderstanderListener) throws RemoteException;

    boolean isUnderstanding() throws RemoteException;

    void startUnderstanding(Intent intent, SpeechUnderstanderListener speechUnderstanderListener) throws RemoteException;

    void stopUnderstanding(SpeechUnderstanderListener speechUnderstanderListener) throws RemoteException;

    void writeAudio(Intent intent, byte[] bArr, int i11, int i12) throws RemoteException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Default implements ISpeechUnderstander {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.iflytek.speech.aidl.ISpeechUnderstander
        public boolean isUnderstanding() throws RemoteException {
            return false;
        }

        @Override // com.iflytek.speech.aidl.ISpeechUnderstander
        public void cancel(SpeechUnderstanderListener speechUnderstanderListener) throws RemoteException {
        }

        @Override // com.iflytek.speech.aidl.ISpeechUnderstander
        public void stopUnderstanding(SpeechUnderstanderListener speechUnderstanderListener) throws RemoteException {
        }

        @Override // com.iflytek.speech.aidl.ISpeechUnderstander
        public void startUnderstanding(Intent intent, SpeechUnderstanderListener speechUnderstanderListener) throws RemoteException {
        }

        @Override // com.iflytek.speech.aidl.ISpeechUnderstander
        public void writeAudio(Intent intent, byte[] bArr, int i11, int i12) throws RemoteException {
        }
    }
}

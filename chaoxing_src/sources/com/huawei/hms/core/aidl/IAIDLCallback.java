package com.huawei.hms.core.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface IAIDLCallback extends IInterface {
    public static final String DESCRIPTOR = "com.huawei.hms.core.aidl.IAIDLCallback";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Stub extends Binder implements IAIDLCallback {
        static final int TRANSACTION_call = 1;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.huawei.hms.core.aidl.IAIDLCallback$Stub$a */
        public static class C27308a implements IAIDLCallback {

            /* renamed from: b */
            public static IAIDLCallback f102890b;

            /* renamed from: a */
            private IBinder f102891a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f102891a;
            }

            public C27308a(IBinder iBinder) {
                this.f102891a = iBinder;
            }

            @Override // com.huawei.hms.core.aidl.IAIDLCallback
            public void call(DataBuffer dataBuffer) throws RemoteException {
                NBSRunnableInstrumentation.preRunMethod(this);
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAIDLCallback.DESCRIPTOR);
                    if (dataBuffer != null) {
                        parcelObtain.writeInt(1);
                        dataBuffer.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f102891a.transact(1, parcelObtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().call(dataBuffer);
                    }
                    parcelObtain.recycle();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
        }

        public static IAIDLCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IAIDLCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAIDLCallback)) ? new C27308a(iBinder) : (IAIDLCallback) iInterfaceQueryLocalInterface;
        }

        public static IAIDLCallback getDefaultImpl() {
            return C27308a.f102890b;
        }

        public static boolean setDefaultImpl(IAIDLCallback iAIDLCallback) {
            if (C27308a.f102890b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iAIDLCallback == null) {
                return false;
            }
            C27308a.f102890b = iAIDLCallback;
            return true;
        }

        public Stub() {
            attachInterface(this, IAIDLCallback.DESCRIPTOR);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            DataBuffer dataBufferCreateFromParcel;
            if (i11 != 1598968902) {
                if (i11 != 1) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                parcel.enforceInterface(IAIDLCallback.DESCRIPTOR);
                if (parcel.readInt() != 0) {
                    dataBufferCreateFromParcel = DataBuffer.CREATOR.createFromParcel(parcel);
                } else {
                    dataBufferCreateFromParcel = null;
                }
                call(dataBufferCreateFromParcel);
                return true;
            }
            parcel2.writeString(IAIDLCallback.DESCRIPTOR);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    void call(DataBuffer dataBuffer) throws RemoteException;
}

package androidx.test.runner.internal.deps.aidl;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class BaseProxy implements IInterface {
    private final String mDescriptor;
    private final IBinder mRemote;

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.mRemote;
    }

    public void transactOneway(int code, Parcel in2) throws RemoteException {
        try {
            this.mRemote.transact(code, in2, null, 1);
        } finally {
            in2.recycle();
        }
    }

    public BaseProxy(IBinder remote, String descriptor) {
        this.mRemote = remote;
        this.mDescriptor = descriptor;
    }

    public Parcel obtainAndWriteInterfaceToken() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.mDescriptor);
        return parcelObtain;
    }

    public Parcel transactAndReadException(int code, Parcel in2) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.mRemote.transact(code, in2, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e11) {
                parcelObtain.recycle();
                throw e11;
            }
        } finally {
            in2.recycle();
        }
    }

    public void transactAndReadExceptionReturnVoid(int code, Parcel in2) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.mRemote.transact(code, in2, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            in2.recycle();
            parcelObtain.recycle();
        }
    }
}

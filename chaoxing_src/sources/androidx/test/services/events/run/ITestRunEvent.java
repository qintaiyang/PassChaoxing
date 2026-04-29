package androidx.test.services.events.run;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.test.runner.internal.deps.aidl.BaseProxy;
import androidx.test.runner.internal.deps.aidl.BaseStub;
import androidx.test.runner.internal.deps.aidl.Codecs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface ITestRunEvent extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Stub extends BaseStub implements ITestRunEvent {
        private static final String DESCRIPTOR = "androidx.test.services.events.run.ITestRunEvent";
        static final int TRANSACTION_send = 1;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Proxy extends BaseProxy implements ITestRunEvent {
            public Proxy(IBinder remote) {
                super(remote, Stub.DESCRIPTOR);
            }

            @Override // androidx.test.services.events.run.ITestRunEvent
            public void send(TestRunEvent testRunEvent) throws RemoteException {
                Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                Codecs.writeParcelable(parcelObtainAndWriteInterfaceToken, testRunEvent);
                transactAndReadExceptionReturnVoid(1, parcelObtainAndWriteInterfaceToken);
            }
        }

        @Override // androidx.test.runner.internal.deps.aidl.BaseStub
        public boolean dispatchTransaction(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code != 1) {
                return false;
            }
            TestRunEvent testRunEvent = (TestRunEvent) Codecs.createParcelable(data, TestRunEvent.CREATOR);
            enforceNoDataAvail(data);
            send(testRunEvent);
            reply.writeNoException();
            return true;
        }

        public Stub() {
            super(DESCRIPTOR);
        }

        public static ITestRunEvent asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(DESCRIPTOR);
            return iInterfaceQueryLocalInterface instanceof ITestRunEvent ? (ITestRunEvent) iInterfaceQueryLocalInterface : new Proxy(obj);
        }
    }

    void send(TestRunEvent testRunEvent) throws RemoteException;
}

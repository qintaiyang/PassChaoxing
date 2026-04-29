package androidx.test.services.events.discovery;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.test.runner.internal.deps.aidl.BaseProxy;
import androidx.test.runner.internal.deps.aidl.BaseStub;
import androidx.test.runner.internal.deps.aidl.Codecs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface ITestDiscoveryEvent extends IInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Stub extends BaseStub implements ITestDiscoveryEvent {
        private static final String DESCRIPTOR = "androidx.test.services.events.discovery.ITestDiscoveryEvent";
        static final int TRANSACTION_send = 1;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Proxy extends BaseProxy implements ITestDiscoveryEvent {
            public Proxy(IBinder remote) {
                super(remote, Stub.DESCRIPTOR);
            }

            @Override // androidx.test.services.events.discovery.ITestDiscoveryEvent
            public void send(TestDiscoveryEvent testDiscoveryEvent) throws RemoteException {
                Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                Codecs.writeParcelable(parcelObtainAndWriteInterfaceToken, testDiscoveryEvent);
                transactAndReadExceptionReturnVoid(1, parcelObtainAndWriteInterfaceToken);
            }
        }

        @Override // androidx.test.runner.internal.deps.aidl.BaseStub
        public boolean dispatchTransaction(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code != 1) {
                return false;
            }
            TestDiscoveryEvent testDiscoveryEvent = (TestDiscoveryEvent) Codecs.createParcelable(data, TestDiscoveryEvent.CREATOR);
            enforceNoDataAvail(data);
            send(testDiscoveryEvent);
            reply.writeNoException();
            return true;
        }

        public Stub() {
            super(DESCRIPTOR);
        }

        public static ITestDiscoveryEvent asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(DESCRIPTOR);
            return iInterfaceQueryLocalInterface instanceof ITestDiscoveryEvent ? (ITestDiscoveryEvent) iInterfaceQueryLocalInterface : new Proxy(obj);
        }
    }

    void send(TestDiscoveryEvent testDiscoveryEvent) throws RemoteException;
}

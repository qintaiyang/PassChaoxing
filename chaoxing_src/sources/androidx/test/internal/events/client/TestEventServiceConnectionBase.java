package androidx.test.internal.events.client;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.test.internal.util.Checks;
import com.alibaba.android.arouter.utils.C3734b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class TestEventServiceConnectionBase<T extends IInterface> implements TestEventServiceConnection {
    private static final String TAG = "ConnectionBase";

    @NonNull
    private final TestEventClientConnectListener listener;

    @NonNull
    private final ServiceFromBinder<T> serviceFromBinder;

    @NonNull
    private final String serviceName;

    @Nullable
    private final String servicePackageName;

    @Nullable
    public T service = null;
    private final ServiceConnection connection = new ServiceConnection() { // from class: androidx.test.internal.events.client.TestEventServiceConnectionBase.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            TestEventServiceConnectionBase testEventServiceConnectionBase = TestEventServiceConnectionBase.this;
            testEventServiceConnectionBase.service = (T) testEventServiceConnectionBase.serviceFromBinder.asInterface(iBinder);
            Log.d(TestEventServiceConnectionBase.TAG, "Connected to " + TestEventServiceConnectionBase.this.serviceName);
            TestEventServiceConnectionBase.this.listener.onTestEventClientConnect();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName className) {
            TestEventServiceConnectionBase testEventServiceConnectionBase = TestEventServiceConnectionBase.this;
            testEventServiceConnectionBase.service = null;
            Log.d(TestEventServiceConnectionBase.TAG, "Disconnected from " + testEventServiceConnectionBase.serviceName);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ServiceFromBinder<T extends IInterface> {
        T asInterface(IBinder binder);
    }

    @NonNull
    @VisibleForTesting
    public static String getServiceNameOnly(@NonNull String serviceName) {
        String[] strArrSplit = serviceName.split("/");
        if (strArrSplit.length != 2) {
            if (strArrSplit.length == 1) {
                return strArrSplit[0];
            }
            throw new IllegalArgumentException("Invalid serviceName [" + serviceName + "]");
        }
        if (!strArrSplit[1].startsWith(C3734b.f7400h)) {
            return strArrSplit[1];
        }
        return strArrSplit[0] + strArrSplit[1];
    }

    @Nullable
    @VisibleForTesting
    public static String getServicePackage(@NonNull String serviceName) {
        String[] strArrSplit = serviceName.split("/");
        if (strArrSplit.length >= 2) {
            return strArrSplit[0];
        }
        return null;
    }

    @Override // androidx.test.internal.events.client.TestEventServiceConnection
    public void connect(@NonNull Context context) {
        Intent intent = new Intent(this.serviceName);
        intent.setPackage(this.servicePackageName);
        if (context.bindService(intent, this.connection, 1)) {
            return;
        }
        throw new IllegalStateException("Cannot connect to " + this.serviceName);
    }

    public TestEventServiceConnectionBase(@NonNull String serviceName, @NonNull ServiceFromBinder<T> serviceFromBinder, @NonNull TestEventClientConnectListener listener) {
        this.serviceName = (String) Checks.checkNotNull(getServiceNameOnly(serviceName), "serviceName cannot be null");
        this.servicePackageName = (String) Checks.checkNotNull(getServicePackage(serviceName), "servicePackageName cannot be null");
        this.listener = (TestEventClientConnectListener) Checks.checkNotNull(listener, "listener cannot be null");
        this.serviceFromBinder = (ServiceFromBinder) Checks.checkNotNull(serviceFromBinder, "serviceFromBinder cannot be null");
    }
}

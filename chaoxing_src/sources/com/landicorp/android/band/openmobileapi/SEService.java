package com.landicorp.android.band.openmobileapi;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.landicorp.android.band.openmobileapi.service.IRemoteTerminalConnectCallback;
import com.landicorp.android.band.openmobileapi.service.ISmartcardService;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceCallback;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceReader;
import com.landicorp.android.band.openmobileapi.service.SmartcardError;
import com.landicorp.android.band.openmobileapi.service.SmartcardService;
import com.umeng.socialize.common.SocializeConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SEService {
    private static final String SERVICE_TAG = "SEService";
    private CallBack mCallerCallback;
    private ServiceConnection mConnection;
    private final Context mContext;
    private Map<String, Reader> mReaders;
    private IRemoteTerminalConnectCallback mRemoteTerminalConnectCallback;
    private volatile ISmartcardService mSmartcardService;
    private final Object mLock = new Object();
    private final ISmartcardServiceCallback mCallback = new ISmartcardServiceCallback.Stub() { // from class: com.landicorp.android.band.openmobileapi.SEService.1
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CallBack {
        void serviceConnectFailed();

        void serviceConnected(SEService sEService);
    }

    private ISmartcardServiceReader getReader(String str) throws IllegalStateException, UnsupportedOperationException, IOException, SecurityException, NoSuchElementException, IllegalArgumentException, NullPointerException {
        try {
            SmartcardError smartcardError = new SmartcardError();
            ISmartcardServiceReader reader = this.mSmartcardService.getReader(str, smartcardError);
            if (!smartcardError.isSet()) {
                return reader;
            }
            smartcardError.throwException();
            return reader;
        } catch (RemoteException e11) {
            throw new IllegalStateException(e11.getMessage());
        }
    }

    private void initReadersMap() {
        try {
            String[] readers = this.mSmartcardService.getReaders();
            this.mReaders = new HashMap();
            for (String str : readers) {
                try {
                    this.mReaders.put(str, new Reader(this, getReader(str), str));
                } catch (Exception e11) {
                    Log.w(SERVICE_TAG, "Error adding reader " + str, e11);
                }
            }
        } catch (RemoteException e12) {
            throw new IllegalStateException(e12);
        }
    }

    private Reader[] sortReaders() {
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        int i12 = 1;
        while (true) {
            Reader reader = this.mReaders.get("SIM" + i12);
            if (reader == null) {
                break;
            }
            arrayList.add(reader);
            i12++;
        }
        int i13 = 1;
        while (true) {
            Reader reader2 = this.mReaders.get("eSE" + i13);
            if (reader2 == null) {
                break;
            }
            arrayList.add(reader2);
            i13++;
        }
        while (true) {
            Reader reader3 = this.mReaders.get(ClarityItem.f95265SD + i11);
            if (reader3 == null) {
                break;
            }
            arrayList.add(reader3);
            i11++;
        }
        for (Reader reader4 : this.mReaders.values()) {
            if (!arrayList.contains(reader4)) {
                arrayList.add(reader4);
            }
        }
        return (Reader[]) arrayList.toArray(new Reader[arrayList.size()]);
    }

    public ISmartcardServiceCallback getCallback() {
        return this.mCallback;
    }

    public Reader[] getReaders() throws IllegalStateException, NullPointerException {
        if (this.mSmartcardService == null) {
            throw new IllegalStateException("service not connected to system");
        }
        if (this.mReaders == null) {
            initReadersMap();
        }
        return sortReaders();
    }

    public String getVersion() {
        return SocializeConstants.PROTOCOL_VERSON;
    }

    public boolean isConnected() {
        return this.mSmartcardService != null;
    }

    public void shutdown() {
        Map<String, Reader> map;
        synchronized (this.mLock) {
            if (this.mSmartcardService != null && (map = this.mReaders) != null) {
                Iterator<Reader> it = map.values().iterator();
                while (it.hasNext()) {
                    try {
                        it.next().closeSessions();
                    } catch (Exception unused) {
                    }
                }
            }
            try {
                this.mContext.unbindService(this.mConnection);
            } catch (IllegalArgumentException unused2) {
            }
            this.mSmartcardService = null;
        }
    }

    public SEService(Context context, CallBack callBack) throws InterruptedException {
        if (context != null) {
            this.mContext = context;
            this.mCallerCallback = callBack;
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            this.mConnection = new ServiceConnection() { // from class: com.landicorp.android.band.openmobileapi.SEService.2
                @Override // android.content.ServiceConnection
                public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    SEService.this.mSmartcardService = ISmartcardService.Stub.asInterface(iBinder);
                    try {
                        SEService sEService = SEService.this;
                        final CountDownLatch countDownLatch2 = countDownLatch;
                        sEService.mRemoteTerminalConnectCallback = new IRemoteTerminalConnectCallback.Stub() { // from class: com.landicorp.android.band.openmobileapi.SEService.2.1
                            @Override // com.landicorp.android.band.openmobileapi.service.IRemoteTerminalConnectCallback
                            public void remoteTerminalConnectFailed() throws RemoteException {
                                Log.v(SEService.SERVICE_TAG, "Service Connect Terminal Failed");
                                SEService.this.mSmartcardService.unregisterCallback(this);
                                SEService.this.mSmartcardService = null;
                                if (SEService.this.mCallerCallback != null) {
                                    SEService.this.mCallerCallback.serviceConnectFailed();
                                }
                                CountDownLatch countDownLatch3 = countDownLatch2;
                                if (countDownLatch3 != null) {
                                    countDownLatch3.countDown();
                                }
                            }

                            @Override // com.landicorp.android.band.openmobileapi.service.IRemoteTerminalConnectCallback
                            public void remoteTerminalConnectSuccess() throws RemoteException {
                                Log.v(SEService.SERVICE_TAG, "Service Connect Terminal Success");
                                SEService.this.mSmartcardService.unregisterCallback(this);
                                if (SEService.this.mCallerCallback != null) {
                                    SEService.this.mCallerCallback.serviceConnected(SEService.this);
                                }
                                CountDownLatch countDownLatch3 = countDownLatch2;
                                if (countDownLatch3 != null) {
                                    countDownLatch3.countDown();
                                }
                            }
                        };
                        SEService.this.mSmartcardService.registerTerminalConnectCallback(SEService.this.mRemoteTerminalConnectCallback);
                        SEService.this.mSmartcardService.connectTerminal();
                    } catch (RemoteException unused) {
                        Log.v(SEService.SERVICE_TAG, "Service RegisterTerminalFailed Exception");
                        SEService.this.mSmartcardService = null;
                        if (SEService.this.mCallerCallback != null) {
                            SEService.this.mCallerCallback.serviceConnectFailed();
                        }
                        CountDownLatch countDownLatch3 = countDownLatch;
                        if (countDownLatch3 != null) {
                            countDownLatch3.countDown();
                        }
                    }
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    if (SEService.this.mRemoteTerminalConnectCallback != null) {
                        try {
                            SEService.this.mSmartcardService.unregisterCallback(SEService.this.mRemoteTerminalConnectCallback);
                        } catch (RemoteException unused) {
                        }
                        SEService.this.mRemoteTerminalConnectCallback = null;
                    }
                    if (SEService.this.mCallerCallback != null) {
                        SEService.this.mCallerCallback.serviceConnectFailed();
                    }
                    CountDownLatch countDownLatch2 = countDownLatch;
                    if (countDownLatch2 != null) {
                        countDownLatch2.countDown();
                    }
                    SEService.this.mSmartcardService = null;
                    Log.v(SEService.SERVICE_TAG, "Service onServiceDisconnected");
                }
            };
            Intent intent = new Intent(context, (Class<?>) SmartcardService.class);
            intent.setAction("org.simalliance.openmobileapi.BIND_SERVICE");
            boolean zBindService = context.bindService(intent, this.mConnection, 1);
            Log.v(SERVICE_TAG, "bindingSuccessful: " + zBindService);
            if (!zBindService) {
                this.mSmartcardService = null;
                CallBack callBack2 = this.mCallerCallback;
                if (callBack2 != null) {
                    callBack2.serviceConnectFailed();
                    return;
                }
                return;
            }
            try {
                countDownLatch.await();
                return;
            } catch (InterruptedException unused) {
                this.mSmartcardService = null;
                if (this.mCallerCallback != null) {
                    this.mCallerCallback.serviceConnectFailed();
                    return;
                }
                return;
            }
        }
        throw new NullPointerException("context must not be null");
    }
}

package com.baidu.speech.core;

import android.util.Log;
import com.baidu.speech.core.BDSSDKLoader;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BDSCoreJniInterface implements BDSSDKLoader.BDSSDKInterface {
    private static HashMap<String, WeakReference<BDSCoreJniInterface>> s_sdkInstances = new HashMap<>();
    private WeakReference<BDSSDKLoader.BDSCoreEventListener> m_observer;
    private String m_sdkHandle;

    private native void EchoMessage(BDSMessage bDSMessage, String str);

    private native int Post(BDSMessage bDSMessage, String str);

    private native void ReleaseInstance(String str);

    private static native String initCoreSDK(String str);

    @Override // com.baidu.speech.core.BDSSDKLoader.BDSSDKInterface
    public void EchoMessage(BDSMessage bDSMessage) {
        EchoMessage(bDSMessage, this.m_sdkHandle);
    }

    private static void addInstance(String str, BDSCoreJniInterface bDSCoreJniInterface) {
        WeakReference<BDSCoreJniInterface> weakReference = new WeakReference<>(bDSCoreJniInterface);
        synchronized (s_sdkInstances) {
            s_sdkInstances.put(str, weakReference);
        }
    }

    private static BDSCoreJniInterface findInstance(String str) {
        synchronized (s_sdkInstances) {
            try {
                WeakReference<BDSCoreJniInterface> weakReference = s_sdkInstances.get(str);
                if (weakReference == null) {
                    return null;
                }
                BDSCoreJniInterface bDSCoreJniInterface = weakReference.get();
                if (bDSCoreJniInterface == null) {
                    removeInstance(str);
                }
                return bDSCoreJniInterface;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void removeInstance(String str) {
        synchronized (s_sdkInstances) {
            s_sdkInstances.remove(str);
        }
    }

    @Override // com.baidu.speech.core.BDSSDKLoader.BDSSDKInterface
    public boolean instanceInitialized() {
        String str = this.m_sdkHandle;
        return str != null && str.length() > 0;
    }

    @Override // com.baidu.speech.core.BDSSDKLoader.BDSSDKInterface
    public int postMessage(BDSMessage bDSMessage) {
        return Post(bDSMessage, this.m_sdkHandle);
    }

    @Override // com.baidu.speech.core.BDSSDKLoader.BDSSDKInterface
    public void setListener(BDSSDKLoader.BDSCoreEventListener bDSCoreEventListener) {
        this.m_observer = new WeakReference<>(bDSCoreEventListener);
    }

    public static BDSCoreJniInterface getNewSDK(String str) {
        String strInitCoreSDK = initCoreSDK(str);
        if (strInitCoreSDK != null && strInitCoreSDK.length() > 0) {
            BDSCoreJniInterface bDSCoreJniInterface = new BDSCoreJniInterface();
            bDSCoreJniInterface.m_sdkHandle = strInitCoreSDK;
            addInstance(strInitCoreSDK, bDSCoreJniInterface);
            return bDSCoreJniInterface;
        }
        return null;
    }

    private static void receiveCoreEvent(String str, BDSMessage bDSMessage) {
        StringBuilder sb2;
        String str2;
        BDSCoreJniInterface bDSCoreJniInterfaceFindInstance = findInstance(str);
        if (bDSCoreJniInterfaceFindInstance != null) {
            BDSSDKLoader.BDSCoreEventListener bDSCoreEventListener = bDSCoreJniInterfaceFindInstance.m_observer.get();
            if (bDSCoreEventListener != null) {
                bDSCoreEventListener.receiveCoreEvent(bDSMessage, bDSCoreJniInterfaceFindInstance);
                return;
            } else {
                sb2 = new StringBuilder();
                str2 = "Listener is null for instance id ";
            }
        } else {
            sb2 = new StringBuilder();
            str2 = "Can't find instance for id ";
        }
        sb2.append(str2);
        sb2.append(str);
        Log.e("core event", sb2.toString());
    }

    @Override // com.baidu.speech.core.BDSSDKLoader.BDSSDKInterface
    public void release() {
        if (instanceInitialized()) {
            ReleaseInstance(this.m_sdkHandle);
        }
        removeInstance(this.m_sdkHandle);
    }
}

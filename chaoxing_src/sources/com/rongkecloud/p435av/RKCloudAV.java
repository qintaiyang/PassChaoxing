package com.rongkecloud.p435av;

import com.rongkecloud.p435av.impl.RKCloudAVManagerImpl;
import com.rongkecloud.p435av.interfaces.RKCloudAVNewCallCallBack;
import com.rongkecloud.p435av.interfaces.RKCloudAVStateCallBack;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudAV {
    private static final String TAG = "RKCloudAV";
    public static RKCloudAVManager rkCloudAVManager;

    public static void setRKCloudAVStateCallBack(RKCloudAVStateCallBack rKCloudAVStateCallBack) {
        RKCloudAVManager rKCloudAVManager = rkCloudAVManager;
        if (rKCloudAVManager != null) {
            rKCloudAVManager.setRKCloudAVStateCallBack(rKCloudAVStateCallBack);
        }
    }

    public static void unInit() {
        if (rkCloudAVManager != null) {
            RKCloudAVManagerImpl.getInstance().unInit();
            rkCloudAVManager = null;
        }
    }

    private RKCloudAV() {
    }

    public static void init(RKCloudAVNewCallCallBack rKCloudAVNewCallCallBack) {
        if (!RKCloud.isSDKInitSuccess()) {
            RKCloudLog.m121570w(TAG, "RKCloudAV init was called, but not Initialization.");
            return;
        }
        RKCloudAVManagerImpl rKCloudAVManagerImpl = RKCloudAVManagerImpl.getInstance();
        rkCloudAVManager = rKCloudAVManagerImpl;
        rKCloudAVManagerImpl.setNewCallCallBack(rKCloudAVNewCallCallBack);
        RKCloudAVManagerImpl.getInstance().init();
    }
}

package com.rongkecloud.multiVoice;

import com.rongkecloud.multiVoice.impl.RKCloudMeetingManagerImpl;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudMeeting {
    private static final String TAG = "RKCloudMeeting";
    public static RKCloudMeetingManagerImpl rkCloudMeetingManager;

    public static void unInit() {
        if (rkCloudMeetingManager != null) {
            RKCloudMeetingManagerImpl.getInnerInstance().unInit();
            rkCloudMeetingManager = null;
        }
    }

    private RKCloudMeeting() {
    }

    public static void init() {
        if (!RKCloud.isSDKInitSuccess()) {
            RKCloudLog.m121570w(TAG, "RKCloud has not been init.");
            return;
        }
        RKCloudMeetingManagerImpl innerInstance = RKCloudMeetingManagerImpl.getInnerInstance();
        rkCloudMeetingManager = innerInstance;
        innerInstance.init();
    }
}

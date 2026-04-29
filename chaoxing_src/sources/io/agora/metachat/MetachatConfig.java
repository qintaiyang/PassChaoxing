package io.agora.metachat;

import io.agora.base.internal.CalledByNative;
import io.agora.rtc2.RtcEngine;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MetachatConfig {
    public RtcEngine mRtcEngine = null;
    public String mAppId = "";
    public String mToken = "";
    public String mLocalDownloadPath = "";
    public MetachatUserInfo mUserInfo = new MetachatUserInfo();
    public IMetachatEventHandler mEventHandler = null;

    @CalledByNative
    public String getAppId() {
        return this.mAppId;
    }

    @CalledByNative
    public IMetachatEventHandler getEventHandler() {
        return this.mEventHandler;
    }

    @CalledByNative
    public String getLocalDownloadPath() {
        return this.mLocalDownloadPath;
    }

    @CalledByNative
    public String getToken() {
        return this.mToken;
    }

    @CalledByNative
    public MetachatUserInfo getUserInfo() {
        return this.mUserInfo;
    }
}

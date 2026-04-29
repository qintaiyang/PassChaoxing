package io.agora.rtc2.video;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ChannelMediaInfo {
    public String channelName;
    public String token;
    public int uid;

    @CalledByNative
    public String getChannelName() {
        return this.channelName;
    }

    @CalledByNative
    public String getToken() {
        return this.token;
    }

    @CalledByNative
    public int getUid() {
        return this.uid;
    }

    public ChannelMediaInfo(String channelName, String token, int uid) {
        this.channelName = channelName;
        this.token = token;
        this.uid = uid;
    }
}

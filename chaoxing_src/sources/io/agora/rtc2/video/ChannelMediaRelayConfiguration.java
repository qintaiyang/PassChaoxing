package io.agora.rtc2.video;

import java.util.HashMap;
import java.util.Map;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ChannelMediaRelayConfiguration {
    private Map<String, ChannelMediaInfo> destInfos;
    private ChannelMediaInfo srcInfo;

    public Map<String, ChannelMediaInfo> getDestChannelMediaInfos() {
        return this.destInfos;
    }

    public ChannelMediaInfo getSrcChannelMediaInfo() {
        return this.srcInfo;
    }

    public void removeDestChannelInfo(String channelName) {
        this.destInfos.remove(channelName);
    }

    public void setDestChannelInfo(String channelName, ChannelMediaInfo destInfo) {
        if (this.destInfos.size() < 4) {
            this.destInfos.put(channelName, destInfo);
        }
    }

    public void setSrcChannelInfo(ChannelMediaInfo srcInfo) {
        this.srcInfo = srcInfo;
    }

    public ChannelMediaRelayConfiguration() {
        this.srcInfo = null;
        this.destInfos = null;
        this.destInfos = new HashMap();
        this.srcInfo = new ChannelMediaInfo(null, null, 0);
    }
}

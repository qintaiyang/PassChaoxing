package io.agora.mediaplayer.data;

import io.agora.base.internal.CalledByNative;
import io.agora.mediaplayer.IMediaPlayerCustomDataProvider;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MediaPlayerSource {
    Boolean isAgoraSource;
    Boolean isLiveSource;
    long startPos = 0;
    boolean enableCache = false;
    boolean enableMultiAudioTrack = false;
    String url = null;
    String uri = null;
    boolean autoPlay = true;
    IMediaPlayerCustomDataProvider provider = null;

    @CalledByNative
    public IMediaPlayerCustomDataProvider getProvider() {
        return this.provider;
    }

    @CalledByNative
    public long getStartPos() {
        return this.startPos;
    }

    @CalledByNative
    public String getUri() {
        return this.uri;
    }

    @CalledByNative
    public String getUrl() {
        return this.url;
    }

    @CalledByNative
    public Boolean isAgoraSource() {
        return this.isAgoraSource;
    }

    @CalledByNative
    public boolean isAutoPlay() {
        return this.autoPlay;
    }

    @CalledByNative
    public boolean isEnableCache() {
        return this.enableCache;
    }

    @CalledByNative
    public boolean isEnableMultiAudioTrack() {
        return this.enableMultiAudioTrack;
    }

    @CalledByNative
    public Boolean isLiveSource() {
        return this.isLiveSource;
    }

    public void setAutoPlay(boolean autoPlay) {
        this.autoPlay = autoPlay;
    }

    public void setEnableCache(boolean enableCache) {
        this.enableCache = enableCache;
    }

    public void setEnableMultiAudioTrack(boolean enableMultiAudioTrack) {
        this.enableMultiAudioTrack = enableMultiAudioTrack;
    }

    public void setProvider(IMediaPlayerCustomDataProvider provider) {
        this.provider = provider;
    }

    public void setStartPos(long startPos) {
        this.startPos = startPos;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("MediaPlayerSource{url='");
        sb2.append(this.url);
        sb2.append('\'');
        sb2.append(", uri='");
        sb2.append(this.uri);
        sb2.append('\'');
        sb2.append(", startPos=");
        sb2.append(this.startPos);
        sb2.append(", enableCache=");
        sb2.append(this.enableCache);
        sb2.append(", autoPlay=");
        sb2.append(this.autoPlay);
        sb2.append(", enableMultiAudioTrack=");
        sb2.append(this.enableMultiAudioTrack);
        sb2.append(", isLiveSource=");
        Boolean bool = this.isLiveSource;
        Boolean bool2 = null;
        if (bool != null) {
            bool.booleanValue();
        } else {
            bool = null;
        }
        sb2.append(bool);
        sb2.append(", isAgoraSource=");
        Boolean bool3 = this.isAgoraSource;
        if (bool3 != null) {
            bool3.booleanValue();
            bool2 = bool3;
        }
        sb2.append(bool2);
        sb2.append(", provider=");
        sb2.append(this.provider);
        sb2.append('}');
        return sb2.toString();
    }

    public void enableAgoraSource(boolean isAgoraSource) {
        this.isAgoraSource = Boolean.valueOf(isAgoraSource);
    }

    public void enableLiveSource(boolean isLiveSource) {
        this.isLiveSource = Boolean.valueOf(isLiveSource);
    }
}

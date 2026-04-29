package io.agora.musiccontentcenter;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MusicContentCenterConfiguration {
    public String appId;
    public IMusicContentCenterEventHandler eventHandler;
    public int maxCacheSize;
    public String mccDomain;
    public long mccUid;
    public String token;

    public MusicContentCenterConfiguration() {
        this.appId = null;
        this.token = null;
        this.mccUid = 0L;
        this.maxCacheSize = 10;
        this.eventHandler = null;
        this.mccDomain = null;
    }

    public MusicContentCenterConfiguration(String appid, String token, long mccUid, int maxCacheSize, IMusicContentCenterEventHandler eventHandler) {
        this.appId = appid;
        this.token = token;
        this.mccUid = mccUid;
        this.maxCacheSize = maxCacheSize;
        this.eventHandler = eventHandler;
        this.mccDomain = null;
    }

    @CalledByNative
    public String getAppId() {
        return this.appId;
    }

    @CalledByNative
    public IMusicContentCenterEventHandler getEventHandler() {
        return this.eventHandler;
    }

    @CalledByNative
    public int getMaxCacheSize() {
        return this.maxCacheSize;
    }

    @CalledByNative
    public String getMccDomain() {
        return this.mccDomain;
    }

    @CalledByNative
    public long getMccUid() {
        return this.mccUid;
    }

    @CalledByNative
    public String getToken() {
        return this.token;
    }

    public MusicContentCenterConfiguration(String appid, String token, long mccUid, int maxCacheSize, IMusicContentCenterEventHandler eventHandler, String domain) {
        this.appId = appid;
        this.token = token;
        this.mccUid = mccUid;
        this.maxCacheSize = maxCacheSize;
        this.eventHandler = eventHandler;
        this.mccDomain = domain;
    }
}

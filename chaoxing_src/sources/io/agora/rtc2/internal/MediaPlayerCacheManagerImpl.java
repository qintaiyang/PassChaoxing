package io.agora.rtc2.internal;

import io.agora.mediaplayer.IMediaPlayerCacheManager;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MediaPlayerCacheManagerImpl implements IMediaPlayerCacheManager {
    protected static MediaPlayerCacheManagerImpl mInstance;
    private int cacheManagerInitStatus;
    private final RtcEngineImpl mRtcEngineImpl;

    public static synchronized void destroyMediaPlayerCacheManager() {
        mInstance = null;
    }

    public static synchronized IMediaPlayerCacheManager getMediaPlayerCacheManager(RtcEngineImpl rtcEngine) {
        if (rtcEngine == null) {
            return null;
        }
        try {
            if (mInstance == null) {
                mInstance = new MediaPlayerCacheManagerImpl(rtcEngine);
            }
            return mInstance;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // io.agora.mediaplayer.IMediaPlayerCacheManager
    public int enableAutoRemoveCache(boolean enable) {
        return this.mRtcEngineImpl.mediaPlayerCacheEnableAutoRemoveCache(enable);
    }

    @Override // io.agora.mediaplayer.IMediaPlayerCacheManager
    public String getCacheDir() {
        return this.mRtcEngineImpl.mediaPlayerCacheGetCacheDir();
    }

    @Override // io.agora.mediaplayer.IMediaPlayerCacheManager
    public int getCacheFileCount() {
        return this.mRtcEngineImpl.mediaPlayerCacheGetCacheFileCount();
    }

    public int getCacheManagerInitStatus() {
        return this.cacheManagerInitStatus;
    }

    @Override // io.agora.mediaplayer.IMediaPlayerCacheManager
    public int getMaxCacheFileCount() {
        return this.mRtcEngineImpl.mediaPlayerCacheGetMaxCacheFileCount();
    }

    @Override // io.agora.mediaplayer.IMediaPlayerCacheManager
    public long getMaxCacheFileSize() {
        return this.mRtcEngineImpl.mediaPlayerCacheGetMaxCacheFileSize();
    }

    @Override // io.agora.mediaplayer.IMediaPlayerCacheManager
    public int removeAllCaches() {
        return this.mRtcEngineImpl.mediaPlayerCacheRemoveAllCaches();
    }

    @Override // io.agora.mediaplayer.IMediaPlayerCacheManager
    public int removeCacheByUri(String uri) {
        return this.mRtcEngineImpl.mediaPlayerCacheRemoveCacheByUri(uri);
    }

    @Override // io.agora.mediaplayer.IMediaPlayerCacheManager
    public int removeOldCache() {
        return this.mRtcEngineImpl.mediaPlayerCacheRemoveOldCache();
    }

    @Override // io.agora.mediaplayer.IMediaPlayerCacheManager
    public int setCacheDir(String path) {
        return this.mRtcEngineImpl.mediaPlayerCacheSetCacheDir(path);
    }

    @Override // io.agora.mediaplayer.IMediaPlayerCacheManager
    public int setMaxCacheFileCount(int count) {
        return this.mRtcEngineImpl.mediaPlayerCacheSetMaxCacheFileCount(count);
    }

    @Override // io.agora.mediaplayer.IMediaPlayerCacheManager
    public int setMaxCacheFileSize(long cacheSize) {
        return this.mRtcEngineImpl.mediaPlayerCacheSetMaxCacheFileSize(cacheSize);
    }

    private MediaPlayerCacheManagerImpl(RtcEngineImpl rtcEngine) {
        this.cacheManagerInitStatus = -1;
        this.mRtcEngineImpl = rtcEngine;
        this.cacheManagerInitStatus = rtcEngine.initMediaPlayerCacheManager();
    }
}

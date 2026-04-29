package io.agora.mediaplayer;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IMediaPlayerCacheManager {
    int enableAutoRemoveCache(boolean enable);

    String getCacheDir();

    int getCacheFileCount();

    int getMaxCacheFileCount();

    long getMaxCacheFileSize();

    int removeAllCaches();

    int removeCacheByUri(String uri);

    int removeOldCache();

    int setCacheDir(String path);

    int setMaxCacheFileCount(int count);

    int setMaxCacheFileSize(long cacheSize);
}

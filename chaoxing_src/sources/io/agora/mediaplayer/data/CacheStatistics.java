package io.agora.mediaplayer.data;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CacheStatistics {
    private long fileSize = 0;
    private long cacheSize = 0;
    private long downloadSize = 0;

    public long getCacheSize() {
        return this.cacheSize;
    }

    public long getDownloadSize() {
        return this.downloadSize;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    @CalledByNative
    public void setCacheSize(long cacheSize) {
        this.cacheSize = cacheSize;
    }

    @CalledByNative
    public void setDownloadSize(long downloadSize) {
        this.downloadSize = downloadSize;
    }

    @CalledByNative
    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public String toString() {
        return "CacheStatistics{fileSize=" + this.fileSize + ", cacheSize=" + this.cacheSize + ", downloadSize=" + this.downloadSize + '}';
    }

    @CalledByNative
    public CacheStatistics() {
    }
}

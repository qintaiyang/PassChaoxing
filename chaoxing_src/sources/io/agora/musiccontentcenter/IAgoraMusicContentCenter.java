package io.agora.musiccontentcenter;

import io.agora.musiccontentcenter.internal.MusicContentCenterImpl;
import io.agora.rtc2.RtcEngine;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class IAgoraMusicContentCenter {
    private static IAgoraMusicContentCenter mInstance;

    public class MusicCacheStatusType {
        public static final int MUSIC_CACHE_STATUS_TYPE_CACHED = 0;
        public static final int MUSIC_CACHE_STATUS_TYPE_CACHING = 1;

        private MusicCacheStatusType() {
        }
    }

    public class MusicContentCenterStatusCode {
        public static final int MUSIC_CONTENT_CENTER_STATUS_ERR = 1;
        public static final int MUSIC_CONTENT_CENTER_STATUS_ERR_GATEWAY = 2;
        public static final int MUSIC_CONTENT_CENTER_STATUS_ERR_HTTP_INTERNAL = 7;
        public static final int MUSIC_CONTENT_CENTER_STATUS_ERR_INTERNAL_DATA_PARSE = 4;
        public static final int MUSIC_CONTENT_CENTER_STATUS_ERR_MUSIC_DECRYPTION = 6;
        public static final int MUSIC_CONTENT_CENTER_STATUS_ERR_MUSIC_LOADING = 5;
        public static final int MUSIC_CONTENT_CENTER_STATUS_ERR_PERMISSION_AND_RESOURCE = 3;
        public static final int MUSIC_CONTENT_CENTER_STATUS_OK = 0;

        private MusicContentCenterStatusCode() {
        }
    }

    public class PreloadStatusCode {
        public static final int PRELOAD_STATUS_COMPLETED = 0;
        public static final int PRELOAD_STATUS_FAILED = 1;
        public static final int PRELOAD_STATUS_PRELOADING = 2;
        public static final int PRELOAD_STATUS_REMOVED = 3;

        private PreloadStatusCode() {
        }
    }

    public abstract IAgoraMusicPlayer createMusicPlayer();

    public abstract void doDestroy();

    public abstract MusicCacheInfo[] getCaches();

    public abstract long getInternalSongCode(long songCode, String jsonOption);

    public abstract String getLyric(long songCode, int lyricType);

    public abstract String getMusicCharts();

    public String getMusicCollectionByMusicChartId(int musicChartId, int page, int pageSize) {
        return getMusicCollectionByMusicChartId(musicChartId, page, pageSize, null);
    }

    public abstract String getMusicCollectionByMusicChartId(int musicChartId, int page, int pageSize, String jsonOption);

    public abstract String getSongSimpleInfo(long songCode);

    public abstract int initialize(MusicContentCenterConfiguration configuration);

    public abstract int isPreloaded(long songCode);

    @Deprecated
    public abstract int preload(long songCode, String jsonOption);

    public abstract String preload(long songCode);

    public abstract int registerEventHandler(IMusicContentCenterEventHandler eventHandler);

    public abstract int removeCache(long songCode);

    public abstract int renewToken(String token);

    public String searchMusic(String keyword, int page, int pageSize) {
        return searchMusic(keyword, page, pageSize, null);
    }

    public abstract String searchMusic(String keyword, int page, int pageSize, String jsonOption);

    public abstract int unregisterEventHandler();

    public static synchronized IAgoraMusicContentCenter create(RtcEngine rtcEngine) {
        try {
            if (mInstance == null) {
                mInstance = new MusicContentCenterImpl(rtcEngine);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mInstance;
    }

    public static synchronized void destroy() {
        IAgoraMusicContentCenter iAgoraMusicContentCenter = mInstance;
        if (iAgoraMusicContentCenter == null) {
            return;
        }
        iAgoraMusicContentCenter.doDestroy();
        mInstance = null;
    }
}

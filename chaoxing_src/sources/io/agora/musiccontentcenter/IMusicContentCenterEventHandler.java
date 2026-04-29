package io.agora.musiccontentcenter;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IMusicContentCenterEventHandler {
    @CalledByNative
    void onLyricResult(String requestId, long songCode, String lyricUrl, int errorCode);

    @CalledByNative
    void onMusicChartsResult(String requestId, MusicChartInfo[] list, int errorCode);

    @CalledByNative
    void onMusicCollectionResult(String requestId, int page, int pageSize, int total, Music[] list, int errorCode);

    @CalledByNative
    void onPreLoadEvent(String requestId, long songCode, int percent, String lyricUrl, int status, int errorCode);

    @CalledByNative
    void onSongSimpleInfoResult(String requestId, long songCode, String simpleInfo, int errorCode);
}

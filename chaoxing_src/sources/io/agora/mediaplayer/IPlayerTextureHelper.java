package io.agora.mediaplayer;

import android.view.Surface;
import io.agora.base.VideoFrame;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IPlayerTextureHelper {
    void dispose();

    VideoFrame getAvailableTextureInfo(int waitTime);

    long getEglContextHandler();

    VideoFrame getFakeTextureInfo();

    Surface getRenderGlSurface();

    void releaseRenderedTextureInfo(VideoFrame info);

    void resetTextureBufferQueue();

    void setTextureSize(int witdh, int height);
}

package com.ksyun.media.player;

import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface IMediaController {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface MediaPlayerControl {
        boolean canPause();

        boolean canSeekBackward();

        boolean canSeekForward();

        int getBufferPercentage();

        long getCurrentPosition();

        long getDuration();

        boolean isPlaying();

        void pause();

        void seekTo(long j11);

        void start();
    }

    void hide();

    boolean isShowing();

    void onPause();

    void onStart();

    void setAnchorView(View view);

    void setEnabled(boolean z11);

    void setMediaPlayer(MediaPlayerControl mediaPlayerControl);

    void show();
}

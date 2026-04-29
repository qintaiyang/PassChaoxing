package io.agora.musiccontentcenter;

import io.agora.mediaplayer.IMediaPlayer;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IAgoraMusicPlayer extends IMediaPlayer {
    @Override // io.agora.mediaplayer.IMediaPlayer
    int destroy();

    @Override // io.agora.mediaplayer.IMediaPlayer
    String getPlaySrc();

    int open(long songCode, long startPos);

    @Override // io.agora.mediaplayer.IMediaPlayer
    int open(String url, long startPos);

    @Override // io.agora.mediaplayer.IMediaPlayer
    int stop();
}

package com.ksyun.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ksyun.media.player.IMediaPlayer;
import com.ksyun.media.player.misc.IMediaDataSource;
import com.ksyun.media.player.misc.ITrackInfo;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28269g implements IMediaPlayer {

    /* renamed from: a */
    protected final IMediaPlayer f106690a;

    @Override // com.ksyun.media.player.IMediaPlayer
    public boolean isPlayable() {
        return false;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setDataSource(Context context, Uri uri) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f106690a.setDataSource(context, uri);
    }

    /* renamed from: b */
    public IMediaPlayer m113661b() {
        return this.f106690a;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.f106690a.getAudioSessionId();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public long getCurrentPosition() {
        return this.f106690a.getCurrentPosition();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public String getDataSource() {
        return this.f106690a.getDataSource();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public long getDuration() {
        return this.f106690a.getDuration();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        return this.f106690a.getMediaInfo();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public ITrackInfo[] getTrackInfo() {
        return this.f106690a.getTrackInfo();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public int getVideoHeight() {
        return this.f106690a.getVideoHeight();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public int getVideoSarDen() {
        return this.f106690a.getVideoSarDen();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public int getVideoSarNum() {
        return this.f106690a.getVideoSarNum();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public int getVideoWidth() {
        return this.f106690a.getVideoWidth();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public boolean isLooping() {
        return this.f106690a.isLooping();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public boolean isPlaying() {
        return this.f106690a.isPlaying();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void pause() throws IllegalStateException {
        this.f106690a.pause();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void prepareAsync() throws IllegalStateException {
        this.f106690a.prepareAsync();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void release() {
        this.f106690a.release();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void reset() {
        this.f106690a.reset();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void seekTo(long j11) throws IllegalStateException {
        this.f106690a.seekTo(j11);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setAudioStreamType(int i11) {
        this.f106690a.setAudioStreamType(i11);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    @TargetApi(14)
    public void setDataSource(Context context, Uri uri, Map<String, String> map) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f106690a.setDataSource(context, uri, map);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        this.f106690a.setDisplay(surfaceHolder);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setKeepInBackground(boolean z11) {
        this.f106690a.setKeepInBackground(z11);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setLooping(boolean z11) {
        this.f106690a.setLooping(z11);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setOnBufferingUpdateListener(final IMediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener) {
        if (onBufferingUpdateListener != null) {
            this.f106690a.setOnBufferingUpdateListener(new IMediaPlayer.OnBufferingUpdateListener() { // from class: com.ksyun.media.player.g.3
                @Override // com.ksyun.media.player.IMediaPlayer.OnBufferingUpdateListener
                public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i11) {
                    onBufferingUpdateListener.onBufferingUpdate(C28269g.this, i11);
                }
            });
        } else {
            this.f106690a.setOnBufferingUpdateListener(null);
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setOnCompletionListener(final IMediaPlayer.OnCompletionListener onCompletionListener) {
        if (onCompletionListener != null) {
            this.f106690a.setOnCompletionListener(new IMediaPlayer.OnCompletionListener() { // from class: com.ksyun.media.player.g.2
                @Override // com.ksyun.media.player.IMediaPlayer.OnCompletionListener
                public void onCompletion(IMediaPlayer iMediaPlayer) {
                    onCompletionListener.onCompletion(C28269g.this);
                }
            });
        } else {
            this.f106690a.setOnCompletionListener(null);
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setOnErrorListener(final IMediaPlayer.OnErrorListener onErrorListener) {
        if (onErrorListener != null) {
            this.f106690a.setOnErrorListener(new IMediaPlayer.OnErrorListener() { // from class: com.ksyun.media.player.g.6
                @Override // com.ksyun.media.player.IMediaPlayer.OnErrorListener
                public boolean onError(IMediaPlayer iMediaPlayer, int i11, int i12) {
                    return onErrorListener.onError(C28269g.this, i11, i12);
                }
            });
        } else {
            this.f106690a.setOnErrorListener(null);
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setOnInfoListener(final IMediaPlayer.OnInfoListener onInfoListener) {
        if (onInfoListener != null) {
            this.f106690a.setOnInfoListener(new IMediaPlayer.OnInfoListener() { // from class: com.ksyun.media.player.g.7
                @Override // com.ksyun.media.player.IMediaPlayer.OnInfoListener
                public boolean onInfo(IMediaPlayer iMediaPlayer, int i11, int i12) {
                    return onInfoListener.onInfo(C28269g.this, i11, i12);
                }
            });
        } else {
            this.f106690a.setOnInfoListener(null);
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setOnPreparedListener(final IMediaPlayer.OnPreparedListener onPreparedListener) {
        if (onPreparedListener != null) {
            this.f106690a.setOnPreparedListener(new IMediaPlayer.OnPreparedListener() { // from class: com.ksyun.media.player.g.1
                @Override // com.ksyun.media.player.IMediaPlayer.OnPreparedListener
                public void onPrepared(IMediaPlayer iMediaPlayer) {
                    onPreparedListener.onPrepared(C28269g.this);
                }
            });
        } else {
            this.f106690a.setOnPreparedListener(null);
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setOnSeekCompleteListener(final IMediaPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        if (onSeekCompleteListener != null) {
            this.f106690a.setOnSeekCompleteListener(new IMediaPlayer.OnSeekCompleteListener() { // from class: com.ksyun.media.player.g.4
                @Override // com.ksyun.media.player.IMediaPlayer.OnSeekCompleteListener
                public void onSeekComplete(IMediaPlayer iMediaPlayer) {
                    onSeekCompleteListener.onSeekComplete(C28269g.this);
                }
            });
        } else {
            this.f106690a.setOnSeekCompleteListener(null);
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setOnVideoSizeChangedListener(final IMediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        if (onVideoSizeChangedListener != null) {
            this.f106690a.setOnVideoSizeChangedListener(new IMediaPlayer.OnVideoSizeChangedListener() { // from class: com.ksyun.media.player.g.5
                @Override // com.ksyun.media.player.IMediaPlayer.OnVideoSizeChangedListener
                public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i11, int i12, int i13, int i14) {
                    onVideoSizeChangedListener.onVideoSizeChanged(C28269g.this, i11, i12, i13, i14);
                }
            });
        } else {
            this.f106690a.setOnVideoSizeChangedListener(null);
        }
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean z11) {
        this.f106690a.setScreenOnWhilePlaying(z11);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    @TargetApi(14)
    public void setSurface(Surface surface) {
        this.f106690a.setSurface(surface);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setVolume(float f11, float f12) {
        this.f106690a.setVolume(f11, f12);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setWakeMode(Context context, int i11) {
        this.f106690a.setWakeMode(context, i11);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void start() throws IllegalStateException {
        this.f106690a.start();
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void stop() throws IllegalStateException {
        this.f106690a.stop();
    }

    public C28269g(IMediaPlayer iMediaPlayer) {
        this.f106690a = iMediaPlayer;
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setDataSource(FileDescriptor fileDescriptor) throws IllegalStateException, IOException, IllegalArgumentException {
        this.f106690a.setDataSource(fileDescriptor);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setDataSource(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f106690a.setDataSource(str);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setDataSource(IMediaDataSource iMediaDataSource) {
        this.f106690a.setDataSource(iMediaDataSource);
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void addTimedTextSource(String str) {
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void deselectTrack(int i11) {
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void selectTrack(int i11) {
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setLogEnabled(boolean z11) {
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setOnMessageListener(IMediaPlayer.OnMessageListener onMessageListener) {
    }

    @Override // com.ksyun.media.player.IMediaPlayer
    public void setOnTimedTextListener(IMediaPlayer.OnTimedTextListener onTimedTextListener) {
    }
}

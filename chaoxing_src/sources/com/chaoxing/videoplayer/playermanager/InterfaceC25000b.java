package com.chaoxing.videoplayer.playermanager;

import android.content.Context;
import android.os.Message;
import java.util.List;
import p838ot.InterfaceC38833b;
import tt.C40352c;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.playermanager.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC25000b {
    /* renamed from: a */
    IMediaPlayer mo102561a();

    /* renamed from: b */
    void mo102562b(float speed, boolean soundTouch);

    /* renamed from: c */
    void mo102563c(float speed, boolean soundTouch);

    /* renamed from: d */
    void mo102564d(Message msg);

    /* renamed from: e */
    long mo102565e();

    /* renamed from: f */
    int mo102566f();

    /* renamed from: g */
    void mo102567g(boolean needMute);

    long getCurrentPosition();

    long getDuration();

    int getVideoHeight();

    int getVideoSarDen();

    int getVideoSarNum();

    int getVideoWidth();

    /* renamed from: h */
    boolean mo102568h();

    /* renamed from: i */
    void mo102569i(Context context, Message message, List<C40352c> optionModelList, InterfaceC38833b cacheManager);

    boolean isPlaying();

    void pause();

    void release();

    void releaseSurface();

    void seekTo(long time);

    void start();

    void stop();
}

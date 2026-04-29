package com.chaoxing.videoplayer.base;

import android.content.Context;
import android.view.Surface;
import com.chaoxing.videoplayer.cache2.VideoCache;
import com.chaoxing.videoplayer.playermanager.InterfaceC25000b;
import java.util.Map;
import p791nt.InterfaceC38009b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.base.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC24967a {
    /* renamed from: A */
    void mo102334A(int lastState);

    /* renamed from: B */
    void mo102335B(final String url, final Map<String, String> mapHeadData, boolean loop, float speed, VideoCache videoCache);

    /* renamed from: a */
    void mo102336a(Context context, VideoCache videoCache);

    /* renamed from: b */
    void mo102337b(float speed, boolean soundTouch);

    /* renamed from: c */
    void mo102338c(float speed, boolean soundTouch);

    /* renamed from: d */
    boolean mo102339d(Context context, VideoCache videoCache);

    /* renamed from: e */
    long mo102340e();

    /* renamed from: f */
    int mo102341f();

    /* renamed from: g */
    void mo102342g(Context context, VideoCache videoCache);

    long getCurrentPosition();

    int getCurrentVideoHeight();

    int getCurrentVideoWidth();

    long getDuration();

    int getPlayPosition();

    int getVideoHeight();

    int getVideoSarDen();

    int getVideoSarNum();

    int getVideoWidth();

    /* renamed from: h */
    boolean mo102343h();

    /* renamed from: i */
    void mo102344i(String playTag);

    boolean isPlaying();

    /* renamed from: j */
    int mo102345j();

    /* renamed from: k */
    InterfaceC38009b mo102346k();

    /* renamed from: l */
    void mo102347l(boolean needMute);

    /* renamed from: m */
    int mo102348m();

    /* renamed from: n */
    void mo102349n(int currentVideoHeight);

    /* renamed from: o */
    InterfaceC25000b mo102350o();

    /* renamed from: p */
    void mo102351p(final String url, final Map<String, String> mapHeadData, boolean loop, float speed, VideoCache videoCache, String overrideExtension);

    void pause();

    /* renamed from: q */
    void mo102352q(InterfaceC38009b listener);

    /* renamed from: r */
    void mo102353r(InterfaceC38009b lastListener);

    /* renamed from: s */
    void mo102354s(Surface holder);

    void seekTo(long time);

    void start();

    void stop();

    /* renamed from: t */
    void mo102355t(int currentVideoWidth);

    /* renamed from: u */
    String mo102356u();

    /* renamed from: v */
    void mo102357v(Surface surface);

    /* renamed from: w */
    void mo102358w(int playPosition);

    /* renamed from: x */
    InterfaceC38009b mo102359x();

    /* renamed from: y */
    void mo102360y();

    /* renamed from: z */
    boolean mo102361z();
}

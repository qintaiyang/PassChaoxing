package com.chaoxing.mobile.widget.media;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.media.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC23414a {

    /* renamed from: e0 */
    public static final int f86620e0 = 0;

    /* renamed from: f0 */
    public static final int f86621f0 = 1;

    /* renamed from: g0 */
    public static final int f86622g0 = 2;

    /* renamed from: h0 */
    public static final int f86623h0 = 3;

    /* renamed from: i0 */
    public static final int f86624i0 = 4;

    /* renamed from: j0 */
    public static final int f86625j0 = 5;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.media.a$a */
    public interface a {
        /* renamed from: a */
        void mo68183a(@NonNull b holder, int format, int width, int height);

        /* renamed from: b */
        void mo68184b(@NonNull b holder, int width, int height);

        /* renamed from: c */
        void mo68185c(@NonNull b holder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.media.a$b */
    public interface b {
        @Nullable
        /* renamed from: a */
        Surface mo93955a();

        /* renamed from: b */
        void mo93956b(IMediaPlayer mp2);

        @Nullable
        /* renamed from: c */
        SurfaceHolder mo93957c();

        @NonNull
        InterfaceC23414a getRenderView();

        @Nullable
        SurfaceTexture getSurfaceTexture();
    }

    /* renamed from: a */
    void mo93949a(int videoWidth, int videoHeight);

    /* renamed from: b */
    void mo93950b(@NonNull a callback);

    /* renamed from: c */
    boolean mo93951c();

    /* renamed from: d */
    void mo93952d(@NonNull a callback);

    /* renamed from: e */
    void mo93953e(int videoSarNum, int videoSarDen);

    View getView();

    void setAspectRatio(int aspectRatio);

    void setVideoRotation(int degree);
}

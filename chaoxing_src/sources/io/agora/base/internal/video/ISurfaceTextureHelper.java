package io.agora.base.internal.video;

import android.graphics.SurfaceTexture;
import android.os.Handler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface ISurfaceTextureHelper {
    void dispose();

    Handler getHandler();

    SurfaceTexture getSurfaceTexture();

    boolean isOesTextureInUse();

    void setFrameRotation(int i11);

    void setTextureSize(int i11, int i12);

    void startListening(VideoSink videoSink);

    void stopListening();
}

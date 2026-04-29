package com.rkcloud.rtcengine.device.media.video;

import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC29946c0 extends VideoSink, RendererCommon.RendererEvents {
    void addFrameListener(EglRenderer.FrameListener frameListener, float f11);

    void init(EglBase.Context context, RendererCommon.RendererEvents rendererEvents);

    void release();

    void setScalingType(RendererCommon.ScalingType scalingType);
}

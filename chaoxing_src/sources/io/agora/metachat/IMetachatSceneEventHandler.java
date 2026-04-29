package io.agora.metachat;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IMetachatSceneEventHandler {
    @CalledByNative
    void onEnterSceneResult(int errorCode);

    @CalledByNative
    void onLeaveSceneResult(int errorCode);

    @CalledByNative
    void onRecvMessageFromScene(byte[] message);

    @CalledByNative
    void onUserPositionChanged(String uid, MetachatUserPositionInfo posInfo);
}

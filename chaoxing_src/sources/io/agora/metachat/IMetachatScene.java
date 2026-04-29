package io.agora.metachat;

import io.agora.rtc2.video.AgoraVideoFrame;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class IMetachatScene {
    public abstract int addEventHandler(IMetachatSceneEventHandler eventHandler);

    public abstract int enableUserPositionNotification(boolean enable);

    public abstract int enableVideoDisplay(int displayId, boolean enable);

    public abstract int enterScene(MetachatSceneInfo sceneInfo, MetachatUserAvatarConfig avatarConfig);

    public abstract int leaveScene();

    public abstract int pushVideoFrameToDisplay(int displayId, AgoraVideoFrame frame);

    public abstract int release();

    public abstract int removeEventHandler(IMetachatSceneEventHandler eventHandler);

    public abstract int sendMessageToScene(byte[] message);

    public abstract int setSceneParameters(String jsonParam);

    public abstract int updateLocalAvatarConfig(MetachatUserAvatarConfig config);
}

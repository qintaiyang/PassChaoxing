package io.agora.metachat.internal;

import io.agora.metachat.IMetachatScene;
import io.agora.metachat.IMetachatSceneEventHandler;
import io.agora.metachat.MetachatSceneInfo;
import io.agora.metachat.MetachatUserAvatarConfig;
import io.agora.rtc2.video.AgoraVideoFrame;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MetachatSceneImpl extends IMetachatScene {
    private static final String STR_FALSE = "false";
    private static final String STR_TRUE = "true";
    private static final String TAG = "MetachatSceneImpl";
    private long mNativeHandle;

    private native int nativeAddEventHandler(long nativeMetachatSceneAndroid, Object handler);

    private static native int nativeDestroy(long handle);

    private native int nativeEnableUserPositionNotification(long nativeMetachatSceneAndroid, boolean enable);

    private native int nativeEnableVideoDisplay(long nativeMetachatSceneAndroid, int displayId, boolean enable);

    private native int nativeEnterScene(long nativeMetachatSceneAndroid, MetachatSceneInfo sceneInfo, MetachatUserAvatarConfig avatarConfig);

    private native int nativeLeaveScene(long nativeMetachatSceneAndroid);

    private native int nativePushVideoFrameToDisplay(long nativeMetachatSceneAndroid, int displayId, int format, byte[] buf, int stride, int height, long timestamp);

    private native int nativeRemoveEventHandler(long nativeMetachatSceneAndroid, Object handler);

    private native int nativeSendMessageToScene(long nativeMetachatSceneAndroid, byte[] message);

    private native int nativeSetSceneParameters(long nativeMetachatSceneAndroid, String jsonParam);

    private native int nativeUpdateLocalAvatarConfig(long nativeMetachatSceneAndroid, MetachatUserAvatarConfig config);

    @Override // io.agora.metachat.IMetachatScene
    public int addEventHandler(IMetachatSceneEventHandler eventHandler) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeAddEventHandler(j11, eventHandler);
    }

    @Override // io.agora.metachat.IMetachatScene
    public int enableUserPositionNotification(boolean enable) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeEnableUserPositionNotification(j11, enable);
    }

    @Override // io.agora.metachat.IMetachatScene
    public int enableVideoDisplay(int displayId, boolean enable) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeEnableVideoDisplay(j11, displayId, enable);
    }

    @Override // io.agora.metachat.IMetachatScene
    public int enterScene(MetachatSceneInfo sceneInfo, MetachatUserAvatarConfig avatarConfig) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeEnterScene(j11, sceneInfo, avatarConfig);
    }

    @Override // io.agora.metachat.IMetachatScene
    public int leaveScene() {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeLeaveScene(j11);
    }

    @Override // io.agora.metachat.IMetachatScene
    public int pushVideoFrameToDisplay(int displayId, AgoraVideoFrame frame) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativePushVideoFrameToDisplay(j11, displayId, frame.format, frame.buf, frame.stride, frame.height, frame.timeStamp);
    }

    @Override // io.agora.metachat.IMetachatScene
    public int release() {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return 0;
        }
        nativeDestroy(j11);
        this.mNativeHandle = 0L;
        return 0;
    }

    @Override // io.agora.metachat.IMetachatScene
    public int removeEventHandler(IMetachatSceneEventHandler eventHandler) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeRemoveEventHandler(j11, eventHandler);
    }

    @Override // io.agora.metachat.IMetachatScene
    public int sendMessageToScene(byte[] message) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeSendMessageToScene(j11, message);
    }

    @Override // io.agora.metachat.IMetachatScene
    public int setSceneParameters(String jsonParam) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeSetSceneParameters(j11, jsonParam);
    }

    @Override // io.agora.metachat.IMetachatScene
    public int updateLocalAvatarConfig(MetachatUserAvatarConfig config) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeUpdateLocalAvatarConfig(j11, config);
    }

    public MetachatSceneImpl(long nativeHandle) {
        this.mNativeHandle = nativeHandle;
    }
}

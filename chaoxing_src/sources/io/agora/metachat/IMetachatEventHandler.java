package io.agora.metachat;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IMetachatEventHandler {
    @CalledByNative
    void onConnectionStateChanged(int state, int reason);

    @CalledByNative
    void onDownloadSceneProgress(MetachatSceneInfo sceneInfo, int progress, int state);

    @CalledByNative
    void onGetScenesResult(MetachatSceneInfo[] scenes, int errorCode);

    @CalledByNative
    void onRequestToken();

    public static class ConnectionChangedReason {
        public static final int METACHAT_CONNECTION_CHANGED_DEFAULT = 0;

        private ConnectionChangedReason() {
        }
    }

    public static class ConnectionState {
        public static final int METACHAT_CONNECTION_STATE_ABORTED = 5;
        public static final int METACHAT_CONNECTION_STATE_CONNECTED = 3;
        public static final int METACHAT_CONNECTION_STATE_CONNECTING = 2;
        public static final int METACHAT_CONNECTION_STATE_DISCONNECTED = 1;
        public static final int METACHAT_CONNECTION_STATE_RECONNECTING = 4;

        private ConnectionState() {
        }
    }

    public static class SceneDownloadState {
        public static final int METACHAT_SCENE_DOWNLOAD_STATE_DOWNLOADED = 2;
        public static final int METACHAT_SCENE_DOWNLOAD_STATE_DOWNLOADING = 1;
        public static final int METACHAT_SCENE_DOWNLOAD_STATE_FAILED = 3;
        public static final int METACHAT_SCENE_DOWNLOAD_STATE_IDLE = 0;

        private SceneDownloadState() {
        }
    }
}

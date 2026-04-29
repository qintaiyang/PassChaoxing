package io.agora.rtc2;

import io.agora.rtc2.internal.RtcEngineImpl;
import java.lang.ref.WeakReference;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AgoraMediaRecorder {
    public static final int CONTAINER_MP4 = 1;
    public static final int RECORDER_ERROR_CONFIG_CHANGED = 4;
    public static final int RECORDER_ERROR_NONE = 0;
    public static final int RECORDER_ERROR_NO_STREAM = 2;
    public static final int RECORDER_ERROR_OVER_MAX_DURATION = 3;
    public static final int RECORDER_ERROR_WRITE_FAILED = 1;
    public static final int RECORDER_STATE_ERROR = -1;
    public static final int RECORDER_STATE_START = 2;
    public static final int RECORDER_STATE_STOP = 3;
    public static final int STREAM_TYPE_AUDIO = 1;
    public static final int STREAM_TYPE_BOTH = 3;
    public static final int STREAM_TYPE_VIDEO = 2;
    private static AgoraMediaRecorder mRecorder;
    WeakReference<RtcEngineImpl> mEngineReference;

    public static class MediaRecorderConfiguration {
        public int containerFormat;
        public int maxDurationMs;
        public int recorderInfoUpdateInterval;
        public String storagePath;
        public int streamType;

        public MediaRecorderConfiguration(String storagePath, int containerFormat, int streamType, int maxDurationMs, int recorderInfoUpdateInterval) {
            this.storagePath = storagePath;
            this.containerFormat = containerFormat;
            this.streamType = streamType;
            this.maxDurationMs = maxDurationMs;
            this.recorderInfoUpdateInterval = recorderInfoUpdateInterval;
        }
    }

    public static synchronized AgoraMediaRecorder getMediaRecorder(RtcEngine engine) {
        try {
            RtcEngineImpl rtcEngineImpl = (RtcEngineImpl) engine;
            AgoraMediaRecorder agoraMediaRecorder = mRecorder;
            if (agoraMediaRecorder == null) {
                mRecorder = new AgoraMediaRecorder(rtcEngineImpl);
            } else {
                agoraMediaRecorder.setEngine(rtcEngineImpl);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mRecorder;
    }

    private void setEngine(RtcEngineImpl engine) {
        this.mEngineReference = new WeakReference<>(engine);
    }

    public void release() {
        RtcEngineImpl rtcEngineImpl;
        WeakReference<RtcEngineImpl> weakReference = this.mEngineReference;
        if (weakReference != null && (rtcEngineImpl = weakReference.get()) != null) {
            rtcEngineImpl.releaseRecorder();
        }
        this.mEngineReference = null;
    }

    public int setMediaRecorderObserver(RtcConnection connection, IMediaRecorderCallback callback) {
        RtcEngineImpl rtcEngineImpl;
        WeakReference<RtcEngineImpl> weakReference = this.mEngineReference;
        if (weakReference != null && (rtcEngineImpl = weakReference.get()) != null) {
            return rtcEngineImpl.setMediaRecorderObserver(callback, connection);
        }
        this.mEngineReference = null;
        return -7;
    }

    public int startRecording(RtcConnection connection, MediaRecorderConfiguration config) {
        RtcEngineImpl rtcEngineImpl;
        WeakReference<RtcEngineImpl> weakReference = this.mEngineReference;
        if (weakReference != null && (rtcEngineImpl = weakReference.get()) != null) {
            return rtcEngineImpl.startRecording(config.storagePath, config.containerFormat, config.streamType, config.maxDurationMs, config.recorderInfoUpdateInterval, connection);
        }
        this.mEngineReference = null;
        return -7;
    }

    public int stopRecording(RtcConnection connection) {
        RtcEngineImpl rtcEngineImpl;
        WeakReference<RtcEngineImpl> weakReference = this.mEngineReference;
        if (weakReference != null && (rtcEngineImpl = weakReference.get()) != null) {
            return rtcEngineImpl.stopRecording(connection);
        }
        this.mEngineReference = null;
        return -7;
    }

    private AgoraMediaRecorder(RtcEngineImpl engine) {
        this.mEngineReference = new WeakReference<>(engine);
    }
}

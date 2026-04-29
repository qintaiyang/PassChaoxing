package io.agora.rtc2.extensions;

import android.content.res.Configuration;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.agora.base.VideoFrame;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.VideoSink;
import io.agora.rtc2.extensions.MediaProjectionMgr;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MediaProjectionSource implements VideoSink, MediaProjectionMgr.AudioFrameListener, MediaProjectionMgr.RequestListener, MediaProjectionMgr.ConfigurationChangedListener {
    private static final String TAG = "MediaProjectionSource";

    @Nullable
    @VisibleForTesting
    private static CaptureFactory injectedFactory;

    @Nullable
    private MediaProjectionMgr.IAudioCapture audioCapture;

    @Nullable
    private AudioCaptureParameters audioCaptureParameters;

    @NonNull
    private final Callback callback;
    private final ThreadUtils.ThreadChecker checker;

    @NonNull
    private final CaptureFactory factory;

    @Nullable
    MediaProjectionMgr mediaProjectManager;
    private final Object objectLock;

    @Nullable
    private MediaProjection requestedMediaProjection;

    @Nullable
    private ScreenCaptureParameters screeenCaptureParameters;

    @Nullable
    private MediaProjectionMgr.IScreenCapture screenCapture;

    @Nullable
    private MediaProjection.Callback virtualDisplayCallback;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Callback {
        void onCacheBufferReady(ByteBuffer byteBuffer);

        void onDataIsRecorded(int i11);

        void onError(int i11);

        void onFrame(VideoFrame videoFrame);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CaptureFactory {
        @Nullable
        MediaProjectionMgr.IAudioCapture createAudioCapture(int i11, int i12, @NonNull MediaProjection mediaProjection, @Nullable MediaProjectionMgr.AudioRecordErrorCallback audioRecordErrorCallback, @NonNull MediaProjectionMgr.AudioFrameListener audioFrameListener);

        @Nullable
        MediaProjectionMgr.IScreenCapture createScreenCapture(int i11, int i12, int i13, boolean z11, boolean z12, boolean z13, @NonNull MediaProjection mediaProjection, @NonNull VideoSink videoSink);

        boolean isAudioCaptureSupported();

        boolean isScreenCaptureSupported();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DefaultCaptureFactory implements CaptureFactory {
        @Override // io.agora.rtc2.extensions.MediaProjectionSource.CaptureFactory
        public boolean isScreenCaptureSupported() {
            return true;
        }

        @Override // io.agora.rtc2.extensions.MediaProjectionSource.CaptureFactory
        public boolean isAudioCaptureSupported() {
            return Build.VERSION.SDK_INT >= 29;
        }

        @Override // io.agora.rtc2.extensions.MediaProjectionSource.CaptureFactory
        @Nullable
        public MediaProjectionMgr.IAudioCapture createAudioCapture(int i11, int i12, @NonNull MediaProjection mediaProjection, @Nullable MediaProjectionMgr.AudioRecordErrorCallback audioRecordErrorCallback, @NonNull MediaProjectionMgr.AudioFrameListener audioFrameListener) {
            if (!isAudioCaptureSupported()) {
                return null;
            }
            return new AudioCapture(i11, i12, mediaProjection, audioRecordErrorCallback, audioFrameListener);
        }

        @Override // io.agora.rtc2.extensions.MediaProjectionSource.CaptureFactory
        @Nullable
        public MediaProjectionMgr.IScreenCapture createScreenCapture(int i11, int i12, int i13, boolean z11, boolean z12, boolean z13, @NonNull MediaProjection mediaProjection, @NonNull VideoSink videoSink) {
            if (!isScreenCaptureSupported()) {
                return null;
            }
            return new ScreenCapture(i11, i12, i13, z11, z12, z13, mediaProjection, videoSink);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface MediaProjectionSourceError {
        public static final int ERROR_USER_DENY = 0;
    }

    @CalledByNative
    public MediaProjectionSource(long j11) {
        this(createCallback(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnCacheBufferReady(long j11, ByteBuffer byteBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnDataIsRecorded(long j11, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnError(long j11, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnFrameCaptured(long j11, int i11, int i12, int i13, long j12, boolean z11, EglBase.Context context, int i14, boolean z12, float[] fArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeOnI420FrameAvailable(long j11, int i11, int i12, ByteBuffer byteBuffer, int i13, ByteBuffer byteBuffer2, int i14, ByteBuffer byteBuffer3, int i15, int i16, long j12);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AudioCaptureParameters {
        int channels;
        int sampleRate;

        @CalledByNative("AudioCaptureParameters")
        public AudioCaptureParameters(int i11, int i12) {
            this.channels = i11;
            this.sampleRate = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ScreenCaptureParameters {
        boolean captureTexture = true;
        int frameRate;
        int height;
        boolean isScreenDp;
        boolean restartVirtualDisplay;
        boolean smoothCapture;
        int width;

        @CalledByNative("ScreenCaptureParameters")
        public ScreenCaptureParameters(int i11, int i12, int i13, boolean z11, boolean z12, boolean z13) {
            this.width = i11;
            this.height = i12;
            this.frameRate = i13;
            this.smoothCapture = z11;
            this.isScreenDp = z12;
            this.restartVirtualDisplay = z13;
        }
    }

    public MediaProjectionSource(@NonNull Callback callback) {
        this(callback, createDefaultCaptureFactory());
    }

    @NonNull
    public static Callback createCallback(final long j11) {
        return new Callback() { // from class: io.agora.rtc2.extensions.MediaProjectionSource.3
            @Override // io.agora.rtc2.extensions.MediaProjectionSource.Callback
            public void onCacheBufferReady(ByteBuffer byteBuffer) {
                MediaProjectionSource.nativeOnCacheBufferReady(j11, byteBuffer);
            }

            @Override // io.agora.rtc2.extensions.MediaProjectionSource.Callback
            public void onDataIsRecorded(int i11) {
                MediaProjectionSource.nativeOnDataIsRecorded(j11, i11);
            }

            @Override // io.agora.rtc2.extensions.MediaProjectionSource.Callback
            public void onError(int i11) {
                MediaProjectionSource.nativeOnError(j11, i11);
            }

            @Override // io.agora.rtc2.extensions.MediaProjectionSource.Callback
            public void onFrame(VideoFrame videoFrame) {
                boolean z11;
                VideoFrame.Buffer buffer = videoFrame.getBuffer();
                if (buffer instanceof VideoFrame.TextureBuffer) {
                    VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) videoFrame.getBuffer();
                    long j12 = j11;
                    int width = textureBuffer.getWidth();
                    int height = textureBuffer.getHeight();
                    int rotation = videoFrame.getRotation();
                    long timestampNs = videoFrame.getTimestampNs();
                    if (textureBuffer.getEglContextType() == VideoFrame.TextureBuffer.ContextType.EGL_CONTEXT_14.ordinal()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    EglBase.Context eglBaseContext = textureBuffer.getEglBaseContext();
                    boolean z12 = true;
                    int textureId = textureBuffer.getTextureId();
                    if (textureBuffer.getType() != VideoFrame.TextureBuffer.Type.OES) {
                        z12 = false;
                    }
                    MediaProjectionSource.nativeOnFrameCaptured(j12, width, height, rotation, timestampNs, z11, eglBaseContext, textureId, z12, textureBuffer.getTransformMatrixArray());
                    return;
                }
                VideoFrame.I420Buffer i420 = buffer.toI420();
                if (i420 != null) {
                    MediaProjectionSource.nativeOnI420FrameAvailable(j11, i420.getWidth(), i420.getHeight(), i420.getDataY(), i420.getStrideY(), i420.getDataU(), i420.getStrideU(), i420.getDataV(), i420.getStrideV(), videoFrame.getRotation(), videoFrame.getTimestampNs());
                }
            }
        };
    }

    public static CaptureFactory createDefaultCaptureFactory() {
        return new DefaultCaptureFactory();
    }

    @NonNull
    private MediaProjectionMgr getMediaProjectManager() {
        MediaProjectionMgr mediaProjectionMgr;
        synchronized (this.objectLock) {
            try {
                if (this.mediaProjectManager == null) {
                    this.mediaProjectManager = new MediaProjectionMgr(this, this);
                }
                mediaProjectionMgr = this.mediaProjectManager;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mediaProjectionMgr;
    }

    @VisibleForTesting
    public static void setInjectedFactory(CaptureFactory captureFactory) {
        injectedFactory = captureFactory;
    }

    @CalledByNative
    public void changeScreenCaptureFormat(int i11, int i12) {
        this.checker.checkIsOnValidThread();
        if (i11 <= 0 || i12 <= 0) {
            return;
        }
        synchronized (this.objectLock) {
            try {
                MediaProjectionMgr.IScreenCapture iScreenCapture = this.screenCapture;
                if (iScreenCapture != null) {
                    iScreenCapture.changeCaptureFormatAsync(i11, i12);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @CalledByNative
    public void changeScreenCaptureFrameRate(int i11) {
        this.checker.checkIsOnValidThread();
        synchronized (this.objectLock) {
            try {
                MediaProjectionMgr.IScreenCapture iScreenCapture = this.screenCapture;
                if (iScreenCapture != null) {
                    iScreenCapture.changeCaptureFrameRate(i11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Nullable
    @VisibleForTesting
    public MediaProjectionMgr.IAudioCapture getAudioCapture() {
        return this.audioCapture;
    }

    @Nullable
    @VisibleForTesting
    public AudioCaptureParameters getAudioCaptureParameters() {
        return this.audioCaptureParameters;
    }

    @Nullable
    @VisibleForTesting
    public MediaProjection getRequestedMediaProjection() {
        return this.requestedMediaProjection;
    }

    @Nullable
    @VisibleForTesting
    public ScreenCaptureParameters getScreeenCaptureParameters() {
        return this.screeenCaptureParameters;
    }

    @Nullable
    @VisibleForTesting
    public MediaProjectionMgr.IScreenCapture getScreenCapture() {
        return this.screenCapture;
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.AudioFrameListener
    public void onCacheBufferReady(ByteBuffer byteBuffer) {
        this.callback.onCacheBufferReady(byteBuffer);
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.ConfigurationChangedListener
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        Logging.m137316d(TAG, "onConfigurationChanged()");
        synchronized (this.objectLock) {
            try {
                MediaProjectionMgr.IScreenCapture iScreenCapture = this.screenCapture;
                if (iScreenCapture != null) {
                    iScreenCapture.changeConfigurationAsync(configuration);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.AudioFrameListener
    public void onDataIsRecorded(int i11) {
        this.callback.onDataIsRecorded(i11);
    }

    @Override // io.agora.base.internal.video.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        this.callback.onFrame(videoFrame);
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.RequestListener
    public void onProjectionResult(MediaProjection mediaProjection) throws Throwable {
        Throwable th2;
        MediaProjectionSource mediaProjectionSource;
        MediaProjection mediaProjection2;
        Logging.m137316d(TAG, "onRequestSuccess()");
        synchronized (this.objectLock) {
            try {
                if (mediaProjection == null) {
                    try {
                        Logging.m137320w(TAG, "Failed to get media projection, user denied");
                        this.callback.onError(0);
                        return;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                try {
                    this.requestedMediaProjection = mediaProjection;
                    ScreenCaptureParameters screenCaptureParameters = this.screeenCaptureParameters;
                    if (screenCaptureParameters != null) {
                        try {
                            MediaProjectionMgr.IScreenCapture iScreenCaptureCreateScreenCapture = this.factory.createScreenCapture(screenCaptureParameters.width, screenCaptureParameters.height, screenCaptureParameters.frameRate, screenCaptureParameters.smoothCapture, screenCaptureParameters.isScreenDp, screenCaptureParameters.restartVirtualDisplay, mediaProjection, this);
                            mediaProjection2 = mediaProjection;
                            mediaProjectionSource = this;
                            mediaProjectionSource.screenCapture = iScreenCaptureCreateScreenCapture;
                            if (iScreenCaptureCreateScreenCapture != null) {
                                if (mediaProjectionSource.virtualDisplayCallback == null) {
                                    MediaProjection.Callback callback = new MediaProjection.Callback() { // from class: io.agora.rtc2.extensions.MediaProjectionSource.2
                                        @Override // android.media.projection.MediaProjection.Callback
                                        public void onStop() {
                                            super.onStop();
                                            MediaProjectionSource.logD(MediaProjectionSource.TAG, "virtualDisplay onStop");
                                        }
                                    };
                                    mediaProjectionSource.virtualDisplayCallback = callback;
                                    mediaProjectionSource.requestedMediaProjection.registerCallback(callback, new Handler(Looper.getMainLooper()));
                                }
                                mediaProjectionSource.screenCapture.startCaptureMaybeAsync();
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            th2 = th;
                            throw th2;
                        }
                    } else {
                        mediaProjectionSource = this;
                        mediaProjection2 = mediaProjection;
                    }
                    AudioCaptureParameters audioCaptureParameters = mediaProjectionSource.audioCaptureParameters;
                    if (audioCaptureParameters != null) {
                        MediaProjectionMgr.IAudioCapture iAudioCaptureCreateAudioCapture = mediaProjectionSource.factory.createAudioCapture(audioCaptureParameters.channels, audioCaptureParameters.sampleRate, mediaProjection2, null, mediaProjectionSource);
                        mediaProjectionSource.audioCapture = iAudioCaptureCreateAudioCapture;
                        if (iAudioCaptureCreateAudioCapture != null) {
                            iAudioCaptureCreateAudioCapture.startRecording();
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    public void releaseMediaProjectionManager() {
        synchronized (this.objectLock) {
            if (this.audioCapture == null && this.screenCapture == null) {
                MediaProjection mediaProjection = this.requestedMediaProjection;
                if (mediaProjection != null) {
                    try {
                        try {
                            MediaProjection.Callback callback = this.virtualDisplayCallback;
                            if (callback != null) {
                                mediaProjection.unregisterCallback(callback);
                                this.virtualDisplayCallback = null;
                            }
                            this.requestedMediaProjection.stop();
                        } catch (Exception e11) {
                            Logging.m137320w(TAG, "Exception when stopCaptureAndBlockUntilStopped: " + e11.getMessage());
                        }
                        this.virtualDisplayCallback = null;
                        this.requestedMediaProjection = null;
                    } catch (Throwable th2) {
                        this.virtualDisplayCallback = null;
                        this.requestedMediaProjection = null;
                        throw th2;
                    }
                }
                MediaProjectionMgr mediaProjectionMgr = this.mediaProjectManager;
                if (mediaProjectionMgr != null) {
                    mediaProjectionMgr.dispose();
                    this.mediaProjectManager = null;
                }
            }
        }
    }

    @CalledByNative
    public boolean startAudioCapture(AudioCaptureParameters audioCaptureParameters) throws Throwable {
        Logging.m137316d(TAG, "startAudioCapture()");
        this.checker.checkIsOnValidThread();
        if (audioCaptureParameters == null) {
            Logging.m137320w(TAG, "invalid parameter for audio capture");
            return false;
        }
        this.audioCaptureParameters = audioCaptureParameters;
        if (!this.factory.isAudioCaptureSupported()) {
            return false;
        }
        synchronized (this.objectLock) {
            try {
                try {
                    MediaProjection mediaProjection = this.requestedMediaProjection;
                    if (mediaProjection != null) {
                        CaptureFactory captureFactory = this.factory;
                        AudioCaptureParameters audioCaptureParameters2 = this.audioCaptureParameters;
                        MediaProjectionMgr.IAudioCapture iAudioCaptureCreateAudioCapture = captureFactory.createAudioCapture(audioCaptureParameters2.channels, audioCaptureParameters2.sampleRate, mediaProjection, null, this);
                        this.audioCapture = iAudioCaptureCreateAudioCapture;
                        if (iAudioCaptureCreateAudioCapture != null) {
                            iAudioCaptureCreateAudioCapture.startRecording();
                        }
                    } else {
                        getMediaProjectManager().requestPermission();
                    }
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    @CalledByNative
    public boolean startVideoCapture(ScreenCaptureParameters screenCaptureParameters) throws Throwable {
        this.checker.checkIsOnValidThread();
        Logging.m137316d(TAG, "startVideoCapture()");
        if (screenCaptureParameters == null) {
            Logging.m137320w(TAG, "invalid parameter for video capture");
            return false;
        }
        this.screeenCaptureParameters = screenCaptureParameters;
        if (!this.factory.isScreenCaptureSupported()) {
            return false;
        }
        synchronized (this.objectLock) {
            try {
                try {
                    MediaProjection mediaProjection = this.requestedMediaProjection;
                    if (mediaProjection != null) {
                        CaptureFactory captureFactory = this.factory;
                        ScreenCaptureParameters screenCaptureParameters2 = this.screeenCaptureParameters;
                        MediaProjectionMgr.IScreenCapture iScreenCaptureCreateScreenCapture = captureFactory.createScreenCapture(screenCaptureParameters2.width, screenCaptureParameters2.height, screenCaptureParameters2.frameRate, screenCaptureParameters2.smoothCapture, screenCaptureParameters2.isScreenDp, screenCaptureParameters2.restartVirtualDisplay, mediaProjection, this);
                        this.screenCapture = iScreenCaptureCreateScreenCapture;
                        if (iScreenCaptureCreateScreenCapture != null) {
                            if (this.virtualDisplayCallback == null) {
                                MediaProjection.Callback callback = new MediaProjection.Callback() { // from class: io.agora.rtc2.extensions.MediaProjectionSource.1
                                    @Override // android.media.projection.MediaProjection.Callback
                                    public void onStop() {
                                        super.onStop();
                                        MediaProjectionSource.logD(MediaProjectionSource.TAG, "virtualDisplay onStop");
                                    }
                                };
                                this.virtualDisplayCallback = callback;
                                this.requestedMediaProjection.registerCallback(callback, new Handler(Looper.getMainLooper()));
                            }
                            this.screenCapture.startCaptureMaybeAsync();
                        }
                    } else {
                        getMediaProjectManager().requestPermission();
                    }
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    @CalledByNative
    public void stopAudioCapture() {
        Logging.m137316d(TAG, "stopAudioCapture()");
        this.checker.checkIsOnValidThread();
        synchronized (this.objectLock) {
            try {
                MediaProjectionMgr.IAudioCapture iAudioCapture = this.audioCapture;
                if (iAudioCapture != null) {
                    iAudioCapture.stopRecording();
                    this.audioCapture = null;
                }
                this.audioCaptureParameters = null;
                releaseMediaProjectionManager();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @CalledByNative
    public void stopVideoCapture() {
        Logging.m137316d(TAG, "stopVideoCapture()");
        this.checker.checkIsOnValidThread();
        synchronized (this.objectLock) {
            try {
                MediaProjectionMgr.IScreenCapture iScreenCapture = this.screenCapture;
                if (iScreenCapture != null) {
                    iScreenCapture.stopCaptureAndBlockUntilStopped();
                    this.screenCapture.dispose();
                    this.screenCapture = null;
                }
                this.screeenCaptureParameters = null;
                releaseMediaProjectionManager();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public MediaProjectionSource(@NonNull Callback callback, @NonNull CaptureFactory captureFactory) {
        this.objectLock = new Object();
        logD(TAG, "constructor()");
        this.callback = callback;
        CaptureFactory captureFactory2 = injectedFactory;
        if (captureFactory2 != null) {
            this.factory = captureFactory2;
        } else {
            this.factory = captureFactory;
        }
        this.checker = new ThreadUtils.ThreadChecker();
    }

    public static void logD(String str, String str2) {
        Logging.m137316d(str, str2);
    }

    public static void logE(String str, String str2) {
        Logging.m137317e(str, str2);
    }

    public static void logW(String str, String str2) {
        Logging.m137320w(str, str2);
    }
}

package org.webrtc.audio;

import android.content.Context;
import android.media.AudioManager;
import java.nio.ByteBuffer;
import org.webrtc.Logging;
import org.webrtc.audio.JavaAudioDeviceModule;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class WebRtcAudioTrack implements BufferCallback {
    private static final String TAG = "WebRtcAudioTrackExternal";
    private final AudioManager audioManager;
    private ByteBuffer byteBuffer;
    private final Context context;
    private volatile boolean enableAudio;
    private final Object lock;
    private long nativeAudioTrack;
    private final VolumeLogger volumeLogger;

    public WebRtcAudioTrack(Context context, AudioManager audioManager) {
        this(context, audioManager, null, null);
    }

    private int GetPlayoutUnderrunCount() {
        return 1;
    }

    private static native void nativeCacheDirectBufferAddress(long j11, ByteBuffer byteBuffer);

    private static native void nativeGetPlayoutData(long j11, int i11);

    public WebRtcAudioTrack(Context context, AudioManager audioManager, JavaAudioDeviceModule.AudioTrackErrorCallback audioTrackErrorCallback, JavaAudioDeviceModule.AudioTrackStateCallback audioTrackStateCallback) {
        this.enableAudio = false;
        this.lock = new Object();
        this.context = context;
        this.audioManager = audioManager;
        this.volumeLogger = new VolumeLogger(audioManager);
        Logging.m158480d(TAG, "ctor" + WebRtcAudioUtils.getThreadInfo());
    }

    private int getStreamMaxVolume() {
        Logging.m158480d(TAG, "getStreamMaxVolume");
        return this.audioManager.getStreamMaxVolume(0);
    }

    private int getStreamVolume() {
        Logging.m158480d(TAG, "getStreamVolume");
        return this.audioManager.getStreamVolume(0);
    }

    private boolean initPlayout(int i11, int i12, double d11) {
        Logging.m158480d(TAG, "initPlayout(sampleRate=" + i11 + ", channels=" + i12 + ", bufferSizeFactor=" + d11 + ")");
        nativeCacheDirectBufferAddress(this.nativeAudioTrack, this.byteBuffer);
        return true;
    }

    private boolean isVolumeFixed() {
        return this.audioManager.isVolumeFixed();
    }

    private boolean setStreamVolume(int i11) {
        Logging.m158480d(TAG, "setStreamVolume(" + i11 + ")");
        if (isVolumeFixed()) {
            Logging.m158481e(TAG, "The device implements a fixed volume policy.");
            return false;
        }
        this.audioManager.setStreamVolume(0, i11, 0);
        return true;
    }

    private boolean startPlayout() {
        this.volumeLogger.start();
        synchronized (this.lock) {
            Logging.m158480d(TAG, "startPlayout");
            this.enableAudio = true;
        }
        return true;
    }

    private boolean stopPlayout() {
        this.volumeLogger.stop();
        synchronized (this.lock) {
            Logging.m158480d(TAG, "stopPlayout");
            this.enableAudio = false;
        }
        return true;
    }

    @Override // org.webrtc.audio.BufferCallback
    public void buffer(ByteBuffer byteBuffer) {
        this.byteBuffer = byteBuffer;
    }

    @Override // org.webrtc.audio.BufferCallback
    public boolean data(int i11) {
        boolean z11;
        synchronized (this.lock) {
            try {
                if (this.enableAudio) {
                    nativeGetPlayoutData(this.nativeAudioTrack, i11);
                }
                z11 = this.enableAudio;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    public void setNativeAudioTrack(long j11) {
        this.nativeAudioTrack = j11;
    }

    public void setSpeakerMute(boolean z11) {
        Logging.m158484w(TAG, "setSpeakerMute(" + z11 + ")");
    }

    @Override // org.webrtc.audio.BufferCallback
    public void framesPerBuffer(int i11) {
    }
}

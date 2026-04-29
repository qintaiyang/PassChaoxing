package org.webrtc.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import java.nio.ByteBuffer;
import org.webrtc.Logging;
import org.webrtc.audio.JavaAudioDeviceModule;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class WebRtcAudioRecord implements BufferCallback {
    public static final int DEFAULT_AUDIO_FORMAT = 2;
    public static final int DEFAULT_AUDIO_SOURCE = 7;
    private static final String TAG = "WebRtcAudioRecordExternal";
    private final int audioFormat;
    private final AudioManager audioManager;
    private final int audioSource;
    private ByteBuffer byteBuffer;
    private final Context context;
    private volatile boolean enableAudio;
    private int framesPerBuffer;
    private final boolean isAcousticEchoCancelerSupported;
    private final boolean isNoiseSuppressorSupported;
    private final Object lock;
    private long nativeAudioRecord;

    public WebRtcAudioRecord(Context context, AudioManager audioManager) {
        this(context, audioManager, 7, 2, null, null, null, WebRtcAudioEffects.isAcousticEchoCancelerSupported(), WebRtcAudioEffects.isNoiseSuppressorSupported());
    }

    private boolean enableBuiltInAEC(boolean z11) {
        return true;
    }

    private boolean enableBuiltInNS(boolean z11) {
        return true;
    }

    private native void nativeCacheDirectBufferAddress(long j11, ByteBuffer byteBuffer);

    private native void nativeDataIsRecorded(long j11, int i11);

    public boolean isAudioConfigVerified() {
        return true;
    }

    public boolean isAudioSourceMatchingRecordingSession() {
        return true;
    }

    public WebRtcAudioRecord(Context context, AudioManager audioManager, int i11, int i12, JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback, JavaAudioDeviceModule.AudioRecordStateCallback audioRecordStateCallback, JavaAudioDeviceModule.SamplesReadyCallback samplesReadyCallback, boolean z11, boolean z12) {
        this.enableAudio = false;
        this.framesPerBuffer = 0;
        this.lock = new Object();
        if (z11 && !WebRtcAudioEffects.isAcousticEchoCancelerSupported()) {
            throw new IllegalArgumentException("HW AEC not supported");
        }
        if (z12 && !WebRtcAudioEffects.isNoiseSuppressorSupported()) {
            throw new IllegalArgumentException("HW NS not supported");
        }
        this.context = context;
        this.audioManager = audioManager;
        this.audioSource = i11;
        this.audioFormat = i12;
        this.isAcousticEchoCancelerSupported = z11;
        this.isNoiseSuppressorSupported = z12;
        Logging.m158480d(TAG, "ctor" + WebRtcAudioUtils.getThreadInfo());
    }

    private int initRecording(int i11, int i12) {
        Logging.m158480d(TAG, "initRecording(sampleRate=" + i11 + ", channels=" + i12 + ")");
        nativeCacheDirectBufferAddress(this.nativeAudioRecord, this.byteBuffer);
        return this.framesPerBuffer;
    }

    private boolean startRecording() {
        synchronized (this.lock) {
            Logging.m158480d(TAG, "startRecording");
            this.enableAudio = true;
        }
        return true;
    }

    private boolean stopRecording() {
        synchronized (this.lock) {
            Logging.m158480d(TAG, "stopRecording");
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
                    nativeDataIsRecorded(this.nativeAudioRecord, i11);
                }
                z11 = this.enableAudio;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    @Override // org.webrtc.audio.BufferCallback
    public void framesPerBuffer(int i11) {
        this.framesPerBuffer = i11;
    }

    public boolean isAcousticEchoCancelerSupported() {
        return this.isAcousticEchoCancelerSupported;
    }

    public boolean isNoiseSuppressorSupported() {
        return this.isNoiseSuppressorSupported;
    }

    public void setMicrophoneMute(boolean z11) {
        Logging.m158484w(TAG, "setMicrophoneMute(" + z11 + ")");
    }

    public void setNativeAudioRecord(long j11) {
        this.nativeAudioRecord = j11;
    }

    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("setPreferredDevice ");
        sb2.append(audioDeviceInfo != null ? Integer.valueOf(audioDeviceInfo.getId()) : null);
        Logging.m158480d(TAG, sb2.toString());
    }

    public WebRtcAudioRecord(Context context, AudioManager audioManager, int i11, int i12, boolean z11, boolean z12) {
        this.enableAudio = false;
        this.framesPerBuffer = 0;
        this.lock = new Object();
        if (z11 && !WebRtcAudioEffects.isAcousticEchoCancelerSupported()) {
            throw new IllegalArgumentException("HW AEC not supported");
        }
        if (z12 && !WebRtcAudioEffects.isNoiseSuppressorSupported()) {
            throw new IllegalArgumentException("HW NS not supported");
        }
        this.context = context;
        this.audioManager = audioManager;
        this.audioSource = i11;
        this.audioFormat = i12;
        this.isAcousticEchoCancelerSupported = z11;
        this.isNoiseSuppressorSupported = z12;
        Logging.m158480d(TAG, "ctor" + WebRtcAudioUtils.getThreadInfo());
    }
}

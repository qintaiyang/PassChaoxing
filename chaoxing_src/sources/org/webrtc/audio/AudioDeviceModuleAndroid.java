package org.webrtc.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;
import org.webrtc.JniCommon;
import org.webrtc.Logging;
import org.webrtc.audio.JavaAudioDeviceModule;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class AudioDeviceModuleAndroid implements AudioDeviceModule {
    private static final String TAG = "AudioDeviceModuleAndroid";
    private final WebRtcAudioRecord audioInput;
    private final AudioManager audioManager;
    private final WebRtcAudioTrack audioOutput;
    private final CaptureCallback captureCallback;
    private final Context context;
    private final int inputSampleRate;
    private long nativeAudioDeviceModule;
    private final Object nativeLock;
    private final int outputSampleRate;
    private final boolean useStereoInput;
    private final boolean useStereoOutput;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AudioRecordErrorCallback extends JavaAudioDeviceModule.AudioRecordErrorCallback {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AudioRecordStateCallback extends JavaAudioDeviceModule.AudioRecordStateCallback {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AudioTrackErrorCallback extends JavaAudioDeviceModule.AudioTrackErrorCallback {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AudioTrackStateCallback extends JavaAudioDeviceModule.AudioTrackStateCallback {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private int audioFormat;
        private final AudioManager audioManager;
        private AudioRecordErrorCallback audioRecordErrorCallback;
        private AudioRecordStateCallback audioRecordStateCallback;
        private int audioSource;
        private AudioTrackErrorCallback audioTrackErrorCallback;
        private AudioTrackStateCallback audioTrackStateCallback;
        private CaptureCallback captureCallback;
        private final Context context;
        private int inputSampleRate;
        private int outputSampleRate;
        private SamplesReadyCallback samplesReadyCallback;
        private boolean useHardwareAcousticEchoCanceler;
        private boolean useHardwareNoiseSuppressor;
        private boolean useStereoInput;
        private boolean useStereoOutput;

        private Builder(Context context) {
            this.audioSource = 7;
            this.audioFormat = 2;
            this.useHardwareAcousticEchoCanceler = AudioDeviceModuleAndroid.isBuiltInAcousticEchoCancelerSupported();
            this.useHardwareNoiseSuppressor = AudioDeviceModuleAndroid.isBuiltInNoiseSuppressorSupported();
            this.context = context;
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            this.audioManager = audioManager;
            this.inputSampleRate = WebRtcAudioManager.getSampleRate(audioManager);
            this.outputSampleRate = WebRtcAudioManager.getSampleRate(audioManager);
        }

        public AudioDeviceModuleAndroid createAudioDeviceModule() {
            Logging.m158480d(AudioDeviceModuleAndroid.TAG, "createAudioDeviceModule");
            if (this.useHardwareNoiseSuppressor) {
                Logging.m158480d(AudioDeviceModuleAndroid.TAG, "HW NS will be used.");
            } else {
                if (AudioDeviceModuleAndroid.isBuiltInNoiseSuppressorSupported()) {
                    Logging.m158480d(AudioDeviceModuleAndroid.TAG, "Overriding default behavior; now using WebRTC NS!");
                }
                Logging.m158480d(AudioDeviceModuleAndroid.TAG, "HW NS will not be used.");
            }
            if (this.useHardwareAcousticEchoCanceler) {
                Logging.m158480d(AudioDeviceModuleAndroid.TAG, "HW AEC will be used.");
            } else {
                if (AudioDeviceModuleAndroid.isBuiltInAcousticEchoCancelerSupported()) {
                    Logging.m158480d(AudioDeviceModuleAndroid.TAG, "Overriding default behavior; now using WebRTC AEC!");
                }
                Logging.m158480d(AudioDeviceModuleAndroid.TAG, "HW AEC will not be used.");
            }
            WebRtcAudioRecord webRtcAudioRecord = new WebRtcAudioRecord(this.context, this.audioManager, this.audioSource, this.audioFormat, this.audioRecordErrorCallback, this.audioRecordStateCallback, this.samplesReadyCallback, this.useHardwareAcousticEchoCanceler, this.useHardwareNoiseSuppressor);
            WebRtcAudioTrack webRtcAudioTrack = new WebRtcAudioTrack(this.context, this.audioManager, this.audioTrackErrorCallback, this.audioTrackStateCallback);
            CaptureCallback captureCallback = this.captureCallback;
            if (captureCallback != null) {
                captureCallback.addRecordCallback(webRtcAudioRecord);
            }
            return new AudioDeviceModuleAndroid(this.context, this.audioManager, webRtcAudioRecord, webRtcAudioTrack, this.inputSampleRate, this.outputSampleRate, this.useStereoInput, this.useStereoOutput, this.captureCallback);
        }

        public Builder setAudioFormat(int i11) {
            this.audioFormat = i11;
            return this;
        }

        public Builder setAudioRecordErrorCallback(AudioRecordErrorCallback audioRecordErrorCallback) {
            this.audioRecordErrorCallback = audioRecordErrorCallback;
            return this;
        }

        public Builder setAudioRecordStateCallback(AudioRecordStateCallback audioRecordStateCallback) {
            this.audioRecordStateCallback = audioRecordStateCallback;
            return this;
        }

        public Builder setAudioSource(int i11) {
            this.audioSource = i11;
            return this;
        }

        public Builder setAudioTrackErrorCallback(AudioTrackErrorCallback audioTrackErrorCallback) {
            this.audioTrackErrorCallback = audioTrackErrorCallback;
            return this;
        }

        public Builder setAudioTrackStateCallback(AudioTrackStateCallback audioTrackStateCallback) {
            this.audioTrackStateCallback = audioTrackStateCallback;
            return this;
        }

        public Builder setCaptureCallback(CaptureCallback captureCallback) {
            this.captureCallback = captureCallback;
            return this;
        }

        public Builder setInputSampleRate(int i11) {
            Logging.m158480d(AudioDeviceModuleAndroid.TAG, "Input sample rate overridden to: " + i11);
            this.inputSampleRate = i11;
            return this;
        }

        public Builder setOutputSampleRate(int i11) {
            Logging.m158480d(AudioDeviceModuleAndroid.TAG, "Output sample rate overridden to: " + i11);
            this.outputSampleRate = i11;
            return this;
        }

        public Builder setSampleRate(int i11) {
            Logging.m158480d(AudioDeviceModuleAndroid.TAG, "Input/Output sample rate overridden to: " + i11);
            this.inputSampleRate = i11;
            this.outputSampleRate = i11;
            return this;
        }

        public Builder setSamplesReadyCallback(SamplesReadyCallback samplesReadyCallback) {
            this.samplesReadyCallback = samplesReadyCallback;
            return this;
        }

        public Builder setUseHardwareAcousticEchoCanceler(boolean z11) {
            if (z11 && !AudioDeviceModuleAndroid.isBuiltInAcousticEchoCancelerSupported()) {
                Logging.m158481e(AudioDeviceModuleAndroid.TAG, "HW AEC not supported");
                z11 = false;
            }
            this.useHardwareAcousticEchoCanceler = z11;
            return this;
        }

        public Builder setUseHardwareNoiseSuppressor(boolean z11) {
            if (z11 && !AudioDeviceModuleAndroid.isBuiltInNoiseSuppressorSupported()) {
                Logging.m158481e(AudioDeviceModuleAndroid.TAG, "HW NS not supported");
                z11 = false;
            }
            this.useHardwareNoiseSuppressor = z11;
            return this;
        }

        public Builder setUseStereoInput(boolean z11) {
            this.useStereoInput = z11;
            return this;
        }

        public Builder setUseStereoOutput(boolean z11) {
            this.useStereoOutput = z11;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SamplesReadyCallback extends JavaAudioDeviceModule.SamplesReadyCallback {
    }

    private static native long nativeCreateAudioDeviceModuleAndroid(Context context, AudioManager audioManager, WebRtcAudioRecord webRtcAudioRecord, WebRtcAudioTrack webRtcAudioTrack, int i11, int i12, boolean z11, boolean z12);

    private static native void nativeLoopbackRecordedDataIsAvaileable(long j11, int i11);

    private static native boolean nativeLoopbackRecording(long j11);

    private static native boolean nativeRecording(long j11);

    private static native boolean nativeStartLoopbackRecording(long j11, ByteBuffer byteBuffer, int i11, int i12, int i13);

    private static native boolean nativeStartRecording(long j11);

    private static native boolean nativeStopLoopbackRecording(long j11);

    private static native boolean nativeStopRecording(long j11);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AudioSamples extends JavaAudioDeviceModule.AudioSamples {
        public AudioSamples(int i11, int i12, int i13, byte[] bArr) {
            super(i11, i12, i13, bArr);
        }
    }

    private AudioDeviceModuleAndroid(Context context, AudioManager audioManager, WebRtcAudioRecord webRtcAudioRecord, WebRtcAudioTrack webRtcAudioTrack, int i11, int i12, boolean z11, boolean z12, CaptureCallback captureCallback) {
        this.nativeLock = new Object();
        this.context = context;
        this.audioManager = audioManager;
        this.audioInput = webRtcAudioRecord;
        this.audioOutput = webRtcAudioTrack;
        this.inputSampleRate = i11;
        this.outputSampleRate = i12;
        this.useStereoInput = z11;
        this.useStereoOutput = z12;
        this.captureCallback = captureCallback;
    }

    public static Builder builder(Context context) {
        return new Builder(context);
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public long getNativeAudioDeviceModulePointer() {
        long j11;
        synchronized (this.nativeLock) {
            try {
                if (this.nativeAudioDeviceModule == 0) {
                    this.nativeAudioDeviceModule = nativeCreateAudioDeviceModuleAndroid(this.context, this.audioManager, this.audioInput, this.audioOutput, this.inputSampleRate, this.outputSampleRate, this.useStereoInput, this.useStereoOutput);
                }
                j11 = this.nativeAudioDeviceModule;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j11;
    }

    public void loopbackRecordedDataIsAvaileable(int i11) {
        nativeLoopbackRecordedDataIsAvaileable(this.nativeAudioDeviceModule, i11);
    }

    public boolean loopbackRecording() {
        return nativeLoopbackRecording(this.nativeAudioDeviceModule);
    }

    public boolean recording() {
        return nativeRecording(this.nativeAudioDeviceModule);
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public void release() {
        synchronized (this.nativeLock) {
            try {
                long j11 = this.nativeAudioDeviceModule;
                if (j11 != 0) {
                    JniCommon.nativeReleaseRef(j11);
                    this.nativeAudioDeviceModule = 0L;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        CaptureCallback captureCallback = this.captureCallback;
        if (captureCallback != null) {
            captureCallback.removeRecordCallback(this.audioInput);
        }
    }

    public void setAudioRender(AudioRender audioRender) {
        audioRender.addCallback(this.audioOutput);
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public void setMicrophoneMute(boolean z11) {
        Logging.m158480d(TAG, "setMicrophoneMute: " + z11);
        this.audioInput.setMicrophoneMute(z11);
    }

    @RequiresApi(23)
    public void setPreferredInputDevice(AudioDeviceInfo audioDeviceInfo) {
        Logging.m158480d(TAG, "setPreferredInputDevice: " + audioDeviceInfo);
        this.audioInput.setPreferredDevice(audioDeviceInfo);
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public void setSpeakerMute(boolean z11) {
        Logging.m158480d(TAG, "setSpeakerMute: " + z11);
        this.audioOutput.setSpeakerMute(z11);
    }

    public boolean startLoopbackRecording(ByteBuffer byteBuffer, int i11, int i12, int i13) {
        return nativeStartLoopbackRecording(this.nativeAudioDeviceModule, byteBuffer, i11, i12, i13);
    }

    public boolean startRecording() {
        return nativeStartRecording(this.nativeAudioDeviceModule);
    }

    public boolean stopLoopbackRecording() {
        return nativeStopLoopbackRecording(this.nativeAudioDeviceModule);
    }

    public boolean stopRecording() {
        return nativeStopRecording(this.nativeAudioDeviceModule);
    }

    public static boolean isBuiltInAcousticEchoCancelerSupported() {
        return WebRtcAudioEffects.isAcousticEchoCancelerSupported();
    }

    public static boolean isBuiltInNoiseSuppressorSupported() {
        return WebRtcAudioEffects.isNoiseSuppressorSupported();
    }
}

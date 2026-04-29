package io.agora.rtc2.extensions;

import android.annotation.TargetApi;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.projection.MediaProjection;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import i10.C33784l0;
import i10.C33786m0;
import i10.C33797u;
import io.agora.base.internal.ThreadUtils;
import io.agora.rtc2.extensions.MediaProjectionMgr;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AudioCapture implements MediaProjectionMgr.IAudioCapture {
    private static final long AUDIO_RECORD_THREAD_JOIN_TIMEOUT_MS = 2000;
    private static final int BITS_PER_SAMPLE = 16;
    private static final int BUFFERS_PER_SECOND = 100;
    private static final int BUFFER_SIZE_FACTOR = 2;
    private static final int CALLBACK_BUFFER_SIZE_MS = 10;
    private static final String TAG = "AudioCapture";

    @NonNull
    private final MediaProjectionMgr.AudioFrameListener audioFrameListener;

    @Nullable
    private AudioRecord audioRecord;

    @Nullable
    private ByteBuffer byteBuffer;
    private final int channels;
    private byte[] emptyBytes;

    @Nullable
    private final MediaProjectionMgr.AudioRecordErrorCallback errorCallback;

    @NonNull
    private final MediaProjection mediaProjection;
    private int omitDataSize;
    private final int sampleRate;

    @Nullable
    private AudioRecordThread audioThread = null;
    private volatile boolean microphoneMute = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AudioRecordStartErrorCode {
        AUDIO_RECORD_START_EXCEPTION,
        AUDIO_RECORD_START_STATE_MISMATCH
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class AudioRecordThread extends Thread {
        private volatile boolean keepAlive;

        public AudioRecordThread(String str) {
            super(str);
            this.keepAlive = true;
        }

        public String getThreadInfo() {
            return "@[name=" + Thread.currentThread().getName() + ", id=" + Thread.currentThread().getId() + "]";
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IllegalStateException, SecurityException, IllegalArgumentException {
            Process.setThreadPriority(-19);
            MediaProjectionSource.logD(AudioCapture.TAG, "AudioRecordThread " + getThreadInfo());
            AudioCapture.assertTrue(AudioCapture.this.audioRecord.getRecordingState() == 3);
            int i11 = 0;
            while (this.keepAlive) {
                int i12 = AudioCapture.this.audioRecord.read(AudioCapture.this.byteBuffer, AudioCapture.this.byteBuffer.capacity());
                if (i12 == AudioCapture.this.byteBuffer.capacity()) {
                    if (AudioCapture.this.microphoneMute) {
                        AudioCapture.this.byteBuffer.clear();
                        AudioCapture.this.byteBuffer.put(AudioCapture.this.emptyBytes);
                    }
                    i11 += i12;
                    if (i11 > AudioCapture.this.omitDataSize && this.keepAlive) {
                        AudioCapture.this.audioFrameListener.onDataIsRecorded(i12);
                    }
                } else {
                    String str = "AudioRecord.read failed: " + i12;
                    MediaProjectionSource.logE(AudioCapture.TAG, str);
                    if (i12 == -3) {
                        this.keepAlive = false;
                        AudioCapture.this.reportWebRtcAudioRecordError(str);
                    }
                }
            }
            try {
                if (AudioCapture.this.audioRecord != null) {
                    AudioCapture.this.audioRecord.stop();
                }
            } catch (IllegalStateException e11) {
                MediaProjectionSource.logE(AudioCapture.TAG, "AudioRecord.stop failed: " + e11.getMessage());
            }
        }

        public void stopThread() {
            MediaProjectionSource.logD(AudioCapture.TAG, "stopThread");
            this.keepAlive = false;
        }
    }

    private int channelCountToConfiguration(int i11) {
        return i11 == 1 ? 16 : 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void assertTrue(boolean z11) {
        if (!z11) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private void logMainParameters() {
        MediaProjectionSource.logD(TAG, "AudioRecord: session ID: " + this.audioRecord.getAudioSessionId() + ", channels: " + this.audioRecord.getChannelCount() + ", sample rate: " + this.audioRecord.getSampleRate());
    }

    private void releaseAudioResources() {
        MediaProjectionSource.logD(TAG, "releaseAudioResources");
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord != null) {
            audioRecord.release();
            this.audioRecord = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportWebRtcAudioRecordError(String str) {
        MediaProjectionSource.logE(TAG, "Run-time recording error: " + str);
        MediaProjectionMgr.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordError(str);
        }
    }

    private void reportWebRtcAudioRecordInitError(String str) {
        MediaProjectionSource.logE(TAG, "Init recording error: " + str);
        MediaProjectionMgr.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordInitError(str);
        }
    }

    private void reportWebRtcAudioRecordStartError(AudioRecordStartErrorCode audioRecordStartErrorCode, String str) {
        MediaProjectionSource.logE(TAG, "Start recording error: " + audioRecordStartErrorCode + ". " + str);
        MediaProjectionMgr.AudioRecordErrorCallback audioRecordErrorCallback = this.errorCallback;
        if (audioRecordErrorCallback != null) {
            audioRecordErrorCallback.onWebRtcAudioRecordStartError(audioRecordStartErrorCode, str);
        }
    }

    @TargetApi(29)
    public int initRecording() throws UnsupportedOperationException {
        MediaProjectionSource.logD(TAG, "initRecording(sampleRate=" + this.sampleRate + ", channels=" + this.channels + ")");
        if (this.audioRecord != null) {
            reportWebRtcAudioRecordInitError("InitRecording called twice without StopRecording.");
            return -1;
        }
        int i11 = this.channels * 2;
        int i12 = this.sampleRate / 100;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i11 * i12);
        this.byteBuffer = byteBufferAllocateDirect;
        if (!byteBufferAllocateDirect.hasArray()) {
            reportWebRtcAudioRecordInitError("ByteBuffer does not have backing array.");
            return -1;
        }
        MediaProjectionSource.logD(TAG, "byteBuffer.capacity: " + this.byteBuffer.capacity());
        this.emptyBytes = new byte[this.byteBuffer.capacity()];
        this.audioFrameListener.onCacheBufferReady(this.byteBuffer);
        int iChannelCountToConfiguration = channelCountToConfiguration(this.channels);
        int minBufferSize = AudioRecord.getMinBufferSize(this.sampleRate, iChannelCountToConfiguration, 2);
        if (minBufferSize == -1 || minBufferSize == -2) {
            reportWebRtcAudioRecordInitError("AudioRecord.getMinBufferSize failed: " + minBufferSize);
            return -1;
        }
        MediaProjectionSource.logD(TAG, "AudioRecord.getMinBufferSize: " + minBufferSize);
        int iMax = Math.max(minBufferSize * 2, this.byteBuffer.capacity());
        MediaProjectionSource.logD(TAG, "bufferSizeInBytes: " + iMax);
        C33786m0.m136762a();
        AudioRecord audioRecordBuild = C33797u.m136801a().setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(this.sampleRate).setChannelMask(iChannelCountToConfiguration).build()).setBufferSizeInBytes(iMax).setAudioPlaybackCaptureConfig(C33784l0.m136760a(this.mediaProjection).addMatchingUsage(1).build()).build();
        this.audioRecord = audioRecordBuild;
        if (audioRecordBuild != null && audioRecordBuild.getState() == 1) {
            logMainParameters();
            return i12;
        }
        reportWebRtcAudioRecordInitError("Failed to create a new AudioRecord instance");
        releaseAudioResources();
        return -1;
    }

    public void setMicrophoneMute(boolean z11) {
        MediaProjectionSource.logE(TAG, "setMicrophoneMute(" + z11 + ")");
        this.microphoneMute = z11;
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.IAudioCapture
    @TargetApi(29)
    public boolean startRecording() throws IllegalStateException {
        MediaProjectionSource.logD(TAG, "startRecording");
        if (initRecording() <= 0) {
            return false;
        }
        try {
            this.audioRecord.startRecording();
            if (this.audioRecord.getRecordingState() == 3) {
                AudioRecordThread audioRecordThread = new AudioRecordThread("AudioRecordJavaThread");
                this.audioThread = audioRecordThread;
                audioRecordThread.start();
                return true;
            }
            reportWebRtcAudioRecordStartError(AudioRecordStartErrorCode.AUDIO_RECORD_START_STATE_MISMATCH, "AudioRecord.startRecording failed - incorrect state :" + this.audioRecord.getRecordingState());
            return false;
        } catch (IllegalStateException e11) {
            reportWebRtcAudioRecordStartError(AudioRecordStartErrorCode.AUDIO_RECORD_START_EXCEPTION, "AudioRecord.startRecording failed: " + e11.getMessage());
            return false;
        }
    }

    public AudioCapture(int i11, int i12, @NonNull MediaProjection mediaProjection, @Nullable MediaProjectionMgr.AudioRecordErrorCallback audioRecordErrorCallback, @NonNull MediaProjectionMgr.AudioFrameListener audioFrameListener) {
        this.mediaProjection = mediaProjection;
        this.channels = i11;
        this.sampleRate = i12;
        this.audioFrameListener = audioFrameListener;
        this.errorCallback = audioRecordErrorCallback;
        this.omitDataSize = (i12 / 100) * i11 * 100;
    }

    @Override // io.agora.rtc2.extensions.MediaProjectionMgr.IAudioCapture
    public void stopRecording() {
        MediaProjectionSource.logD(TAG, "stopRecording");
        AudioRecordThread audioRecordThread = this.audioThread;
        if (audioRecordThread != null) {
            audioRecordThread.stopThread();
            if (!ThreadUtils.joinUninterruptibly(this.audioThread, 2000L)) {
                MediaProjectionSource.logE(TAG, "Join of AudioRecordJavaThread timed out");
            }
            this.audioThread = null;
        }
        releaseAudioResources();
    }
}

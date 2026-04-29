package io.agora.base.internal.voiceengine;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRouting;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import androidx.annotation.Nullable;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import java.nio.ByteBuffer;
import org.easydarwin.util.C38398C;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WebRtcAudioTrack {
    private static final long AUDIO_TRACK_THREAD_JOIN_TIMEOUT_MS = 2000;
    private static final int BITS_PER_SAMPLE = 16;
    private static final int BUFFERS_PER_SECOND = 100;
    private static final int CALCULATE_LATENCY_PERIOD = 40;
    private static final int CALLBACK_BUFFER_SIZE_MS = 10;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_FORCE_CALC_TIME = 3;
    private static final int DEFAULT_PLAYOUT_LATENCY = 160;
    private static final int DEFAULT_USAGE;
    private static final String TAG = "WebRtcAudioTrack [JavaAdm]";
    private static final int UNDERRUN_THREDTHOD_PER_PERIOD = 2;

    @TargetApi(21)
    private static int contentType;

    @Nullable
    private static ErrorCallback errorCallback;

    @Nullable
    private static WebRtcAudioTrackErrorCallback errorCallbackOld;
    private static volatile boolean speakerMute;
    private static int streamType;

    @Nullable
    private static AudioTrackRouteCallback trackRouteCallback;
    private static int usageAttribute;
    private final AudioManager audioManager;

    @Nullable
    private AudioTrackThread audioThread;

    @Nullable
    private AudioTrack audioTrack;
    private ByteBuffer byteBuffer;
    private byte[] emptyBytes;
    private int mBytesPerFrame;
    private int mForceCalcCount;
    private long mFramesWritten;
    private int mPlayoutLatency;
    private int mPlayoutLoopCounter;
    private int mUnderrunCount;
    private final long nativeAudioTrack;
    private int playPreviousUnderrun;
    private final ThreadUtils.ThreadChecker threadChecker;

    @Nullable
    private AudioTrackRoutingListener trackRouteListener;

    @Nullable
    private AudioTrackRoutingListenerForAPI23 trackRouteListenerForAPI23;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AudioTrackRouteCallback {
        void onAudioTrackRouteNotify(int i11, AudioDeviceInfo audioDeviceInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AudioTrackStartErrorCode {
        AUDIO_TRACK_START_EXCEPTION,
        AUDIO_TRACK_START_STATE_MISMATCH
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class AudioTrackThread extends Thread {
        private volatile boolean keepAlive;

        @TargetApi(21)
        private int writeOnLollipop(AudioTrack audioTrack, ByteBuffer byteBuffer, int i11) {
            return audioTrack.write(byteBuffer, i11, 0);
        }

        public AudioTrackThread(String str) {
            super(str);
            this.keepAlive = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IllegalStateException, SecurityException, IllegalArgumentException {
            Process.setThreadPriority(-19);
            Logging.m137316d(WebRtcAudioTrack.TAG, "AudioTrackThread" + WebRtcAudioUtils.getThreadInfo());
            WebRtcAudioTrack.assertTrue(WebRtcAudioTrack.this.audioTrack.getPlayState() == 3);
            int iCapacity = WebRtcAudioTrack.this.byteBuffer.capacity();
            while (this.keepAlive) {
                WebRtcAudioTrack webRtcAudioTrack = WebRtcAudioTrack.this;
                webRtcAudioTrack.nativeGetPlayoutData(iCapacity, webRtcAudioTrack.mPlayoutLatency, WebRtcAudioTrack.this.nativeAudioTrack);
                WebRtcAudioTrack.assertTrue(iCapacity <= WebRtcAudioTrack.this.byteBuffer.remaining());
                if (WebRtcAudioTrack.speakerMute) {
                    WebRtcAudioTrack.this.byteBuffer.clear();
                    WebRtcAudioTrack.this.byteBuffer.put(WebRtcAudioTrack.this.emptyBytes);
                    WebRtcAudioTrack.this.byteBuffer.position(0);
                }
                System.nanoTime();
                int iWriteOnLollipop = WebRtcAudioUtils.runningOnLollipopOrHigher() ? writeOnLollipop(WebRtcAudioTrack.this.audioTrack, WebRtcAudioTrack.this.byteBuffer, iCapacity) : writePreLollipop(WebRtcAudioTrack.this.audioTrack, WebRtcAudioTrack.this.byteBuffer, iCapacity);
                if (iWriteOnLollipop != iCapacity) {
                    Logging.m137317e(WebRtcAudioTrack.TAG, "AudioTrack.write played invalid number of bytes: " + iWriteOnLollipop);
                    if (iWriteOnLollipop < 0) {
                        this.keepAlive = false;
                        WebRtcAudioTrack.this.reportWebRtcAudioTrackError("AudioTrack.write failed: " + iWriteOnLollipop);
                    }
                }
                if (WebRtcAudioTrack.this.mFramesWritten == 0) {
                    Logging.m137316d(WebRtcAudioTrack.TAG, "AudioTrackThread write first frame : " + iWriteOnLollipop + " finished.");
                }
                WebRtcAudioTrack.access$914(WebRtcAudioTrack.this, iWriteOnLollipop / r5.mBytesPerFrame);
                try {
                    if (!WebRtcAudioUtils.runningOnNougatOrHigher()) {
                        WebRtcAudioTrack.this.mPlayoutLatency = 160;
                    } else if (WebRtcAudioTrack.this.mPlayoutLoopCounter % 40 == 0) {
                        int underrunCount = WebRtcAudioTrack.this.audioTrack.getUnderrunCount();
                        if (underrunCount - WebRtcAudioTrack.this.mUnderrunCount > 2 || WebRtcAudioTrack.this.mForceCalcCount > 0) {
                            WebRtcAudioTrack.this.calculateLatencyMillis();
                            WebRtcAudioTrack.access$1310(WebRtcAudioTrack.this);
                        }
                        WebRtcAudioTrack.this.mUnderrunCount = underrunCount;
                    }
                    WebRtcAudioTrack webRtcAudioTrack2 = WebRtcAudioTrack.this;
                    webRtcAudioTrack2.mPlayoutLoopCounter = (webRtcAudioTrack2.mPlayoutLoopCounter + 1) % 40;
                } catch (Throwable th2) {
                    Logging.m137317e(WebRtcAudioTrack.TAG, "calculateLatencyMillis failed: " + th2.getMessage());
                }
                WebRtcAudioTrack.this.byteBuffer.rewind();
            }
            if (WebRtcAudioTrack.this.audioTrack != null) {
                Logging.m137316d(WebRtcAudioTrack.TAG, "Calling AudioTrack.stop...");
                try {
                    WebRtcAudioTrack.this.audioTrack.stop();
                    Logging.m137316d(WebRtcAudioTrack.TAG, "AudioTrack.stop is done.");
                } catch (Exception e11) {
                    Logging.m137317e(WebRtcAudioTrack.TAG, "AudioTrack.stop failed: " + e11.getMessage());
                }
            }
        }

        public void stopThread() {
            Logging.m137316d(WebRtcAudioTrack.TAG, "stopThread");
            this.keepAlive = false;
        }

        private int writePreLollipop(AudioTrack audioTrack, ByteBuffer byteBuffer, int i11) {
            return audioTrack.write(byteBuffer.array(), byteBuffer.arrayOffset(), i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ErrorCallback {
        void onWebRtcAudioTrackError(String str);

        void onWebRtcAudioTrackInitError(String str);

        void onWebRtcAudioTrackStartError(AudioTrackStartErrorCode audioTrackStartErrorCode, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    public interface WebRtcAudioTrackErrorCallback {
        void onWebRtcAudioTrackError(String str);

        void onWebRtcAudioTrackInitError(String str);

        void onWebRtcAudioTrackStartError(String str);
    }

    private int channelCountToConfiguration(int i11) {
        return i11 == 1 ? 4 : 12;
    }

    @TargetApi(21)
    private static int getDefaultUsageAttributeOnLollipopOrHigher() {
        return 2;
    }

    private int getUnderrunCountOnLowerThanNougat() {
        return -1;
    }

    @TargetApi(21)
    private void initPlayoutParametersOnLollipopOrHigher(boolean z11) {
        if (z11) {
            contentType = 1;
            setAudioTrackUsageAttribute(2);
        } else {
            contentType = 2;
            setAudioTrackUsageAttribute(1);
        }
    }

    private native void nativeCacheDirectBufferAddress(ByteBuffer byteBuffer, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeGetPlayoutData(int i11, int i12, long j11);

    @Deprecated
    public static void setErrorCallback(WebRtcAudioTrackErrorCallback webRtcAudioTrackErrorCallback) {
        Logging.m137316d(TAG, "Set error callback (deprecated");
        errorCallbackOld = webRtcAudioTrackErrorCallback;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class AudioTrackRoutingListener implements AudioRouting.OnRoutingChangedListener {
        private AudioTrackRoutingListener() {
        }

        @Override // android.media.AudioRouting.OnRoutingChangedListener
        public void onRoutingChanged(AudioRouting audioRouting) {
            int type;
            AudioDeviceInfo preferredDevice = audioRouting.getPreferredDevice();
            if (preferredDevice != null) {
                type = preferredDevice.getType();
            } else {
                type = -1;
            }
            AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
            if (routedDevice != null && type == -1) {
                type = routedDevice.getType();
            }
            if (routedDevice != null && WebRtcAudioTrack.trackRouteCallback != null) {
                WebRtcAudioTrack.trackRouteCallback.onAudioTrackRouteNotify(1, routedDevice);
            }
            WebRtcAudioTrack.this.mForceCalcCount = 3;
            Logging.m137316d(WebRtcAudioTrack.TAG, "[USB] [AudioTrack-audioRouting] onRoutingChanged: " + type);
        }
    }

    public static /* synthetic */ int access$1310(WebRtcAudioTrack webRtcAudioTrack) {
        int i11 = webRtcAudioTrack.mForceCalcCount;
        webRtcAudioTrack.mForceCalcCount = i11 - 1;
        return i11;
    }

    public static /* synthetic */ long access$914(WebRtcAudioTrack webRtcAudioTrack, long j11) {
        long j12 = webRtcAudioTrack.mFramesWritten + j11;
        webRtcAudioTrack.mFramesWritten = j12;
        return j12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void assertTrue(boolean z11) {
        if (!z11) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int calculateLatencyMillis() {
        if (this.audioTrack == null) {
            Logging.m137317e(TAG, "audiotrack is null");
            return -1;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            AudioTimestamp audioTimestamp = new AudioTimestamp();
            if (!this.audioTrack.getTimestamp(audioTimestamp)) {
                Logging.m137317e(TAG, "audioTimestamp is unavailable");
                return -1;
            }
            long j11 = this.mFramesWritten;
            long jNanoTime = System.nanoTime();
            long sampleRate = audioTimestamp.nanoTime + (((j11 - audioTimestamp.framePosition) * C38398C.NANOS_PER_SECOND) / this.audioTrack.getSampleRate());
            int i11 = (int) ((sampleRate - jNanoTime) / 1000000);
            int bufferSizeInFrames = (this.audioTrack.getBufferSizeInFrames() * 1000) / this.audioTrack.getSampleRate();
            int i12 = (bufferSizeInFrames > 20 ? bufferSizeInFrames / 2 : 10) + i11;
            Logging.m137316d(TAG, "calculateLatencyMillis, latencyMillis " + i11 + ",  appFrameHardwareTimeNano " + sampleRate + ", appTimeNano" + jNanoTime + ", audioTimestamp.nanoTime " + audioTimestamp.nanoTime + ", appFrameIndex " + j11 + ", audioTimestamp.framePosition " + audioTimestamp.framePosition + ", extraTime " + bufferSizeInFrames + ", last latency " + this.mPlayoutLatency + ", new latency: " + i12);
            this.mPlayoutLatency = i12;
        } else {
            this.mPlayoutLatency = 160;
        }
        return this.mPlayoutLatency;
    }

    @TargetApi(21)
    private static AudioTrack createAudioTrackOnLollipopOrHigher(int i11, int i12, int i13) {
        Logging.m137316d(TAG, "createAudioTrackOnLollipopOrHigher");
        int nativeOutputSampleRate = AudioTrack.getNativeOutputSampleRate(0);
        Logging.m137316d(TAG, "nativeOutputSampleRate: " + nativeOutputSampleRate);
        if (i11 != nativeOutputSampleRate) {
            Logging.m137320w(TAG, "Unable to use fast mode since requested sample rate is not native");
        }
        if (usageAttribute != DEFAULT_USAGE) {
            Logging.m137320w(TAG, "A non default usage attribute is used: " + usageAttribute);
        }
        return new AudioTrack(new AudioAttributes.Builder().setUsage(usageAttribute).setContentType(contentType).build(), new AudioFormat.Builder().setEncoding(2).setSampleRate(i11).setChannelMask(i12).build(), i13, 1, 0);
    }

    private static AudioTrack createAudioTrackOnLowerThanLollipop(int i11, int i12, int i13) {
        return new AudioTrack(streamType, i11, i12, 2, i13, 1);
    }

    private int getStreamMaxVolume() {
        this.threadChecker.checkIsOnValidThread();
        Logging.m137316d(TAG, "getStreamMaxVolume");
        assertTrue(this.audioManager != null);
        return this.audioManager.getStreamMaxVolume(streamType);
    }

    private int getStreamVolume() {
        this.threadChecker.checkIsOnValidThread();
        Logging.m137316d(TAG, "getStreamVolume");
        assertTrue(this.audioManager != null);
        return this.audioManager.getStreamVolume(streamType);
    }

    @TargetApi(24)
    private int getUnderrunCount() {
        this.threadChecker.checkIsOnValidThread();
        int underrunCountOnNougatOrHigher = WebRtcAudioUtils.runningOnNougatOrHigher() ? getUnderrunCountOnNougatOrHigher() : getUnderrunCountOnLowerThanNougat();
        Logging.m137316d(TAG, "getUnderrunCount " + underrunCountOnNougatOrHigher);
        return underrunCountOnNougatOrHigher;
    }

    @TargetApi(24)
    private int getUnderrunCountOnNougatOrHigher() {
        AudioTrack audioTrack;
        try {
            audioTrack = this.audioTrack;
        } catch (Exception e11) {
            Logging.m137318e(TAG, "getUnderrun fail ", e11);
        }
        int underrunCount = (audioTrack == null || audioTrack.getPlayState() != 3) ? 0 : this.audioTrack.getUnderrunCount();
        int i11 = underrunCount - this.playPreviousUnderrun;
        int i12 = i11 >= 0 ? i11 : 0;
        this.playPreviousUnderrun = underrunCount;
        if (i12 > 0) {
            Logging.m137316d(TAG, "Android AudioTrack underrun count: " + i12);
        }
        return i12;
    }

    private boolean initPlayout(int i11, int i12, float f11, boolean z11) {
        AudioTrackRoutingListener audioTrackRoutingListener;
        AudioTrackRouteCallback audioTrackRouteCallback;
        this.threadChecker.checkIsOnValidThread();
        Logging.m137316d(TAG, "initPlayout(sampleRate=" + i11 + ", channels=" + i12 + ", bufferSizeFactor=" + f11 + ", chatMode = " + z11 + ")");
        int i13 = i12 * 2;
        this.mBytesPerFrame = i13;
        this.byteBuffer = ByteBuffer.allocateDirect(i13 * (i11 / 100));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("byteBuffer.capacity: ");
        sb2.append(this.byteBuffer.capacity());
        Logging.m137316d(TAG, sb2.toString());
        this.emptyBytes = new byte[this.byteBuffer.capacity()];
        nativeCacheDirectBufferAddress(this.byteBuffer, this.nativeAudioTrack);
        int iChannelCountToConfiguration = channelCountToConfiguration(i12);
        int minBufferSize = (int) (AudioTrack.getMinBufferSize(i11, iChannelCountToConfiguration, 2) * f11);
        Logging.m137316d(TAG, "minBufferSizeInBytes: " + minBufferSize);
        if (minBufferSize < this.byteBuffer.capacity()) {
            reportWebRtcAudioTrackInitError("AudioTrack.getMinBufferSize returns an invalid value.");
            return false;
        }
        if (this.audioTrack != null) {
            reportWebRtcAudioTrackInitError("Conflict with existing AudioTrack.");
            releaseAudioResources();
        }
        try {
            Logging.m137316d(TAG, "initPlayout audio mode: " + WebRtcAudioUtils.modeToString(this.audioManager.getMode()));
            if (WebRtcAudioUtils.runningOnLollipopOrHigher()) {
                initPlayoutParametersOnLollipopOrHigher(z11);
                this.audioTrack = createAudioTrackOnLollipopOrHigher(i11, iChannelCountToConfiguration, minBufferSize);
            } else {
                initPlayoutParametersOnLowerThanLollipop(z11);
                this.audioTrack = createAudioTrackOnLowerThanLollipop(i11, iChannelCountToConfiguration, minBufferSize);
            }
            AudioTrack audioTrack = this.audioTrack;
            if (audioTrack == null || audioTrack.getState() != 1) {
                reportWebRtcAudioTrackInitError("Initialization of audio track failed.");
                releaseAudioResources();
                return false;
            }
            logMainParameters();
            logMainParametersExtended();
            int i14 = Build.VERSION.SDK_INT;
            if (i14 < 23 || !ContextUtils.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.audio.output")) {
                Logging.m137316d(TAG, "[USB] audioTrack has no PackageManager.FEATURE_AUDIO_OUTPUT");
            } else {
                AudioDeviceInfo preferredDevice = this.audioTrack.getPreferredDevice();
                if (preferredDevice != null) {
                    Logging.m137316d(TAG, "[USB] audio track deviceType = " + preferredDevice.getType());
                } else {
                    Logging.m137316d(TAG, "[USB] audioTrack has no preferred device");
                    preferredDevice = this.audioTrack.getRoutedDevice();
                    if (preferredDevice != null) {
                        Logging.m137316d(TAG, "[USB] initPlayout-getRoutedDevice deviceType = " + preferredDevice.getType());
                    }
                }
                if (preferredDevice != null && (audioTrackRouteCallback = trackRouteCallback) != null) {
                    audioTrackRouteCallback.onAudioTrackRouteNotify(1, preferredDevice);
                }
            }
            if (i14 == 23) {
                AudioTrackRoutingListenerForAPI23 audioTrackRoutingListenerForAPI23 = this.trackRouteListenerForAPI23;
                if (audioTrackRoutingListenerForAPI23 != null) {
                    this.audioTrack.addOnRoutingChangedListener((AudioTrack.OnRoutingChangedListener) audioTrackRoutingListenerForAPI23, (Handler) null);
                }
            } else if (i14 > 23 && (audioTrackRoutingListener = this.trackRouteListener) != null) {
                this.audioTrack.addOnRoutingChangedListener(audioTrackRoutingListener, (Handler) null);
            }
            return true;
        } catch (IllegalArgumentException e11) {
            reportWebRtcAudioTrackInitError(e11.getMessage());
            releaseAudioResources();
            return false;
        }
    }

    private void initPlayoutParametersOnLowerThanLollipop(boolean z11) {
        if (z11) {
            streamType = 0;
        } else {
            streamType = 3;
        }
    }

    private void logMainParameters() {
        Logging.m137316d(TAG, "AudioTrack: session ID: " + this.audioTrack.getAudioSessionId() + ", channels: " + this.audioTrack.getChannelCount() + ", sample rate: " + this.audioTrack.getSampleRate() + ", max gain: " + AudioTrack.getMaxVolume());
    }

    private void releaseAudioResources() {
        Logging.m137316d(TAG, "releaseAudioResources");
        AudioTrack audioTrack = this.audioTrack;
        if (audioTrack != null) {
            audioTrack.release();
            this.audioTrack = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportWebRtcAudioTrackError(String str) {
        Logging.m137317e(TAG, "Run-time playback error: " + str);
        WebRtcAudioUtils.logAudioState(TAG);
        WebRtcAudioTrackErrorCallback webRtcAudioTrackErrorCallback = errorCallbackOld;
        if (webRtcAudioTrackErrorCallback != null) {
            webRtcAudioTrackErrorCallback.onWebRtcAudioTrackError(str);
        }
        ErrorCallback errorCallback2 = errorCallback;
        if (errorCallback2 != null) {
            errorCallback2.onWebRtcAudioTrackError(str);
        }
    }

    private void reportWebRtcAudioTrackInitError(String str) {
        Logging.m137317e(TAG, "Init playout error: " + str);
        WebRtcAudioUtils.logAudioState(TAG);
        WebRtcAudioTrackErrorCallback webRtcAudioTrackErrorCallback = errorCallbackOld;
        if (webRtcAudioTrackErrorCallback != null) {
            webRtcAudioTrackErrorCallback.onWebRtcAudioTrackInitError(str);
        }
        ErrorCallback errorCallback2 = errorCallback;
        if (errorCallback2 != null) {
            errorCallback2.onWebRtcAudioTrackInitError(str);
        }
    }

    private void reportWebRtcAudioTrackStartError(AudioTrackStartErrorCode audioTrackStartErrorCode, String str) {
        Logging.m137317e(TAG, "Start playout error: " + audioTrackStartErrorCode + ". " + str);
        WebRtcAudioUtils.logAudioState(TAG);
        WebRtcAudioTrackErrorCallback webRtcAudioTrackErrorCallback = errorCallbackOld;
        if (webRtcAudioTrackErrorCallback != null) {
            webRtcAudioTrackErrorCallback.onWebRtcAudioTrackStartError(str);
        }
        ErrorCallback errorCallback2 = errorCallback;
        if (errorCallback2 != null) {
            errorCallback2.onWebRtcAudioTrackStartError(audioTrackStartErrorCode, str);
        }
    }

    public static synchronized void setAudioTrackUsageAttribute(int i11) {
        Logging.m137320w(TAG, "Default usage attribute is changed from: " + DEFAULT_USAGE + " to " + i11);
        usageAttribute = i11;
    }

    public static void setSpeakerMute(boolean z11) {
        Logging.m137320w(TAG, "setSpeakerMute(" + z11 + ")");
        speakerMute = z11;
    }

    private boolean setStreamVolume(int i11) {
        this.threadChecker.checkIsOnValidThread();
        Logging.m137316d(TAG, "setStreamVolume(" + i11 + ")");
        assertTrue(this.audioManager != null);
        if (isVolumeFixed()) {
            Logging.m137317e(TAG, "The device implements a fixed volume policy.");
            return false;
        }
        this.audioManager.setStreamVolume(streamType, i11, 0);
        return true;
    }

    public static void setTrackRouteCallback(AudioTrackRouteCallback audioTrackRouteCallback) {
        Logging.m137316d(TAG, "[USB] Set AudioTrackRouteCallback");
        trackRouteCallback = audioTrackRouteCallback;
    }

    private boolean startPlayout() throws IllegalStateException {
        this.threadChecker.checkIsOnValidThread();
        Logging.m137316d(TAG, "startPlayout");
        assertTrue(this.audioTrack != null);
        assertTrue(this.audioThread == null);
        try {
            this.audioTrack.play();
            if (this.audioTrack.getPlayState() != 3) {
                reportWebRtcAudioTrackStartError(AudioTrackStartErrorCode.AUDIO_TRACK_START_STATE_MISMATCH, "AudioTrack.play failed - incorrect state :" + this.audioTrack.getPlayState());
                releaseAudioResources();
                return false;
            }
            this.mFramesWritten = 0L;
            this.mPlayoutLatency = 160;
            this.mForceCalcCount = 3;
            AudioTrackThread audioTrackThread = new AudioTrackThread("AudioTrackJavaThread");
            this.audioThread = audioTrackThread;
            audioTrackThread.start();
            return true;
        } catch (IllegalStateException e11) {
            reportWebRtcAudioTrackStartError(AudioTrackStartErrorCode.AUDIO_TRACK_START_EXCEPTION, "AudioTrack.play failed: " + e11.getMessage());
            releaseAudioResources();
            return false;
        }
    }

    private boolean stopPlayout() {
        AudioTrackRoutingListener audioTrackRoutingListener;
        this.threadChecker.checkIsOnValidThread();
        Logging.m137316d(TAG, "stopPlayout");
        assertTrue(this.audioThread != null);
        logUnderrunCount();
        this.audioThread.stopThread();
        Logging.m137316d(TAG, "Stopping the AudioTrackThread...");
        this.audioThread.interrupt();
        if (!ThreadUtils.joinUninterruptibly(this.audioThread, 2000L)) {
            Logging.m137317e(TAG, "Join of AudioTrackThread timed out.");
            WebRtcAudioUtils.logAudioState(TAG);
        }
        Logging.m137316d(TAG, "AudioTrackThread has now been stopped.");
        this.audioThread = null;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 == 23) {
            AudioTrackRoutingListenerForAPI23 audioTrackRoutingListenerForAPI23 = this.trackRouteListenerForAPI23;
            if (audioTrackRoutingListenerForAPI23 != null) {
                this.audioTrack.removeOnRoutingChangedListener((AudioTrack.OnRoutingChangedListener) audioTrackRoutingListenerForAPI23);
            }
        } else if (i11 > 23 && (audioTrackRoutingListener = this.trackRouteListener) != null) {
            this.audioTrack.removeOnRoutingChangedListener(audioTrackRoutingListener);
        }
        releaseAudioResources();
        return true;
    }

    static {
        int defaultUsageAttribute = getDefaultUsageAttribute();
        DEFAULT_USAGE = defaultUsageAttribute;
        usageAttribute = defaultUsageAttribute;
        streamType = 0;
        contentType = 1;
        speakerMute = false;
        errorCallbackOld = null;
        errorCallback = null;
        trackRouteCallback = null;
    }

    public WebRtcAudioTrack(long j11) {
        ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();
        this.threadChecker = threadChecker;
        this.audioTrack = null;
        this.audioThread = null;
        this.playPreviousUnderrun = 0;
        this.mPlayoutLatency = 0;
        this.mFramesWritten = 0L;
        this.mUnderrunCount = 0;
        this.mForceCalcCount = 0;
        this.mBytesPerFrame = 0;
        this.mPlayoutLoopCounter = 0;
        this.trackRouteListenerForAPI23 = null;
        this.trackRouteListener = null;
        threadChecker.checkIsOnValidThread();
        Logging.m137316d(TAG, "ctor" + WebRtcAudioUtils.getThreadInfo());
        this.nativeAudioTrack = j11;
        this.audioManager = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio");
        int i11 = Build.VERSION.SDK_INT;
        if (i11 == 23) {
            this.trackRouteListenerForAPI23 = new AudioTrackRoutingListenerForAPI23();
        } else if (i11 > 23) {
            this.trackRouteListener = new AudioTrackRoutingListener();
        }
    }

    private static int getDefaultUsageAttribute() {
        if (WebRtcAudioUtils.runningOnLollipopOrHigher()) {
            return getDefaultUsageAttributeOnLollipopOrHigher();
        }
        return 0;
    }

    @SuppressLint({"NewApi"})
    private boolean isVolumeFixed() {
        if (!WebRtcAudioUtils.runningOnLollipopOrHigher()) {
            return false;
        }
        return this.audioManager.isVolumeFixed();
    }

    @TargetApi(24)
    private void logMainParametersExtended() {
        if (WebRtcAudioUtils.runningOnMarshmallowOrHigher()) {
            Logging.m137316d(TAG, "AudioTrack: buffer size in frames: " + this.audioTrack.getBufferSizeInFrames());
        }
        if (WebRtcAudioUtils.runningOnNougatOrHigher()) {
            Logging.m137316d(TAG, "AudioTrack: buffer capacity in frames: " + this.audioTrack.getBufferCapacityInFrames());
        }
    }

    @TargetApi(24)
    private void logUnderrunCount() {
        if (WebRtcAudioUtils.runningOnNougatOrHigher()) {
            Logging.m137316d(TAG, "underrun count: " + this.audioTrack.getUnderrunCount());
        }
    }

    public static void setErrorCallback(ErrorCallback errorCallback2) {
        Logging.m137316d(TAG, "Set extended error callback");
        errorCallback = errorCallback2;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class AudioTrackRoutingListenerForAPI23 implements AudioTrack.OnRoutingChangedListener {
        private AudioTrackRoutingListenerForAPI23() {
        }

        @Override // android.media.AudioTrack.OnRoutingChangedListener
        public void onRoutingChanged(AudioTrack audioTrack) {
            AudioDeviceInfo preferredDevice = audioTrack.getPreferredDevice();
            int type = preferredDevice != null ? preferredDevice.getType() : -1;
            AudioDeviceInfo routedDevice = audioTrack.getRoutedDevice();
            if (routedDevice != null && type == -1) {
                type = routedDevice.getType();
            }
            if (routedDevice != null && WebRtcAudioTrack.trackRouteCallback != null) {
                WebRtcAudioTrack.trackRouteCallback.onAudioTrackRouteNotify(1, routedDevice);
            }
            Logging.m137316d(WebRtcAudioTrack.TAG, "[USB] [AudioTrack-audioTrack] onRoutingChanged: " + type);
        }

        @Override // android.media.AudioTrack.OnRoutingChangedListener, android.media.AudioRouting.OnRoutingChangedListener
        public void onRoutingChanged(AudioRouting audioRouting) {
            AudioDeviceInfo preferredDevice = audioRouting.getPreferredDevice();
            int type = preferredDevice != null ? preferredDevice.getType() : -1;
            AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
            if (routedDevice != null && type == -1) {
                type = routedDevice.getType();
            }
            if (routedDevice != null && WebRtcAudioTrack.trackRouteCallback != null) {
                WebRtcAudioTrack.trackRouteCallback.onAudioTrackRouteNotify(1, routedDevice);
            }
            WebRtcAudioTrack.this.mForceCalcCount = 3;
            Logging.m137316d(WebRtcAudioTrack.TAG, "[USB] [AudioTrack-audioRouting] onRoutingChanged: " + type);
        }
    }
}

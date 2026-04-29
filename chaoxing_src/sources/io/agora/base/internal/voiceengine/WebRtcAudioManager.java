package io.agora.base.internal.voiceengine;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.camera.video.internal.C0913h;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.Logging;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WebRtcAudioManager {
    private static final int BITS_PER_SAMPLE = 16;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_FRAME_PER_BUFFER = 256;
    private static final String TAG = "WebRtcAudioManager";
    private static final boolean blacklistDeviceForAAudioUsage = true;
    private static boolean blacklistDeviceForOpenSLESUsage = false;
    private static boolean blacklistDeviceForOpenSLESUsageIsOverridden = false;
    private static AudioManager mockedAudioManager = null;
    private static boolean useStereoInput = false;
    private static boolean useStereoOutput = true;
    private boolean aAudio;
    private final AudioManager audioManager;
    private boolean hardwareAEC;
    private boolean hardwareAGC;
    private boolean hardwareNS;
    private int inputBufferSize;
    private int inputChannels;
    private boolean lowLatencyInput;
    private boolean lowLatencyOutput;
    private int mBufferPeriodMs;

    @TargetApi(24)
    AudioRecordingCallbackImpl mRecordingCallback;
    private final long nativeAudioManager;
    private int nativeChannels;
    private int nativeSampleRate;
    private int outputBufferSize;
    private int outputChannels;
    private boolean proAudio;
    private int sampleRate;

    @Nullable
    private final TelephonyManager telephonyManager;
    private final Object volumeListenerLock = new Object();
    private final Object recorderCallbackLock = new Object();
    private boolean initialized = false;

    @Nullable
    private VolumeChangeReceiver mVolumeChangeReceiver = null;
    private int playoutVolume = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(24)
    public class AudioRecordingCallbackImpl extends AudioManager.AudioRecordingCallback {
        private WeakReference<WebRtcAudioManager> mWebRtcAudioManager;

        public AudioRecordingCallbackImpl(WebRtcAudioManager webRtcAudioManager) {
            this.mWebRtcAudioManager = new WeakReference<>(webRtcAudioManager);
        }

        @Override // android.media.AudioManager.AudioRecordingCallback
        public void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
            WebRtcAudioManager webRtcAudioManager = this.mWebRtcAudioManager.get();
            if (webRtcAudioManager == null) {
                return;
            }
            synchronized (webRtcAudioManager.recorderCallbackLock) {
                try {
                    if (!WebRtcAudioManager.this.initialized) {
                        Logging.m137320w(WebRtcAudioManager.TAG, "dont handle recording callback when destroy!");
                        return;
                    }
                    super.onRecordingConfigChanged(list);
                    Iterator<AudioRecordingConfiguration> it = list.iterator();
                    while (it.hasNext()) {
                        Logging.m137316d(WebRtcAudioManager.TAG, " recording client session ID: " + C0913h.m1504a(it.next()).getClientAudioSessionId());
                    }
                    webRtcAudioManager.nativeNotifyRecordingStateChanged(list.size(), webRtcAudioManager.nativeAudioManager);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class VolumeChangeReceiver extends BroadcastReceiver {
        private WeakReference<WebRtcAudioManager> mWebRtcAudioManager;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            WebRtcAudioManager webRtcAudioManager = this.mWebRtcAudioManager.get();
            if (webRtcAudioManager == null) {
                return;
            }
            int streamType = webRtcAudioManager.getStreamType();
            webRtcAudioManager.notifyPlayoutVolumeChange(webRtcAudioManager.audioManager.getStreamVolume(streamType), streamType);
        }

        public VolumeChangeReceiver(WebRtcAudioManager webRtcAudioManager) {
            this.mWebRtcAudioManager = new WeakReference<>(webRtcAudioManager);
        }
    }

    private native void nativeCacheAudioParameters(int i11, int i12, int i13, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i14, int i15, int i16, long j11);

    private native void nativeNotifyPlayoutVolumeChange(int i11, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeNotifyRecordingStateChanged(int i11, long j11);

    public WebRtcAudioManager(long j11, int i11) {
        this.mBufferPeriodMs = 10;
        Logging.m137316d(TAG, "ctor" + WebRtcAudioUtils.getThreadInfo());
        this.nativeAudioManager = j11;
        this.mBufferPeriodMs = i11;
        Logging.m137320w(TAG, "bufferPeriodMs is: " + this.mBufferPeriodMs);
        AudioManager audioManager = mockedAudioManager;
        if (audioManager != null) {
            this.audioManager = audioManager;
            this.telephonyManager = null;
        } else {
            this.audioManager = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio");
            this.telephonyManager = (TelephonyManager) ContextUtils.getApplicationContext().getSystemService("phone");
        }
        Context applicationContext = ContextUtils.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 24 && applicationContext != null) {
            AudioRecordingCallbackImpl audioRecordingCallbackImpl = new AudioRecordingCallbackImpl(this);
            this.mRecordingCallback = audioRecordingCallbackImpl;
            this.audioManager.registerAudioRecordingCallback(audioRecordingCallbackImpl, new Handler(applicationContext.getMainLooper()));
            Logging.m137316d(TAG, "recording active cnt : " + this.audioManager.getActiveRecordingConfigurations().size());
        }
        storeAudioParameters();
        nativeCacheAudioParameters(this.sampleRate, this.outputChannels, this.inputChannels, this.hardwareAEC, this.hardwareAGC, this.hardwareNS, this.lowLatencyOutput, this.lowLatencyInput, this.proAudio, this.aAudio, this.outputBufferSize, this.inputBufferSize, i11, j11);
        WebRtcAudioUtils.logAudioState(TAG);
    }

    private static void assertTrue(boolean z11) {
        if (!z11) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    private void dispose() {
        AudioRecordingCallbackImpl audioRecordingCallbackImpl;
        Logging.m137316d(TAG, "dispose" + WebRtcAudioUtils.getThreadInfo());
        if (this.initialized) {
            if (Build.VERSION.SDK_INT >= 24 && (audioRecordingCallbackImpl = this.mRecordingCallback) != null) {
                this.audioManager.unregisterAudioRecordingCallback(audioRecordingCallbackImpl);
            }
            synchronized (this.recorderCallbackLock) {
                this.initialized = false;
            }
        }
    }

    private boolean enableChatMode(boolean z11) {
        assertTrue(this.audioManager != null);
        int i11 = z11 ? 3 : 0;
        try {
            Logging.m137316d(TAG, "set audio mode to: " + WebRtcAudioUtils.modeToString(i11) + " curr: " + WebRtcAudioUtils.modeToString(this.audioManager.getMode()));
            this.audioManager.setMode(i11);
        } catch (Exception e11) {
            Logging.m137317e(TAG, "audioManager.setMode failed: " + e11.getMessage());
        }
        return true;
    }

    private int getAudioMode() {
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            return 0;
        }
        try {
            return audioManager.getMode();
        } catch (Exception e11) {
            Logging.m137318e(TAG, "get audio mode failed ", e11);
            return 0;
        }
    }

    private int getBufferSizeByPeriod(int i11, int i12) {
        return (i11 / 1000) * i12;
    }

    private int getCallState() {
        if (mockedAudioManager == null) {
            return (this.telephonyManager == null || ContextUtils.getApplicationContext().checkPermission("android.permission.READ_PHONE_STATE", Process.myPid(), Process.myUid()) != 0) ? getAudioMode() : this.telephonyManager.getCallState();
        }
        Logging.m137316d(TAG, "mock call state: " + mockedAudioManager.getRingerMode());
        return mockedAudioManager.getRingerMode();
    }

    private int getCurrentPlayoutDevices() {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) AudioManager.class.getMethod("getDevicesForStream", Integer.TYPE).invoke(this.audioManager, Integer.valueOf(getStreamType()))).intValue();
            Logging.m137316d(TAG, "get current playout devices: " + iIntValue);
            return iIntValue;
        } catch (Exception e11) {
            Logging.m137318e(TAG, "Error getDevicesForStream! ", e11);
            return iIntValue;
        }
    }

    private static int getMinInputFrameSize(int i11, int i12) {
        return AudioRecord.getMinBufferSize(i11, i12 == 1 ? 16 : 12, 2) / (i12 * 2);
    }

    private static int getMinOutputFrameSize(int i11, int i12) {
        return AudioTrack.getMinBufferSize(i11, i12 == 1 ? 4 : 12, 2) / (i12 * 2);
    }

    @TargetApi(17)
    private int getSampleRateOnJellyBeanMR10OrHigher() {
        String property = this.audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        return property == null ? WebRtcAudioUtils.getDefaultSampleRateHz() : Integer.parseInt(property);
    }

    public static synchronized boolean getStereoInput() {
        return useStereoInput;
    }

    public static synchronized boolean getStereoOutput() {
        return useStereoOutput;
    }

    private boolean init() {
        Logging.m137316d(TAG, "init" + WebRtcAudioUtils.getThreadInfo());
        if (this.initialized) {
            return true;
        }
        this.initialized = true;
        return true;
    }

    private boolean isAAudioSupported() {
        Logging.m137320w(TAG, "AAudio support is currently disabled on all devices!");
        return false;
    }

    private boolean isDeviceBlacklistedForOpenSLESUsage() {
        boolean zDeviceIsBlacklistedForOpenSLESUsage = blacklistDeviceForOpenSLESUsageIsOverridden ? blacklistDeviceForOpenSLESUsage : WebRtcAudioUtils.deviceIsBlacklistedForOpenSLESUsage();
        if (zDeviceIsBlacklistedForOpenSLESUsage) {
            Logging.m137316d(TAG, Build.MODEL + " is blacklisted for OpenSL ES usage!");
        }
        return zDeviceIsBlacklistedForOpenSLESUsage;
    }

    private boolean monitorPlayoutVolumeChange(boolean z11) {
        Logging.m137316d(TAG, "monitorPlayoutVolumeChange monitor: " + z11);
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext != null && mockedAudioManager == null) {
            if (z11) {
                int streamType = getStreamType();
                notifyPlayoutVolumeChange(this.audioManager.getStreamVolume(streamType), streamType);
                if (this.mVolumeChangeReceiver == null) {
                    try {
                        this.mVolumeChangeReceiver = new VolumeChangeReceiver(this);
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                        applicationContext.registerReceiver(this.mVolumeChangeReceiver, intentFilter);
                        return true;
                    } catch (Exception e11) {
                        Logging.m137318e(TAG, "Unable to create VolumeChangeReceiver, ", e11);
                    }
                }
                return false;
            }
            try {
                synchronized (this.volumeListenerLock) {
                    try {
                        VolumeChangeReceiver volumeChangeReceiver = this.mVolumeChangeReceiver;
                        if (volumeChangeReceiver != null) {
                            applicationContext.unregisterReceiver(volumeChangeReceiver);
                            this.mVolumeChangeReceiver = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return true;
            } catch (Exception e12) {
                Logging.m137318e(TAG, "unregister VolumeChangeReceiver failed ", e12);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyPlayoutVolumeChange(int i11, int i12) {
        if (this.playoutVolume == i11) {
            return;
        }
        synchronized (this.volumeListenerLock) {
            try {
                if (this.mVolumeChangeReceiver == null) {
                    return;
                }
                this.playoutVolume = i11;
                int streamMaxVolume = this.audioManager.getStreamMaxVolume(i12);
                if (streamMaxVolume != 0) {
                    i11 = (int) ((i11 / streamMaxVolume) * 255.0f);
                }
                nativeNotifyPlayoutVolumeChange(i11, this.nativeAudioManager);
                Logging.m137316d(TAG, "notifyPlayoutVolumeChange: " + i11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static synchronized void setBlacklistDeviceForOpenSLESUsage(boolean z11) {
        blacklistDeviceForOpenSLESUsageIsOverridden = true;
        blacklistDeviceForOpenSLESUsage = z11;
    }

    @VisibleForTesting
    public static void setMockedAudioManager(AudioManager audioManager) {
        mockedAudioManager = audioManager;
    }

    public static synchronized void setStereoInput(boolean z11) {
        Logging.m137320w(TAG, "Overriding default input behavior: setStereoInput(" + z11 + ')');
        useStereoInput = z11;
    }

    public static synchronized void setStereoOutput(boolean z11) {
        Logging.m137320w(TAG, "Overriding default output behavior: setStereoOutput(" + z11 + ')');
        useStereoOutput = z11;
    }

    private boolean setStreamVolume(int i11) {
        Logging.m137316d(TAG, "setStreamVolume(" + i11 + ")");
        assertTrue(this.audioManager != null);
        if (isVolumeFixed()) {
            Logging.m137317e(TAG, "The device implements a fixed volume policy.");
            return false;
        }
        this.audioManager.setStreamVolume(getStreamType(), i11, 0);
        return true;
    }

    private boolean checkRecordingPermission() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null || Build.VERSION.SDK_INT < 23 || applicationContext.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            return true;
        }
        return false;
    }

    private int getLowLatencyInputFramesPerBuffer() {
        assertTrue(isLowLatencyInputSupported());
        return getLowLatencyOutputFramesPerBuffer();
    }

    @TargetApi(17)
    private int getLowLatencyOutputFramesPerBuffer() {
        String property;
        assertTrue(isLowLatencyOutputSupported());
        if (!WebRtcAudioUtils.runningOnJellyBeanMR1OrHigher() || (property = this.audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER")) == null) {
            return 256;
        }
        return Integer.parseInt(property);
    }

    private int getNativeOutputSampleRate() {
        int defaultSampleRateHz;
        if (WebRtcAudioUtils.runningOnEmulator()) {
            Logging.m137316d(TAG, "Running emulator, overriding sample rate to 8 kHz.");
            return 8000;
        }
        if (WebRtcAudioUtils.isDefaultSampleRateOverridden()) {
            Logging.m137316d(TAG, "Default sample rate is overriden to " + WebRtcAudioUtils.getDefaultSampleRateHz() + " Hz");
            return WebRtcAudioUtils.getDefaultSampleRateHz();
        }
        if (WebRtcAudioUtils.runningOnJellyBeanMR1OrHigher()) {
            defaultSampleRateHz = getSampleRateOnJellyBeanMR10OrHigher();
        } else {
            defaultSampleRateHz = WebRtcAudioUtils.getDefaultSampleRateHz();
        }
        Logging.m137316d(TAG, "Sample rate is set to " + defaultSampleRateHz + " Hz");
        return defaultSampleRateHz;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getStreamType() {
        int audioMode = getAudioMode();
        if (audioMode == 3) {
            return 0;
        }
        if (audioMode == 0) {
            return 3;
        }
        Logging.m137320w(TAG, "invalid audio mode");
        return 3;
    }

    private boolean hasEarpiece() {
        return ContextUtils.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    private static boolean isAcousticEchoCancelerSupported() {
        return WebRtcAudioEffects.canUseAcousticEchoCanceler();
    }

    private boolean isCommunicationModeEnabled() {
        if (getAudioMode() == 3) {
            return true;
        }
        return false;
    }

    private boolean isLowLatencyOutputSupported() {
        return ContextUtils.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
    }

    private static boolean isNoiseSuppressorSupported() {
        return WebRtcAudioEffects.canUseNoiseSuppressor();
    }

    @TargetApi(23)
    private boolean isProAudioSupported() {
        if (WebRtcAudioUtils.runningOnMarshmallowOrHigher() && ContextUtils.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.audio.pro")) {
            return true;
        }
        return false;
    }

    @SuppressLint({"NewApi"})
    private boolean isVolumeFixed() {
        if (!WebRtcAudioUtils.runningOnLollipopOrHigher()) {
            return false;
        }
        return this.audioManager.isVolumeFixed();
    }

    private void storeAudioParameters() {
        int i11;
        int i12 = 1;
        if (getStereoOutput()) {
            i11 = 2;
        } else {
            i11 = 1;
        }
        this.outputChannels = i11;
        if (getStereoInput()) {
            i12 = 2;
        }
        this.inputChannels = i12;
        this.sampleRate = getNativeOutputSampleRate();
        this.hardwareAEC = isAcousticEchoCancelerSupported();
        this.hardwareAGC = false;
        this.hardwareNS = isNoiseSuppressorSupported();
        this.lowLatencyOutput = isLowLatencyOutputSupported();
        this.lowLatencyInput = isLowLatencyInputSupported();
        this.proAudio = isProAudioSupported();
        this.aAudio = isAAudioSupported();
        this.outputBufferSize = getBufferSizeByPeriod(this.sampleRate, this.mBufferPeriodMs);
        this.inputBufferSize = getBufferSizeByPeriod(this.sampleRate, this.mBufferPeriodMs);
    }

    public boolean isLowLatencyInputSupported() {
        if (WebRtcAudioUtils.runningOnLollipopOrHigher() && isLowLatencyOutputSupported()) {
            return true;
        }
        return false;
    }
}

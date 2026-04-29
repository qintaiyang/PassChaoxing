package org.appspot.apprtc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.appspot.apprtc.util.AppRTCUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class AppRTCAudioManager {
    private static final String TAG = "AppRTCAudioManager";
    private final Context apprtcContext;
    private AudioManager audioManager;
    private final Runnable onStateChangeListener;
    private AudioDevice selectedAudioDevice;
    private BroadcastReceiver wiredHeadsetReceiver;
    private boolean initialized = false;
    private int savedAudioMode = -2;
    private boolean savedIsSpeakerPhoneOn = false;
    private boolean savedIsMicrophoneMute = false;
    private final AudioDevice defaultAudioDevice = AudioDevice.SPEAKER_PHONE;
    private final Set<AudioDevice> audioDevices = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AudioDevice {
        SPEAKER_PHONE,
        WIRED_HEADSET,
        EARPIECE
    }

    public static AppRTCAudioManager create(Context context, Runnable runnable) {
        return new AppRTCAudioManager(context, runnable);
    }

    private boolean hasEarpiece() {
        return this.apprtcContext.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    @Deprecated
    private boolean hasWiredHeadset() {
        return this.audioManager.isWiredHeadsetOn();
    }

    private void onAudioManagerChangedState() {
        Log.d(TAG, "onAudioManagerChangedState: devices=" + this.audioDevices + ", selected=" + this.selectedAudioDevice);
        if (this.audioDevices.size() == 2) {
            AppRTCUtils.assertIsTrue(this.audioDevices.contains(AudioDevice.EARPIECE) && this.audioDevices.contains(AudioDevice.SPEAKER_PHONE));
        } else if (this.audioDevices.size() != 1) {
            Log.e(TAG, "Invalid device list");
        }
        Runnable runnable = this.onStateChangeListener;
        if (runnable != null) {
            runnable.run();
        }
    }

    private void registerForWiredHeadsetIntentBroadcast() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.HEADSET_PLUG");
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: org.appspot.apprtc.AppRTCAudioManager.1
            private static final int HAS_MIC = 1;
            private static final int HAS_NO_MIC = 0;
            private static final int STATE_PLUGGED = 1;
            private static final int STATE_UNPLUGGED = 0;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                int intExtra = intent.getIntExtra("state", 0);
                int intExtra2 = intent.getIntExtra("microphone", 0);
                String stringExtra = intent.getStringExtra("name");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("BroadcastReceiver.onReceive");
                sb2.append(AppRTCUtils.getThreadInfo());
                sb2.append(": a=");
                sb2.append(intent.getAction());
                sb2.append(", s=");
                sb2.append(intExtra == 0 ? "unplugged" : "plugged");
                sb2.append(", m=");
                sb2.append(intExtra2 == 1 ? "mic" : "no mic");
                sb2.append(", n=");
                sb2.append(stringExtra);
                sb2.append(", sb=");
                sb2.append(isInitialStickyBroadcast());
                Log.d(AppRTCAudioManager.TAG, sb2.toString());
                boolean z11 = intExtra == 1;
                if (intExtra == 0) {
                    AppRTCAudioManager.this.updateAudioDeviceState(z11);
                } else if (intExtra != 1) {
                    Log.e(AppRTCAudioManager.TAG, "Invalid state");
                } else if (AppRTCAudioManager.this.selectedAudioDevice != AudioDevice.WIRED_HEADSET) {
                    AppRTCAudioManager.this.updateAudioDeviceState(z11);
                }
            }
        };
        this.wiredHeadsetReceiver = broadcastReceiver;
        this.apprtcContext.registerReceiver(broadcastReceiver, intentFilter);
    }

    private void setMicrophoneMute(boolean z11) {
        if (this.audioManager.isMicrophoneMute() == z11) {
            return;
        }
        this.audioManager.setMicrophoneMute(z11);
    }

    private void setSpeakerphoneOn(boolean z11) {
        if (this.audioManager.isSpeakerphoneOn() == z11) {
            return;
        }
        this.audioManager.setSpeakerphoneOn(z11);
    }

    private void unregisterForWiredHeadsetIntentBroadcast() {
        this.apprtcContext.unregisterReceiver(this.wiredHeadsetReceiver);
        this.wiredHeadsetReceiver = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAudioDeviceState(boolean z11) {
        this.audioDevices.clear();
        if (z11) {
            this.audioDevices.add(AudioDevice.WIRED_HEADSET);
        } else {
            this.audioDevices.add(AudioDevice.SPEAKER_PHONE);
            if (hasEarpiece()) {
                this.audioDevices.add(AudioDevice.EARPIECE);
            }
        }
        Log.d(TAG, "audioDevices: " + this.audioDevices);
        if (z11) {
            setAudioDevice(AudioDevice.WIRED_HEADSET);
        } else {
            setAudioDevice(this.defaultAudioDevice);
        }
    }

    public void close() {
        Log.d(TAG, "close");
        if (this.initialized) {
            unregisterForWiredHeadsetIntentBroadcast();
            setSpeakerphoneOn(this.savedIsSpeakerPhoneOn);
            setMicrophoneMute(this.savedIsMicrophoneMute);
            this.audioManager.setMode(this.savedAudioMode);
            this.audioManager.abandonAudioFocus(null);
            this.initialized = false;
        }
    }

    public Set<AudioDevice> getAudioDevices() {
        return Collections.unmodifiableSet(new HashSet(this.audioDevices));
    }

    public AudioDevice getSelectedAudioDevice() {
        return this.selectedAudioDevice;
    }

    public void init() {
        Log.d(TAG, "init");
        if (this.initialized) {
            return;
        }
        this.savedAudioMode = this.audioManager.getMode();
        this.savedIsSpeakerPhoneOn = this.audioManager.isSpeakerphoneOn();
        this.savedIsMicrophoneMute = this.audioManager.isMicrophoneMute();
        this.audioManager.requestAudioFocus(null, 0, 2);
        this.audioManager.setMode(3);
        setMicrophoneMute(false);
        updateAudioDeviceState(hasWiredHeadset());
        registerForWiredHeadsetIntentBroadcast();
        this.initialized = true;
    }

    public void setAudioDevice(AudioDevice audioDevice) {
        Log.d(TAG, "setAudioDevice(device=" + audioDevice + ")");
        AppRTCUtils.assertIsTrue(this.audioDevices.contains(audioDevice));
        int iOrdinal = audioDevice.ordinal();
        if (iOrdinal == 0) {
            setSpeakerphoneOn(true);
            this.selectedAudioDevice = AudioDevice.SPEAKER_PHONE;
        } else if (iOrdinal == 1) {
            setSpeakerphoneOn(false);
            this.selectedAudioDevice = AudioDevice.WIRED_HEADSET;
        } else if (iOrdinal != 2) {
            Log.e(TAG, "Invalid audio device selection");
        } else {
            setSpeakerphoneOn(false);
            this.selectedAudioDevice = AudioDevice.EARPIECE;
        }
        onAudioManagerChangedState();
    }

    private AppRTCAudioManager(Context context, Runnable runnable) {
        this.apprtcContext = context;
        this.onStateChangeListener = runnable;
        this.audioManager = (AudioManager) context.getSystemService("audio");
        AppRTCUtils.logDeviceInfo(TAG);
    }
}

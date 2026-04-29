package io.agora.base.internal.voiceengine;

import android.annotation.TargetApi;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import androidx.annotation.Nullable;
import io.agora.base.internal.Logging;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WebRtcAudioEffects {
    private static final boolean DEBUG = false;
    private static final String TAG = "WebRtcAudioEffects";
    private static final UUID AOSP_ACOUSTIC_ECHO_CANCELER = UUID.fromString("bb392ec0-8d4d-11e0-a896-0002a5d5c51b");
    private static final UUID AOSP_NOISE_SUPPRESSOR = UUID.fromString("c06c8400-8e06-11e0-9cb6-0002a5d5c51b");
    private static final UUID AOSP_AUTOMATIC_GAIN_CONTROL = UUID.fromString("aa8130e0-66fc-11e0-bad0-0002a5d5c51b");

    @Nullable
    private static AudioEffect.Descriptor[] cachedEffects = null;

    @Nullable
    private AcousticEchoCanceler aec = null;

    /* renamed from: ns */
    @Nullable
    private NoiseSuppressor f129527ns = null;

    @Nullable
    private AutomaticGainControl agc = null;
    private boolean shouldEnableAec = false;
    private boolean shouldEnableNs = false;
    private boolean shouldEnableAgc = false;

    private static void assertTrue(boolean z11) {
        if (!z11) {
            throw new AssertionError("Expected condition to be true");
        }
    }

    public static WebRtcAudioEffects create() {
        return new WebRtcAudioEffects();
    }

    @Nullable
    private static AudioEffect.Descriptor[] getAvailableEffects() {
        AudioEffect.Descriptor[] descriptorArr = cachedEffects;
        if (descriptorArr != null) {
            return descriptorArr;
        }
        AudioEffect.Descriptor[] descriptorArrQueryEffects = AudioEffect.queryEffects();
        cachedEffects = descriptorArrQueryEffects;
        return descriptorArrQueryEffects;
    }

    @TargetApi(18)
    private static boolean isAcousticEchoCancelerEffectAvailable() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_AEC);
    }

    @TargetApi(18)
    private static boolean isAutomaticGainControlEffectAvailable() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_AGC);
    }

    @TargetApi(18)
    private static boolean isNoiseSuppressorEffectAvailable() {
        return isEffectTypeAvailable(AudioEffect.EFFECT_TYPE_NS);
    }

    public void enable(int i11) throws IllegalStateException {
        Logging.m137316d(TAG, "enable(audioSession=" + i11 + ")");
        boolean z11 = false;
        assertTrue(this.aec == null);
        assertTrue(this.f129527ns == null);
        assertTrue(this.agc == null);
        if (isAcousticEchoCancelerSupported() && this.shouldEnableAec) {
            AcousticEchoCanceler acousticEchoCancelerCreate = AcousticEchoCanceler.create(i11);
            this.aec = acousticEchoCancelerCreate;
            if (acousticEchoCancelerCreate != null) {
                boolean enabled = acousticEchoCancelerCreate.getEnabled();
                boolean z12 = this.shouldEnableAec && canUseAcousticEchoCanceler();
                if (this.aec.setEnabled(z12) != 0) {
                    Logging.m137317e(TAG, "Failed to set the AcousticEchoCanceler state");
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("AcousticEchoCanceler: was ");
                sb2.append(enabled ? "enabled" : "disabled");
                sb2.append(", enable: ");
                sb2.append(z12);
                sb2.append(", is now: ");
                sb2.append(this.aec.getEnabled() ? "enabled" : "disabled");
                Logging.m137316d(TAG, sb2.toString());
            } else {
                Logging.m137317e(TAG, "Failed to create the AcousticEchoCanceler instance");
            }
        }
        if (isNoiseSuppressorSupported() && this.shouldEnableNs) {
            NoiseSuppressor noiseSuppressorCreate = NoiseSuppressor.create(i11);
            this.f129527ns = noiseSuppressorCreate;
            if (noiseSuppressorCreate != null) {
                boolean enabled2 = noiseSuppressorCreate.getEnabled();
                boolean z13 = this.shouldEnableNs && canUseNoiseSuppressor();
                if (this.f129527ns.setEnabled(z13) != 0) {
                    Logging.m137317e(TAG, "Failed to set the NoiseSuppressor state");
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append("NoiseSuppressor: was ");
                sb3.append(enabled2 ? "enabled" : "disabled");
                sb3.append(", enable: ");
                sb3.append(z13);
                sb3.append(", is now: ");
                sb3.append(this.f129527ns.getEnabled() ? "enabled" : "disabled");
                Logging.m137316d(TAG, sb3.toString());
            } else {
                Logging.m137317e(TAG, "Failed to create the NoiseSuppressor instance");
            }
        }
        if (isAutomaticGainControlSupported() && this.shouldEnableAgc) {
            AutomaticGainControl automaticGainControlCreate = AutomaticGainControl.create(i11);
            this.agc = automaticGainControlCreate;
            if (automaticGainControlCreate == null) {
                Logging.m137317e(TAG, "Failed to create the AutomaticGainControl instance");
                return;
            }
            boolean enabled3 = automaticGainControlCreate.getEnabled();
            if (this.shouldEnableAgc && canUseAutomaticGainControl()) {
                z11 = true;
            }
            if (this.agc.setEnabled(z11) != 0) {
                Logging.m137317e(TAG, "Failed to set the AutomaticGainControl state");
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append("AutomaticGainControl: was ");
            sb4.append(enabled3 ? "enabled" : "disabled");
            sb4.append(", enable: ");
            sb4.append(z11);
            sb4.append(", is now: ");
            sb4.append(this.agc.getEnabled() ? "enabled" : "disabled");
            Logging.m137316d(TAG, sb4.toString());
        }
    }

    public void release() {
        Logging.m137316d(TAG, "release");
        AcousticEchoCanceler acousticEchoCanceler = this.aec;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
            this.aec = null;
            this.shouldEnableAec = false;
        }
        NoiseSuppressor noiseSuppressor = this.f129527ns;
        if (noiseSuppressor != null) {
            noiseSuppressor.release();
            this.f129527ns = null;
            this.shouldEnableNs = false;
        }
        AutomaticGainControl automaticGainControl = this.agc;
        if (automaticGainControl != null) {
            automaticGainControl.release();
            this.agc = null;
            this.shouldEnableAgc = false;
        }
    }

    public boolean setAEC(boolean z11) {
        Logging.m137316d(TAG, "setAEC(" + z11 + ")");
        if (!canUseAcousticEchoCanceler()) {
            Logging.m137320w(TAG, "Platform AEC is not supported");
            this.shouldEnableAec = false;
            return false;
        }
        if (this.aec == null || z11 == this.shouldEnableAec) {
            this.shouldEnableAec = z11;
            return true;
        }
        Logging.m137317e(TAG, "Platform AEC state can't be modified while recording");
        return false;
    }

    public boolean setAGC(boolean z11) {
        Logging.m137316d(TAG, "setAGC(" + z11 + ")");
        if (!canUseAutomaticGainControl()) {
            Logging.m137320w(TAG, "Platform AGC is not supported");
            this.shouldEnableAgc = false;
            return false;
        }
        if (this.agc == null || z11 == this.shouldEnableAgc) {
            this.shouldEnableAgc = z11;
            return true;
        }
        Logging.m137317e(TAG, "Platform AGC state can't be modified while recording");
        return false;
    }

    public boolean setNS(boolean z11) {
        Logging.m137316d(TAG, "setNS(" + z11 + ")");
        if (!canUseNoiseSuppressor()) {
            Logging.m137320w(TAG, "Platform NS is not supported");
            this.shouldEnableNs = false;
            return false;
        }
        if (this.f129527ns == null || z11 == this.shouldEnableNs) {
            this.shouldEnableNs = z11;
            return true;
        }
        Logging.m137317e(TAG, "Platform NS state can't be modified while recording");
        return false;
    }

    private WebRtcAudioEffects() {
        Logging.m137316d(TAG, "ctor" + WebRtcAudioUtils.getThreadInfo());
    }

    public static boolean canUseAcousticEchoCanceler() {
        boolean z11;
        if (isAcousticEchoCancelerSupported() && !WebRtcAudioUtils.useWebRtcBasedAcousticEchoCanceler() && !isAcousticEchoCancelerBlacklisted() && !isAcousticEchoCancelerExcludedByUUID()) {
            z11 = true;
        } else {
            z11 = false;
        }
        Logging.m137316d(TAG, "canUseAcousticEchoCanceler: " + z11);
        return z11;
    }

    public static boolean canUseAutomaticGainControl() {
        boolean z11;
        if (isAutomaticGainControlSupported() && !WebRtcAudioUtils.useWebRtcBasedAutomaticGainControl() && !isAutomaticGainControlBlacklisted() && !isAutomaticGainControlExcludedByUUID()) {
            z11 = true;
        } else {
            z11 = false;
        }
        Logging.m137316d(TAG, "canUseAutomaticGainControl: " + z11);
        return z11;
    }

    public static boolean canUseNoiseSuppressor() {
        boolean z11;
        if (isNoiseSuppressorSupported() && !WebRtcAudioUtils.useWebRtcBasedNoiseSuppressor() && !isNoiseSuppressorBlacklisted() && !isNoiseSuppressorExcludedByUUID()) {
            z11 = true;
        } else {
            z11 = false;
        }
        Logging.m137316d(TAG, "canUseNoiseSuppressor: " + z11);
        return z11;
    }

    @TargetApi(18)
    private boolean effectTypeIsVoIP(UUID uuid) {
        if (!WebRtcAudioUtils.runningOnJellyBeanMR2OrHigher()) {
            return false;
        }
        if (!AudioEffect.EFFECT_TYPE_AEC.equals(uuid) || !isAcousticEchoCancelerSupported()) {
            if (!AudioEffect.EFFECT_TYPE_NS.equals(uuid) || !isNoiseSuppressorSupported()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean isAcousticEchoCancelerBlacklisted() {
        List<String> blackListedModelsForAecUsage = WebRtcAudioUtils.getBlackListedModelsForAecUsage();
        String str = Build.MODEL;
        boolean zContains = blackListedModelsForAecUsage.contains(str);
        if (zContains) {
            Logging.m137320w(TAG, str + " is blacklisted for HW AEC usage!");
        }
        return zContains;
    }

    @TargetApi(18)
    private static boolean isAcousticEchoCancelerExcludedByUUID() {
        for (AudioEffect.Descriptor descriptor : getAvailableEffects()) {
            if (descriptor.type.equals(AudioEffect.EFFECT_TYPE_AEC) && descriptor.uuid.equals(AOSP_ACOUSTIC_ECHO_CANCELER)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAcousticEchoCancelerSupported() {
        return isAcousticEchoCancelerEffectAvailable();
    }

    public static boolean isAutomaticGainControlBlacklisted() {
        List<String> blackListedModelsForAgcUsage = WebRtcAudioUtils.getBlackListedModelsForAgcUsage();
        String str = Build.MODEL;
        boolean zContains = blackListedModelsForAgcUsage.contains(str);
        if (zContains) {
            Logging.m137320w(TAG, str + " is blacklisted for HW AGC usage!");
        }
        return zContains;
    }

    @TargetApi(18)
    private static boolean isAutomaticGainControlExcludedByUUID() {
        for (AudioEffect.Descriptor descriptor : getAvailableEffects()) {
            if (descriptor.type.equals(AudioEffect.EFFECT_TYPE_AGC) && descriptor.uuid.equals(AOSP_AUTOMATIC_GAIN_CONTROL)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAutomaticGainControlSupported() {
        return isAutomaticGainControlEffectAvailable();
    }

    private static boolean isEffectTypeAvailable(UUID uuid) {
        AudioEffect.Descriptor[] availableEffects = getAvailableEffects();
        if (availableEffects == null) {
            return false;
        }
        for (AudioEffect.Descriptor descriptor : availableEffects) {
            if (descriptor.type.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNoiseSuppressorBlacklisted() {
        List<String> blackListedModelsForNsUsage = WebRtcAudioUtils.getBlackListedModelsForNsUsage();
        String str = Build.MODEL;
        boolean zContains = blackListedModelsForNsUsage.contains(str);
        if (zContains) {
            Logging.m137320w(TAG, str + " is blacklisted for HW NS usage!");
        }
        return zContains;
    }

    @TargetApi(18)
    private static boolean isNoiseSuppressorExcludedByUUID() {
        for (AudioEffect.Descriptor descriptor : getAvailableEffects()) {
            if (descriptor.type.equals(AudioEffect.EFFECT_TYPE_NS) && descriptor.uuid.equals(AOSP_NOISE_SUPPRESSOR)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNoiseSuppressorSupported() {
        return isNoiseSuppressorEffectAvailable();
    }
}

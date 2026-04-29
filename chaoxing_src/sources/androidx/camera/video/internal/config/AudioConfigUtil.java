package androidx.camera.video.internal.config;

import android.util.Range;
import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CamcorderProfileProxy;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.AudioSpec;
import androidx.camera.video.MediaSpec;
import androidx.camera.video.internal.AudioSource;
import androidx.camera.video.internal.config.MimeInfo;
import androidx.camera.video.internal.encoder.AudioEncoderConfig;
import androidx.core.util.Supplier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AudioConfigUtil {
    static final int AUDIO_CHANNEL_COUNT_DEFAULT = 1;
    static final int AUDIO_SAMPLE_RATE_DEFAULT = 44100;
    static final int AUDIO_SOURCE_DEFAULT = 5;
    static final int AUDIO_SOURCE_FORMAT_DEFAULT = 2;
    private static final String TAG = "AudioConfigUtil";

    public static int selectSampleRateOrNearestSupported(@NonNull Range<Integer> range, int i11, int i12, final int i13) {
        ArrayList arrayList = null;
        int i14 = 0;
        int iIntValue = i13;
        while (true) {
            if (!range.contains((Range<Integer>) Integer.valueOf(iIntValue))) {
                Logger.m1210d(TAG, "Sample rate " + iIntValue + "Hz is not in target range " + range);
            } else {
                if (AudioSource.isSettingsSupported(iIntValue, i11, i12)) {
                    return iIntValue;
                }
                Logger.m1210d(TAG, "Sample rate " + iIntValue + "Hz is not supported by audio source with channel count " + i11 + " and source format " + i12);
            }
            if (arrayList == null) {
                Logger.m1210d(TAG, "Trying common sample rates in proximity order to target " + i13 + "Hz");
                arrayList = new ArrayList(AudioSource.COMMON_SAMPLE_RATES);
                Collections.sort(arrayList, new Comparator() { // from class: androidx.camera.video.internal.config.a
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return AudioConfigUtil.m1462a(i13, (Integer) obj, (Integer) obj2);
                    }
                });
            }
            if (i14 >= arrayList.size()) {
                Logger.m1210d(TAG, "No sample rate found in target range or supported by audio source. Falling back to default sample rate of 44100Hz");
                return 44100;
            }
            iIntValue = ((Integer) arrayList.get(i14)).intValue();
            i14++;
        }
    }

    public static int scaleAndClampBitrate(int i11, int i12, int i13, int i14, int i15, Range<Integer> range) {
        int iDoubleValue = (int) (i11 * new Rational(i12, i13).doubleValue() * new Rational(i14, i15).doubleValue());
        String str = Logger.isDebugEnabled(TAG) ? String.format("Base Bitrate(%dbps) * Channel Count Ratio(%d / %d) * Sample Rate Ratio(%d / %d) = %d", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(iDoubleValue)) : "";
        if (!AudioSpec.BITRATE_RANGE_AUTO.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
            iDoubleValue = num.intValue();
            if (Logger.isDebugEnabled(TAG)) {
                str = str + String.format("\nClamped to range %s -> %dbps", range, num);
            }
        }
        Logger.m1210d(TAG, str);
        return iDoubleValue;
    }

    private AudioConfigUtil() {
    }

    /* renamed from: a */
    public static /* synthetic */ int m1462a(int i11, Integer num, Integer num2) {
        float fSignum;
        int iAbs = Math.abs(num.intValue() - i11) - Math.abs(num2.intValue() - i11);
        if (iAbs == 0) {
            fSignum = Math.signum(num.intValue() - num2.intValue());
        } else {
            fSignum = Math.signum(iAbs);
        }
        return (int) fSignum;
    }

    @NonNull
    public static AudioEncoderConfig resolveAudioEncoderConfig(@NonNull MimeInfo mimeInfo, @NonNull Timebase timebase, @NonNull AudioSource.Settings settings, @NonNull AudioSpec audioSpec) {
        Supplier audioEncoderConfigDefaultResolver;
        if (mimeInfo.getCompatibleCamcorderProfile() != null) {
            audioEncoderConfigDefaultResolver = new AudioEncoderConfigCamcorderProfileResolver(mimeInfo.getMimeType(), mimeInfo.getProfile(), timebase, audioSpec, settings, mimeInfo.getCompatibleCamcorderProfile());
        } else {
            audioEncoderConfigDefaultResolver = new AudioEncoderConfigDefaultResolver(mimeInfo.getMimeType(), mimeInfo.getProfile(), timebase, audioSpec, settings);
        }
        return (AudioEncoderConfig) audioEncoderConfigDefaultResolver.get();
    }

    @NonNull
    public static MimeInfo resolveAudioMimeInfo(@NonNull MediaSpec mediaSpec, @Nullable CamcorderProfileProxy camcorderProfileProxy) {
        boolean z11;
        String strOutputFormatToAudioMime = MediaSpec.outputFormatToAudioMime(mediaSpec.getOutputFormat());
        int iOutputFormatToAudioProfile = MediaSpec.outputFormatToAudioProfile(mediaSpec.getOutputFormat());
        if (camcorderProfileProxy != null) {
            String audioCodecMimeType = camcorderProfileProxy.getAudioCodecMimeType();
            int requiredAudioProfile = camcorderProfileProxy.getRequiredAudioProfile();
            if (audioCodecMimeType == null) {
                Logger.m1210d(TAG, "CamcorderProfile contains undefined AUDIO mime type so cannot be used. May rely on fallback defaults to derive settings [chosen mime type: " + strOutputFormatToAudioMime + "(profile: " + iOutputFormatToAudioProfile + ")]");
            } else {
                z11 = true;
                if (mediaSpec.getOutputFormat() == -1) {
                    Logger.m1210d(TAG, "MediaSpec contains OUTPUT_FORMAT_AUTO. Using CamcorderProfile to derive AUDIO settings [mime type: " + audioCodecMimeType + "(profile: " + requiredAudioProfile + ")]");
                } else if (Objects.equals(strOutputFormatToAudioMime, audioCodecMimeType) && iOutputFormatToAudioProfile == requiredAudioProfile) {
                    Logger.m1210d(TAG, "MediaSpec audio mime/profile matches CamcorderProfile. Using CamcorderProfile to derive AUDIO settings [mime type: " + audioCodecMimeType + "(profile: " + requiredAudioProfile + ")]");
                } else {
                    Logger.m1210d(TAG, "MediaSpec audio mime or profile does not match CamcorderProfile, so CamcorderProfile settings cannot be used. May rely on fallback defaults to derive AUDIO settings [CamcorderProfile mime type: " + audioCodecMimeType + "(profile: " + requiredAudioProfile + "), chosen mime type: " + strOutputFormatToAudioMime + "(profile: " + iOutputFormatToAudioProfile + ")]");
                }
                strOutputFormatToAudioMime = audioCodecMimeType;
                iOutputFormatToAudioProfile = requiredAudioProfile;
            }
            z11 = false;
        } else {
            z11 = false;
        }
        MimeInfo.Builder profile = MimeInfo.builder(strOutputFormatToAudioMime).setProfile(iOutputFormatToAudioProfile);
        if (z11) {
            profile.setCompatibleCamcorderProfile(camcorderProfileProxy);
        }
        return profile.build();
    }

    public static int resolveAudioSource(@NonNull AudioSpec audioSpec) {
        int source = audioSpec.getSource();
        if (source == -1) {
            Logger.m1210d(TAG, "Using default AUDIO source: 5");
            return 5;
        }
        Logger.m1210d(TAG, "Using provided AUDIO source: " + source);
        return source;
    }

    public static int resolveAudioSourceFormat(@NonNull AudioSpec audioSpec) {
        int sourceFormat = audioSpec.getSourceFormat();
        if (sourceFormat == -1) {
            Logger.m1210d(TAG, "Using default AUDIO source format: 2");
            return 2;
        }
        Logger.m1210d(TAG, "Using provided AUDIO source format: " + sourceFormat);
        return sourceFormat;
    }

    @NonNull
    public static AudioSource.Settings resolveAudioSourceSettings(@NonNull MimeInfo mimeInfo, @NonNull AudioSpec audioSpec) {
        Supplier audioSourceSettingsDefaultResolver;
        if (mimeInfo.getCompatibleCamcorderProfile() != null) {
            audioSourceSettingsDefaultResolver = new AudioSourceSettingsCamcorderProfileResolver(audioSpec, mimeInfo.getCompatibleCamcorderProfile());
        } else {
            audioSourceSettingsDefaultResolver = new AudioSourceSettingsDefaultResolver(audioSpec);
        }
        return (AudioSource.Settings) audioSourceSettingsDefaultResolver.get();
    }
}

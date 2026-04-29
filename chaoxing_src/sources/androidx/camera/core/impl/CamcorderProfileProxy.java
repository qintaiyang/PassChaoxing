package androidx.camera.core.impl;

import android.media.CamcorderProfile;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.ksyun.media.streamer.encoder.AudioEncodeFormat;
import p950sw.InterfaceC40103c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC40103c
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class CamcorderProfileProxy {
    public static int CODEC_PROFILE_NONE = -1;

    public abstract int getAudioBitRate();

    public abstract int getAudioChannels();

    public abstract int getAudioCodec();

    public abstract int getAudioSampleRate();

    public abstract int getDuration();

    public abstract int getFileFormat();

    public abstract int getQuality();

    public abstract int getVideoBitRate();

    public abstract int getVideoCodec();

    public abstract int getVideoFrameHeight();

    public abstract int getVideoFrameRate();

    public abstract int getVideoFrameWidth();

    @NonNull
    public static CamcorderProfileProxy create(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21, int i22, int i23) {
        return new AutoValue_CamcorderProfileProxy(i11, i12, i13, i14, i15, i16, i17, i18, i19, i21, i22, i23);
    }

    @NonNull
    public static CamcorderProfileProxy fromCamcorderProfile(@NonNull CamcorderProfile camcorderProfile) {
        return new AutoValue_CamcorderProfileProxy(camcorderProfile.duration, camcorderProfile.quality, camcorderProfile.fileFormat, camcorderProfile.videoCodec, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, camcorderProfile.audioCodec, camcorderProfile.audioBitRate, camcorderProfile.audioSampleRate, camcorderProfile.audioChannels);
    }

    @Nullable
    public String getAudioCodecMimeType() {
        switch (getAudioCodec()) {
            case 1:
                return "audio/3gpp";
            case 2:
                return "audio/amr-wb";
            case 3:
            case 4:
            case 5:
                return AudioEncodeFormat.MIME_AAC;
            case 6:
                return "audio/vorbis";
            case 7:
                return "audio/opus";
            default:
                return null;
        }
    }

    public int getRequiredAudioProfile() {
        int audioCodec = getAudioCodec();
        if (audioCodec != 3) {
            if (audioCodec == 4) {
                return 5;
            }
            if (audioCodec != 5) {
                return CODEC_PROFILE_NONE;
            }
            return 39;
        }
        return 2;
    }

    @Nullable
    public String getVideoCodecMimeType() {
        int videoCodec = getVideoCodec();
        if (videoCodec != 1) {
            if (videoCodec != 2) {
                if (videoCodec != 3) {
                    if (videoCodec != 4) {
                        if (videoCodec != 5) {
                            return null;
                        }
                        return "video/hevc";
                    }
                    return "video/x-vnd.on2.vp8";
                }
                return "video/mp4v-es";
            }
            return "video/avc";
        }
        return "video/3gpp";
    }
}

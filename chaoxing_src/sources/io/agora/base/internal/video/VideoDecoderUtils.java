package io.agora.base.internal.video;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import androidx.annotation.Nullable;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.Logging;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoDecoderUtils {
    private static final List<String> H264_HWDEC_EXCEPTION_MODELS = Arrays.asList("ASUS_T00J");
    private static final String TAG = "VideoDecoderUtils";

    @Nullable
    public static MediaCodecInfo findCodecForType(VideoCodecType videoCodecType) {
        int i11 = 0;
        while (true) {
            MediaCodecInfo codecInfoAt = null;
            if (i11 >= MediaCodecList.getCodecCount()) {
                return null;
            }
            try {
                codecInfoAt = MediaCodecList.getCodecInfoAt(i11);
            } catch (IllegalArgumentException e11) {
                Logging.m137318e(TAG, "Cannot retrieve encoder codec info", e11);
            }
            if (codecInfoAt != null && !codecInfoAt.isEncoder() && isSupportedCodec(codecInfoAt, videoCodecType)) {
                return codecInfoAt;
            }
            i11++;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.agora.base.internal.video.VideoDecoderUtils$1 */
    public static /* synthetic */ class C340791 {
        static final /* synthetic */ int[] $SwitchMap$io$agora$base$internal$video$VideoCodecType;

        static {
            int[] iArr = new int[VideoCodecType.values().length];
            $SwitchMap$io$agora$base$internal$video$VideoCodecType = iArr;
            try {
                iArr[VideoCodecType.VP8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$agora$base$internal$video$VideoCodecType[VideoCodecType.VP9.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$agora$base$internal$video$VideoCodecType[VideoCodecType.H264.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$agora$base$internal$video$VideoCodecType[VideoCodecType.H265.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @CalledByNative
    public static boolean isSupportHwDecoderByTypeAndResolution(String str, int i11, int i12) {
        MediaCodecInfo mediaCodecInfoFindCodecForType;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        try {
            if (VideoCodecType.contains(str) && (mediaCodecInfoFindCodecForType = findCodecForType(VideoCodecType.valueOf(str))) != null && (capabilitiesForType = mediaCodecInfoFindCodecForType.getCapabilitiesForType(VideoCodecType.valueOf(str).mimeType())) != null && (videoCapabilities = capabilitiesForType.getVideoCapabilities()) != null) {
                if (videoCapabilities.isSizeSupported(i11, i12)) {
                    Logging.m137316d(TAG, "isSupportHwDecoderByTypeAndResolution  " + str + ": WxH: " + i11 + "x" + i12 + ", ret: true");
                    return true;
                }
                Logging.m137320w(TAG, "isSupportHwDecoderByTypeAndResolution  " + str + ": WxH: " + i11 + "x" + i12 + ", mWxmH: " + (videoCapabilities.getSupportedWidths() != null ? ((Integer) videoCapabilities.getSupportedWidths().getUpper()).intValue() : 0) + "x" + (videoCapabilities.getSupportedHeights() != null ? ((Integer) videoCapabilities.getSupportedHeights().getUpper()).intValue() : 0));
                return false;
            }
        } catch (Exception e11) {
            ThrowableExtension.printStackTrace(e11);
        }
        Logging.m137320w(TAG, "isSupportHwDecoderByTypeAndResolution  " + str + ": WxH: " + i11 + "x" + i12 + ", null");
        return false;
    }

    public static boolean isHardwareSupported(MediaCodecInfo mediaCodecInfo, VideoCodecType videoCodecType) {
        String name = mediaCodecInfo.getName();
        int i11 = C340791.$SwitchMap$io$agora$base$internal$video$VideoCodecType[videoCodecType.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        return false;
                    }
                    return true;
                }
                if (H264_HWDEC_EXCEPTION_MODELS.contains(Build.MODEL)) {
                    return false;
                }
                if (!MediaCodecUtils.isCodecInPrepareList(mediaCodecInfo.getName())) {
                    Logging.m137320w(TAG, "not included codec:" + mediaCodecInfo.getName());
                } else {
                    Logging.m137316d(TAG, "found available codec: " + mediaCodecInfo.getName());
                }
                return true;
            }
            if (!name.startsWith("OMX.qcom.") && !name.startsWith("OMX.Exynos.")) {
                return false;
            }
            return true;
        }
        if (!name.startsWith("OMX.qcom.") && !name.startsWith("OMX.Intel.") && !name.startsWith("OMX.Exynos.") && !name.startsWith("OMX.Nvidia.")) {
            return false;
        }
        return true;
    }

    @CalledByNative
    public static boolean isSupportHwDecoderByType(String str) {
        if (VideoCodecType.contains(str) && findCodecForType(VideoCodecType.valueOf(str)) != null) {
            return true;
        }
        return false;
    }

    public static boolean isSupportedCodec(MediaCodecInfo mediaCodecInfo, VideoCodecType videoCodecType) {
        if (!MediaCodecUtils.codecSupportsType(mediaCodecInfo, videoCodecType)) {
            return false;
        }
        if (MediaCodecUtils.selectColorFormat(MediaCodecUtils.DECODER_COLOR_FORMATS, mediaCodecInfo.getCapabilitiesForType(videoCodecType.mimeType())) == null) {
            Logging.m137320w(TAG, "selectColorFormat is null");
            return false;
        }
        return isHardwareSupported(mediaCodecInfo, videoCodecType);
    }
}

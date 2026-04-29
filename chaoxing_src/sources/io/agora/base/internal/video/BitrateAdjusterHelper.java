package io.agora.base.internal.video;

import android.os.Build;
import io.agora.base.internal.Logging;
import io.agora.base.internal.video.VideoEncoder;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class BitrateAdjusterHelper {
    private static final String[] H264_HW_QCOM_EXCEPTION_MODELS = {"mi note lte", "redmi note 4x", "1605-a01", "aosp on hammerhead", "lm-x210", "oppo r9s"};
    private static final String[] MTK_NO_ADJUSTMENT_MODELS = {"vivo y83a", "vivo x21i", "vivo X21i A"};
    private static final String TAG = "BitrateAdjusterHelper";

    public static VideoEncoder.EncoderStyle getEncoderStyle(String str) {
        VideoEncoder.EncoderStyle encoderStyle = new VideoEncoder.EncoderStyle();
        if (str.startsWith("OMX.qcom.") || str.toLowerCase().contains("c2.qti.")) {
            List listAsList = Arrays.asList(H264_HW_QCOM_EXCEPTION_MODELS);
            String str2 = Build.MODEL;
            if (listAsList.contains(str2.toLowerCase())) {
                Logging.m137320w(TAG, "Qcom Exception Model: " + str2);
                encoderStyle.isNeedResetWhenDownBps = true;
            }
            encoderStyle.highProfileSupported = true;
            return encoderStyle;
        }
        if (str.startsWith("OMX.MTK.") || str.toLowerCase().startsWith("c2.mtk.")) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("MTK hardware: ");
            String str3 = Build.HARDWARE;
            sb2.append(str3);
            Logging.m137319v(TAG, sb2.toString());
            if (str3.equalsIgnoreCase("mt6763") || str3.equalsIgnoreCase("mt6763t")) {
                encoderStyle.highProfileSupported = true;
                return encoderStyle;
            }
            if (Arrays.asList(MTK_NO_ADJUSTMENT_MODELS).contains(Build.MODEL)) {
                encoderStyle.highProfileSupported = true;
                return encoderStyle;
            }
            if (str3.equalsIgnoreCase("mt6735")) {
                encoderStyle.bitrateAdjustment = 2;
                encoderStyle.highProfileSupported = false;
                return encoderStyle;
            }
            encoderStyle.bitrateAdjustment = 2;
            encoderStyle.highProfileSupported = true;
            return encoderStyle;
        }
        if (str.startsWith("OMX.Exynos.") || str.toLowerCase().startsWith("c2.exynos.")) {
            String str4 = Build.MODEL;
            if (str4.equalsIgnoreCase("MX4 Pro")) {
                encoderStyle.bitrateAdjustment = 2;
                encoderStyle.highProfileSupported = false;
                return encoderStyle;
            }
            if (Build.MANUFACTURER.equalsIgnoreCase("vivo") && str4.equalsIgnoreCase("V1938CT")) {
                encoderStyle.bitrateAdjustment = 2;
                encoderStyle.highProfileSupported = true;
                return encoderStyle;
            }
            if (Build.VERSION.SDK_INT > 28) {
                encoderStyle.bitrateAdjustment = 2;
                encoderStyle.highProfileSupported = true;
                return encoderStyle;
            }
            encoderStyle.bitrateAdjustment = 1;
            encoderStyle.highProfileSupported = true;
            return encoderStyle;
        }
        if (str.startsWith("OMX.IMG.TOPAZ.") || str.toLowerCase().startsWith("c2.img.")) {
            if (Build.HARDWARE.equalsIgnoreCase("hi6250")) {
                encoderStyle.bitrateAdjustment = 2;
                return encoderStyle;
            }
            encoderStyle.highProfileSupported = false;
            encoderStyle.bitrateAdjustment = 1;
            return encoderStyle;
        }
        if (str.startsWith("OMX.hisi.") || str.toLowerCase().startsWith("c2.hisi.")) {
            encoderStyle.highProfileSupported = false;
            encoderStyle.bitrateAdjustment = 2;
            return encoderStyle;
        }
        if (str.startsWith("OMX.k3.") || str.toLowerCase().startsWith("c2.k3.")) {
            encoderStyle.bitrateAdjustment = 1;
            encoderStyle.highProfileSupported = true;
            return encoderStyle;
        }
        if (str.startsWith("OMX.amlogic.") || str.toLowerCase().startsWith("c2.amlogic.")) {
            Logging.m137319v(TAG, "getChipProperties for amlogic");
            encoderStyle.bitrateAdjustment = 1;
            encoderStyle.highProfileSupported = false;
            return encoderStyle;
        }
        if (str.startsWith("OMX.rk.") || str.toLowerCase().startsWith("c2.rk.")) {
            encoderStyle.bitrateAdjustment = 1;
            encoderStyle.highProfileSupported = false;
            return encoderStyle;
        }
        Logging.m137319v(TAG, "getChipProperties from unsupported chip list");
        encoderStyle.highProfileSupported = Build.VERSION.SDK_INT >= 23;
        return encoderStyle;
    }
}

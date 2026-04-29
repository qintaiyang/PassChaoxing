package io.agora.rtc2.video;

import android.content.Intent;
import android.hardware.camera2.CameraAccessException;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.Logging;
import io.agora.base.internal.video.EglBase;
import io.agora.rtc2.video.VideoCaptureCameraFallbackWrapper;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class VideoCaptureFactory {
    private static final String TAG = "VideoCaptureFactory";
    private static final List<String> TEXTURE_EXCEPTION_MODELS = Arrays.asList("LG-H848", "Pixel 4a", "SM-A7000", "MI MAX");
    private static final List<String> TEMPLATETYPE_EXCEPTION_MODELS = Arrays.asList("PRA-AL00X");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface CAMERA_MODULE_SELECTED {
        public static final int ANDROID_CAMERA1 = 0;
        public static final int ANDROID_CAMERA2 = 1;
        public static final int ANDROID_CAMERA_AUTO = -1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ChromiumCameraInfo {
        private static int sNumberOfSystemCameras = -1;

        /* JADX INFO: Access modifiers changed from: private */
        public static int getNumberOfCameras() {
            if (sNumberOfSystemCameras == -1) {
                if (Build.VERSION.SDK_INT >= 23 || ContextUtils.getApplicationContext().getPackageManager().checkPermission("android.permission.CAMERA", ContextUtils.getApplicationContext().getPackageName()) == 0) {
                    if (VideoCaptureFactory.isLReleaseOrLater()) {
                        sNumberOfSystemCameras = VideoCaptureCamera2.getNumberOfCameras();
                    } else {
                        sNumberOfSystemCameras = VideoCaptureCamera1.getNumberOfCameras();
                    }
                    Logging.m137316d(VideoCaptureFactory.TAG, "getMaxNumberOfCameras: " + sNumberOfSystemCameras + " availableOfCameras: " + VideoCaptureCamera1.getNumberOfCameras());
                } else {
                    sNumberOfSystemCameras = 0;
                    Logging.m137320w(VideoCaptureFactory.TAG, "Missing android.permission.CAMERA permission, no system camera available.");
                }
            }
            return sNumberOfSystemCameras;
        }
    }

    @CalledByNative
    public static IVideoCapture createCameraCapture(int i11, long j11, boolean z11, boolean z12, int i12, boolean z13, EglBase.Context context, VideoCaptureParameter videoCaptureParameter) {
        return createCameraCapture(i11, j11, z11, z12, i12, z13, context, videoCaptureParameter.lowCameraSelected, videoCaptureParameter.hardwareLevelSelected, videoCaptureParameter.templateType, videoCaptureParameter.noiseReduce, videoCaptureParameter.faceFocusing, videoCaptureParameter.extraSurface, videoCaptureParameter.camera1FocusMode, videoCaptureParameter.camera2FocusMode, videoCaptureParameter.autoWhiteBalance, videoCaptureParameter.camera1FpsRange);
    }

    public static IVideoCaptureCamera createFallbackWrapper(IVideoCaptureCamera iVideoCaptureCamera, final int i11, final long j11, final boolean z11, final boolean z12, final int i12, final boolean z13, final EglBase.Context context, final int i13, final int i14, final int i15, final boolean z14, final boolean z15, final boolean z16, final boolean z17) {
        return new VideoCaptureCameraFallbackWrapper(iVideoCaptureCamera, new VideoCaptureCameraFallbackWrapper.OnCameraFallbackListener() { // from class: io.agora.rtc2.video.VideoCaptureFactory.1
            @Override // io.agora.rtc2.video.VideoCaptureCameraFallbackWrapper.OnCameraFallbackListener
            public IVideoCaptureCamera createFallbackCamera() {
                return new VideoCaptureCamera1(i11, j11, z11, z12, i12, z13, context, i13, i14, i15, z14, z15, z16, z17);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isLReleaseOrLater() {
        return true;
    }

    public static IVideoCapture createCameraCapture(int i11, long j11, boolean z11, boolean z12, int i12, boolean z13, EglBase.Context context, int i13, int i14, int i15, int i16, boolean z14, boolean z15, int i17, int i18, boolean z16, boolean z17) throws CameraAccessException {
        boolean z18;
        int i19;
        String camera2SupportedLevel = getCamera2SupportedLevel(i11);
        String str = Build.MODEL;
        if ("RMX3231".equalsIgnoreCase(str) && getDeviceName(i11).contains("front")) {
            Logging.m137320w(TAG, "Not support for " + str);
            z18 = true;
        } else {
            z18 = false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("createVideoCapture() ");
        sb2.append(i11);
        sb2.append(", captureToTexture: ");
        boolean z19 = z11;
        sb2.append(z19);
        sb2.append(", camera_selected: ");
        sb2.append(i13);
        sb2.append(", camera_selected_level: ");
        sb2.append(i14);
        sb2.append(", enableTextureCopy: ");
        sb2.append(z12);
        sb2.append(", captureTextureBufferCount: ");
        sb2.append(i12);
        sb2.append(", pqFirst: ");
        sb2.append(z13);
        sb2.append(", templateType: ");
        sb2.append(i15);
        sb2.append(", noiseReduction: ");
        sb2.append(i16);
        sb2.append(", autoFaceDetect: ");
        sb2.append(z14);
        sb2.append(", extraSurface: ");
        sb2.append(z15);
        sb2.append(", autoWhiteBalance: ");
        sb2.append(z16);
        sb2.append(", hardware level: ");
        sb2.append(camera2SupportedLevel);
        Logging.m137320w(TAG, sb2.toString());
        if (TEXTURE_EXCEPTION_MODELS.contains(str)) {
            Logging.m137320w(TAG, "Not support for " + str);
            z19 = false;
        }
        if (TEMPLATETYPE_EXCEPTION_MODELS.contains(str)) {
            Logging.m137320w(TAG, "templateType use preview, model: " + str);
            i19 = 0;
        } else {
            i19 = i15;
        }
        if (isLegacyOrDeprecatedDevice(i11) || i13 == 0 || isLessSelectedLevel(i11, i14) || z18) {
            return new VideoCaptureCamera1(i11, j11, z19, z12, i12, z13, context, i19, i16, i17, z14, z15, z16, z17);
        }
        boolean z21 = z19;
        return createFallbackWrapper(new VideoCaptureCamera2(i11, j11, z21, z12, i12, z13, context, i19, i16, i18, z14, z15, z16, z17), i11, j11, z21, z12, i12, z13, context, i19, i16, i18, z14, z15, z16, z17);
    }

    @CalledByNative
    public static VideoCapture createScreenCapture(long j11, EglBase.Context context, Intent intent) {
        return new VideoCaptureScreen(j11, context, intent);
    }

    public static boolean isInCamera2BlackList() {
        String str = Build.DEVICE;
        if ("ocean".equalsIgnoreCase(str) && "oe106".equalsIgnoreCase(Build.MODEL)) {
            return true;
        }
        if ("trident".equalsIgnoreCase(str) && "de106".equalsIgnoreCase(Build.MODEL)) {
            return true;
        }
        if (("shark".equalsIgnoreCase(str) && "skr-a0".equalsIgnoreCase(Build.MODEL)) || "hnnem-h".equalsIgnoreCase(str)) {
            return true;
        }
        if ((!"on7xelte".equals(str) || !"SM-G610F".equals(Build.MODEL)) && !"m2c".equals(str)) {
            String str2 = Build.MODEL;
            if (!"M578CA".equals(str2)) {
                String str3 = Build.MANUFACTURER;
                return (AndroidReferenceMatchers.SAMSUNG.equalsIgnoreCase(str3) && str2 != null && (str2.contains("SM-G930") || str2.contains("SM-G935") || str2.contains("SM-G950") || str2.contains("SM-G955") || "SC-02H".equals(str2) || "SCV33".equals(str2) || "SC-02J".equals(str2) || "SCV36".equals(str2) || "SM-G892A".equals(str2) || "SM-G892U".equals(str2) || "SC-03J".equals(str2) || "SCV35".equals(str2))) || "oneplus".equalsIgnoreCase(str3) || "PCAM00".equalsIgnoreCase(str2);
            }
        }
        return true;
    }

    @CalledByNative
    public static String getCamera2SupportedLevel(int i11) throws CameraAccessException {
        if (!isLegacyOrDeprecatedDevice(i11)) {
            int camera2SupportedLevel = VideoCaptureCamera2.getCamera2SupportedLevel(i11);
            if (camera2SupportedLevel == 0) {
                return "limited";
            }
            if (camera2SupportedLevel == 1) {
                return "full";
            }
            if (camera2SupportedLevel == 3) {
                return "level_3";
            }
            if (camera2SupportedLevel == 4) {
                return "external";
            }
            return "legacy";
        }
        return "legacy";
    }

    @CalledByNative
    public static int getCaptureApiType(int i11) {
        if (isLegacyOrDeprecatedDevice(i11)) {
            return VideoCaptureCamera1.getCaptureApiType(i11);
        }
        return VideoCaptureCamera2.getCaptureApiType(i11);
    }

    @Nullable
    @CalledByNative
    public static String getDeviceId(int i11) {
        if (isLegacyOrDeprecatedDevice(i11)) {
            return VideoCaptureCamera1.getDeviceId(i11);
        }
        return VideoCaptureCamera2.getDeviceId(i11);
    }

    @Nullable
    @CalledByNative
    public static String getDeviceName(int i11) {
        if (isLegacyOrDeprecatedDevice(i11)) {
            return VideoCaptureCamera1.getName(i11);
        }
        return VideoCaptureCamera2.getName(i11);
    }

    @Nullable
    @CalledByNative
    public static List<VideoCaptureFormat> getDeviceSupportedFormats(int i11) {
        if (isLegacyOrDeprecatedDevice(i11)) {
            return VideoCaptureCamera1.getDeviceSupportedFormats(i11);
        }
        return VideoCaptureCamera2.getDeviceSupportedFormats(i11);
    }

    @CalledByNative
    public static int getFacingMode(int i11) {
        if (isLegacyOrDeprecatedDevice(i11)) {
            return VideoCaptureCamera1.getFacingMode(i11);
        }
        return VideoCaptureCamera2.getFacingMode(i11);
    }

    @CalledByNative
    public static int getNumberOfCameras() {
        return ChromiumCameraInfo.getNumberOfCameras();
    }

    @CalledByNative
    public static boolean isLegacyOrDeprecatedDevice(int i11) {
        if (isLReleaseOrLater() && !VideoCaptureCamera2.isLegacyDevice(i11) && !isInCamera2BlackList()) {
            return false;
        }
        return true;
    }

    public static boolean isLessSelectedLevel(int i11, int i12) throws CameraAccessException {
        int camera2SupportedLevel = VideoCaptureCamera2.getCamera2SupportedLevel(i11);
        if (camera2SupportedLevel == Integer.MIN_VALUE) {
            return true;
        }
        SparseIntArray sparseIntArray = VideoCaptureCamera2.ANDROID_CAMERA_HARDWARE_LEVEL_MAP;
        if (sparseIntArray.get(camera2SupportedLevel) <= sparseIntArray.get(i12, 1)) {
            return true;
        }
        return false;
    }
}

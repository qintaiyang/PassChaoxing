package com.ksyun.media.streamer.capture.camera;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import com.ksyun.media.streamer.capture.CameraCapture;
import com.ksyun.media.streamer.capture.camera.C28336b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.capture.camera.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28337c {

    /* renamed from: a */
    private static final String f107102a = "CameraUtil";

    /* renamed from: a */
    private static boolean m113962a(String str, List list) {
        return list != null && list.indexOf(str) >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015 A[PHI: r2
  0x0015: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v1 java.lang.String), (r2v2 java.lang.String) binds: [B:6:0x0013, B:9:0x001e, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m113960a(Camera.Parameters parameters) {
        if (parameters == null) {
            return null;
        }
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        String focusMode = parameters.getFocusMode();
        String str = "continuous-video";
        if (m113962a("continuous-video", supportedFocusModes)) {
            focusMode = str;
        } else {
            str = "continuous-picture";
            if (!m113962a("continuous-picture", supportedFocusModes)) {
                str = "auto";
                if (m113962a("auto", supportedFocusModes)) {
                }
            }
        }
        parameters.setFocusMode(focusMode);
        return focusMode;
    }

    /* renamed from: b */
    public static void m113963b(Camera.Parameters parameters) {
        if (parameters == null) {
            return;
        }
        if (m113962a("auto", parameters.getSupportedWhiteBalance())) {
            parameters.setWhiteBalance("auto");
        } else {
            Log.e(f107102a, "Auto white balance not found!");
        }
    }

    /* renamed from: c */
    public static void m113964c(Camera.Parameters parameters) {
        if (parameters != null && parameters.isVideoStabilizationSupported()) {
            parameters.setVideoStabilization(true);
        }
    }

    /* renamed from: d */
    public static void m113965d(Camera.Parameters parameters) {
        if (parameters != null && m113962a("auto", parameters.getSupportedAntibanding())) {
            parameters.setAntibanding("auto");
        }
    }

    /* renamed from: a */
    private static void m113961a(Context context) throws CameraDisabledException {
        if (((DevicePolicyManager) context.getSystemService("device_policy")).getCameraDisabled(null)) {
            throw new CameraDisabledException();
        }
    }

    /* renamed from: a */
    public static C28336b.b m113959a(Context context, int i11) throws CameraDisabledException, CameraHardwareException {
        m113961a(context);
        try {
            return C28335a.m113914a().m113915a(i11);
        } catch (CameraHardwareException e11) {
            if ("eng".equals(Build.TYPE)) {
                throw new RuntimeException("openCamera failed", e11);
            }
            throw e11;
        }
    }

    /* renamed from: a */
    public static float m113956a(Camera.Parameters parameters, float f11, boolean z11) {
        int i11;
        if (parameters == null) {
            return 0.0f;
        }
        int i12 = (int) (f11 * 1000.0f);
        int[] iArr = new int[2];
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        for (int[] iArr2 : supportedPreviewFpsRange) {
            Log.d(f107102a, iArr2[0] + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iArr2[1]);
        }
        int i13 = Integer.MAX_VALUE;
        for (int[] iArr3 : supportedPreviewFpsRange) {
            int i14 = iArr3[0];
            if (i12 >= i14 && i12 <= (i11 = iArr3[1]) && (z11 || i14 != i11)) {
                if (z11) {
                    iArr[0] = i12;
                    iArr[1] = i12;
                } else {
                    iArr[0] = i14;
                    iArr[1] = i11;
                }
                parameters.setPreviewFpsRange(iArr[0], iArr[1]);
                return iArr[1] / 1000.0f;
            }
            for (int i15 : iArr3) {
                int iAbs = Math.abs(i15 - i12);
                if (iAbs <= i13) {
                    if (z11) {
                        iArr[0] = i15;
                        iArr[1] = i15;
                    } else {
                        iArr[0] = iArr3[0];
                        iArr[1] = iArr3[1];
                    }
                    i13 = iAbs;
                }
            }
        }
        parameters.setPreviewFpsRange(iArr[0], iArr[1]);
        return iArr[1] / 1000.0f;
    }

    /* renamed from: a */
    public static CameraCapture.C28313b m113958a(Camera.Parameters parameters, CameraCapture.C28313b c28313b) {
        if (parameters == null || c28313b == null) {
            return null;
        }
        int i11 = Integer.MAX_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (Camera.Size size : parameters.getSupportedPreviewSizes()) {
            Log.d(f107102a, "==== Camera Support: " + size.width + "x" + size.height);
            int i17 = size.width;
            int i18 = c28313b.f106925a;
            int i19 = size.height;
            int i21 = c28313b.f106926b;
            int i22 = ((i17 - i18) * (i17 - i18)) + ((i19 - i21) * (i19 - i21));
            if (i22 < i11) {
                i16 = i19;
                i15 = i17;
                i11 = i22;
            }
            if (i17 >= i18 && i19 >= i21 && i22 < i12) {
                i14 = i19;
                i13 = i17;
                i12 = i22;
            }
        }
        if (i13 == 0 || i14 == 0) {
            i13 = i15;
            i14 = i16;
        }
        parameters.setPreviewSize(i13, i14);
        return new CameraCapture.C28313b(i13, i14);
    }

    /* renamed from: a */
    public static int m113957a(int i11, int i12) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i12, cameraInfo);
        if (cameraInfo.facing == 1) {
            return (360 - ((cameraInfo.orientation + i11) % 360)) % 360;
        }
        return ((cameraInfo.orientation - i11) + 360) % 360;
    }
}

package com.chaoxing.aivoiceui.image.camera;

import android.annotation.TargetApi;
import android.hardware.Camera;
import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5439b {

    /* renamed from: a */
    public static final int f15837a = 1;

    /* renamed from: b */
    public static final int f15838b = 2;

    /* renamed from: a */
    public static Camera m17149a() {
        return m17150b(0);
    }

    /* renamed from: d */
    public static Camera m17152d() {
        return m17150b(1);
    }

    /* renamed from: e */
    public static Camera.Size m17153e(List<Camera.Size> list, List<Camera.Size> list2, int i9, int i10) {
        double d10 = i9 / i10;
        List<Camera.Size> list3 = list != null ? list : list2;
        Camera.Size size = null;
        double d11 = Double.MAX_VALUE;
        for (Camera.Size size2 : list3) {
            int i11 = size2.height;
            if (i11 <= 1080 && Math.abs((size2.width / i11) - d10) <= 0.1d) {
                double dAbs = Math.abs(size2.width - i9) + Math.abs(size2.height - i10);
                if (dAbs < d11 && list2.contains(size2)) {
                    d11 = dAbs;
                    size = size2;
                }
            }
        }
        if (size == null) {
            double d12 = Double.MAX_VALUE;
            for (Camera.Size size3 : list3) {
                if (Math.abs((size3.width / size3.height) - d10) <= 0.1d) {
                    double dAbs2 = Math.abs(size3.width - i9) + Math.abs(size3.height - i10);
                    if (dAbs2 < d12 && list2.contains(size3)) {
                        size = size3;
                        d12 = dAbs2;
                    }
                }
            }
        }
        if (size == null) {
            double d13 = Double.MAX_VALUE;
            for (Camera.Size size4 : list3) {
                double dAbs3 = Math.abs(size4.width - i9) + Math.abs(size4.height - i10);
                if (dAbs3 < d13 && list2.contains(size4)) {
                    size = size4;
                    d13 = dAbs3;
                }
            }
        }
        return size;
    }

    @TargetApi(9)
    /* renamed from: b */
    public static Camera m17150b(int i9) {
        int numberOfCameras = Camera.getNumberOfCameras();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i10 = 0; i10 < numberOfCameras; i10++) {
            Camera.getCameraInfo(i10, cameraInfo);
            if (cameraInfo.facing == i9) {
                return Camera.open(i10);
            }
        }
        return null;
    }

    /* renamed from: c */
    public static Camera m17151c() {
        return Camera.open();
    }

    /* renamed from: f */
    public static File m17154f(int i9) {
        if (!Environment.getExternalStorageState().equalsIgnoreCase("mounted")) {
            return null;
        }
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "CameraSample");
        if (!file.exists() && !file.mkdirs()) {
            Log.d("CameraSample", "failed to create directory");
            return null;
        }
        String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
        if (i9 == 1) {
            return new File(file.getPath() + File.separator + "IMG_" + str + ".jpg");
        }
        if (i9 != 2) {
            return null;
        }
        return new File(file.getPath() + File.separator + "VID_" + str + ".mp4");
    }
}

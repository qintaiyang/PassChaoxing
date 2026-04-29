package com.arthenica.ffmpegkit;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4548f {
    /* renamed from: a */
    public static List<String> m12199a(Context context) throws CameraAccessException {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
                if (cameraManager != null) {
                    for (String str : cameraManager.getCameraIdList()) {
                        Integer num = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                        if (num != null && num.intValue() == 2) {
                            Log.d(FFmpegKitConfig.f9825a, "Detected camera with id " + str + " has LEGACY hardware level which is not supported by Android Camera2 NDK API.");
                        } else if (num != null) {
                            arrayList.add(str);
                        }
                    }
                }
            } catch (CameraAccessException e11) {
                Log.w(FFmpegKitConfig.f9825a, "Detecting camera ids failed.", e11);
            }
        }
        return arrayList;
    }
}

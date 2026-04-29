package com.rongkecloud.p435av.util;

import com.rongkecloud.sdkbase.RKCloud;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Util {
    private static int callIdIndex;

    public static synchronized String createNewCallId() {
        try {
            int i11 = callIdIndex + 1;
            callIdIndex = i11;
            if (i11 >= 100) {
                callIdIndex = 0;
            }
            if (callIdIndex < 10) {
                return String.format(Locale.US, "%s-%s-0%d", RKCloud.getUid(), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(callIdIndex));
            }
            return String.format(Locale.US, "%s-%s-%d", RKCloud.getUid(), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(callIdIndex));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static boolean checkCameraHardware() {
        if (RKCloud.getContext() != null && RKCloud.getContext().getPackageManager().hasSystemFeature("android.hardware.camera")) {
            return true;
        }
        return false;
    }
}

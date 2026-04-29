package com.efs.sdk.h5pagesdk;

import android.util.Log;
import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UApmJSBridge {
    @JavascriptInterface
    public String getLaunchOptionsSync() {
        if (H5Manager.getH5ConfigMananger() == null) {
            if (H5Manager.isDebug) {
                Log.d("getLaunchOptionsSync", "H5Manager.getH5ConfigMananger() is null.");
            }
            return "";
        }
        String strGenerateLaunchOptions = H5Manager.getH5ConfigMananger().generateLaunchOptions();
        if (H5Manager.isDebug) {
            Log.d("getLaunchOptionsSync", strGenerateLaunchOptions);
        }
        return strGenerateLaunchOptions;
    }

    @JavascriptInterface
    public void sendData(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    if (H5Manager.isDebug) {
                        Log.d("sendData", str);
                    }
                    if (H5Manager.getH5ConfigMananger() != null) {
                        H5Manager.getH5ConfigMananger().sendData(str);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}

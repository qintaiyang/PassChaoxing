package com.iflytek.cloud;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.iflytek.cloud.msc.module.z743z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.msc.MSC;
import com.iflytek.msc.MSCSessionInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Version {

    /* renamed from: a */
    private static String f105906a = "";

    /* renamed from: b */
    private static String f105907b = "0";

    private static String getModeVersion() {
        return z743z.z895z.MSC == SpeechUtility.DEF_ENGINE_MODE ? "6" : "5";
    }

    private static String getMscVersion() {
        int i11;
        if ("0".equalsIgnoreCase(f105907b)) {
            try {
                if (MSC.isLoaded()) {
                    MSCSessionInfo mSCSessionInfo = new MSCSessionInfo();
                    byte[] bArrQMSPGetVersion = MSC.QMSPGetVersion("ver_msc".getBytes("gb2312"), mSCSessionInfo);
                    if (mSCSessionInfo.errorcode == 0) {
                        String str = new String(bArrQMSPGetVersion, "gb2312");
                        DebugLog.LogD("get msc full version name: " + str);
                        int iLastIndexOf = str.lastIndexOf(C3734b.f7400h);
                        if (iLastIndexOf >= 0 && str.length() > (i11 = iLastIndexOf + 1)) {
                            f105907b = str.substring(i11);
                        }
                    } else {
                        DebugLog.LogD("get msc version error: " + mSCSessionInfo.errorcode);
                    }
                } else {
                    DebugLog.LogE("get msc version msc is not load.");
                }
            } catch (Throwable th2) {
                DebugLog.LogE("get msc version exception:");
                DebugLog.LogE(th2);
            }
        }
        return f105907b;
    }

    public static String getVersion() {
        if (TextUtils.isEmpty(f105906a) || "0".equalsIgnoreCase(f105907b)) {
            f105906a = "4." + getModeVersion() + C3734b.f7400h + "1144" + C3734b.f7400h + getMscVersion();
        }
        return f105906a;
    }
}

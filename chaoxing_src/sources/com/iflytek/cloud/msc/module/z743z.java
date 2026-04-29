package com.iflytek.cloud.msc.module;

import android.text.TextUtils;
import com.iflytek.speech.ISpeechModule;
import m90.C37700a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class z743z {
    protected static final Object sSync = new Object();
    protected C37700a mSessionParams;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum z895z {
        MSC
    }

    public boolean destroy() {
        return true;
    }

    public boolean setParameter(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.equals("params")) {
            if (TextUtils.isEmpty(str2)) {
                return this.mSessionParams.m154856v(str).booleanValue();
            }
            this.mSessionParams.m154849n(str, str2);
            return true;
        }
        if (TextUtils.isEmpty(str2)) {
            this.mSessionParams.m154842e();
            this.mSessionParams.m154849n("server_url", "https://open.xf-yun.com/msp.do");
        } else {
            this.mSessionParams.m154854t(str2);
        }
        return true;
    }

    public String getParameter(String str) {
        return "params".equals(str) ? this.mSessionParams.toString() : this.mSessionParams.m154840c(str);
    }

    public z895z getStartMode(String str, ISpeechModule iSpeechModule) {
        return z895z.MSC;
    }

    public z743z() {
        C37700a c37700a = new C37700a();
        this.mSessionParams = c37700a;
        c37700a.m154849n("server_url", "https://open.xf-yun.com/msp.do");
    }

    public boolean setParameter(C37700a c37700a) {
        this.mSessionParams = c37700a.clone();
        return true;
    }
}

package com.tencent.open.web.security;

import com.tencent.open.C30388b;
import com.tencent.open.log.SLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SecureJsInterface extends C30388b.b {
    public static boolean isPWDEdit;

    /* renamed from: a */
    private String f115836a;

    @Override // com.tencent.open.C30388b.b
    public boolean customCallback() {
        return true;
    }

    public void clearAllEdit() {
        SLog.m123118i("openSDK_LOG.SecureJsInterface", "-->clear all edit.");
        try {
            JniInterface.clearAllPWD();
        } catch (Exception e11) {
            SLog.m123116e("openSDK_LOG.SecureJsInterface", "-->clear all edit exception: " + e11.getMessage());
            throw new RuntimeException(e11);
        }
    }

    public void curPosFromJS(String str) throws NumberFormatException {
        int i11;
        SLog.m123114d("openSDK_LOG.SecureJsInterface", "-->curPosFromJS: " + str);
        try {
            i11 = Integer.parseInt(str);
        } catch (NumberFormatException e11) {
            SLog.m123117e("openSDK_LOG.SecureJsInterface", "-->curPosFromJS number format exception.", e11);
            i11 = -1;
        }
        if (i11 < 0) {
            throw new RuntimeException("position is illegal.");
        }
        boolean z11 = C30430a.f115839c;
        boolean z12 = C30430a.f115838b;
        if (z12) {
            if (JniInterface.BackSpaceChar(z12, i11)) {
                C30430a.f115838b = false;
                return;
            }
            return;
        }
        String str2 = C30430a.f115837a;
        this.f115836a = str2;
        JniInterface.insetTextToArray(i11, str2, str2.length());
        SLog.m123122v("openSDK_LOG.SecureJsInterface", "curPosFromJS mKey: " + this.f115836a);
    }

    public String getMD5FromNative() {
        SLog.m123118i("openSDK_LOG.SecureJsInterface", "-->get md5 form native");
        try {
            String pWDKeyToMD5 = JniInterface.getPWDKeyToMD5(null);
            SLog.m123122v("openSDK_LOG.SecureJsInterface", "-->getMD5FromNative, MD5= " + pWDKeyToMD5);
            return pWDKeyToMD5;
        } catch (Exception e11) {
            SLog.m123116e("openSDK_LOG.SecureJsInterface", "-->get md5 form native exception: " + e11.getMessage());
            throw new RuntimeException(e11);
        }
    }

    public void isPasswordEdit(String str) throws NumberFormatException {
        int i11;
        SLog.m123118i("openSDK_LOG.SecureJsInterface", "-->is pswd edit, flag: " + str);
        try {
            i11 = Integer.parseInt(str);
        } catch (Exception e11) {
            SLog.m123116e("openSDK_LOG.SecureJsInterface", "-->is pswd edit exception: " + e11.getMessage());
            i11 = -1;
        }
        if (i11 != 0 && i11 != 1) {
            throw new RuntimeException("is pswd edit flag is illegal.");
        }
        if (i11 == 0) {
            isPWDEdit = false;
        } else if (i11 == 1) {
            isPWDEdit = true;
        }
    }
}

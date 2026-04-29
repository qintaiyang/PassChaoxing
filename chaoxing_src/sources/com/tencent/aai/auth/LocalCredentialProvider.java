package com.tencent.aai.auth;

import android.util.Base64;
import android.util.Log;
import com.tencent.aai.log.AAILogger;
import e80.C32752f0;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LocalCredentialProvider implements AbsCredentialProvider {
    private static final String TAG = "LocalCredentialProvider";
    private final String secretKey;

    private byte[] hmacSha1(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes("utf-8"), C32752f0.f126343g);
            Mac mac = Mac.getInstance(C32752f0.f126343g);
            mac.init(secretKeySpec);
            return mac.doFinal(str.getBytes("utf-8"));
        } catch (Exception e11) {
            AAILogger.m122612e(TAG, "generate sign fail:" + Log.getStackTraceString(e11));
            return null;
        }
    }

    @Override // com.tencent.aai.auth.AbsCredentialProvider
    public String getAudioRecognizeSign(String str) {
        return getSign(str, this.secretKey);
    }

    public LocalCredentialProvider(String str) {
        this.secretKey = str;
    }

    private String getSign(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrHmacSha1 = hmacSha1(str, str2);
        if (bArrHmacSha1 == null) {
            return "";
        }
        return Base64.encodeToString(bArrHmacSha1, 0).replaceAll("\n", "");
    }
}

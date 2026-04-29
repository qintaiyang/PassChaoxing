package anet.channel.security;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.security.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2663b implements ISecurity {

    /* renamed from: a */
    private static String f2228a = "awcn.DefaultSecurityGuard";

    /* renamed from: b */
    private static boolean f2229b;

    /* renamed from: c */
    private static Map<String, Integer> f2230c;

    /* renamed from: d */
    private String f2231d;

    @Override // anet.channel.security.ISecurity
    public byte[] getBytes(Context context, String str) {
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
                if (securityGuardManager != null && (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) != null) {
                    return dynamicDataStoreComp.getByteArray(str);
                }
            } catch (Throwable th2) {
                ALog.m2653e(f2228a, "getBytes", null, th2, new Object[0]);
            }
        }
        return null;
    }

    @Override // anet.channel.security.ISecurity
    public boolean isSecOff() {
        return false;
    }

    @Override // anet.channel.security.ISecurity
    public boolean saveBytes(Context context, String str, byte[] bArr) {
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (context != null && bArr != null && !TextUtils.isEmpty(str)) {
            try {
                SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
                if (securityGuardManager != null && (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) != null) {
                    return dynamicDataStoreComp.putByteArray(str, bArr) != 0;
                }
            } catch (Throwable th2) {
                ALog.m2653e(f2228a, "saveBytes", null, th2, new Object[0]);
            }
        }
        return false;
    }

    static {
        try {
            Class.forName("com.alibaba.wireless.security.open.SecurityGuardManager");
            f2229b = true;
            HashMap map = new HashMap();
            f2230c = map;
            map.put(ISecurity.SIGN_ALGORITHM_HMAC_SHA1, 3);
            f2230c.put(ISecurity.CIPHER_ALGORITHM_AES128, 16);
        } catch (Throwable unused) {
            f2229b = false;
        }
    }

    @Override // anet.channel.security.ISecurity
    public byte[] decrypt(Context context, String str, String str2, byte[] bArr) {
        Integer num;
        IStaticDataEncryptComponent staticDataEncryptComp;
        if (!f2229b || context == null || bArr == null || TextUtils.isEmpty(str2) || !f2230c.containsKey(str) || (num = f2230c.get(str)) == null) {
            return null;
        }
        try {
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager != null && (staticDataEncryptComp = securityGuardManager.getStaticDataEncryptComp()) != null) {
                return staticDataEncryptComp.staticBinarySafeDecryptNoB64(num.intValue(), str2, bArr, this.f2231d);
            }
        } catch (Throwable th2) {
            ALog.m2653e(f2228a, "staticBinarySafeDecryptNoB64", null, th2, new Object[0]);
        }
        return null;
    }

    @Override // anet.channel.security.ISecurity
    public String sign(Context context, String str, String str2, String str3) {
        if (f2229b && context != null && !TextUtils.isEmpty(str2) && f2230c.containsKey(str)) {
            try {
                ISecureSignatureComponent secureSignatureComp = SecurityGuardManager.getInstance(context).getSecureSignatureComp();
                if (secureSignatureComp != null) {
                    SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                    securityGuardParamContext.appKey = str2;
                    securityGuardParamContext.paramMap.put("INPUT", str3);
                    securityGuardParamContext.requestType = f2230c.get(str).intValue();
                    return secureSignatureComp.signRequest(securityGuardParamContext, this.f2231d);
                }
            } catch (Throwable th2) {
                ALog.m2653e(f2228a, "Securityguard sign request failed.", null, th2, new Object[0]);
            }
        }
        return null;
    }

    public C2663b(String str) {
        this.f2231d = str;
    }
}

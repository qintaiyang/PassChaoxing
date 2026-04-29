package com.unicom.online.account.kernel;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* renamed from: com.unicom.online.account.kernel.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31552n {
    /* renamed from: a */
    public static String m127477a() {
        try {
            String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
            if (!TextUtils.isEmpty(strReplace) && strReplace.length() >= 32) {
                return strReplace;
            }
            return C31535ak.m127372c().substring(0, 32);
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return "";
        }
    }

    /* renamed from: a */
    public static String m127478a(String str, String str2, String str3) {
        try {
            return m127481d(str, str2, str3);
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return null;
        }
    }

    /* renamed from: b */
    public static String m127479b(String str, String str2, String str3) {
        try {
            return m127480c(str, str2, str3);
        } catch (Exception e11) {
            C31534aj.m127356a(e11);
            return null;
        }
    }

    /* renamed from: c */
    private static String m127480c(String str, String str2, String str3) throws Exception {
        if (str != null) {
            try {
                if (str.length() != 0 && str.trim().length() != 0) {
                    if (str2 != null) {
                        if (str2.length() == 16) {
                            if (str3.length() == 16) {
                                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                                cipher.init(1, new SecretKeySpec(str2.getBytes("utf-8"), C37811a.f139583c), new IvParameterSpec(str3.getBytes("utf-8")));
                                return C31553o.m127483a(cipher.doFinal(str.getBytes("utf-8")));
                            }
                            throw new Exception(" iv encrypt key length error");
                        }
                        throw new Exception("encrypt key length error");
                    }
                    throw new Exception("encrypt key is null");
                }
                return null;
            } catch (Exception e11) {
                throw new Exception("Encrypt error", e11);
            }
        }
        return null;
    }

    /* renamed from: d */
    private static String m127481d(String str, String str2, String str3) throws Exception {
        if (str != null) {
            try {
                if (str.length() != 0 && str.trim().length() != 0) {
                    if (str2 != null) {
                        if (str2.length() == 16) {
                            if (str3.length() == 16) {
                                byte[] bArrM127484b = C31553o.m127484b(str);
                                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                                cipher.init(2, new SecretKeySpec(str2.getBytes("utf-8"), C37811a.f139583c), new IvParameterSpec(str3.getBytes("utf-8")));
                                return new String(cipher.doFinal(bArrM127484b), "utf-8");
                            }
                            throw new Exception(" iv decrypt key length error");
                        }
                        throw new Exception("decrypt key length error");
                    }
                    throw new Exception("decrypt key is null");
                }
                return null;
            } catch (Exception e11) {
                throw new Exception("decrypt error", e11);
            }
        }
        return null;
    }
}

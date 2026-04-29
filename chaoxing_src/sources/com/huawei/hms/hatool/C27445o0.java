package com.huawei.hms.hatool;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.keystore.aes.AesGcmKS;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27445o0 {

    /* renamed from: c */
    private static C27445o0 f103307c;

    /* renamed from: a */
    private String f103308a;

    /* renamed from: b */
    private String f103309b;

    /* renamed from: b */
    private String m110356b(String str) {
        return m110361f() ? AesGcmKS.encrypt("analytics_keystore", str) : C27441n.m110336b(str, m110360e());
    }

    /* renamed from: c */
    private String m110357c() {
        String strM110158a = C27411d.m110158a(AbstractC27451q0.m110400i(), "Privacy_MY", "PrivacyData", "");
        if (!TextUtils.isEmpty(strM110158a)) {
            return m110355a(strM110158a);
        }
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        m110358c(m110356b(strGenerateSecureRandomStr));
        return strGenerateSecureRandomStr;
    }

    /* renamed from: a */
    public String m110363a() {
        if (TextUtils.isEmpty(this.f103308a)) {
            this.f103308a = m110357c();
        }
        return this.f103308a;
    }

    /* renamed from: a */
    private String m110355a(String str) {
        String strDecrypt = m110361f() ? AesGcmKS.decrypt("analytics_keystore", str) : "";
        if (!TextUtils.isEmpty(strDecrypt)) {
            return strDecrypt;
        }
        C27460v.m110474c("hmsSdk", "deCrypt work key first");
        String strM110334a = C27441n.m110334a(str, m110360e());
        if (!TextUtils.isEmpty(strM110334a)) {
            if (m110361f()) {
                m110358c(m110356b(strM110334a));
                C27464x.m110498c();
            }
            return strM110334a;
        }
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        m110358c(m110356b(strGenerateSecureRandomStr));
        if (m110361f()) {
            C27464x.m110498c();
        }
        return strGenerateSecureRandomStr;
    }

    /* renamed from: c */
    private boolean m110358c(String str) {
        C27460v.m110474c("hmsSdk", "refresh sp aes key");
        if (TextUtils.isEmpty(str)) {
            C27460v.m110474c("hmsSdk", "refreshLocalKey(): encrypted key is empty");
            return false;
        }
        C27411d.m110163b(AbstractC27451q0.m110400i(), "Privacy_MY", "PrivacyData", str);
        C27411d.m110162b(AbstractC27451q0.m110400i(), "Privacy_MY", "flashKeyTime", System.currentTimeMillis());
        return true;
    }

    /* renamed from: d */
    public static C27445o0 m110359d() {
        if (f103307c == null) {
            m110362g();
        }
        return f103307c;
    }

    /* renamed from: e */
    private String m110360e() {
        if (TextUtils.isEmpty(this.f103309b)) {
            this.f103309b = new C27464x().m110500a();
        }
        return this.f103309b;
    }

    /* renamed from: f */
    private boolean m110361f() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: g */
    private static synchronized void m110362g() {
        if (f103307c == null) {
            f103307c = new C27445o0();
        }
    }

    /* renamed from: b */
    public void m110364b() {
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        if (m110358c(m110356b(strGenerateSecureRandomStr))) {
            this.f103308a = strGenerateSecureRandomStr;
        }
    }
}

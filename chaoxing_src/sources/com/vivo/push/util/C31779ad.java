package com.vivo.push.util;

import android.content.Context;
import com.landicorp.android.band.openmobileapi.util.ISO7816;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31779ad extends C31784c {

    /* renamed from: b */
    private static C31779ad f121628b;

    /* renamed from: b */
    public static synchronized C31779ad m128040b() {
        try {
            if (f121628b == null) {
                f121628b = new C31779ad();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f121628b;
    }

    /* renamed from: a */
    public final synchronized void m128042a(Context context) {
        if (this.f121649a == null) {
            this.f121649a = context;
            m128081a(context, "com.vivo.push_preferences");
        }
    }

    /* renamed from: c */
    public final byte[] m128043c() {
        byte[] bArrM128041b = m128041b(m128088b("com.vivo.push.secure_cache_iv", ""));
        return (bArrM128041b == null || bArrM128041b.length <= 0) ? new byte[]{ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, ISO7816.INS_VERIFY_20, ISO7816.INS_VERIFY_21, 37, ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, ISO7816.INS_VERIFY_20, ISO7816.INS_VERIFY_21, ISO7816.INS_VERIFY_21, ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 41, 35, ISO7816.INS_VERIFY_20, ISO7816.INS_VERIFY_20, ISO7816.INS_VERIFY_20} : bArrM128041b;
    }

    /* renamed from: d */
    public final byte[] m128044d() {
        byte[] bArrM128041b = m128041b(m128088b("com.vivo.push.secure_cache_key", ""));
        return (bArrM128041b == null || bArrM128041b.length <= 0) ? new byte[]{ISO7816.INS_VERIFY_21, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 35, ISO7816.INS_CHANGE_REF_DATA, 37, ISO7816.INS_DISABLE_VERIF_REQ, 39, 40, 41, ISO7816.INS_VERIFY_20, ISO7816.INS_DISABLE_VERIF_REQ, 37, ISO7816.INS_CHANGE_REF_DATA, 35, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, ISO7816.INS_VERIFY_21} : bArrM128041b;
    }

    /* renamed from: b */
    private static byte[] m128041b(String str) {
        int length;
        byte[] bArr = null;
        try {
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length > 0) {
                bArr = new byte[strArrSplit.length];
                length = strArrSplit.length;
            } else {
                length = 0;
            }
            for (int i11 = 0; i11 < length; i11++) {
                bArr[i11] = Byte.parseByte(strArrSplit[i11].trim());
            }
            return bArr;
        } catch (Exception e11) {
            C31802u.m128134a("SharePreferenceManager", "getCodeBytes error:" + e11.getMessage());
            return bArr;
        }
    }
}

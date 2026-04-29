package com.unicom.xiaowo.account.shield.p479e;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.unicom.xiaowo.account.shield.e.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31592k {
    /* renamed from: a */
    public static void m127606a(Context context, String str) {
        m127607a(context, "auth02", str);
    }

    /* renamed from: a */
    public static String m127605a(Context context) throws NoSuchAlgorithmException {
        String strM127608b = m127608b(context, "auth02");
        if (!TextUtils.isEmpty(strM127608b)) {
            return strM127608b;
        }
        String strM127593a = C31591j.m127593a(UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "") + System.currentTimeMillis());
        m127606a(context, strM127593a);
        return strM127593a;
    }

    /* renamed from: b */
    public static String m127608b(Context context, String str) {
        try {
            return context.getSharedPreferences("cu_auth", 0).getString(str, "");
        } catch (Exception unused) {
            m127607a(context, str, "");
            return "";
        }
    }

    /* renamed from: a */
    public static void m127607a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("cu_auth", 0).edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}

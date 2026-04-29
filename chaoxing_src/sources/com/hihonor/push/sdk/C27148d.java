package com.hihonor.push.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27148d {

    /* renamed from: a */
    public static volatile C27162h1 f102242a;

    /* renamed from: b */
    public static final C27148d f102243b = new C27148d();

    /* renamed from: a */
    public final void m109285a(Context context) {
        if (f102242a == null) {
            f102242a = new C27162h1(context, "push");
        }
    }

    /* renamed from: b */
    public synchronized String m109287b(Context context) {
        String str;
        try {
            m109285a(context);
            str = "";
            SharedPreferences sharedPreferences = f102242a.f102273a;
            if (sharedPreferences != null && sharedPreferences.contains("key_push_token")) {
                SharedPreferences sharedPreferences2 = f102242a.f102273a;
                if (sharedPreferences2 == null || !sharedPreferences2.contains("key_aes_gcm")) {
                    f102242a.m109294a("key_push_token");
                } else {
                    SharedPreferences sharedPreferences3 = f102242a.f102273a;
                    String string = sharedPreferences3 != null ? sharedPreferences3.getString("key_push_token", "") : "";
                    SharedPreferences sharedPreferences4 = f102242a.f102273a;
                    byte[] bArrDecode = Base64.decode(sharedPreferences4 != null ? sharedPreferences4.getString("key_aes_gcm", "") : "", 0);
                    String str2 = "";
                    if (!TextUtils.isEmpty(string) && bArrDecode != null && bArrDecode.length >= 16) {
                        try {
                            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, C37811a.f139583c);
                            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                            String strSubstring = string.substring(0, 24);
                            String strSubstring2 = string.substring(24);
                            if (!TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strSubstring2)) {
                                cipher.init(2, secretKeySpec, new GCMParameterSpec(128, C27141b.m109274a(strSubstring)));
                                str2 = new String(cipher.doFinal(C27141b.m109274a(strSubstring2)), StandardCharsets.UTF_8);
                            }
                        } catch (Exception e11) {
                            e11.getMessage();
                        }
                    }
                    if (TextUtils.isEmpty(str2)) {
                        f102242a.m109294a("key_aes_gcm");
                        f102242a.m109294a("key_push_token");
                    } else {
                        str = str2;
                    }
                }
            }
        } finally {
        }
        return str;
    }

    /* renamed from: a */
    public synchronized void m109286a(Context context, String str) {
        byte[] bArr;
        byte[] bArr2;
        try {
            m109285a(context);
            if (TextUtils.isEmpty(str)) {
                f102242a.m109294a("key_push_token");
            } else {
                String strM109270a = C27141b.m109270a(context, context.getPackageName());
                byte[] bArrM109274a = C27141b.m109274a("EA23F5B8C7577CDC744ABD1C6D7E143D5123F8F282BF4E7853C1EC86BD2EDD22");
                byte[] bArrM109274a2 = C27141b.m109274a(strM109270a);
                try {
                    bArr = new byte[32];
                    new SecureRandom().nextBytes(bArr);
                } catch (Exception unused) {
                    bArr = new byte[0];
                }
                String strEncodeToString = Base64.encodeToString(C27141b.m109276a(C27141b.m109275a(C27141b.m109276a(C27141b.m109275a(bArrM109274a, -4), bArrM109274a2), 6), bArr), 0);
                boolean zM109295a = f102242a.m109295a("key_aes_gcm", strEncodeToString);
                byte[] bArrDecode = Base64.decode(strEncodeToString, 0);
                String str2 = "";
                if (!TextUtils.isEmpty(str) && bArrDecode != null && bArrDecode.length >= 16) {
                    try {
                        try {
                            bArr2 = new byte[12];
                            new SecureRandom().nextBytes(bArr2);
                        } catch (Exception unused2) {
                            bArr2 = new byte[0];
                        }
                        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, C37811a.f139583c);
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr2));
                        byte[] bArrDoFinal = cipher.doFinal(bytes);
                        if (bArrDoFinal != null && bArrDoFinal.length != 0) {
                            str2 = C27141b.m109271a(bArr2) + C27141b.m109271a(bArrDoFinal);
                        }
                    } catch (GeneralSecurityException e11) {
                        e11.getMessage();
                    }
                }
                if (zM109295a && !TextUtils.isEmpty(str2)) {
                    f102242a.m109295a("key_push_token", str2);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}

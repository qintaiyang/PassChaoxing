package com.huawei.agconnect.config.impl;

import android.text.TextUtils;
import android.util.Log;
import com.huawei.agconnect.config.ConfigReader;
import com.huawei.agconnect.config.IDecrypt;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.SecretKey;

/* renamed from: com.huawei.agconnect.config.impl.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27208e implements IDecrypt {

    /* renamed from: a */
    private final ConfigReader f102417a;

    /* renamed from: b */
    private SecretKey f102418b;

    /* renamed from: c */
    private boolean f102419c = false;

    /* renamed from: a */
    private void m109334a() {
        try {
            this.f102418b = C27213j.m109342a(new C27207d(this.f102417a.getString("/code/code1", null), this.f102417a.getString("/code/code2", null), this.f102417a.getString("/code/code3", null), this.f102417a.getString("/code/code4", null), "PBKDF2WithHmacSHA1", 10000));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException unused) {
            Log.e("AGC_Mark", "Exception when reading the 'K&I' for 'Config'.");
            this.f102418b = null;
        }
        this.f102419c = true;
    }

    /* renamed from: a */
    public static boolean m109335a(String str) {
        return !TextUtils.isEmpty(str) && Pattern.matches("^\\[!([A-Fa-f0-9]*)]", str);
    }

    /* renamed from: b */
    private String m109336b(String str) {
        try {
            Matcher matcher = Pattern.compile("^\\[!([A-Fa-f0-9]*)]").matcher(str);
            return matcher.find() ? matcher.group(1) : "";
        } catch (IllegalStateException | IndexOutOfBoundsException unused) {
            Log.e("AGC_Mark", "getRawString exception");
            return "";
        }
    }

    @Override // com.huawei.agconnect.config.IDecrypt
    public String decrypt(String str, String str2) {
        String str3;
        if (!this.f102419c) {
            m109334a();
        }
        if (this.f102418b == null) {
            str3 = "mKey is null, return default value";
        } else {
            if (!m109335a(str)) {
                return str2;
            }
            try {
                return new String(C27213j.m109343a(this.f102418b, Hex.decodeHexString(m109336b(str))), "UTF-8");
            } catch (UnsupportedEncodingException | IllegalArgumentException | GeneralSecurityException unused) {
                str3 = "UnsupportedEncodingException||GeneralSecurityException||IllegalArgumentException";
            }
        }
        Log.e("AGC_Mark", str3);
        return str2;
    }

    public C27208e(ConfigReader configReader) {
        this.f102417a = configReader;
    }
}

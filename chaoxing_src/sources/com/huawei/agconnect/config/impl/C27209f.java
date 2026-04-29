package com.huawei.agconnect.config.impl;

import android.text.TextUtils;
import android.util.Log;
import com.huawei.agconnect.config.IDecrypt;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKey;

/* renamed from: com.huawei.agconnect.config.impl.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27209f implements IDecrypt {

    /* renamed from: a */
    private SecretKey f102420a;

    /* renamed from: b */
    private final C27207d f102421b;

    /* renamed from: c */
    private boolean f102422c = false;

    /* renamed from: a */
    private void m109337a() {
        try {
            this.f102420a = C27213j.m109342a(this.f102421b);
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException unused) {
            Log.e("AGC_LocalResource", "Exception when reading the 'K&I' for 'Config'.");
            this.f102420a = null;
        }
        this.f102422c = true;
    }

    @Override // com.huawei.agconnect.config.IDecrypt
    public String decrypt(String str, String str2) {
        if (!this.f102422c) {
            m109337a();
        }
        if (this.f102420a != null && !TextUtils.isEmpty(str)) {
            try {
                return new String(C27213j.m109343a(this.f102420a, Hex.decodeHexString(str)), "UTF-8");
            } catch (UnsupportedEncodingException | IllegalArgumentException | GeneralSecurityException e11) {
                Log.e("AGC_LocalResource", "decrypt exception:" + e11.getMessage());
            }
        }
        return str2;
    }

    public C27209f(C27207d c27207d) {
        this.f102421b = c27207d;
    }
}

package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.agconnect.config.AesDecrypt;
import java.io.UnsupportedEncodingException;

/* renamed from: com.huawei.agconnect.config.impl.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27214k {

    /* renamed from: a */
    private final AesDecrypt f102430a;

    /* renamed from: a */
    private String m109347a(Context context, String str) {
        String strM109350a = C27215l.m109350a(context, str, "agc_plugin_", "crypto");
        if (strM109350a == null) {
            return null;
        }
        try {
            return new String(Hex.decodeHexString(strM109350a), "utf-8");
        } catch (UnsupportedEncodingException | IllegalArgumentException e11) {
            Log.e("ReaderStrategy", "UnsupportedEncodingException" + e11.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public String m109348a(String str, String str2) {
        return this.f102430a.decrypt(str, str2);
    }

    public C27214k(Context context, String str) {
        AesDecrypt c27210g;
        if (!TextUtils.isEmpty(m109347a(context, str)) && Build.VERSION.SDK_INT >= 26) {
            c27210g = new C27211h(context, str);
        } else {
            c27210g = new C27210g(context, str);
        }
        this.f102430a = c27210g;
    }
}

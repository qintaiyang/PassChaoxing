package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.config.AesDecrypt;
import com.huawei.agconnect.config.IDecrypt;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.agconnect.config.impl.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27211h implements AesDecrypt {

    /* renamed from: a */
    private final Context f102426a;

    /* renamed from: b */
    private final String f102427b;

    /* renamed from: c */
    private IDecrypt f102428c;

    @Override // com.huawei.agconnect.config.AesDecrypt
    public String decrypt(String str, String str2) {
        if (this.f102428c == null) {
            this.f102428c = decryptComponent();
        }
        if (this.f102428c == null) {
            Log.w("AGC_FlexibleDecrypt", "decrypt Flexible Decrypt error, use old instead");
            this.f102428c = new C27210g(this.f102426a, this.f102427b).decryptComponent();
        }
        return this.f102428c.decrypt(C27215l.m109350a(this.f102426a, this.f102427b, "agc_plugin_", str), str2);
    }

    @Override // com.huawei.agconnect.config.AesDecrypt
    public IDecrypt decryptComponent() {
        String strM109350a = C27215l.m109350a(this.f102426a, this.f102427b, "agc_plugin_", "crypto_component");
        if (strM109350a == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(Hex.decodeHexString(strM109350a), "utf-8"));
            return new C27209f(new C27207d(jSONObject.getString("rx"), jSONObject.getString("ry"), jSONObject.getString("rz"), jSONObject.getString("salt"), jSONObject.getString("algorithm"), jSONObject.getInt("iterationCount")));
        } catch (UnsupportedEncodingException | IllegalArgumentException | JSONException e11) {
            Log.e("AGC_FlexibleDecrypt", "FlexibleDecrypt exception: " + e11.getMessage());
            return null;
        }
    }

    public C27211h(Context context, String str) {
        Log.d("AGC_FlexibleDecrypt", "init");
        this.f102426a = context;
        this.f102427b = str;
    }
}

package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.config.AesDecrypt;
import com.huawei.agconnect.config.IDecrypt;

/* renamed from: com.huawei.agconnect.config.impl.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27210g implements AesDecrypt {

    /* renamed from: a */
    private final Context f102423a;

    /* renamed from: b */
    private final String f102424b;

    /* renamed from: c */
    private IDecrypt f102425c;

    @Override // com.huawei.agconnect.config.AesDecrypt
    public String decrypt(String str, String str2) {
        if (this.f102425c == null) {
            this.f102425c = decryptComponent();
        }
        return this.f102425c.decrypt(C27215l.m109350a(this.f102423a, this.f102424b, "agc_", str), str2);
    }

    @Override // com.huawei.agconnect.config.AesDecrypt
    public IDecrypt decryptComponent() {
        return new C27209f(new C27207d(C27215l.m109350a(this.f102423a, this.f102424b, "agc_", "/AD91D45E3E72DB6989DDCB13287E75061FABCB933D886E6C6ABEF0939B577138"), C27215l.m109350a(this.f102423a, this.f102424b, "agc_", "/B314B3BF013DF5AC4134E880AF3D2B7C9FFBE8F0305EAC1C898145E2BCF1F21C"), C27215l.m109350a(this.f102423a, this.f102424b, "agc_", "/C767BD8FDF53E53D059BE95B09E2A71056F5F180AECC62836B287ACA5793421B"), C27215l.m109350a(this.f102423a, this.f102424b, "agc_", "/DCB3E6D4C2CF80F30D89CDBC412C964DA8381BB84668769391FBCC3E329AD0FD"), "PBKDF2WithHmacSHA1", 5000));
    }

    public C27210g(Context context, String str) {
        Log.d("AGC_FixedDecrypt", "init");
        this.f102423a = context;
        this.f102424b = str;
    }
}

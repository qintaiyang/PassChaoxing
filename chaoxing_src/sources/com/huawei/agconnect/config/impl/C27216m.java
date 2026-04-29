package com.huawei.agconnect.config.impl;

import android.content.Context;
import com.huawei.agconnect.config.ConfigReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.huawei.agconnect.config.impl.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class C27216m implements ConfigReader {

    /* renamed from: a */
    private final Map<String, String> f102431a = new ConcurrentHashMap();

    /* renamed from: b */
    private final C27214k f102432b;

    @Override // com.huawei.agconnect.config.ConfigReader
    public String getString(String str, String str2) {
        String str3 = this.f102431a.get(str);
        if (str3 != null) {
            return str3;
        }
        String strM109348a = this.f102432b.m109348a(str, str2);
        if (strM109348a == null) {
            return str2;
        }
        this.f102431a.put(str, strM109348a);
        return strM109348a;
    }

    public String toString() {
        return "SecurityResourcesReader{mKey=, encrypt=true}";
    }

    public C27216m(Context context, String str) {
        this.f102432b = new C27214k(context, str);
    }
}

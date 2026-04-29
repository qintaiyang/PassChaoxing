package com.baidu.platform.util;

import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5319a implements ParamBuilder<C5319a> {

    /* renamed from: a */
    protected Map<String, String> f15357a;

    /* renamed from: a */
    public C5319a m16776a(String str, String str2) {
        if (this.f15357a == null) {
            this.f15357a = new LinkedHashMap();
        }
        this.f15357a.put(str, str2);
        return this;
    }

    /* renamed from: a */
    public String m16777a() {
        Map<String, String> map = this.f15357a;
        if (map == null || map.isEmpty()) {
            return null;
        }
        String str = new String();
        int i11 = 0;
        for (String str2 : this.f15357a.keySet()) {
            String strEncodeUrlParamsValue = AppMD5.encodeUrlParamsValue(this.f15357a.get(str2));
            str = i11 == 0 ? str + str2 + "=" + strEncodeUrlParamsValue : str + "&" + str2 + "=" + strEncodeUrlParamsValue;
            i11++;
        }
        return str;
    }
}

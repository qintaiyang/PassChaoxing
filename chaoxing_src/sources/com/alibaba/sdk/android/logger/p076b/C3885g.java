package com.alibaba.sdk.android.logger.p076b;

import com.baidu.platform.comapi.map.MapController;

/* renamed from: com.alibaba.sdk.android.logger.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3885g {

    /* renamed from: a */
    private String f7720a;

    /* renamed from: a */
    public String m8471a(Object obj) {
        String simpleName;
        if (obj == null) {
            simpleName = "";
        } else if (obj instanceof Class) {
            simpleName = ((Class) obj).getSimpleName();
        } else if (obj instanceof String) {
            simpleName = (String) obj;
        } else {
            simpleName = obj.getClass().getSimpleName() + "@" + obj.hashCode();
        }
        return this.f7720a + "_" + simpleName;
    }

    public C3885g(String str) {
        this.f7720a = str;
        if (str == null) {
            this.f7720a = MapController.DEFAULT_LAYER_TAG;
        }
    }
}

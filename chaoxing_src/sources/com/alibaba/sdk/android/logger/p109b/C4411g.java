package com.alibaba.sdk.android.logger.p109b;

/* renamed from: com.alibaba.sdk.android.logger.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4411g {

    /* renamed from: a */
    private String f9447a;

    /* renamed from: a */
    public String m11753a(Object obj) {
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
        return this.f9447a + "_" + simpleName;
    }

    public C4411g(String str) {
        this.f9447a = str;
        if (str == null) {
            this.f9447a = "default";
        }
    }
}

package com.vivo.push.model;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.model.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31716a {

    /* renamed from: a */
    private String f121501a;

    /* renamed from: b */
    private String f121502b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C31716a.class != obj.getClass()) {
            return false;
        }
        C31716a c31716a = (C31716a) obj;
        String str = this.f121501a;
        if (str == null) {
            if (c31716a.f121501a != null) {
                return false;
            }
        } else if (!str.equals(c31716a.f121501a)) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public final String m127899a() {
        return this.f121501a;
    }

    /* renamed from: b */
    public final String m127900b() {
        return this.f121502b;
    }

    public final int hashCode() {
        String str = this.f121501a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public final String toString() {
        return "ConfigItem{mKey='" + this.f121501a + "', mValue='" + this.f121502b + "'}";
    }

    public C31716a(String str, String str2) {
        this.f121501a = str;
        this.f121502b = str2;
    }
}

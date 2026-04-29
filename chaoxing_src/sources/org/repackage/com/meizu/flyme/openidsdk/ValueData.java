package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class ValueData {

    /* renamed from: a */
    public String f141374a;

    /* renamed from: b */
    public int f141375b;

    /* renamed from: c */
    public long f141376c = System.currentTimeMillis() + 86400000;

    public String toString() {
        return "ValueData{value='" + this.f141374a + "', code=" + this.f141375b + ", expired=" + this.f141376c + '}';
    }

    public ValueData(String str, int i11) {
        this.f141374a = str;
        this.f141375b = i11;
    }
}

package com.meizu.flyme.openidsdk;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ValueData {
    public int code;
    public long expired = System.currentTimeMillis() + 86400000;
    public String value;

    public native String toString();

    public ValueData(String str, int i11) {
        this.value = str;
        this.code = i11;
    }
}

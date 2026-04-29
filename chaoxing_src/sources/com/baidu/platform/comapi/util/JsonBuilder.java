package com.baidu.platform.comapi.util;

import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JsonBuilder {

    /* renamed from: a */
    private StringBuilder f15221a = new StringBuilder();

    /* renamed from: b */
    private boolean f15222b = false;

    /* renamed from: b */
    private void m16538b() {
        this.f15222b = true;
    }

    /* renamed from: c */
    private void m16539c() {
        this.f15222b = false;
    }

    public JsonBuilder value(boolean z11) {
        m16537a();
        this.f15221a.append(z11);
        m16538b();
        return this;
    }

    /* renamed from: a */
    private void m16537a() {
        if (this.f15222b) {
            this.f15221a.append(",");
        }
    }

    public JsonBuilder endArrayValue() {
        this.f15221a.append("]");
        m16538b();
        return this;
    }

    public JsonBuilder endObject() {
        this.f15221a.append(C37850f.f139769d);
        m16538b();
        return this;
    }

    public String getJson() {
        return this.f15221a.toString();
    }

    public JsonBuilder putObjectValue(String str, String str2) {
        if (str2 != null) {
            key(str).objectValue(str2);
        }
        return this;
    }

    public JsonBuilder putStringValue(String str, String str2) {
        if (str2 != null) {
            key(str).value(str2);
        }
        return this;
    }

    public void reset() {
        this.f15221a.setLength(0);
        this.f15222b = false;
    }

    public JsonBuilder arrayValue() {
        m16537a();
        this.f15221a.append("[");
        m16539c();
        return this;
    }

    public JsonBuilder key(String str) {
        m16537a();
        this.f15221a.append(JSONObject.quote(str));
        this.f15221a.append(Constants.COLON_SEPARATOR);
        m16539c();
        return this;
    }

    public JsonBuilder object() {
        m16537a();
        this.f15221a.append("{");
        m16539c();
        return this;
    }

    public JsonBuilder objectValue(String str) {
        m16537a();
        this.f15221a.append(str);
        m16538b();
        return this;
    }

    public String toString() {
        return getJson();
    }

    public JsonBuilder valueDirect(String str) {
        m16537a();
        this.f15221a.append(str);
        m16538b();
        return this;
    }

    public JsonBuilder value(int i11) {
        m16537a();
        this.f15221a.append(i11);
        m16538b();
        return this;
    }

    public JsonBuilder value(long j11) {
        m16537a();
        this.f15221a.append(j11);
        m16538b();
        return this;
    }

    public JsonBuilder value(double d11) {
        m16537a();
        this.f15221a.append(String.format("%f", Double.valueOf(d11)));
        m16538b();
        return this;
    }

    public JsonBuilder value(String str) {
        m16537a();
        this.f15221a.append(JSONObject.quote(str));
        m16538b();
        return this;
    }

    public JsonBuilder value(Object obj) {
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (obj instanceof Byte) {
                return value((int) number.byteValue());
            }
            if (obj instanceof Short) {
                return value((int) number.shortValue());
            }
            if (obj instanceof Integer) {
                return value(number.intValue());
            }
            if (obj instanceof Long) {
                return value(number.longValue());
            }
            if (obj instanceof Float) {
                return value(number.floatValue());
            }
            if (obj instanceof Double) {
                return value(number.doubleValue());
            }
        }
        return value(obj.toString());
    }
}

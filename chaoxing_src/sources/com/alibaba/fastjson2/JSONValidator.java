package com.alibaba.fastjson2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JSONValidator {

    /* renamed from: a */
    public JSONReader f7689a;

    /* renamed from: b */
    public Boolean f7690b;

    /* renamed from: c */
    public Type f7691c;

    /* renamed from: d */
    public char f7692d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        Object,
        Array,
        Value
    }

    /* renamed from: a */
    public static JSONValidator m10201a(JSONReader jSONReader) {
        return new JSONValidator(jSONReader);
    }

    /* renamed from: b */
    public static JSONValidator m10202b(String str) {
        return new JSONValidator(JSONReader.m9991A1(str));
    }

    /* renamed from: c */
    public static JSONValidator m10203c(byte[] bArr) {
        return new JSONValidator(JSONReader.m9995E1(bArr));
    }

    /* renamed from: d */
    public Type m10204d() {
        if (this.f7691c == null) {
            m10205e();
        }
        return this.f7691c;
    }

    /* renamed from: e */
    public boolean m10205e() {
        Boolean bool = this.f7690b;
        try {
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                this.f7692d = this.f7689a.m10126m0();
                this.f7689a.mo10137o3();
                this.f7689a.close();
                char c11 = this.f7692d;
                if (c11 == '{') {
                    this.f7691c = Type.Object;
                } else if (c11 == '[') {
                    this.f7691c = Type.Array;
                } else {
                    this.f7691c = Type.Value;
                }
                boolean zM10055O0 = this.f7689a.m10055O0();
                this.f7690b = Boolean.valueOf(zM10055O0);
                return zM10055O0;
            } catch (JSONException unused) {
                this.f7690b = Boolean.FALSE;
                this.f7689a.close();
                return false;
            }
        } catch (Throwable th2) {
            this.f7689a.close();
            throw th2;
        }
    }

    public JSONValidator(JSONReader jSONReader) {
        this.f7689a = jSONReader;
    }
}

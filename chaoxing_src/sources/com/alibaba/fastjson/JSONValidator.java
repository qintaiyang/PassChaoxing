package com.alibaba.fastjson;

import com.alibaba.fastjson2.JSONReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JSONValidator {

    /* renamed from: a */
    public JSONReader f7412a;

    /* renamed from: b */
    public Boolean f7413b;

    /* renamed from: c */
    public Type f7414c;

    /* renamed from: d */
    public char f7415d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        Object,
        Array,
        Value
    }

    /* renamed from: a */
    public static JSONValidator m9740a(String str) {
        return new JSONValidator(JSONReader.m9991A1(str));
    }

    /* renamed from: b */
    public static JSONValidator m9741b(byte[] bArr) {
        return new JSONValidator(JSONReader.m9995E1(bArr));
    }

    /* renamed from: c */
    public Type m9742c() {
        if (this.f7414c == null) {
            m9743d();
        }
        return this.f7414c;
    }

    /* renamed from: d */
    public boolean m9743d() {
        Boolean bool = this.f7413b;
        try {
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                this.f7415d = this.f7412a.m10126m0();
                this.f7412a.mo10137o3();
                this.f7412a.close();
                char c11 = this.f7415d;
                if (c11 == '{') {
                    this.f7414c = Type.Object;
                } else if (c11 == '[') {
                    this.f7414c = Type.Array;
                } else {
                    this.f7414c = Type.Value;
                }
                boolean zM10055O0 = this.f7412a.m10055O0();
                this.f7413b = Boolean.valueOf(zM10055O0);
                return zM10055O0;
            } catch (com.alibaba.fastjson2.JSONException unused) {
                this.f7413b = Boolean.FALSE;
                this.f7412a.close();
                return false;
            }
        } catch (Throwable th2) {
            this.f7412a.close();
            throw th2;
        }
    }

    public JSONValidator(JSONReader jSONReader) {
        this.f7412a = jSONReader;
    }
}

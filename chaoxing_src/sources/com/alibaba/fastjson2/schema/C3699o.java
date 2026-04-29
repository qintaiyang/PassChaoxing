package com.alibaba.fastjson2.schema;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.Objects;
import java.util.regex.Pattern;
import p243j1.C6053c;
import p243j1.C6054d;
import p243j1.C6057g;
import p243j1.C6058h;
import p243j1.C6060j;
import p243j1.C6062l;
import p243j1.C6063m;
import p243j1.C6064n;
import p243j1.C6065o;
import p243j1.InterfaceC6059i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3699o extends JSONSchema {

    /* renamed from: o */
    public final int f7053o;

    /* renamed from: p */
    public final int f7054p;

    /* renamed from: q */
    public final String f7055q;

    /* renamed from: r */
    public final String f7056r;

    /* renamed from: s */
    public final Pattern f7057s;

    /* renamed from: t */
    public final boolean f7058t;

    /* renamed from: u */
    public final C3687c f7059u;

    /* renamed from: v */
    public final C3698n f7060v;

    /* renamed from: w */
    public final InterfaceC6059i f7061w;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3699o.class == obj.getClass()) {
            C3699o c3699o = (C3699o) obj;
            if (this.f7053o == c3699o.f7053o && this.f7054p == c3699o.f7054p && this.f7058t == c3699o.f7058t && Objects.equals(this.f7055q, c3699o.f7055q) && Objects.equals(this.f7056r, c3699o.f7056r) && Objects.equals(this.f7057s, c3699o.f7057s) && Objects.equals(this.f7061w, c3699o.f7061w)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C6065o mo7729I(Object obj) {
        if (obj == null) {
            return this.f7058t ? JSONSchema.f6977n : JSONSchema.f6968e;
        }
        if (!(obj instanceof String)) {
            return !this.f7058t ? JSONSchema.f6968e : new C6065o(false, "expect type %s, but %s", JSONSchema.Type.String, obj.getClass());
        }
        String str = (String) obj;
        if (this.f7054p >= 0 || this.f7053o >= 0) {
            int iCodePointCount = str.codePointCount(0, str.length());
            int i9 = this.f7054p;
            if (i9 >= 0 && iCodePointCount < i9) {
                return new C6065o(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i9), Integer.valueOf(str.length()));
            }
            int i10 = this.f7053o;
            if (i10 >= 0 && iCodePointCount > i10) {
                return new C6065o(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i10), Integer.valueOf(str.length()));
            }
        }
        Pattern pattern = this.f7057s;
        if (pattern != null && !pattern.matcher(str).find()) {
            return new C6065o(false, "pattern not match, expect %s, but %s", this.f7056r, str);
        }
        InterfaceC6059i interfaceC6059i = this.f7061w;
        if (interfaceC6059i != null && !interfaceC6059i.mo20374a(str)) {
            return new C6065o(false, "format not match, expect %s, but %s", this.f7055q, str);
        }
        C3687c c3687c = this.f7059u;
        if (c3687c != null) {
            C6065o c6065oMo7729I = c3687c.mo7729I(str);
            if (!c6065oMo7729I.m20397b()) {
                return c6065oMo7729I;
            }
        }
        C3698n c3698n = this.f7060v;
        if (c3698n != null) {
            C6065o c6065oMo7729I2 = c3698n.mo7729I(str);
            if (!c6065oMo7729I2.m20397b()) {
                return c6065oMo7729I2;
            }
        }
        return JSONSchema.f6968e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f7053o), Integer.valueOf(this.f7054p), this.f7055q, this.f7056r, this.f7057s, Boolean.valueOf(this.f7058t), this.f7061w);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.String;
    }

    public C3699o(JSONObject jSONObject) {
        Pattern patternCompile;
        super(jSONObject);
        this.f7058t = TypedValues.Custom.S_STRING.equalsIgnoreCase(jSONObject.getString("type"));
        this.f7054p = jSONObject.getIntValue("minLength", -1);
        this.f7053o = jSONObject.getIntValue("maxLength", -1);
        String string = jSONObject.getString("pattern");
        this.f7056r = string;
        if (string == null) {
            patternCompile = null;
        } else {
            patternCompile = Pattern.compile(string);
        }
        this.f7057s = patternCompile;
        String string2 = jSONObject.getString("format");
        this.f7055q = string2;
        Object obj = jSONObject.get("anyOf");
        if (obj instanceof JSONArray) {
            this.f7059u = JSONSchema.m7716b((JSONArray) obj, String.class);
        } else {
            this.f7059u = null;
        }
        Object obj2 = jSONObject.get("oneOf");
        if (obj2 instanceof JSONArray) {
            this.f7060v = JSONSchema.m7722z((JSONArray) obj2, String.class);
        } else {
            this.f7060v = null;
        }
        if (string2 == null) {
            this.f7061w = null;
        }
        string2.getClass();
        switch (string2) {
            case "duration":
                this.f7061w = C6057g.f18788a;
                break;
            case "date-time":
                this.f7061w = C6053c.f18782a;
                break;
            case "uri":
                this.f7061w = C6063m.f18797a;
                break;
            case "date":
                this.f7061w = C6054d.f18783a;
                break;
            case "ipv4":
                this.f7061w = C6060j.f18794c;
                break;
            case "ipv6":
                this.f7061w = C6060j.f18793b;
                break;
            case "time":
                this.f7061w = C6062l.f18796a;
                break;
            case "uuid":
                this.f7061w = C6064n.f18798a;
                break;
            case "email":
                this.f7061w = C6058h.f18792d;
                break;
            default:
                this.f7061w = null;
                break;
        }
    }
}

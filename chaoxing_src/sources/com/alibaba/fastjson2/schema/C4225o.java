package com.alibaba.fastjson2.schema;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.Objects;
import java.util.regex.Pattern;
import p670j1.C35013c;
import p670j1.C35014d;
import p670j1.C35017g;
import p670j1.C35018h;
import p670j1.C35020j;
import p670j1.C35022l;
import p670j1.C35023m;
import p670j1.C35024n;
import p670j1.C35025o;
import p670j1.InterfaceC35019i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4225o extends JSONSchema {

    /* renamed from: o */
    public final int f8780o;

    /* renamed from: p */
    public final int f8781p;

    /* renamed from: q */
    public final String f8782q;

    /* renamed from: r */
    public final String f8783r;

    /* renamed from: s */
    public final Pattern f8784s;

    /* renamed from: t */
    public final boolean f8785t;

    /* renamed from: u */
    public final C4213c f8786u;

    /* renamed from: v */
    public final C4224n f8787v;

    /* renamed from: w */
    public final InterfaceC35019i f8788w;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4225o.class == obj.getClass()) {
            C4225o c4225o = (C4225o) obj;
            if (this.f8780o == c4225o.f8780o && this.f8781p == c4225o.f8781p && this.f8785t == c4225o.f8785t && Objects.equals(this.f8782q, c4225o.f8782q) && Objects.equals(this.f8783r, c4225o.f8783r) && Objects.equals(this.f8784s, c4225o.f8784s) && Objects.equals(this.f8788w, c4225o.f8788w)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C35025o mo11011I(Object obj) {
        if (obj == null) {
            return this.f8785t ? JSONSchema.f8704n : JSONSchema.f8695e;
        }
        if (!(obj instanceof String)) {
            return !this.f8785t ? JSONSchema.f8695e : new C35025o(false, "expect type %s, but %s", JSONSchema.Type.String, obj.getClass());
        }
        String str = (String) obj;
        if (this.f8781p >= 0 || this.f8780o >= 0) {
            int iCodePointCount = str.codePointCount(0, str.length());
            int i11 = this.f8781p;
            if (i11 >= 0 && iCodePointCount < i11) {
                return new C35025o(false, "minLength not match, expect >= %s, but %s", Integer.valueOf(i11), Integer.valueOf(str.length()));
            }
            int i12 = this.f8780o;
            if (i12 >= 0 && iCodePointCount > i12) {
                return new C35025o(false, "maxLength not match, expect <= %s, but %s", Integer.valueOf(i12), Integer.valueOf(str.length()));
            }
        }
        Pattern pattern = this.f8784s;
        if (pattern != null && !pattern.matcher(str).find()) {
            return new C35025o(false, "pattern not match, expect %s, but %s", this.f8783r, str);
        }
        InterfaceC35019i interfaceC35019i = this.f8788w;
        if (interfaceC35019i != null && !interfaceC35019i.mo139025a(str)) {
            return new C35025o(false, "format not match, expect %s, but %s", this.f8782q, str);
        }
        C4213c c4213c = this.f8786u;
        if (c4213c != null) {
            C35025o c35025oMo11011I = c4213c.mo11011I(str);
            if (!c35025oMo11011I.m139048b()) {
                return c35025oMo11011I;
            }
        }
        C4224n c4224n = this.f8787v;
        if (c4224n != null) {
            C35025o c35025oMo11011I2 = c4224n.mo11011I(str);
            if (!c35025oMo11011I2.m139048b()) {
                return c35025oMo11011I2;
            }
        }
        return JSONSchema.f8695e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f8780o), Integer.valueOf(this.f8781p), this.f8782q, this.f8783r, this.f8784s, Boolean.valueOf(this.f8785t), this.f8788w);
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.String;
    }

    public C4225o(JSONObject jSONObject) {
        Pattern patternCompile;
        super(jSONObject);
        this.f8785t = TypedValues.Custom.S_STRING.equalsIgnoreCase(jSONObject.getString("type"));
        this.f8781p = jSONObject.getIntValue("minLength", -1);
        this.f8780o = jSONObject.getIntValue("maxLength", -1);
        String string = jSONObject.getString("pattern");
        this.f8783r = string;
        if (string == null) {
            patternCompile = null;
        } else {
            patternCompile = Pattern.compile(string);
        }
        this.f8784s = patternCompile;
        String string2 = jSONObject.getString("format");
        this.f8782q = string2;
        Object obj = jSONObject.get("anyOf");
        if (obj instanceof JSONArray) {
            this.f8786u = JSONSchema.m10998b((JSONArray) obj, String.class);
        } else {
            this.f8786u = null;
        }
        Object obj2 = jSONObject.get("oneOf");
        if (obj2 instanceof JSONArray) {
            this.f8787v = JSONSchema.m11004z((JSONArray) obj2, String.class);
        } else {
            this.f8787v = null;
        }
        if (string2 == null) {
            this.f8788w = null;
        }
        string2.getClass();
        switch (string2) {
            case "duration":
                this.f8788w = C35017g.f132478a;
                break;
            case "date-time":
                this.f8788w = C35013c.f132472a;
                break;
            case "uri":
                this.f8788w = C35023m.f132487a;
                break;
            case "date":
                this.f8788w = C35014d.f132473a;
                break;
            case "ipv4":
                this.f8788w = C35020j.f132484c;
                break;
            case "ipv6":
                this.f8788w = C35020j.f132483b;
                break;
            case "time":
                this.f8788w = C35022l.f132486a;
                break;
            case "uuid":
                this.f8788w = C35024n.f132488a;
                break;
            case "email":
                this.f8788w = C35018h.f132482d;
                break;
            default:
                this.f8788w = null;
                break;
        }
    }
}

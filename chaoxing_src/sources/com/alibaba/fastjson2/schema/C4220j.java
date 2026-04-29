package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.reader.AbstractC3955d5;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4220j extends JSONSchema {

    /* renamed from: o */
    public final JSONSchema f8742o;

    /* renamed from: p */
    public final JSONSchema.Type[] f8743p;

    /* renamed from: q */
    public final Boolean f8744q;

    public C4220j(JSONSchema jSONSchema, JSONSchema.Type[] typeArr, Boolean bool) {
        super(null, null);
        this.f8742o = jSONSchema;
        this.f8743p = typeArr;
        this.f8744q = bool;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.schema.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f8745a;

        static {
            int[] iArr = new int[JSONSchema.Type.values().length];
            f8745a = iArr;
            try {
                iArr[JSONSchema.Type.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8745a[JSONSchema.Type.Integer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8745a[JSONSchema.Type.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8745a[JSONSchema.Type.Null.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8745a[JSONSchema.Type.Array.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8745a[JSONSchema.Type.Object.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8745a[JSONSchema.Type.Boolean.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8745a[JSONSchema.Type.Any.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
    
        return com.alibaba.fastjson2.schema.JSONSchema.f8699i;
     */
    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C35025o mo11011I(Object obj) {
        JSONSchema jSONSchema = this.f8742o;
        if (jSONSchema != null && jSONSchema.mo11011I(obj).m139048b()) {
            return JSONSchema.f8699i;
        }
        if (this.f8743p != null) {
            int i11 = 0;
            while (true) {
                JSONSchema.Type[] typeArr = this.f8743p;
                if (i11 < typeArr.length) {
                    switch (a.f8745a[typeArr[i11].ordinal()]) {
                        case 1:
                            if (!(obj instanceof String)) {
                                break;
                            } else {
                                return JSONSchema.f8699i;
                            }
                        case 2:
                            if (!(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof BigInteger) && !(obj instanceof AtomicInteger) && !(obj instanceof AtomicLong)) {
                                break;
                            } else {
                                break;
                            }
                            break;
                        case 3:
                            if (!(obj instanceof Number)) {
                                break;
                            } else {
                                return JSONSchema.f8699i;
                            }
                        case 4:
                            if (obj != null) {
                                break;
                            } else {
                                return JSONSchema.f8699i;
                            }
                        case 5:
                            if (!(obj instanceof Object[]) && !(obj instanceof Collection) && (obj == null || !obj.getClass().isArray())) {
                                break;
                            } else {
                                break;
                            }
                            break;
                        case 6:
                            if (obj instanceof Map) {
                                return JSONSchema.f8699i;
                            }
                            if (obj != null && (JSONSchema.f8694d.m10186l(obj.getClass()) instanceof AbstractC3955d5)) {
                                return JSONSchema.f8699i;
                            }
                            break;
                        case 7:
                            if (!(obj instanceof Boolean)) {
                                break;
                            } else {
                                return JSONSchema.f8699i;
                            }
                        case 8:
                            return JSONSchema.f8699i;
                    }
                    i11++;
                }
            }
            return JSONSchema.f8699i;
        }
        Boolean bool = this.f8744q;
        return bool != null ? bool.booleanValue() ? JSONSchema.f8699i : JSONSchema.f8695e : JSONSchema.f8695e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.AllOf;
    }
}

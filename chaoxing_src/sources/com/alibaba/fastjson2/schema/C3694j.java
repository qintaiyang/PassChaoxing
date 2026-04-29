package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.reader.AbstractC3429d5;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p243j1.C6065o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3694j extends JSONSchema {

    /* renamed from: o */
    public final JSONSchema f7015o;

    /* renamed from: p */
    public final JSONSchema.Type[] f7016p;

    /* renamed from: q */
    public final Boolean f7017q;

    public C3694j(JSONSchema jSONSchema, JSONSchema.Type[] typeArr, Boolean bool) {
        super(null, null);
        this.f7015o = jSONSchema;
        this.f7016p = typeArr;
        this.f7017q = bool;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.schema.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7018a;

        static {
            int[] iArr = new int[JSONSchema.Type.values().length];
            f7018a = iArr;
            try {
                iArr[JSONSchema.Type.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7018a[JSONSchema.Type.Integer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7018a[JSONSchema.Type.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7018a[JSONSchema.Type.Null.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7018a[JSONSchema.Type.Array.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7018a[JSONSchema.Type.Object.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7018a[JSONSchema.Type.Boolean.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7018a[JSONSchema.Type.Any.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
    
        return com.alibaba.fastjson2.schema.JSONSchema.f6972i;
     */
    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6065o mo7729I(Object obj) {
        JSONSchema jSONSchema = this.f7015o;
        if (jSONSchema != null && jSONSchema.mo7729I(obj).m20397b()) {
            return JSONSchema.f6972i;
        }
        if (this.f7016p != null) {
            int i9 = 0;
            while (true) {
                JSONSchema.Type[] typeArr = this.f7016p;
                if (i9 < typeArr.length) {
                    switch (a.f7018a[typeArr[i9].ordinal()]) {
                        case 1:
                            if (!(obj instanceof String)) {
                                break;
                            } else {
                                return JSONSchema.f6972i;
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
                                return JSONSchema.f6972i;
                            }
                        case 4:
                            if (obj != null) {
                                break;
                            } else {
                                return JSONSchema.f6972i;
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
                                return JSONSchema.f6972i;
                            }
                            if (obj != null && (JSONSchema.f6967d.m6904l(obj.getClass()) instanceof AbstractC3429d5)) {
                                return JSONSchema.f6972i;
                            }
                            break;
                        case 7:
                            if (!(obj instanceof Boolean)) {
                                break;
                            } else {
                                return JSONSchema.f6972i;
                            }
                        case 8:
                            return JSONSchema.f6972i;
                    }
                    i9++;
                }
            }
            return JSONSchema.f6972i;
        }
        Boolean bool = this.f7017q;
        return bool != null ? bool.booleanValue() ? JSONSchema.f6972i : JSONSchema.f6968e : JSONSchema.f6968e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.AllOf;
    }
}

package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.LinkedHashSet;
import java.util.Set;
import p670j1.C35011a;
import p670j1.C35025o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4218h extends JSONSchema {

    /* renamed from: p */
    public static final BigInteger f8731p = BigInteger.valueOf(Long.MIN_VALUE);

    /* renamed from: q */
    public static final BigInteger f8732q = BigInteger.valueOf(Long.MAX_VALUE);

    /* renamed from: r */
    public static final BigInteger f8733r = BigInteger.valueOf(-2147483648L);

    /* renamed from: s */
    public static final BigInteger f8734s = BigInteger.valueOf(2147483647L);

    /* renamed from: o */
    public Set<Object> f8735o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.math.BigDecimal] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.math.BigInteger] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Integer] */
    public C4218h(Object... objArr) {
        super(null, null);
        this.f8735o = new LinkedHashSet(objArr.length);
        for (?? M139024a : objArr) {
            if (M139024a instanceof BigDecimal) {
                M139024a = C35011a.m139024a((BigDecimal) M139024a);
                if (M139024a.scale() == 0) {
                    M139024a = M139024a.toBigInteger();
                    if (M139024a.compareTo(f8733r) >= 0 && M139024a.compareTo(f8734s) <= 0) {
                        M139024a = Integer.valueOf(M139024a.intValue());
                    } else if (M139024a.compareTo(f8731p) >= 0 && M139024a.compareTo(f8732q) <= 0) {
                        M139024a = Long.valueOf(M139024a.longValue());
                    }
                }
            }
            this.f8735o.add(M139024a);
        }
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C35025o mo11011I(Object obj) {
        if (obj instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) obj;
            BigDecimal bigDecimalM139024a = C35011a.m139024a(bigDecimal);
            long jLongValue = bigDecimal.longValue();
            obj = bigDecimal.compareTo(BigDecimal.valueOf(jLongValue)) == 0 ? Long.valueOf(jLongValue) : bigDecimal.scale() == 0 ? bigDecimal.unscaledValue() : bigDecimalM139024a;
        } else if (obj instanceof BigInteger) {
            BigInteger bigInteger = (BigInteger) obj;
            if (bigInteger.compareTo(f8731p) >= 0 && bigInteger.compareTo(f8732q) <= 0) {
                obj = Long.valueOf(bigInteger.longValue());
            }
        }
        if (obj instanceof Long) {
            long jLongValue2 = ((Long) obj).longValue();
            if (jLongValue2 >= -2147483648L && jLongValue2 <= 2147483647L) {
                obj = Integer.valueOf((int) jLongValue2);
            }
        }
        return !this.f8735o.contains(obj) ? obj == null ? JSONSchema.f8696f : new C35025o(false, "expect type %s, but %s", JSONSchema.Type.Enum, obj.getClass()) : JSONSchema.f8695e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo11021m() {
        return JSONSchema.Type.Enum;
    }
}

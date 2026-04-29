package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.LinkedHashSet;
import java.util.Set;
import p243j1.C6051a;
import p243j1.C6065o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.schema.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3692h extends JSONSchema {

    /* renamed from: p */
    public static final BigInteger f7004p = BigInteger.valueOf(Long.MIN_VALUE);

    /* renamed from: q */
    public static final BigInteger f7005q = BigInteger.valueOf(Long.MAX_VALUE);

    /* renamed from: r */
    public static final BigInteger f7006r = BigInteger.valueOf(-2147483648L);

    /* renamed from: s */
    public static final BigInteger f7007s = BigInteger.valueOf(2147483647L);

    /* renamed from: o */
    public Set<Object> f7008o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.math.BigDecimal] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.math.BigInteger] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Integer] */
    public C3692h(Object... objArr) {
        super(null, null);
        this.f7008o = new LinkedHashSet(objArr.length);
        for (?? M20373a : objArr) {
            if (M20373a instanceof BigDecimal) {
                M20373a = C6051a.m20373a((BigDecimal) M20373a);
                if (M20373a.scale() == 0) {
                    M20373a = M20373a.toBigInteger();
                    if (M20373a.compareTo(f7006r) >= 0 && M20373a.compareTo(f7007s) <= 0) {
                        M20373a = Integer.valueOf(M20373a.intValue());
                    } else if (M20373a.compareTo(f7004p) >= 0 && M20373a.compareTo(f7005q) <= 0) {
                        M20373a = Long.valueOf(M20373a.longValue());
                    }
                }
            }
            this.f7008o.add(M20373a);
        }
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: I */
    public C6065o mo7729I(Object obj) {
        if (obj instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) obj;
            BigDecimal bigDecimalM20373a = C6051a.m20373a(bigDecimal);
            long jLongValue = bigDecimal.longValue();
            obj = bigDecimal.compareTo(BigDecimal.valueOf(jLongValue)) == 0 ? Long.valueOf(jLongValue) : bigDecimal.scale() == 0 ? bigDecimal.unscaledValue() : bigDecimalM20373a;
        } else if (obj instanceof BigInteger) {
            BigInteger bigInteger = (BigInteger) obj;
            if (bigInteger.compareTo(f7004p) >= 0 && bigInteger.compareTo(f7005q) <= 0) {
                obj = Long.valueOf(bigInteger.longValue());
            }
        }
        if (obj instanceof Long) {
            long jLongValue2 = ((Long) obj).longValue();
            if (jLongValue2 >= -2147483648L && jLongValue2 <= 2147483647L) {
                obj = Integer.valueOf((int) jLongValue2);
            }
        }
        return !this.f7008o.contains(obj) ? obj == null ? JSONSchema.f6969f : new C6065o(false, "expect type %s, but %s", JSONSchema.Type.Enum, obj.getClass()) : JSONSchema.f6968e;
    }

    @Override // com.alibaba.fastjson2.schema.JSONSchema
    /* renamed from: m */
    public JSONSchema.Type mo7739m() {
        return JSONSchema.Type.Enum;
    }
}

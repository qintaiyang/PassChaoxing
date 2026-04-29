package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.r3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4111r3<T> extends C4155v3<T> {

    /* renamed from: A */
    public final AbstractC4030k f8502A;

    /* renamed from: B */
    public final long f8503B;

    /* renamed from: C */
    public final long f8504C;

    /* renamed from: D */
    public final long f8505D;

    /* renamed from: E */
    public final long f8506E;

    /* renamed from: F */
    public final long f8507F;

    /* renamed from: G */
    public final long f8508G;

    /* renamed from: H */
    public final long f8509H;

    /* renamed from: I */
    public final long f8510I;

    /* renamed from: J */
    public final long f8511J;

    /* renamed from: K */
    public final long f8512K;

    /* renamed from: L */
    public final long f8513L;

    /* renamed from: M */
    public final long f8514M;

    /* renamed from: N */
    public final long f8515N;

    /* renamed from: O */
    public final long f8516O;

    /* renamed from: P */
    public InterfaceC4144u3 f8517P;

    /* renamed from: Q */
    public InterfaceC4144u3 f8518Q;

    /* renamed from: R */
    public InterfaceC4144u3 f8519R;

    /* renamed from: S */
    public InterfaceC4144u3 f8520S;

    /* renamed from: T */
    public InterfaceC4144u3 f8521T;

    /* renamed from: U */
    public InterfaceC4144u3 f8522U;

    /* renamed from: V */
    public InterfaceC4144u3 f8523V;

    /* renamed from: u */
    public final AbstractC4030k f8524u;

    /* renamed from: v */
    public final AbstractC4030k f8525v;

    /* renamed from: w */
    public final AbstractC4030k f8526w;

    /* renamed from: x */
    public final AbstractC4030k f8527x;

    /* renamed from: y */
    public final AbstractC4030k f8528y;

    /* renamed from: z */
    public final AbstractC4030k f8529z;

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        if (j11 == this.f8503B) {
            return this.f8524u;
        }
        if (j11 == this.f8504C) {
            return this.f8525v;
        }
        if (j11 == this.f8505D) {
            return this.f8526w;
        }
        if (j11 == this.f8506E) {
            return this.f8527x;
        }
        if (j11 == this.f8507F) {
            return this.f8528y;
        }
        if (j11 == this.f8508G) {
            return this.f8529z;
        }
        if (j11 == this.f8509H) {
            return this.f8502A;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public AbstractC4030k mo9763n(long j11) {
        if (j11 == this.f8510I) {
            return this.f8524u;
        }
        if (j11 == this.f8511J) {
            return this.f8525v;
        }
        if (j11 == this.f8512K) {
            return this.f8526w;
        }
        if (j11 == this.f8513L) {
            return this.f8527x;
        }
        if (j11 == this.f8514M) {
            return this.f8528y;
        }
        if (j11 == this.f8515N) {
            return this.f8529z;
        }
        if (j11 == this.f8516O) {
            return this.f8502A;
        }
        return null;
    }

    public C4111r3(Class cls, String str, String str2, long j11, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC4030k... abstractC4030kArr) {
        super(cls, str, str2, j11, jSONSchema, supplier, function, abstractC4030kArr);
        AbstractC4030k abstractC4030k = abstractC4030kArr[0];
        this.f8524u = abstractC4030k;
        AbstractC4030k abstractC4030k2 = abstractC4030kArr[1];
        this.f8525v = abstractC4030k2;
        AbstractC4030k abstractC4030k3 = abstractC4030kArr[2];
        this.f8526w = abstractC4030k3;
        AbstractC4030k abstractC4030k4 = abstractC4030kArr[3];
        this.f8527x = abstractC4030k4;
        AbstractC4030k abstractC4030k5 = abstractC4030kArr[4];
        this.f8528y = abstractC4030k5;
        AbstractC4030k abstractC4030k6 = abstractC4030kArr[5];
        this.f8529z = abstractC4030k6;
        AbstractC4030k abstractC4030k7 = abstractC4030kArr[6];
        this.f8502A = abstractC4030k7;
        this.f8503B = abstractC4030k.f8281m;
        this.f8504C = abstractC4030k2.f8281m;
        this.f8505D = abstractC4030k3.f8281m;
        this.f8506E = abstractC4030k4.f8281m;
        this.f8507F = abstractC4030k5.f8281m;
        this.f8508G = abstractC4030k6.f8281m;
        this.f8509H = abstractC4030k7.f8281m;
        this.f8510I = abstractC4030k.f8282n;
        this.f8511J = abstractC4030k2.f8282n;
        this.f8512K = abstractC4030k3.f8282n;
        this.f8513L = abstractC4030k4.f8282n;
        this.f8514M = abstractC4030k5.f8282n;
        this.f8515N = abstractC4030k6.f8282n;
        this.f8516O = abstractC4030k7.f8282n;
    }
}

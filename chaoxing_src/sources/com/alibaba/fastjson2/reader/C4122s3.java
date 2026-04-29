package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.s3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4122s3<T> extends C4155v3<T> {

    /* renamed from: A */
    public final AbstractC4030k f8539A;

    /* renamed from: B */
    public final AbstractC4030k f8540B;

    /* renamed from: C */
    public final long f8541C;

    /* renamed from: D */
    public final long f8542D;

    /* renamed from: E */
    public final long f8543E;

    /* renamed from: F */
    public final long f8544F;

    /* renamed from: G */
    public final long f8545G;

    /* renamed from: H */
    public final long f8546H;

    /* renamed from: I */
    public final long f8547I;

    /* renamed from: J */
    public final long f8548J;

    /* renamed from: K */
    public final long f8549K;

    /* renamed from: L */
    public final long f8550L;

    /* renamed from: M */
    public final long f8551M;

    /* renamed from: N */
    public final long f8552N;

    /* renamed from: O */
    public final long f8553O;

    /* renamed from: P */
    public final long f8554P;

    /* renamed from: Q */
    public final long f8555Q;

    /* renamed from: R */
    public final long f8556R;

    /* renamed from: S */
    public InterfaceC4144u3 f8557S;

    /* renamed from: T */
    public InterfaceC4144u3 f8558T;

    /* renamed from: U */
    public InterfaceC4144u3 f8559U;

    /* renamed from: V */
    public InterfaceC4144u3 f8560V;

    /* renamed from: W */
    public InterfaceC4144u3 f8561W;

    /* renamed from: X */
    public InterfaceC4144u3 f8562X;

    /* renamed from: Y */
    public InterfaceC4144u3 f8563Y;

    /* renamed from: Z */
    public InterfaceC4144u3 f8564Z;

    /* renamed from: u */
    public final AbstractC4030k f8565u;

    /* renamed from: v */
    public final AbstractC4030k f8566v;

    /* renamed from: w */
    public final AbstractC4030k f8567w;

    /* renamed from: x */
    public final AbstractC4030k f8568x;

    /* renamed from: y */
    public final AbstractC4030k f8569y;

    /* renamed from: z */
    public final AbstractC4030k f8570z;

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        if (j11 == this.f8541C) {
            return this.f8565u;
        }
        if (j11 == this.f8542D) {
            return this.f8566v;
        }
        if (j11 == this.f8543E) {
            return this.f8567w;
        }
        if (j11 == this.f8544F) {
            return this.f8568x;
        }
        if (j11 == this.f8545G) {
            return this.f8569y;
        }
        if (j11 == this.f8546H) {
            return this.f8570z;
        }
        if (j11 == this.f8547I) {
            return this.f8539A;
        }
        if (j11 == this.f8548J) {
            return this.f8540B;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public AbstractC4030k mo9763n(long j11) {
        if (j11 == this.f8549K) {
            return this.f8565u;
        }
        if (j11 == this.f8550L) {
            return this.f8566v;
        }
        if (j11 == this.f8551M) {
            return this.f8567w;
        }
        if (j11 == this.f8552N) {
            return this.f8568x;
        }
        if (j11 == this.f8553O) {
            return this.f8569y;
        }
        if (j11 == this.f8554P) {
            return this.f8570z;
        }
        if (j11 == this.f8555Q) {
            return this.f8539A;
        }
        if (j11 == this.f8556R) {
            return this.f8540B;
        }
        return null;
    }

    public C4122s3(Class cls, String str, String str2, long j11, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC4030k... abstractC4030kArr) {
        super(cls, str, str2, j11, jSONSchema, supplier, function, abstractC4030kArr);
        AbstractC4030k abstractC4030k = abstractC4030kArr[0];
        this.f8565u = abstractC4030k;
        AbstractC4030k abstractC4030k2 = abstractC4030kArr[1];
        this.f8566v = abstractC4030k2;
        AbstractC4030k abstractC4030k3 = abstractC4030kArr[2];
        this.f8567w = abstractC4030k3;
        AbstractC4030k abstractC4030k4 = abstractC4030kArr[3];
        this.f8568x = abstractC4030k4;
        AbstractC4030k abstractC4030k5 = abstractC4030kArr[4];
        this.f8569y = abstractC4030k5;
        AbstractC4030k abstractC4030k6 = abstractC4030kArr[5];
        this.f8570z = abstractC4030k6;
        AbstractC4030k abstractC4030k7 = abstractC4030kArr[6];
        this.f8539A = abstractC4030k7;
        AbstractC4030k abstractC4030k8 = abstractC4030kArr[7];
        this.f8540B = abstractC4030k8;
        this.f8541C = abstractC4030k.f8281m;
        this.f8542D = abstractC4030k2.f8281m;
        this.f8543E = abstractC4030k3.f8281m;
        this.f8544F = abstractC4030k4.f8281m;
        this.f8545G = abstractC4030k5.f8281m;
        this.f8546H = abstractC4030k6.f8281m;
        this.f8547I = abstractC4030k7.f8281m;
        this.f8548J = abstractC4030k8.f8281m;
        this.f8549K = abstractC4030k.f8282n;
        this.f8550L = abstractC4030k2.f8282n;
        this.f8551M = abstractC4030k3.f8282n;
        this.f8552N = abstractC4030k4.f8282n;
        this.f8553O = abstractC4030k5.f8282n;
        this.f8554P = abstractC4030k6.f8282n;
        this.f8555Q = abstractC4030k7.f8282n;
        this.f8556R = abstractC4030k8.f8282n;
    }
}

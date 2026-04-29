package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.i3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4012i3<T> extends C4155v3<T> {

    /* renamed from: A */
    public final AbstractC4030k f8146A;

    /* renamed from: B */
    public final AbstractC4030k f8147B;

    /* renamed from: C */
    public final AbstractC4030k f8148C;

    /* renamed from: D */
    public final AbstractC4030k f8149D;

    /* renamed from: E */
    public final long f8150E;

    /* renamed from: F */
    public final long f8151F;

    /* renamed from: G */
    public final long f8152G;

    /* renamed from: H */
    public final long f8153H;

    /* renamed from: I */
    public final long f8154I;

    /* renamed from: J */
    public final long f8155J;

    /* renamed from: K */
    public final long f8156K;

    /* renamed from: L */
    public final long f8157L;

    /* renamed from: M */
    public final long f8158M;

    /* renamed from: N */
    public final long f8159N;

    /* renamed from: O */
    public final long f8160O;

    /* renamed from: P */
    public final long f8161P;

    /* renamed from: Q */
    public final long f8162Q;

    /* renamed from: R */
    public final long f8163R;

    /* renamed from: S */
    public final long f8164S;

    /* renamed from: T */
    public final long f8165T;

    /* renamed from: U */
    public final long f8166U;

    /* renamed from: V */
    public final long f8167V;

    /* renamed from: W */
    public final long f8168W;

    /* renamed from: X */
    public final long f8169X;

    /* renamed from: Y */
    public InterfaceC4144u3 f8170Y;

    /* renamed from: Z */
    public InterfaceC4144u3 f8171Z;

    /* renamed from: a0 */
    public InterfaceC4144u3 f8172a0;

    /* renamed from: b0 */
    public InterfaceC4144u3 f8173b0;

    /* renamed from: c0 */
    public InterfaceC4144u3 f8174c0;

    /* renamed from: d0 */
    public InterfaceC4144u3 f8175d0;

    /* renamed from: e0 */
    public InterfaceC4144u3 f8176e0;

    /* renamed from: f0 */
    public InterfaceC4144u3 f8177f0;

    /* renamed from: g0 */
    public InterfaceC4144u3 f8178g0;

    /* renamed from: h0 */
    public InterfaceC4144u3 f8179h0;

    /* renamed from: u */
    public final AbstractC4030k f8180u;

    /* renamed from: v */
    public final AbstractC4030k f8181v;

    /* renamed from: w */
    public final AbstractC4030k f8182w;

    /* renamed from: x */
    public final AbstractC4030k f8183x;

    /* renamed from: y */
    public final AbstractC4030k f8184y;

    /* renamed from: z */
    public final AbstractC4030k f8185z;

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        if (j11 == this.f8150E) {
            return this.f8180u;
        }
        if (j11 == this.f8151F) {
            return this.f8181v;
        }
        if (j11 == this.f8152G) {
            return this.f8182w;
        }
        if (j11 == this.f8153H) {
            return this.f8183x;
        }
        if (j11 == this.f8154I) {
            return this.f8184y;
        }
        if (j11 == this.f8155J) {
            return this.f8185z;
        }
        if (j11 == this.f8156K) {
            return this.f8146A;
        }
        if (j11 == this.f8157L) {
            return this.f8147B;
        }
        if (j11 == this.f8158M) {
            return this.f8148C;
        }
        if (j11 == this.f8159N) {
            return this.f8149D;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public AbstractC4030k mo9763n(long j11) {
        if (j11 == this.f8160O) {
            return this.f8180u;
        }
        if (j11 == this.f8161P) {
            return this.f8181v;
        }
        if (j11 == this.f8162Q) {
            return this.f8182w;
        }
        if (j11 == this.f8163R) {
            return this.f8183x;
        }
        if (j11 == this.f8164S) {
            return this.f8184y;
        }
        if (j11 == this.f8165T) {
            return this.f8185z;
        }
        if (j11 == this.f8166U) {
            return this.f8146A;
        }
        if (j11 == this.f8167V) {
            return this.f8147B;
        }
        if (j11 == this.f8168W) {
            return this.f8148C;
        }
        if (j11 == this.f8169X) {
            return this.f8149D;
        }
        return null;
    }

    public C4012i3(Class cls, String str, String str2, long j11, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC4030k... abstractC4030kArr) {
        super(cls, str, str2, j11, jSONSchema, supplier, function, abstractC4030kArr);
        AbstractC4030k abstractC4030k = abstractC4030kArr[0];
        this.f8180u = abstractC4030k;
        AbstractC4030k abstractC4030k2 = abstractC4030kArr[1];
        this.f8181v = abstractC4030k2;
        AbstractC4030k abstractC4030k3 = abstractC4030kArr[2];
        this.f8182w = abstractC4030k3;
        AbstractC4030k abstractC4030k4 = abstractC4030kArr[3];
        this.f8183x = abstractC4030k4;
        AbstractC4030k abstractC4030k5 = abstractC4030kArr[4];
        this.f8184y = abstractC4030k5;
        AbstractC4030k abstractC4030k6 = abstractC4030kArr[5];
        this.f8185z = abstractC4030k6;
        AbstractC4030k abstractC4030k7 = abstractC4030kArr[6];
        this.f8146A = abstractC4030k7;
        AbstractC4030k abstractC4030k8 = abstractC4030kArr[7];
        this.f8147B = abstractC4030k8;
        AbstractC4030k abstractC4030k9 = abstractC4030kArr[8];
        this.f8148C = abstractC4030k9;
        AbstractC4030k abstractC4030k10 = abstractC4030kArr[9];
        this.f8149D = abstractC4030k10;
        this.f8150E = abstractC4030k.f8281m;
        this.f8151F = abstractC4030k2.f8281m;
        this.f8152G = abstractC4030k3.f8281m;
        this.f8153H = abstractC4030k4.f8281m;
        this.f8154I = abstractC4030k5.f8281m;
        this.f8155J = abstractC4030k6.f8281m;
        this.f8156K = abstractC4030k7.f8281m;
        this.f8157L = abstractC4030k8.f8281m;
        this.f8158M = abstractC4030k9.f8281m;
        this.f8159N = abstractC4030k10.f8281m;
        this.f8160O = abstractC4030k.f8282n;
        this.f8161P = abstractC4030k2.f8282n;
        this.f8162Q = abstractC4030k3.f8282n;
        this.f8163R = abstractC4030k4.f8282n;
        this.f8164S = abstractC4030k5.f8282n;
        this.f8165T = abstractC4030k6.f8282n;
        this.f8166U = abstractC4030k7.f8282n;
        this.f8167V = abstractC4030k8.f8282n;
        this.f8168W = abstractC4030k9.f8282n;
        this.f8169X = abstractC4030k10.f8282n;
    }
}

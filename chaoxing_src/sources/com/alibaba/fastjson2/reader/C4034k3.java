package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.k3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4034k3<T> extends C4155v3<T> {

    /* renamed from: A */
    public final AbstractC4030k f8290A;

    /* renamed from: B */
    public final AbstractC4030k f8291B;

    /* renamed from: C */
    public final AbstractC4030k f8292C;

    /* renamed from: D */
    public final AbstractC4030k f8293D;

    /* renamed from: E */
    public final AbstractC4030k f8294E;

    /* renamed from: F */
    public final AbstractC4030k f8295F;

    /* renamed from: G */
    public final long f8296G;

    /* renamed from: H */
    public final long f8297H;

    /* renamed from: I */
    public final long f8298I;

    /* renamed from: J */
    public final long f8299J;

    /* renamed from: K */
    public final long f8300K;

    /* renamed from: L */
    public final long f8301L;

    /* renamed from: M */
    public final long f8302M;

    /* renamed from: N */
    public final long f8303N;

    /* renamed from: O */
    public final long f8304O;

    /* renamed from: P */
    public final long f8305P;

    /* renamed from: Q */
    public final long f8306Q;

    /* renamed from: R */
    public final long f8307R;

    /* renamed from: S */
    public final long f8308S;

    /* renamed from: T */
    public final long f8309T;

    /* renamed from: U */
    public final long f8310U;

    /* renamed from: V */
    public final long f8311V;

    /* renamed from: W */
    public final long f8312W;

    /* renamed from: X */
    public final long f8313X;

    /* renamed from: Y */
    public final long f8314Y;

    /* renamed from: Z */
    public final long f8315Z;

    /* renamed from: a0 */
    public final long f8316a0;

    /* renamed from: b0 */
    public final long f8317b0;

    /* renamed from: c0 */
    public final long f8318c0;

    /* renamed from: d0 */
    public final long f8319d0;

    /* renamed from: e0 */
    public InterfaceC4144u3 f8320e0;

    /* renamed from: f0 */
    public InterfaceC4144u3 f8321f0;

    /* renamed from: g0 */
    public InterfaceC4144u3 f8322g0;

    /* renamed from: h0 */
    public InterfaceC4144u3 f8323h0;

    /* renamed from: i0 */
    public InterfaceC4144u3 f8324i0;

    /* renamed from: j0 */
    public InterfaceC4144u3 f8325j0;

    /* renamed from: k0 */
    public InterfaceC4144u3 f8326k0;

    /* renamed from: l0 */
    public InterfaceC4144u3 f8327l0;

    /* renamed from: m0 */
    public InterfaceC4144u3 f8328m0;

    /* renamed from: n0 */
    public InterfaceC4144u3 f8329n0;

    /* renamed from: o0 */
    public InterfaceC4144u3 f8330o0;

    /* renamed from: p0 */
    public InterfaceC4144u3 f8331p0;

    /* renamed from: u */
    public final AbstractC4030k f8332u;

    /* renamed from: v */
    public final AbstractC4030k f8333v;

    /* renamed from: w */
    public final AbstractC4030k f8334w;

    /* renamed from: x */
    public final AbstractC4030k f8335x;

    /* renamed from: y */
    public final AbstractC4030k f8336y;

    /* renamed from: z */
    public final AbstractC4030k f8337z;

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        if (j11 == this.f8296G) {
            return this.f8332u;
        }
        if (j11 == this.f8297H) {
            return this.f8333v;
        }
        if (j11 == this.f8298I) {
            return this.f8334w;
        }
        if (j11 == this.f8299J) {
            return this.f8335x;
        }
        if (j11 == this.f8300K) {
            return this.f8336y;
        }
        if (j11 == this.f8301L) {
            return this.f8337z;
        }
        if (j11 == this.f8302M) {
            return this.f8290A;
        }
        if (j11 == this.f8303N) {
            return this.f8291B;
        }
        if (j11 == this.f8304O) {
            return this.f8292C;
        }
        if (j11 == this.f8305P) {
            return this.f8293D;
        }
        if (j11 == this.f8306Q) {
            return this.f8294E;
        }
        if (j11 == this.f8307R) {
            return this.f8295F;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public AbstractC4030k mo9763n(long j11) {
        if (j11 == this.f8308S) {
            return this.f8332u;
        }
        if (j11 == this.f8309T) {
            return this.f8333v;
        }
        if (j11 == this.f8310U) {
            return this.f8334w;
        }
        if (j11 == this.f8311V) {
            return this.f8335x;
        }
        if (j11 == this.f8312W) {
            return this.f8336y;
        }
        if (j11 == this.f8313X) {
            return this.f8337z;
        }
        if (j11 == this.f8314Y) {
            return this.f8290A;
        }
        if (j11 == this.f8315Z) {
            return this.f8291B;
        }
        if (j11 == this.f8316a0) {
            return this.f8292C;
        }
        if (j11 == this.f8317b0) {
            return this.f8293D;
        }
        if (j11 == this.f8318c0) {
            return this.f8294E;
        }
        if (j11 == this.f8319d0) {
            return this.f8295F;
        }
        return null;
    }

    public C4034k3(Class cls, String str, String str2, long j11, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC4030k... abstractC4030kArr) {
        super(cls, str, str2, j11, jSONSchema, supplier, function, abstractC4030kArr);
        AbstractC4030k abstractC4030k = abstractC4030kArr[0];
        this.f8332u = abstractC4030k;
        AbstractC4030k abstractC4030k2 = abstractC4030kArr[1];
        this.f8333v = abstractC4030k2;
        AbstractC4030k abstractC4030k3 = abstractC4030kArr[2];
        this.f8334w = abstractC4030k3;
        AbstractC4030k abstractC4030k4 = abstractC4030kArr[3];
        this.f8335x = abstractC4030k4;
        AbstractC4030k abstractC4030k5 = abstractC4030kArr[4];
        this.f8336y = abstractC4030k5;
        AbstractC4030k abstractC4030k6 = abstractC4030kArr[5];
        this.f8337z = abstractC4030k6;
        AbstractC4030k abstractC4030k7 = abstractC4030kArr[6];
        this.f8290A = abstractC4030k7;
        AbstractC4030k abstractC4030k8 = abstractC4030kArr[7];
        this.f8291B = abstractC4030k8;
        AbstractC4030k abstractC4030k9 = abstractC4030kArr[8];
        this.f8292C = abstractC4030k9;
        AbstractC4030k abstractC4030k10 = abstractC4030kArr[9];
        this.f8293D = abstractC4030k10;
        AbstractC4030k abstractC4030k11 = abstractC4030kArr[10];
        this.f8294E = abstractC4030k11;
        AbstractC4030k abstractC4030k12 = abstractC4030kArr[11];
        this.f8295F = abstractC4030k12;
        this.f8296G = abstractC4030k.f8281m;
        this.f8297H = abstractC4030k2.f8281m;
        this.f8298I = abstractC4030k3.f8281m;
        this.f8299J = abstractC4030k4.f8281m;
        this.f8300K = abstractC4030k5.f8281m;
        this.f8301L = abstractC4030k6.f8281m;
        this.f8302M = abstractC4030k7.f8281m;
        this.f8303N = abstractC4030k8.f8281m;
        this.f8304O = abstractC4030k9.f8281m;
        this.f8305P = abstractC4030k10.f8281m;
        this.f8306Q = abstractC4030k11.f8281m;
        this.f8307R = abstractC4030k12.f8281m;
        this.f8308S = abstractC4030k.f8282n;
        this.f8309T = abstractC4030k2.f8282n;
        this.f8310U = abstractC4030k3.f8282n;
        this.f8311V = abstractC4030k4.f8282n;
        this.f8312W = abstractC4030k5.f8282n;
        this.f8313X = abstractC4030k6.f8282n;
        this.f8314Y = abstractC4030k7.f8282n;
        this.f8315Z = abstractC4030k8.f8282n;
        this.f8316a0 = abstractC4030k9.f8282n;
        this.f8317b0 = abstractC4030k10.f8282n;
        this.f8318c0 = abstractC4030k11.f8282n;
        this.f8319d0 = abstractC4030k12.f8282n;
    }
}

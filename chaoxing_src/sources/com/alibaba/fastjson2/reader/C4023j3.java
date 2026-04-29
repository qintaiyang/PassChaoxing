package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.j3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4023j3<T> extends C4155v3<T> {

    /* renamed from: A */
    public final AbstractC4030k f8200A;

    /* renamed from: B */
    public final AbstractC4030k f8201B;

    /* renamed from: C */
    public final AbstractC4030k f8202C;

    /* renamed from: D */
    public final AbstractC4030k f8203D;

    /* renamed from: E */
    public final AbstractC4030k f8204E;

    /* renamed from: F */
    public final long f8205F;

    /* renamed from: G */
    public final long f8206G;

    /* renamed from: H */
    public final long f8207H;

    /* renamed from: I */
    public final long f8208I;

    /* renamed from: J */
    public final long f8209J;

    /* renamed from: K */
    public final long f8210K;

    /* renamed from: L */
    public final long f8211L;

    /* renamed from: M */
    public final long f8212M;

    /* renamed from: N */
    public final long f8213N;

    /* renamed from: O */
    public final long f8214O;

    /* renamed from: P */
    public final long f8215P;

    /* renamed from: Q */
    public final long f8216Q;

    /* renamed from: R */
    public final long f8217R;

    /* renamed from: S */
    public final long f8218S;

    /* renamed from: T */
    public final long f8219T;

    /* renamed from: U */
    public final long f8220U;

    /* renamed from: V */
    public final long f8221V;

    /* renamed from: W */
    public final long f8222W;

    /* renamed from: X */
    public final long f8223X;

    /* renamed from: Y */
    public final long f8224Y;

    /* renamed from: Z */
    public final long f8225Z;

    /* renamed from: a0 */
    public final long f8226a0;

    /* renamed from: b0 */
    public InterfaceC4144u3 f8227b0;

    /* renamed from: c0 */
    public InterfaceC4144u3 f8228c0;

    /* renamed from: d0 */
    public InterfaceC4144u3 f8229d0;

    /* renamed from: e0 */
    public InterfaceC4144u3 f8230e0;

    /* renamed from: f0 */
    public InterfaceC4144u3 f8231f0;

    /* renamed from: g0 */
    public InterfaceC4144u3 f8232g0;

    /* renamed from: h0 */
    public InterfaceC4144u3 f8233h0;

    /* renamed from: i0 */
    public InterfaceC4144u3 f8234i0;

    /* renamed from: j0 */
    public InterfaceC4144u3 f8235j0;

    /* renamed from: k0 */
    public InterfaceC4144u3 f8236k0;

    /* renamed from: l0 */
    public InterfaceC4144u3 f8237l0;

    /* renamed from: u */
    public final AbstractC4030k f8238u;

    /* renamed from: v */
    public final AbstractC4030k f8239v;

    /* renamed from: w */
    public final AbstractC4030k f8240w;

    /* renamed from: x */
    public final AbstractC4030k f8241x;

    /* renamed from: y */
    public final AbstractC4030k f8242y;

    /* renamed from: z */
    public final AbstractC4030k f8243z;

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        if (j11 == this.f8205F) {
            return this.f8238u;
        }
        if (j11 == this.f8206G) {
            return this.f8239v;
        }
        if (j11 == this.f8207H) {
            return this.f8240w;
        }
        if (j11 == this.f8208I) {
            return this.f8241x;
        }
        if (j11 == this.f8209J) {
            return this.f8242y;
        }
        if (j11 == this.f8210K) {
            return this.f8243z;
        }
        if (j11 == this.f8211L) {
            return this.f8200A;
        }
        if (j11 == this.f8212M) {
            return this.f8201B;
        }
        if (j11 == this.f8213N) {
            return this.f8202C;
        }
        if (j11 == this.f8214O) {
            return this.f8203D;
        }
        if (j11 == this.f8215P) {
            return this.f8204E;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public AbstractC4030k mo9763n(long j11) {
        if (j11 == this.f8216Q) {
            return this.f8238u;
        }
        if (j11 == this.f8217R) {
            return this.f8239v;
        }
        if (j11 == this.f8218S) {
            return this.f8240w;
        }
        if (j11 == this.f8219T) {
            return this.f8241x;
        }
        if (j11 == this.f8220U) {
            return this.f8242y;
        }
        if (j11 == this.f8221V) {
            return this.f8243z;
        }
        if (j11 == this.f8222W) {
            return this.f8200A;
        }
        if (j11 == this.f8223X) {
            return this.f8201B;
        }
        if (j11 == this.f8224Y) {
            return this.f8202C;
        }
        if (j11 == this.f8225Z) {
            return this.f8203D;
        }
        if (j11 == this.f8226a0) {
            return this.f8204E;
        }
        return null;
    }

    public C4023j3(Class cls, String str, String str2, long j11, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC4030k... abstractC4030kArr) {
        super(cls, str, str2, j11, jSONSchema, supplier, function, abstractC4030kArr);
        AbstractC4030k abstractC4030k = abstractC4030kArr[0];
        this.f8238u = abstractC4030k;
        AbstractC4030k abstractC4030k2 = abstractC4030kArr[1];
        this.f8239v = abstractC4030k2;
        AbstractC4030k abstractC4030k3 = abstractC4030kArr[2];
        this.f8240w = abstractC4030k3;
        AbstractC4030k abstractC4030k4 = abstractC4030kArr[3];
        this.f8241x = abstractC4030k4;
        AbstractC4030k abstractC4030k5 = abstractC4030kArr[4];
        this.f8242y = abstractC4030k5;
        AbstractC4030k abstractC4030k6 = abstractC4030kArr[5];
        this.f8243z = abstractC4030k6;
        AbstractC4030k abstractC4030k7 = abstractC4030kArr[6];
        this.f8200A = abstractC4030k7;
        AbstractC4030k abstractC4030k8 = abstractC4030kArr[7];
        this.f8201B = abstractC4030k8;
        AbstractC4030k abstractC4030k9 = abstractC4030kArr[8];
        this.f8202C = abstractC4030k9;
        AbstractC4030k abstractC4030k10 = abstractC4030kArr[9];
        this.f8203D = abstractC4030k10;
        AbstractC4030k abstractC4030k11 = abstractC4030kArr[10];
        this.f8204E = abstractC4030k11;
        this.f8205F = abstractC4030k.f8281m;
        this.f8206G = abstractC4030k2.f8281m;
        this.f8207H = abstractC4030k3.f8281m;
        this.f8208I = abstractC4030k4.f8281m;
        this.f8209J = abstractC4030k5.f8281m;
        this.f8210K = abstractC4030k6.f8281m;
        this.f8211L = abstractC4030k7.f8281m;
        this.f8212M = abstractC4030k8.f8281m;
        this.f8213N = abstractC4030k9.f8281m;
        this.f8214O = abstractC4030k10.f8281m;
        this.f8215P = abstractC4030k11.f8281m;
        this.f8216Q = abstractC4030k.f8282n;
        this.f8217R = abstractC4030k2.f8282n;
        this.f8218S = abstractC4030k3.f8282n;
        this.f8219T = abstractC4030k4.f8282n;
        this.f8220U = abstractC4030k5.f8282n;
        this.f8221V = abstractC4030k6.f8282n;
        this.f8222W = abstractC4030k7.f8282n;
        this.f8223X = abstractC4030k8.f8282n;
        this.f8224Y = abstractC4030k9.f8282n;
        this.f8225Z = abstractC4030k10.f8282n;
        this.f8226a0 = abstractC4030k11.f8282n;
    }
}

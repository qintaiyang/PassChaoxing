package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.k3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3508k3<T> extends C3629v3<T> {

    /* renamed from: A */
    public final AbstractC3504k f6563A;

    /* renamed from: B */
    public final AbstractC3504k f6564B;

    /* renamed from: C */
    public final AbstractC3504k f6565C;

    /* renamed from: D */
    public final AbstractC3504k f6566D;

    /* renamed from: E */
    public final AbstractC3504k f6567E;

    /* renamed from: F */
    public final AbstractC3504k f6568F;

    /* renamed from: G */
    public final long f6569G;

    /* renamed from: H */
    public final long f6570H;

    /* renamed from: I */
    public final long f6571I;

    /* renamed from: J */
    public final long f6572J;

    /* renamed from: K */
    public final long f6573K;

    /* renamed from: L */
    public final long f6574L;

    /* renamed from: M */
    public final long f6575M;

    /* renamed from: N */
    public final long f6576N;

    /* renamed from: O */
    public final long f6577O;

    /* renamed from: P */
    public final long f6578P;

    /* renamed from: Q */
    public final long f6579Q;

    /* renamed from: R */
    public final long f6580R;

    /* renamed from: S */
    public final long f6581S;

    /* renamed from: T */
    public final long f6582T;

    /* renamed from: U */
    public final long f6583U;

    /* renamed from: V */
    public final long f6584V;

    /* renamed from: W */
    public final long f6585W;

    /* renamed from: X */
    public final long f6586X;

    /* renamed from: Y */
    public final long f6587Y;

    /* renamed from: Z */
    public final long f6588Z;

    /* renamed from: a0 */
    public final long f6589a0;

    /* renamed from: b0 */
    public final long f6590b0;

    /* renamed from: c0 */
    public final long f6591c0;

    /* renamed from: d0 */
    public final long f6592d0;

    /* renamed from: e0 */
    public InterfaceC3618u3 f6593e0;

    /* renamed from: f0 */
    public InterfaceC3618u3 f6594f0;

    /* renamed from: g0 */
    public InterfaceC3618u3 f6595g0;

    /* renamed from: h0 */
    public InterfaceC3618u3 f6596h0;

    /* renamed from: i0 */
    public InterfaceC3618u3 f6597i0;

    /* renamed from: j0 */
    public InterfaceC3618u3 f6598j0;

    /* renamed from: k0 */
    public InterfaceC3618u3 f6599k0;

    /* renamed from: l0 */
    public InterfaceC3618u3 f6600l0;

    /* renamed from: m0 */
    public InterfaceC3618u3 f6601m0;

    /* renamed from: n0 */
    public InterfaceC3618u3 f6602n0;

    /* renamed from: o0 */
    public InterfaceC3618u3 f6603o0;

    /* renamed from: p0 */
    public InterfaceC3618u3 f6604p0;

    /* renamed from: u */
    public final AbstractC3504k f6605u;

    /* renamed from: v */
    public final AbstractC3504k f6606v;

    /* renamed from: w */
    public final AbstractC3504k f6607w;

    /* renamed from: x */
    public final AbstractC3504k f6608x;

    /* renamed from: y */
    public final AbstractC3504k f6609y;

    /* renamed from: z */
    public final AbstractC3504k f6610z;

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        if (j9 == this.f6569G) {
            return this.f6605u;
        }
        if (j9 == this.f6570H) {
            return this.f6606v;
        }
        if (j9 == this.f6571I) {
            return this.f6607w;
        }
        if (j9 == this.f6572J) {
            return this.f6608x;
        }
        if (j9 == this.f6573K) {
            return this.f6609y;
        }
        if (j9 == this.f6574L) {
            return this.f6610z;
        }
        if (j9 == this.f6575M) {
            return this.f6563A;
        }
        if (j9 == this.f6576N) {
            return this.f6564B;
        }
        if (j9 == this.f6577O) {
            return this.f6565C;
        }
        if (j9 == this.f6578P) {
            return this.f6566D;
        }
        if (j9 == this.f6579Q) {
            return this.f6567E;
        }
        if (j9 == this.f6580R) {
            return this.f6568F;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public AbstractC3504k mo6475n(long j9) {
        if (j9 == this.f6581S) {
            return this.f6605u;
        }
        if (j9 == this.f6582T) {
            return this.f6606v;
        }
        if (j9 == this.f6583U) {
            return this.f6607w;
        }
        if (j9 == this.f6584V) {
            return this.f6608x;
        }
        if (j9 == this.f6585W) {
            return this.f6609y;
        }
        if (j9 == this.f6586X) {
            return this.f6610z;
        }
        if (j9 == this.f6587Y) {
            return this.f6563A;
        }
        if (j9 == this.f6588Z) {
            return this.f6564B;
        }
        if (j9 == this.f6589a0) {
            return this.f6565C;
        }
        if (j9 == this.f6590b0) {
            return this.f6566D;
        }
        if (j9 == this.f6591c0) {
            return this.f6567E;
        }
        if (j9 == this.f6592d0) {
            return this.f6568F;
        }
        return null;
    }

    public C3508k3(Class cls, String str, String str2, long j9, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC3504k... abstractC3504kArr) {
        super(cls, str, str2, j9, jSONSchema, supplier, function, abstractC3504kArr);
        AbstractC3504k abstractC3504k = abstractC3504kArr[0];
        this.f6605u = abstractC3504k;
        AbstractC3504k abstractC3504k2 = abstractC3504kArr[1];
        this.f6606v = abstractC3504k2;
        AbstractC3504k abstractC3504k3 = abstractC3504kArr[2];
        this.f6607w = abstractC3504k3;
        AbstractC3504k abstractC3504k4 = abstractC3504kArr[3];
        this.f6608x = abstractC3504k4;
        AbstractC3504k abstractC3504k5 = abstractC3504kArr[4];
        this.f6609y = abstractC3504k5;
        AbstractC3504k abstractC3504k6 = abstractC3504kArr[5];
        this.f6610z = abstractC3504k6;
        AbstractC3504k abstractC3504k7 = abstractC3504kArr[6];
        this.f6563A = abstractC3504k7;
        AbstractC3504k abstractC3504k8 = abstractC3504kArr[7];
        this.f6564B = abstractC3504k8;
        AbstractC3504k abstractC3504k9 = abstractC3504kArr[8];
        this.f6565C = abstractC3504k9;
        AbstractC3504k abstractC3504k10 = abstractC3504kArr[9];
        this.f6566D = abstractC3504k10;
        AbstractC3504k abstractC3504k11 = abstractC3504kArr[10];
        this.f6567E = abstractC3504k11;
        AbstractC3504k abstractC3504k12 = abstractC3504kArr[11];
        this.f6568F = abstractC3504k12;
        this.f6569G = abstractC3504k.f6554m;
        this.f6570H = abstractC3504k2.f6554m;
        this.f6571I = abstractC3504k3.f6554m;
        this.f6572J = abstractC3504k4.f6554m;
        this.f6573K = abstractC3504k5.f6554m;
        this.f6574L = abstractC3504k6.f6554m;
        this.f6575M = abstractC3504k7.f6554m;
        this.f6576N = abstractC3504k8.f6554m;
        this.f6577O = abstractC3504k9.f6554m;
        this.f6578P = abstractC3504k10.f6554m;
        this.f6579Q = abstractC3504k11.f6554m;
        this.f6580R = abstractC3504k12.f6554m;
        this.f6581S = abstractC3504k.f6555n;
        this.f6582T = abstractC3504k2.f6555n;
        this.f6583U = abstractC3504k3.f6555n;
        this.f6584V = abstractC3504k4.f6555n;
        this.f6585W = abstractC3504k5.f6555n;
        this.f6586X = abstractC3504k6.f6555n;
        this.f6587Y = abstractC3504k7.f6555n;
        this.f6588Z = abstractC3504k8.f6555n;
        this.f6589a0 = abstractC3504k9.f6555n;
        this.f6590b0 = abstractC3504k10.f6555n;
        this.f6591c0 = abstractC3504k11.f6555n;
        this.f6592d0 = abstractC3504k12.f6555n;
    }
}

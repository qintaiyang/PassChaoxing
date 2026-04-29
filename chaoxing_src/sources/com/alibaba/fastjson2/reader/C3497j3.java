package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.j3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3497j3<T> extends C3629v3<T> {

    /* renamed from: A */
    public final AbstractC3504k f6473A;

    /* renamed from: B */
    public final AbstractC3504k f6474B;

    /* renamed from: C */
    public final AbstractC3504k f6475C;

    /* renamed from: D */
    public final AbstractC3504k f6476D;

    /* renamed from: E */
    public final AbstractC3504k f6477E;

    /* renamed from: F */
    public final long f6478F;

    /* renamed from: G */
    public final long f6479G;

    /* renamed from: H */
    public final long f6480H;

    /* renamed from: I */
    public final long f6481I;

    /* renamed from: J */
    public final long f6482J;

    /* renamed from: K */
    public final long f6483K;

    /* renamed from: L */
    public final long f6484L;

    /* renamed from: M */
    public final long f6485M;

    /* renamed from: N */
    public final long f6486N;

    /* renamed from: O */
    public final long f6487O;

    /* renamed from: P */
    public final long f6488P;

    /* renamed from: Q */
    public final long f6489Q;

    /* renamed from: R */
    public final long f6490R;

    /* renamed from: S */
    public final long f6491S;

    /* renamed from: T */
    public final long f6492T;

    /* renamed from: U */
    public final long f6493U;

    /* renamed from: V */
    public final long f6494V;

    /* renamed from: W */
    public final long f6495W;

    /* renamed from: X */
    public final long f6496X;

    /* renamed from: Y */
    public final long f6497Y;

    /* renamed from: Z */
    public final long f6498Z;

    /* renamed from: a0 */
    public final long f6499a0;

    /* renamed from: b0 */
    public InterfaceC3618u3 f6500b0;

    /* renamed from: c0 */
    public InterfaceC3618u3 f6501c0;

    /* renamed from: d0 */
    public InterfaceC3618u3 f6502d0;

    /* renamed from: e0 */
    public InterfaceC3618u3 f6503e0;

    /* renamed from: f0 */
    public InterfaceC3618u3 f6504f0;

    /* renamed from: g0 */
    public InterfaceC3618u3 f6505g0;

    /* renamed from: h0 */
    public InterfaceC3618u3 f6506h0;

    /* renamed from: i0 */
    public InterfaceC3618u3 f6507i0;

    /* renamed from: j0 */
    public InterfaceC3618u3 f6508j0;

    /* renamed from: k0 */
    public InterfaceC3618u3 f6509k0;

    /* renamed from: l0 */
    public InterfaceC3618u3 f6510l0;

    /* renamed from: u */
    public final AbstractC3504k f6511u;

    /* renamed from: v */
    public final AbstractC3504k f6512v;

    /* renamed from: w */
    public final AbstractC3504k f6513w;

    /* renamed from: x */
    public final AbstractC3504k f6514x;

    /* renamed from: y */
    public final AbstractC3504k f6515y;

    /* renamed from: z */
    public final AbstractC3504k f6516z;

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        if (j9 == this.f6478F) {
            return this.f6511u;
        }
        if (j9 == this.f6479G) {
            return this.f6512v;
        }
        if (j9 == this.f6480H) {
            return this.f6513w;
        }
        if (j9 == this.f6481I) {
            return this.f6514x;
        }
        if (j9 == this.f6482J) {
            return this.f6515y;
        }
        if (j9 == this.f6483K) {
            return this.f6516z;
        }
        if (j9 == this.f6484L) {
            return this.f6473A;
        }
        if (j9 == this.f6485M) {
            return this.f6474B;
        }
        if (j9 == this.f6486N) {
            return this.f6475C;
        }
        if (j9 == this.f6487O) {
            return this.f6476D;
        }
        if (j9 == this.f6488P) {
            return this.f6477E;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public AbstractC3504k mo6475n(long j9) {
        if (j9 == this.f6489Q) {
            return this.f6511u;
        }
        if (j9 == this.f6490R) {
            return this.f6512v;
        }
        if (j9 == this.f6491S) {
            return this.f6513w;
        }
        if (j9 == this.f6492T) {
            return this.f6514x;
        }
        if (j9 == this.f6493U) {
            return this.f6515y;
        }
        if (j9 == this.f6494V) {
            return this.f6516z;
        }
        if (j9 == this.f6495W) {
            return this.f6473A;
        }
        if (j9 == this.f6496X) {
            return this.f6474B;
        }
        if (j9 == this.f6497Y) {
            return this.f6475C;
        }
        if (j9 == this.f6498Z) {
            return this.f6476D;
        }
        if (j9 == this.f6499a0) {
            return this.f6477E;
        }
        return null;
    }

    public C3497j3(Class cls, String str, String str2, long j9, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC3504k... abstractC3504kArr) {
        super(cls, str, str2, j9, jSONSchema, supplier, function, abstractC3504kArr);
        AbstractC3504k abstractC3504k = abstractC3504kArr[0];
        this.f6511u = abstractC3504k;
        AbstractC3504k abstractC3504k2 = abstractC3504kArr[1];
        this.f6512v = abstractC3504k2;
        AbstractC3504k abstractC3504k3 = abstractC3504kArr[2];
        this.f6513w = abstractC3504k3;
        AbstractC3504k abstractC3504k4 = abstractC3504kArr[3];
        this.f6514x = abstractC3504k4;
        AbstractC3504k abstractC3504k5 = abstractC3504kArr[4];
        this.f6515y = abstractC3504k5;
        AbstractC3504k abstractC3504k6 = abstractC3504kArr[5];
        this.f6516z = abstractC3504k6;
        AbstractC3504k abstractC3504k7 = abstractC3504kArr[6];
        this.f6473A = abstractC3504k7;
        AbstractC3504k abstractC3504k8 = abstractC3504kArr[7];
        this.f6474B = abstractC3504k8;
        AbstractC3504k abstractC3504k9 = abstractC3504kArr[8];
        this.f6475C = abstractC3504k9;
        AbstractC3504k abstractC3504k10 = abstractC3504kArr[9];
        this.f6476D = abstractC3504k10;
        AbstractC3504k abstractC3504k11 = abstractC3504kArr[10];
        this.f6477E = abstractC3504k11;
        this.f6478F = abstractC3504k.f6554m;
        this.f6479G = abstractC3504k2.f6554m;
        this.f6480H = abstractC3504k3.f6554m;
        this.f6481I = abstractC3504k4.f6554m;
        this.f6482J = abstractC3504k5.f6554m;
        this.f6483K = abstractC3504k6.f6554m;
        this.f6484L = abstractC3504k7.f6554m;
        this.f6485M = abstractC3504k8.f6554m;
        this.f6486N = abstractC3504k9.f6554m;
        this.f6487O = abstractC3504k10.f6554m;
        this.f6488P = abstractC3504k11.f6554m;
        this.f6489Q = abstractC3504k.f6555n;
        this.f6490R = abstractC3504k2.f6555n;
        this.f6491S = abstractC3504k3.f6555n;
        this.f6492T = abstractC3504k4.f6555n;
        this.f6493U = abstractC3504k5.f6555n;
        this.f6494V = abstractC3504k6.f6555n;
        this.f6495W = abstractC3504k7.f6555n;
        this.f6496X = abstractC3504k8.f6555n;
        this.f6497Y = abstractC3504k9.f6555n;
        this.f6498Z = abstractC3504k10.f6555n;
        this.f6499a0 = abstractC3504k11.f6555n;
    }
}

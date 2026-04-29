package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.s3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3596s3<T> extends C3629v3<T> {

    /* renamed from: A */
    public final AbstractC3504k f6812A;

    /* renamed from: B */
    public final AbstractC3504k f6813B;

    /* renamed from: C */
    public final long f6814C;

    /* renamed from: D */
    public final long f6815D;

    /* renamed from: E */
    public final long f6816E;

    /* renamed from: F */
    public final long f6817F;

    /* renamed from: G */
    public final long f6818G;

    /* renamed from: H */
    public final long f6819H;

    /* renamed from: I */
    public final long f6820I;

    /* renamed from: J */
    public final long f6821J;

    /* renamed from: K */
    public final long f6822K;

    /* renamed from: L */
    public final long f6823L;

    /* renamed from: M */
    public final long f6824M;

    /* renamed from: N */
    public final long f6825N;

    /* renamed from: O */
    public final long f6826O;

    /* renamed from: P */
    public final long f6827P;

    /* renamed from: Q */
    public final long f6828Q;

    /* renamed from: R */
    public final long f6829R;

    /* renamed from: S */
    public InterfaceC3618u3 f6830S;

    /* renamed from: T */
    public InterfaceC3618u3 f6831T;

    /* renamed from: U */
    public InterfaceC3618u3 f6832U;

    /* renamed from: V */
    public InterfaceC3618u3 f6833V;

    /* renamed from: W */
    public InterfaceC3618u3 f6834W;

    /* renamed from: X */
    public InterfaceC3618u3 f6835X;

    /* renamed from: Y */
    public InterfaceC3618u3 f6836Y;

    /* renamed from: Z */
    public InterfaceC3618u3 f6837Z;

    /* renamed from: u */
    public final AbstractC3504k f6838u;

    /* renamed from: v */
    public final AbstractC3504k f6839v;

    /* renamed from: w */
    public final AbstractC3504k f6840w;

    /* renamed from: x */
    public final AbstractC3504k f6841x;

    /* renamed from: y */
    public final AbstractC3504k f6842y;

    /* renamed from: z */
    public final AbstractC3504k f6843z;

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        if (j9 == this.f6814C) {
            return this.f6838u;
        }
        if (j9 == this.f6815D) {
            return this.f6839v;
        }
        if (j9 == this.f6816E) {
            return this.f6840w;
        }
        if (j9 == this.f6817F) {
            return this.f6841x;
        }
        if (j9 == this.f6818G) {
            return this.f6842y;
        }
        if (j9 == this.f6819H) {
            return this.f6843z;
        }
        if (j9 == this.f6820I) {
            return this.f6812A;
        }
        if (j9 == this.f6821J) {
            return this.f6813B;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public AbstractC3504k mo6475n(long j9) {
        if (j9 == this.f6822K) {
            return this.f6838u;
        }
        if (j9 == this.f6823L) {
            return this.f6839v;
        }
        if (j9 == this.f6824M) {
            return this.f6840w;
        }
        if (j9 == this.f6825N) {
            return this.f6841x;
        }
        if (j9 == this.f6826O) {
            return this.f6842y;
        }
        if (j9 == this.f6827P) {
            return this.f6843z;
        }
        if (j9 == this.f6828Q) {
            return this.f6812A;
        }
        if (j9 == this.f6829R) {
            return this.f6813B;
        }
        return null;
    }

    public C3596s3(Class cls, String str, String str2, long j9, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC3504k... abstractC3504kArr) {
        super(cls, str, str2, j9, jSONSchema, supplier, function, abstractC3504kArr);
        AbstractC3504k abstractC3504k = abstractC3504kArr[0];
        this.f6838u = abstractC3504k;
        AbstractC3504k abstractC3504k2 = abstractC3504kArr[1];
        this.f6839v = abstractC3504k2;
        AbstractC3504k abstractC3504k3 = abstractC3504kArr[2];
        this.f6840w = abstractC3504k3;
        AbstractC3504k abstractC3504k4 = abstractC3504kArr[3];
        this.f6841x = abstractC3504k4;
        AbstractC3504k abstractC3504k5 = abstractC3504kArr[4];
        this.f6842y = abstractC3504k5;
        AbstractC3504k abstractC3504k6 = abstractC3504kArr[5];
        this.f6843z = abstractC3504k6;
        AbstractC3504k abstractC3504k7 = abstractC3504kArr[6];
        this.f6812A = abstractC3504k7;
        AbstractC3504k abstractC3504k8 = abstractC3504kArr[7];
        this.f6813B = abstractC3504k8;
        this.f6814C = abstractC3504k.f6554m;
        this.f6815D = abstractC3504k2.f6554m;
        this.f6816E = abstractC3504k3.f6554m;
        this.f6817F = abstractC3504k4.f6554m;
        this.f6818G = abstractC3504k5.f6554m;
        this.f6819H = abstractC3504k6.f6554m;
        this.f6820I = abstractC3504k7.f6554m;
        this.f6821J = abstractC3504k8.f6554m;
        this.f6822K = abstractC3504k.f6555n;
        this.f6823L = abstractC3504k2.f6555n;
        this.f6824M = abstractC3504k3.f6555n;
        this.f6825N = abstractC3504k4.f6555n;
        this.f6826O = abstractC3504k5.f6555n;
        this.f6827P = abstractC3504k6.f6555n;
        this.f6828Q = abstractC3504k7.f6555n;
        this.f6829R = abstractC3504k8.f6555n;
    }
}

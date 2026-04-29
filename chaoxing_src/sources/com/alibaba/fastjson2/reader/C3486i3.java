package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.schema.JSONSchema;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.i3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3486i3<T> extends C3629v3<T> {

    /* renamed from: A */
    public final AbstractC3504k f6419A;

    /* renamed from: B */
    public final AbstractC3504k f6420B;

    /* renamed from: C */
    public final AbstractC3504k f6421C;

    /* renamed from: D */
    public final AbstractC3504k f6422D;

    /* renamed from: E */
    public final long f6423E;

    /* renamed from: F */
    public final long f6424F;

    /* renamed from: G */
    public final long f6425G;

    /* renamed from: H */
    public final long f6426H;

    /* renamed from: I */
    public final long f6427I;

    /* renamed from: J */
    public final long f6428J;

    /* renamed from: K */
    public final long f6429K;

    /* renamed from: L */
    public final long f6430L;

    /* renamed from: M */
    public final long f6431M;

    /* renamed from: N */
    public final long f6432N;

    /* renamed from: O */
    public final long f6433O;

    /* renamed from: P */
    public final long f6434P;

    /* renamed from: Q */
    public final long f6435Q;

    /* renamed from: R */
    public final long f6436R;

    /* renamed from: S */
    public final long f6437S;

    /* renamed from: T */
    public final long f6438T;

    /* renamed from: U */
    public final long f6439U;

    /* renamed from: V */
    public final long f6440V;

    /* renamed from: W */
    public final long f6441W;

    /* renamed from: X */
    public final long f6442X;

    /* renamed from: Y */
    public InterfaceC3618u3 f6443Y;

    /* renamed from: Z */
    public InterfaceC3618u3 f6444Z;

    /* renamed from: a0 */
    public InterfaceC3618u3 f6445a0;

    /* renamed from: b0 */
    public InterfaceC3618u3 f6446b0;

    /* renamed from: c0 */
    public InterfaceC3618u3 f6447c0;

    /* renamed from: d0 */
    public InterfaceC3618u3 f6448d0;

    /* renamed from: e0 */
    public InterfaceC3618u3 f6449e0;

    /* renamed from: f0 */
    public InterfaceC3618u3 f6450f0;

    /* renamed from: g0 */
    public InterfaceC3618u3 f6451g0;

    /* renamed from: h0 */
    public InterfaceC3618u3 f6452h0;

    /* renamed from: u */
    public final AbstractC3504k f6453u;

    /* renamed from: v */
    public final AbstractC3504k f6454v;

    /* renamed from: w */
    public final AbstractC3504k f6455w;

    /* renamed from: x */
    public final AbstractC3504k f6456x;

    /* renamed from: y */
    public final AbstractC3504k f6457y;

    /* renamed from: z */
    public final AbstractC3504k f6458z;

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        if (j9 == this.f6423E) {
            return this.f6453u;
        }
        if (j9 == this.f6424F) {
            return this.f6454v;
        }
        if (j9 == this.f6425G) {
            return this.f6455w;
        }
        if (j9 == this.f6426H) {
            return this.f6456x;
        }
        if (j9 == this.f6427I) {
            return this.f6457y;
        }
        if (j9 == this.f6428J) {
            return this.f6458z;
        }
        if (j9 == this.f6429K) {
            return this.f6419A;
        }
        if (j9 == this.f6430L) {
            return this.f6420B;
        }
        if (j9 == this.f6431M) {
            return this.f6421C;
        }
        if (j9 == this.f6432N) {
            return this.f6422D;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public AbstractC3504k mo6475n(long j9) {
        if (j9 == this.f6433O) {
            return this.f6453u;
        }
        if (j9 == this.f6434P) {
            return this.f6454v;
        }
        if (j9 == this.f6435Q) {
            return this.f6455w;
        }
        if (j9 == this.f6436R) {
            return this.f6456x;
        }
        if (j9 == this.f6437S) {
            return this.f6457y;
        }
        if (j9 == this.f6438T) {
            return this.f6458z;
        }
        if (j9 == this.f6439U) {
            return this.f6419A;
        }
        if (j9 == this.f6440V) {
            return this.f6420B;
        }
        if (j9 == this.f6441W) {
            return this.f6421C;
        }
        if (j9 == this.f6442X) {
            return this.f6422D;
        }
        return null;
    }

    public C3486i3(Class cls, String str, String str2, long j9, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC3504k... abstractC3504kArr) {
        super(cls, str, str2, j9, jSONSchema, supplier, function, abstractC3504kArr);
        AbstractC3504k abstractC3504k = abstractC3504kArr[0];
        this.f6453u = abstractC3504k;
        AbstractC3504k abstractC3504k2 = abstractC3504kArr[1];
        this.f6454v = abstractC3504k2;
        AbstractC3504k abstractC3504k3 = abstractC3504kArr[2];
        this.f6455w = abstractC3504k3;
        AbstractC3504k abstractC3504k4 = abstractC3504kArr[3];
        this.f6456x = abstractC3504k4;
        AbstractC3504k abstractC3504k5 = abstractC3504kArr[4];
        this.f6457y = abstractC3504k5;
        AbstractC3504k abstractC3504k6 = abstractC3504kArr[5];
        this.f6458z = abstractC3504k6;
        AbstractC3504k abstractC3504k7 = abstractC3504kArr[6];
        this.f6419A = abstractC3504k7;
        AbstractC3504k abstractC3504k8 = abstractC3504kArr[7];
        this.f6420B = abstractC3504k8;
        AbstractC3504k abstractC3504k9 = abstractC3504kArr[8];
        this.f6421C = abstractC3504k9;
        AbstractC3504k abstractC3504k10 = abstractC3504kArr[9];
        this.f6422D = abstractC3504k10;
        this.f6423E = abstractC3504k.f6554m;
        this.f6424F = abstractC3504k2.f6554m;
        this.f6425G = abstractC3504k3.f6554m;
        this.f6426H = abstractC3504k4.f6554m;
        this.f6427I = abstractC3504k5.f6554m;
        this.f6428J = abstractC3504k6.f6554m;
        this.f6429K = abstractC3504k7.f6554m;
        this.f6430L = abstractC3504k8.f6554m;
        this.f6431M = abstractC3504k9.f6554m;
        this.f6432N = abstractC3504k10.f6554m;
        this.f6433O = abstractC3504k.f6555n;
        this.f6434P = abstractC3504k2.f6555n;
        this.f6435Q = abstractC3504k3.f6555n;
        this.f6436R = abstractC3504k4.f6555n;
        this.f6437S = abstractC3504k5.f6555n;
        this.f6438T = abstractC3504k6.f6555n;
        this.f6439U = abstractC3504k7.f6555n;
        this.f6440V = abstractC3504k8.f6555n;
        this.f6441W = abstractC3504k9.f6555n;
        this.f6442X = abstractC3504k10.f6555n;
    }
}

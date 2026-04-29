package com.networkbench.agent.impl.coulometry.p384c;

import com.networkbench.agent.impl.coulometry.p383b.C29181h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29208d implements Comparable<C29208d> {

    /* renamed from: a */
    public long f110138a;

    /* renamed from: b */
    public long f110139b;

    /* renamed from: c */
    public long f110140c;

    /* renamed from: d */
    public int f110141d;

    /* renamed from: e */
    public long f110142e;

    /* renamed from: f */
    public StackTraceElement[] f110143f;

    /* renamed from: g */
    public boolean f110144g = false;

    /* renamed from: h */
    public boolean f110145h = false;

    public C29208d(long j11, long j12) {
        this.f110139b = j11;
        this.f110140c = j12;
    }

    /* renamed from: a */
    public long m117239a() {
        return this.f110140c - this.f110139b;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C29208d c29208d) {
        return Long.compare(this.f110139b, c29208d.f110139b);
    }

    /* renamed from: b */
    public C29181h m117240b() {
        return new C29181h(this.f110139b, this.f110140c, this.f110143f);
    }

    public String toString() {
        return "EventItem{startTime=" + this.f110139b + ", endTime=" + this.f110140c + ", type=" + this.f110141d + ", interval=" + this.f110142e + "}\nduration:" + (this.f110140c - this.f110139b) + "\n";
    }

    public C29208d() {
    }
}

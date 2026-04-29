package com.networkbench.agent.impl.coulometry.p383b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29181h implements Comparable<C29181h> {

    /* renamed from: a */
    public StackTraceElement[] f110091a;

    /* renamed from: b */
    public long f110092b;

    /* renamed from: c */
    public long f110093c;

    public C29181h(long j11, long j12) {
        this.f110092b = j11;
        this.f110093c = j12;
    }

    /* renamed from: a */
    public long m117186a() {
        return this.f110092b;
    }

    /* renamed from: b */
    public long m117188b() {
        return this.f110093c;
    }

    /* renamed from: a */
    public void m117187a(long j11) {
        this.f110092b = j11;
    }

    /* renamed from: b */
    public void m117189b(long j11) {
        this.f110093c = j11;
    }

    /* renamed from: c */
    public StackTraceElement[] m117190c() {
        return this.f110091a;
    }

    public String toString() {
        return "TimeTask{startTime=" + this.f110092b + ", endTime=" + this.f110093c + '}';
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C29181h c29181h) {
        return Long.compare(this.f110092b, c29181h.f110092b);
    }

    public C29181h(long j11, long j12, StackTraceElement[] stackTraceElementArr) {
        this.f110092b = j11;
        this.f110093c = j12;
        this.f110091a = stackTraceElementArr;
    }
}

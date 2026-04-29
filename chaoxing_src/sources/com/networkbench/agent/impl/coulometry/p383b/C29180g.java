package com.networkbench.agent.impl.coulometry.p383b;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29180g {

    /* renamed from: a */
    private List<C29181h> f110088a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    private long f110089b = 0;

    /* renamed from: a */
    public void m117182a(C29181h c29181h) {
        this.f110088a.add(c29181h);
        m117180c();
    }

    /* renamed from: c */
    private void m117180c() {
        this.f110089b = 0L;
        Collections.sort(this.f110088a, new Comparator<C29181h>() { // from class: com.networkbench.agent.impl.coulometry.b.g.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(C29181h c29181h, C29181h c29181h2) {
                return Long.compare(c29181h.f110092b, c29181h2.f110092b);
            }
        });
        long j11 = this.f110088a.get(0).f110092b;
        long jMax = this.f110088a.get(0).f110093c;
        for (int i11 = 1; i11 < this.f110088a.size(); i11++) {
            C29181h c29181h = this.f110088a.get(i11);
            long j12 = c29181h.f110092b;
            if (j12 > jMax) {
                this.f110089b += jMax - j11;
                j11 = j12;
            }
            jMax = Math.max(jMax, c29181h.f110093c);
        }
        this.f110089b += jMax - j11;
    }

    /* renamed from: b */
    public int m117183b() {
        return (int) this.f110089b;
    }

    /* renamed from: a */
    public List<C29181h> m117181a() {
        return this.f110088a;
    }
}

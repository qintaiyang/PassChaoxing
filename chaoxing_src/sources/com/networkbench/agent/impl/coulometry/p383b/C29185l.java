package com.networkbench.agent.impl.coulometry.p383b;

import com.networkbench.agent.impl.coulometry.p380a.p381a.C29162a;
import com.networkbench.agent.impl.coulometry.p380a.p381a.EnumC29164c;
import com.networkbench.agent.impl.coulometry.p384c.AbstractC29213g;
import com.networkbench.agent.impl.coulometry.p384c.C29208d;
import com.networkbench.agent.impl.coulometry.p384c.p388d.C29209a;
import com.networkbench.agent.impl.harvest.p406a.p407a.C29406b;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.b.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29185l extends AbstractC29175b {

    /* renamed from: a */
    C29182i f110108a;

    /* renamed from: b */
    C29183j f110109b;

    /* renamed from: c */
    AbstractC29213g f110110c;

    /* renamed from: a */
    public AbstractC29213g m117201a() {
        return this.f110110c;
    }

    /* renamed from: a */
    public void m117203a(C29208d c29208d) {
        this.f110108a.m117192a(c29208d.f110143f);
    }

    /* renamed from: c */
    public void m117204c() {
        this.f110109b.m117196a(new C29181h(System.currentTimeMillis(), System.currentTimeMillis()));
    }

    public C29185l(C29162a c29162a, C29406b c29406b) {
        super(c29162a, c29406b);
        this.f110110c = new C29209a(C29705p.m119822v().m119833K().getApplicationContext(), this);
        this.f110108a = new C29182i(c29406b.m118386f(), c29162a, EnumC29164c.WAKE_LOCKS_IN_10_MINUTES_EXCEEDED);
        this.f110109b = new C29183j(c29406b.m118384e() * 1000, c29162a, EnumC29164c.WAKE_LOCK_DURATION_IN_10_MINUTES_EXCEEDED);
    }

    /* renamed from: a */
    public void m117202a(long j11, long j12, C29208d c29208d) {
        this.f110075d.m117182a(new C29181h(j12, j11));
        this.f110077f.set(this.f110075d.m117183b());
        if (!c29208d.f110144g && j11 - c29208d.f110138a >= this.f110082k.m118382d() * 1000) {
            this.f110081j.m117087a(EnumC29164c.SINGLE_WAKE_LOCK_DURATION_EXCEEDED, c29208d.f110143f);
            C29245h.m117499z("超过异常阈值(" + (this.f110082k.m118382d() * 1000) + "), 单次 wakeLockDuration :" + (j11 - c29208d.f110138a));
            c29208d.f110144g = true;
        } else if (c29208d.f110144g) {
            C29245h.m117499z("已经触发过异常, 单次 wakeLockDuration :" + (j11 - c29208d.f110138a));
        } else {
            C29245h.m117499z("没有超过异常阈值(" + (this.f110082k.m118382d() * 1000) + "), 单次 wakeLockDuration :" + (j11 - c29208d.f110138a));
        }
        this.f110109b.m117196a(c29208d.m117240b());
    }

    @Override // com.networkbench.agent.impl.coulometry.p383b.InterfaceC29177d
    /* renamed from: a */
    public void mo117160a(boolean z11) {
        ConcurrentHashMap<Integer, C29208d> concurrentHashMapM117206a = m117201a().m117247a().m117206a();
        for (C29208d c29208d : concurrentHashMapM117206a.values()) {
            if (c29208d != null) {
                c29208d.f110140c = System.currentTimeMillis();
                m117202a(System.currentTimeMillis(), c29208d.f110139b, c29208d);
                c29208d.f110139b = System.currentTimeMillis();
            }
        }
        if (z11) {
            concurrentHashMapM117206a.clear();
            this.f110108a.m117193b();
            this.f110109b.m117195a();
        }
    }

    @Override // com.networkbench.agent.impl.coulometry.p383b.AbstractC29175b
    /* renamed from: b */
    public void mo117161b() {
    }
}

package com.networkbench.agent.impl.coulometry.p383b;

import com.networkbench.agent.impl.coulometry.p380a.p381a.C29162a;
import com.networkbench.agent.impl.coulometry.p380a.p381a.EnumC29164c;
import com.networkbench.agent.impl.coulometry.p384c.AbstractC29213g;
import com.networkbench.agent.impl.coulometry.p384c.C29208d;
import com.networkbench.agent.impl.coulometry.p384c.p385a.C29187a;
import com.networkbench.agent.impl.harvest.p406a.p407a.C29406b;
import com.networkbench.agent.impl.util.C29705p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29174a extends AbstractC29175b {

    /* renamed from: a */
    C29182i f110072a;

    /* renamed from: b */
    C29182i f110073b;

    /* renamed from: c */
    C29187a f110074c;

    /* renamed from: a */
    public AbstractC29213g m117158a() {
        return this.f110074c;
    }

    /* renamed from: a */
    public void m117159a(C29208d c29208d) {
        if (c29208d.f110141d == 0 && !c29208d.f110144g) {
            this.f110073b.m117192a(c29208d.f110143f);
            c29208d.f110144g = true;
        }
        if (!c29208d.f110145h) {
            this.f110072a.m117192a(c29208d.f110143f);
            c29208d.f110145h = true;
        }
        m117162c();
    }

    /* renamed from: c */
    public void m117162c() {
        this.f110078g.incrementAndGet();
    }

    public C29174a(C29162a c29162a, C29406b c29406b) {
        super(c29162a, c29406b);
        this.f110081j = c29162a;
        this.f110074c = new C29187a(C29705p.m119822v().m119833K(), this);
        this.f110072a = new C29182i(c29406b.m118390h(), this.f110081j, EnumC29164c.ALARMS_IN_10_MINUTES_EXCEEDED);
        this.f110073b = new C29182i(c29406b.m118388g(), this.f110081j, EnumC29164c.WAKE_UP_ALARMS_IN_10_MINUTES_EXCEEDED);
    }

    @Override // com.networkbench.agent.impl.coulometry.p383b.InterfaceC29177d
    /* renamed from: a */
    public void mo117160a(boolean z11) {
        if (z11) {
            m117158a().m117247a().m117206a().clear();
            this.f110072a.m117193b();
            this.f110073b.m117193b();
        }
    }

    @Override // com.networkbench.agent.impl.coulometry.p383b.AbstractC29175b
    /* renamed from: b */
    public void mo117161b() {
    }
}

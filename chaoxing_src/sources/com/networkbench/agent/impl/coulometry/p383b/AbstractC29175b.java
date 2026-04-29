package com.networkbench.agent.impl.coulometry.p383b;

import com.networkbench.agent.impl.coulometry.p380a.p381a.C29162a;
import com.networkbench.agent.impl.harvest.p406a.p407a.C29406b;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29175b implements InterfaceC29177d {

    /* renamed from: j */
    protected C29162a f110081j;

    /* renamed from: k */
    protected C29406b f110082k;

    /* renamed from: e */
    protected AtomicLong f110076e = new AtomicLong(0);

    /* renamed from: f */
    protected AtomicLong f110077f = new AtomicLong(0);

    /* renamed from: g */
    protected AtomicInteger f110078g = new AtomicInteger(0);

    /* renamed from: d */
    protected C29180g f110075d = new C29180g();

    /* renamed from: h */
    protected long f110079h = System.currentTimeMillis();

    /* renamed from: i */
    protected long f110080i = System.currentTimeMillis();

    /* renamed from: b */
    public abstract void mo117161b();

    /* renamed from: d */
    public long m117163d() {
        return this.f110076e.get();
    }

    /* renamed from: e */
    public long m117164e() {
        return this.f110078g.get();
    }

    /* renamed from: f */
    public long m117165f() {
        return this.f110077f.get();
    }

    @Override // com.networkbench.agent.impl.coulometry.p383b.InterfaceC29177d
    /* renamed from: h */
    public void mo117167h() {
        this.f110076e.set(0L);
        this.f110077f.set(0L);
        this.f110078g.set(0);
        C29180g c29180g = this.f110075d;
        if (c29180g != null) {
            c29180g.m117181a().clear();
        }
    }

    public AbstractC29175b(C29162a c29162a, C29406b c29406b) {
        this.f110081j = c29162a;
        this.f110082k = c29406b;
    }

    @Override // com.networkbench.agent.impl.coulometry.p383b.InterfaceC29177d
    /* renamed from: g */
    public void mo117166g() {
        mo117161b();
    }
}

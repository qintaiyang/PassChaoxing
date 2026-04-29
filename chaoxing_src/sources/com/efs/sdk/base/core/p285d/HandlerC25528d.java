package com.efs.sdk.base.core.p285d;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p285d.C25530f;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class HandlerC25528d extends AbstractHandlerC25525a {

    /* renamed from: d */
    private AtomicInteger f97230d = new AtomicInteger(0);

    /* renamed from: e */
    private AtomicInteger f97231e = new AtomicInteger(0);

    /* renamed from: b */
    public AtomicInteger f97228b = new AtomicInteger(0);

    /* renamed from: f */
    private AtomicInteger f97232f = new AtomicInteger(0);

    /* renamed from: c */
    public AtomicInteger f97229c = new AtomicInteger(0);

    @Override // com.efs.sdk.base.core.p285d.AbstractHandlerC25525a
    /* renamed from: a */
    public final void mo104338a() {
        if ((this.f97230d.get() == 0 && this.f97231e.get() == 0 && this.f97228b.get() == 0 && this.f97229c.get() == 0 && this.f97232f.get() == 0) || this.f97218a == null || !ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            return;
        }
        ControllerCenter controllerCenter = this.f97218a;
        int i11 = this.f97230d.get();
        int i12 = this.f97231e.get();
        int i13 = this.f97228b.get();
        int i14 = this.f97229c.get();
        int i15 = this.f97232f.get();
        C25526b c25526b = new C25526b("efs_core", "lf_st", C25530f.a.f97237a.f97233a.f97227c);
        c25526b.put("create_cnt", Integer.valueOf(i11));
        c25526b.put("cache_cnt", Integer.valueOf(i12));
        c25526b.put("req_cnt", Integer.valueOf(i13));
        c25526b.put("err_cnt", Integer.valueOf(i14));
        c25526b.put("expire_cnt", Integer.valueOf(i15));
        this.f97230d.addAndGet(i11 * (-1));
        this.f97231e.addAndGet(i12 * (-1));
        this.f97228b.addAndGet(i13 * (-1));
        this.f97229c.addAndGet(i14 * (-1));
        this.f97232f.addAndGet(i15 * (-1));
        controllerCenter.send(c25526b);
    }

    /* renamed from: b */
    public final void m104339b() {
        this.f97230d.incrementAndGet();
    }

    /* renamed from: c */
    public final void m104340c() {
        this.f97231e.incrementAndGet();
    }

    /* renamed from: d */
    public final void m104341d() {
        this.f97232f.incrementAndGet();
    }
}

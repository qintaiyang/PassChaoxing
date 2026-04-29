package com.networkbench.agent.impl.coulometry.p384c;

import android.content.Context;
import com.networkbench.agent.impl.coulometry.p383b.AbstractC29175b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29212f {

    /* renamed from: a */
    protected AbstractC29186a f110149a;

    /* renamed from: b */
    protected Context f110150b;

    /* renamed from: a */
    public AbstractC29186a m117247a() {
        return this.f110149a;
    }

    /* renamed from: a */
    public abstract AbstractC29186a mo117208a(AbstractC29175b abstractC29175b);

    /* renamed from: b */
    public abstract void mo117209b();

    public AbstractC29212f(Context context, AbstractC29175b abstractC29175b) {
        this.f110150b = context;
        this.f110149a = mo117208a(abstractC29175b);
        mo117209b();
    }
}

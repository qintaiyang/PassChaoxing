package com.networkbench.agent.impl.coulometry.p384c.p387c;

import android.content.Context;
import android.os.Build;
import com.networkbench.agent.impl.coulometry.p383b.C29184k;
import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.p430b.C29688c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29195c {

    /* renamed from: a */
    InterfaceC29193a f110133a;

    /* renamed from: a */
    public void m117224a() {
        if (this.f110133a != null) {
            C29688c.m119730a().m119733a(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.coulometry.c.c.c.1
                @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
                public void tryCatchRun() {
                    C29195c.this.f110133a.mo117220a();
                }
            });
        }
    }

    /* renamed from: b */
    public long m117225b() {
        return this.f110133a.mo117221b();
    }

    public C29195c(Context context, C29184k c29184k) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f110133a = new C29194b();
        } else {
            this.f110133a = new C29196d();
        }
    }
}

package com.huawei.hmf.tasks.p304a;

import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import java.util.concurrent.ExecutionException;

/* renamed from: com.huawei.hmf.tasks.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27231e<TResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TResult> {

    /* renamed from: a */
    private final Object f102479a = new Object();

    /* renamed from: b */
    private final int f102480b;

    /* renamed from: c */
    private final C27235i<Void> f102481c;

    /* renamed from: d */
    private int f102482d;

    /* renamed from: e */
    private Exception f102483e;

    /* renamed from: f */
    private boolean f102484f;

    /* renamed from: a */
    private void m109383a() {
        if (this.f102482d >= this.f102480b) {
            if (this.f102483e != null) {
                this.f102481c.m109393a(new ExecutionException("a task failed", this.f102483e));
            } else if (this.f102484f) {
                this.f102481c.m109395a();
            } else {
                this.f102481c.m109394a((C27235i<Void>) null);
            }
        }
    }

    @Override // com.huawei.hmf.tasks.OnCanceledListener
    public final void onCanceled() {
        synchronized (this.f102479a) {
            this.f102482d++;
            this.f102484f = true;
            m109383a();
        }
    }

    @Override // com.huawei.hmf.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        synchronized (this.f102479a) {
            this.f102482d++;
            this.f102483e = exc;
            m109383a();
        }
    }

    @Override // com.huawei.hmf.tasks.OnSuccessListener
    public final void onSuccess(TResult tresult) {
        synchronized (this.f102479a) {
            this.f102482d++;
            m109383a();
        }
    }

    public C27231e(int i11, C27235i<Void> c27235i) {
        this.f102480b = i11;
        this.f102481c = c27235i;
    }
}

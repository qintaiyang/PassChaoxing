package com.huawei.hmf.tasks.p304a;

import com.huawei.hmf.tasks.CancellationToken;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.huawei.hmf.tasks.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27229c extends CancellationToken {

    /* renamed from: a */
    public final List<Runnable> f102471a = new ArrayList();

    /* renamed from: b */
    public final Object f102472b = new Object();

    /* renamed from: c */
    public boolean f102473c = false;

    @Override // com.huawei.hmf.tasks.CancellationToken
    public final boolean isCancellationRequested() {
        return this.f102473c;
    }

    @Override // com.huawei.hmf.tasks.CancellationToken
    public final CancellationToken register(Runnable runnable) {
        synchronized (this.f102472b) {
            try {
                if (this.f102473c) {
                    runnable.run();
                } else {
                    this.f102471a.add(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }
}

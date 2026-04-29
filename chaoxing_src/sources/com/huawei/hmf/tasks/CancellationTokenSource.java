package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.p304a.C27229c;
import java.util.Iterator;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CancellationTokenSource {
    private C27229c impl = new C27229c();

    public void cancel() {
        C27229c c27229c = this.impl;
        if (c27229c.f102473c) {
            return;
        }
        synchronized (c27229c.f102472b) {
            try {
                c27229c.f102473c = true;
                Iterator<Runnable> it = c27229c.f102471a.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public CancellationToken getToken() {
        return this.impl;
    }
}

package com.baidu.mshield.p136x0.p138d.p139h;

import android.annotation.TargetApi;
import com.baidu.mshield.p136x0.p138d.C4555d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(9)
/* renamed from: com.baidu.mshield.x0.d.h.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4560b implements InterfaceRunnableC4559a<AbstractC4560b> {

    /* renamed from: a */
    public int f12674a;

    public AbstractC4560b() {
        this(5);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC4560b abstractC4560b) {
        try {
            return abstractC4560b.f12674a - this.f12674a;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return 0;
        }
    }

    /* renamed from: a */
    public abstract void mo12281a();

    public AbstractC4560b(int i9) {
        this.f12674a = i9;
    }

    @Override // java.lang.Runnable
    public void run() {
        mo12281a();
    }
}

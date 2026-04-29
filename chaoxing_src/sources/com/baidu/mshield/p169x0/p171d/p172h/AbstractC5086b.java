package com.baidu.mshield.p169x0.p171d.p172h;

import android.annotation.TargetApi;
import com.baidu.mshield.p169x0.p171d.C5081d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(9)
/* renamed from: com.baidu.mshield.x0.d.h.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5086b implements InterfaceRunnableC5085a<AbstractC5086b> {

    /* renamed from: a */
    public int f14401a;

    public AbstractC5086b() {
        this(5);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC5086b abstractC5086b) {
        try {
            return abstractC5086b.f14401a - this.f14401a;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return 0;
        }
    }

    /* renamed from: a */
    public abstract void mo15562a();

    public AbstractC5086b(int i11) {
        this.f14401a = i11;
    }

    @Override // java.lang.Runnable
    public void run() {
        mo15562a();
    }
}

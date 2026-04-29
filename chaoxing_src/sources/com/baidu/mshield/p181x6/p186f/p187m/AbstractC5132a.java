package com.baidu.mshield.p181x6.p186f.p187m;

import android.annotation.TargetApi;
import com.baidu.mshield.p181x6.p186f.C5125f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(9)
/* renamed from: com.baidu.mshield.x6.f.m.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5132a implements InterfaceRunnableC5135d<AbstractC5132a> {

    /* renamed from: a */
    public int f14532a;

    public AbstractC5132a() {
        this(5);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC5132a abstractC5132a) {
        try {
            return abstractC5132a.f14532a - this.f14532a;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return 0;
        }
    }

    /* renamed from: a */
    public abstract void mo15927a();

    public AbstractC5132a(int i11) {
        this.f14532a = i11;
    }

    @Override // java.lang.Runnable
    public void run() {
        mo15927a();
    }
}

package com.baidu.mshield.p148x6.p153f.p154m;

import android.annotation.TargetApi;
import com.baidu.mshield.p148x6.p153f.C4599f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(9)
/* renamed from: com.baidu.mshield.x6.f.m.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4606a implements InterfaceRunnableC4609d<AbstractC4606a> {

    /* renamed from: a */
    public int f12805a;

    public AbstractC4606a() {
        this(5);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC4606a abstractC4606a) {
        try {
            return abstractC4606a.f12805a - this.f12805a;
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return 0;
        }
    }

    /* renamed from: a */
    public abstract void mo12646a();

    public AbstractC4606a(int i9) {
        this.f12805a = i9;
    }

    @Override // java.lang.Runnable
    public void run() {
        mo12646a();
    }
}

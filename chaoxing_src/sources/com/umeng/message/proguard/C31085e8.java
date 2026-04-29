package com.umeng.message.proguard;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.e8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31085e8 extends AbstractC31062c7 {
    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: a */
    public final String mo126687a() {
        return "fb";
    }

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: a */
    public final void mo126688a(Activity activity) {
        Activity activity2;
        WeakReference weakReference;
        C31089f1 c31089f1;
        try {
            WeakReference weakReference2 = AbstractC31082e5.f119877b;
            if ((weakReference2 == null || (activity2 = (Activity) weakReference2.get()) == null || activity2 != activity || (weakReference = AbstractC31082e5.f119880e.f119883a) == null || (c31089f1 = (C31089f1) weakReference.get()) == null) ? false : c31089f1.f119895c.isShown()) {
                AbstractC31082e5.m126710a(activity);
            }
        } catch (Throwable unused) {
        }
        C31063c8.f119840g.m126696b().f119839a.remove(this);
    }
}

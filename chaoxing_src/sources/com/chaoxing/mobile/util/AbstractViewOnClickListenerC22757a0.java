package com.chaoxing.mobile.util;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Calendar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.util.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractViewOnClickListenerC22757a0 implements View.OnClickListener {

    /* renamed from: b */
    public static final int f84118b = 1000;

    /* renamed from: a */
    public long f84119a = 0;

    /* renamed from: a */
    public abstract void m91287a(View v11);

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis - this.f84119a > 1000) {
            this.f84119a = timeInMillis;
            m91287a(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

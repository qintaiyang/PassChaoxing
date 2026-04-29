package com.chaoxing.mobile.office.utils;

import android.view.View;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Calendar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.office.utils.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class AbstractViewOnClickListenerC20080b1 implements View.OnClickListener {

    /* renamed from: b */
    public static final int f73728b = 2000;

    /* renamed from: a */
    public long f73729a = 0;

    /* renamed from: a */
    public abstract void mo78339a(View v11);

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis - this.f73729a > C23470c.f86893b) {
            this.f73729a = timeInMillis;
            mo78339a(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

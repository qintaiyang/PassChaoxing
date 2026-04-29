package com.coralline.sea01;

import android.os.CountDownTimer;
import android.widget.TextView;
import com.bangcle.everisk.core.ActivityC5393c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.coralline.sea01.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RunnableC25303d implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ActivityC5393c f96336a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC25303d(ActivityC5393c activityC5393c) {
        this.f96336a = activityC5393c;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ActivityC5393c activityC5393c = this.f96336a;
        CountDownTimer countDownTimer = activityC5393c.f15534j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        TextView textView = activityC5393c.f15535k;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "将在 %d 秒后自动退出", 10));
        }
        CountDownTimerC25307e countDownTimerC25307e = new CountDownTimerC25307e(activityC5393c, 10000L, 100L);
        activityC5393c.f15534j = countDownTimerC25307e;
        countDownTimerC25307e.start();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}

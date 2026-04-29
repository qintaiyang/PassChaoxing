package com.chaoxing.pickerview.lib;

import android.os.Handler;
import android.os.Message;
import com.chaoxing.pickerview.lib.WheelView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.pickerview.lib.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class HandlerC23494c extends Handler {
    public static final int WHAT_INVALIDATE_LOOP_VIEW = 1000;
    public static final int WHAT_ITEM_SELECTED = 3000;
    public static final int WHAT_SMOOTH_SCROLL = 2000;
    final WheelView loopview;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public HandlerC23494c(WheelView loopview) {
        this.loopview = loopview;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = msg.what;
        if (i11 != 1000) {
            if (i11 != 2000) {
                if (i11 == 3000) {
                    this.loopview.m94420l();
                }
            } else {
                this.loopview.m94424p(WheelView.ACTION.FLING);
            }
        } else {
            this.loopview.invalidate();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}

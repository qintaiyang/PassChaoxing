package cv;

import android.os.Handler;
import android.os.Message;
import com.contrarywind.view.WheelView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: cv.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class HandlerC32303b extends Handler {
    public static final int WHAT_INVALIDATE_LOOP_VIEW = 1000;
    public static final int WHAT_ITEM_SELECTED = 3000;
    public static final int WHAT_SMOOTH_SCROLL = 2000;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private final WheelView wheelView;

    public HandlerC32303b(WheelView wheelView) {
        this.wheelView = wheelView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = message.what;
        if (i11 != 1000) {
            if (i11 != 2000) {
                if (i11 == 3000) {
                    this.wheelView.m103467o();
                }
            } else {
                this.wheelView.m103472t(WheelView.ACTION.FLING);
            }
        } else {
            this.wheelView.invalidate();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}

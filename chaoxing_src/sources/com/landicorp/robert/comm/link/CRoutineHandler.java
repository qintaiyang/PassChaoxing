package com.landicorp.robert.comm.link;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CRoutineHandler extends Handler {
    public static final int EVENT_PLAY_INIT_FAIL = -4;
    public static final int EVENT_PLAY_WRITE_COMPLETE = 0;
    public static final int EVENT_PLAY_WRITE_FAIL = -1;
    public static final int EVENT_RECORD_INIT_FAIL = -2;
    public static final int EVENT_RECORD_READ_FAIL = -3;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public CRoutineHandler() {
    }

    public CRoutineHandler(Handler.Callback callback) {
        super(callback);
    }

    public CRoutineHandler(Looper looper, Handler.Callback callback) {
        super(looper, callback);
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        super.dispatchMessage(message);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        super.handleMessage(message);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j11) {
        return super.sendMessageAtTime(message, j11);
    }

    @Override // android.os.Handler
    public String toString() {
        return super.toString();
    }

    public CRoutineHandler(Looper looper) {
        super(looper);
    }
}

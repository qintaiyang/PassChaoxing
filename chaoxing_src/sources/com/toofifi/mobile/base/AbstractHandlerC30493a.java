package com.toofifi.mobile.base;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.Fragment;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.base.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractHandlerC30493a extends Handler {
    protected WeakReference<Object> WeakReference;
    private boolean isGone;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    private AbstractHandlerC30493a() {
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws IOException {
        String str;
        boolean zIsRemoving;
        NBSRunnableInstrumentation.preRunMethod(this);
        WeakReference<Object> weakReference = this.WeakReference;
        if (weakReference == null || weakReference.get() == null) {
            str = "WeakReference == null || WeakReference.get() == null";
        } else {
            if (this.WeakReference.get() instanceof Activity) {
                zIsRemoving = ((Activity) this.WeakReference.get()).isFinishing();
            } else {
                if (!(this.WeakReference.get() instanceof Fragment)) {
                    RuntimeException runtimeException = new RuntimeException("not is activity or fragment Handler");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw runtimeException;
                }
                zIsRemoving = ((Fragment) this.WeakReference.get()).isRemoving();
            }
            this.isGone = zIsRemoving;
            if (!this.isGone) {
                handleMessage(message, message.what);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
            str = "Activity or fragment is gone";
        }
        C30685a.m124434d(str);
        handleMessage(message, -1);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public abstract void handleMessage(Message message, int i11);

    public AbstractHandlerC30493a(Object obj) {
        this.WeakReference = new WeakReference<>(obj);
    }
}

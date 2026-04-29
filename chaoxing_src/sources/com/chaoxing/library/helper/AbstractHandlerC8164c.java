package com.chaoxing.library.helper;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.Fragment;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.library.helper.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractHandlerC8164c<T> extends Handler {
    private final WeakReference<T> mWeakReference;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public AbstractHandlerC8164c(T referent) {
        this.mWeakReference = new WeakReference<>(referent);
    }

    private boolean isReferentDestroyed() {
        return isReferentDestroyed(this.mWeakReference.get());
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (!isReferentDestroyed()) {
            handleMessage(this.mWeakReference.get(), msg);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } else {
            this.mWeakReference.clear();
            removeCallbacksAndMessages(null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public abstract void handleMessage(T referent, Message msg);

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isReferentDestroyed(T referent) {
        if (referent == 0) {
            return true;
        }
        if (referent instanceof Activity) {
            Activity activity = (Activity) referent;
            activity.isDestroyed();
            return activity.isFinishing();
        }
        if (referent instanceof Fragment) {
            Fragment fragment = (Fragment) referent;
            return !fragment.isAdded() || fragment.isDetached();
        }
        if (!(referent instanceof android.app.Fragment)) {
            return false;
        }
        android.app.Fragment fragment2 = (android.app.Fragment) referent;
        return !fragment2.isAdded() || fragment2.isDetached();
    }

    public AbstractHandlerC8164c(T referent, Handler.Callback callback) {
        super(callback);
        this.mWeakReference = new WeakReference<>(referent);
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message msg, long uptimeMillis) {
        if (isReferentDestroyed()) {
            return false;
        }
        return super.sendMessageAtTime(msg, uptimeMillis);
    }

    public AbstractHandlerC8164c(T referent, Looper looper) {
        super(looper);
        this.mWeakReference = new WeakReference<>(referent);
    }

    public AbstractHandlerC8164c(T referent, Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.mWeakReference = new WeakReference<>(referent);
    }
}

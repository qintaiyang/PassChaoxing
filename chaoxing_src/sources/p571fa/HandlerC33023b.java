package p571fa;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: fa.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class HandlerC33023b extends Handler {
    private final LifecycleOwner lifecycleOwner;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public HandlerC33023b(@NonNull LifecycleOwner lifecycleOwner) {
        this(lifecycleOwner, Looper.getMainLooper());
    }

    public HandlerC33023b(@NonNull LifecycleOwner lifecycleOwner, @NonNull Looper looper) {
        super(looper);
        this.lifecycleOwner = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: fa.a
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                HandlerC33023b.m134254a(this.f127181a, lifecycleOwner2, event);
            }
        });
    }

    @Override // android.os.Handler
    public void dispatchMessage(@NonNull Message msg) {
        if (this.lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            super.dispatchMessage(msg);
        }
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(@NonNull Message msg, long uptimeMillis) {
        if (this.lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
            return super.sendMessageAtTime(msg, uptimeMillis);
        }
        return false;
    }

    /* renamed from: a */
    public static /* synthetic */ void m134254a(HandlerC33023b handlerC33023b, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        handlerC33023b.getClass();
        if (event == Lifecycle.Event.ON_DESTROY) {
            handlerC33023b.removeCallbacksAndMessages(null);
        }
    }
}

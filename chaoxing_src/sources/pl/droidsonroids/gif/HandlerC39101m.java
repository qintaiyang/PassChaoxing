package pl.droidsonroids.gif;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: pl.droidsonroids.gif.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class HandlerC39101m extends Handler {
    static final int MSG_TYPE_INVALIDATION = -1;
    private final WeakReference<C39093e> mDrawableRef;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public HandlerC39101m(C39093e c39093e) {
        super(Looper.getMainLooper());
        this.mDrawableRef = new WeakReference<>(c39093e);
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39093e c39093e = this.mDrawableRef.get();
        if (c39093e == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (message.what == -1) {
            c39093e.invalidateSelf();
        } else {
            Iterator<InterfaceC39089a> it = c39093e.f142169h.iterator();
            while (it.hasNext()) {
                it.next().m159118a(message.what);
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}

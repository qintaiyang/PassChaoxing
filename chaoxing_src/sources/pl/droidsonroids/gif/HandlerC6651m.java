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
public class HandlerC6651m extends Handler {
    static final int MSG_TYPE_INVALIDATION = -1;
    private final WeakReference<C6643e> mDrawableRef;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public HandlerC6651m(C6643e c6643e) {
        super(Looper.getMainLooper());
        this.mDrawableRef = new WeakReference<>(c6643e);
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C6643e c6643e = this.mDrawableRef.get();
        if (c6643e == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (message.what == -1) {
            c6643e.invalidateSelf();
        } else {
            Iterator<InterfaceC6639a> it = c6643e.f20041h.iterator();
            while (it.hasNext()) {
                it.next().m21854a(message.what);
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}

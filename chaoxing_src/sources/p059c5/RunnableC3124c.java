package p059c5;

import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: c5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC3124c implements Runnable {
    private a mCallback;
    private final int mVolumeCount;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final List<Integer> mVolumeList = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c5.c$a */
    public interface a {
        /* renamed from: b */
        void mo5148b();
    }

    public RunnableC3124c(int volumeCount) {
        this.mVolumeCount = volumeCount;
    }

    /* renamed from: a */
    public static /* synthetic */ void m5147a(RunnableC3124c runnableC3124c, int i11) {
        if (i11 > 20) {
            runnableC3124c.mVolumeList.clear();
            return;
        }
        runnableC3124c.mVolumeList.add(Integer.valueOf(i11));
        if (runnableC3124c.mVolumeList.size() >= runnableC3124c.mVolumeCount) {
            runnableC3124c.autoEnd();
        }
    }

    public void setCallback(a callback) {
        this.mCallback = callback;
    }

    public void stopCheck() {
        this.mVolumeList.clear();
        this.mHandler.removeCallbacks(this);
    }

    public void timeCheck() {
        this.mHandler.removeCallbacks(this);
        this.mHandler.postDelayed(this, 3000L);
    }

    public void voiceCheck(final int db2) {
        this.mHandler.post(new Runnable() { // from class: c5.b
            @Override // java.lang.Runnable
            public final void run() {
                RunnableC3124c.m5147a(this.f3731a, db2);
            }
        });
    }

    private void autoEnd() {
        stopCheck();
        a aVar = this.mCallback;
        if (aVar != null) {
            aVar.mo5148b();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        autoEnd();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}

package p029c5;

import android.os.Handler;
import android.os.Looper;
import com.alipay.sdk.app.PayTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: c5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC2675c implements Runnable {
    private a mCallback;
    private final int mVolumeCount;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final List<Integer> mVolumeList = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c5.c$a */
    public interface a {
        /* renamed from: b */
        void mo2187b();
    }

    public RunnableC2675c(int volumeCount) {
        this.mVolumeCount = volumeCount;
    }

    /* renamed from: a */
    public static /* synthetic */ void m2186a(RunnableC2675c runnableC2675c, int i9) {
        if (i9 > 20) {
            runnableC2675c.mVolumeList.clear();
            return;
        }
        runnableC2675c.mVolumeList.add(Integer.valueOf(i9));
        if (runnableC2675c.mVolumeList.size() >= runnableC2675c.mVolumeCount) {
            runnableC2675c.autoEnd();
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
        this.mHandler.postDelayed(this, PayTask.f7964j);
    }

    public void voiceCheck(final int db) {
        this.mHandler.post(new Runnable() { // from class: c5.b
            @Override // java.lang.Runnable
            public final void run() {
                RunnableC2675c.m2186a(this.f2224a, db);
            }
        });
    }

    private void autoEnd() {
        stopCheck();
        a aVar = this.mCallback;
        if (aVar != null) {
            aVar.mo2187b();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        autoEnd();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}

package androidx.test.internal.runner.listener;

import android.util.Log;
import org.junit.runner.Description;
import org.junit.runner.notification.RunListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class DelayInjector extends RunListener {
    private final int delayMsec;

    private void delay() throws InterruptedException {
        try {
            Thread.sleep(this.delayMsec);
        } catch (InterruptedException e11) {
            Log.e("DelayInjector", "interrupted", e11);
        }
    }

    public DelayInjector(int delayMsec) {
        this.delayMsec = delayMsec;
    }

    @Override // org.junit.runner.notification.RunListener
    public void testFinished(Description description) throws Exception {
        delay();
    }

    @Override // org.junit.runner.notification.RunListener
    public void testRunStarted(Description description) throws Exception {
        delay();
    }
}

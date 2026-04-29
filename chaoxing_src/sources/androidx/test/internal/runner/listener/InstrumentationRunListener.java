package androidx.test.internal.runner.listener;

import android.app.Instrumentation;
import android.os.Bundle;
import java.io.PrintStream;
import org.junit.runner.Result;
import org.junit.runner.notification.RunListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class InstrumentationRunListener extends RunListener {
    private Instrumentation instr;

    public Instrumentation getInstrumentation() {
        return this.instr;
    }

    public void sendString(String msg) {
        Bundle bundle = new Bundle();
        bundle.putString("stream", msg);
        sendStatus(0, bundle);
    }

    public void setInstrumentation(Instrumentation instr) {
        this.instr = instr;
    }

    public void sendStatus(int code, Bundle bundle) {
        getInstrumentation().sendStatus(code, bundle);
    }

    public void instrumentationRunFinished(PrintStream streamResult, Bundle resultBundle, Result junitResults) {
    }
}

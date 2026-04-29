package androidx.test.internal.runner.listener;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.tracing.Trace;
import org.junit.runner.Description;
import org.junit.runner.notification.RunListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class TraceRunListener extends RunListener {
    private static final int MAX_SECTION_NAME_LEN = 127;
    private static final String TAG = "TraceRunListener";
    private Thread startedThread = null;

    @NonNull
    private static String sanitizeSpanName(@NonNull String name) {
        if (name.length() > 127) {
            Log.w(TAG, "Span name exceeds limits: " + name);
            return name.substring(0, 127);
        }
        return name;
    }

    @Override // org.junit.runner.notification.RunListener
    public void testFinished(Description description) throws Exception {
        if (Thread.currentThread().equals(this.startedThread)) {
            Trace.endSection();
        } else {
            Log.e("TraceRunListener", "testFinished called on different thread than testStarted");
        }
        this.startedThread = null;
    }

    @Override // org.junit.runner.notification.RunListener
    public void testStarted(Description description) throws Exception {
        String simpleName;
        this.startedThread = Thread.currentThread();
        String methodName = "None";
        if (description.getTestClass() == null) {
            simpleName = "None";
        } else {
            simpleName = description.getTestClass().getSimpleName();
        }
        if (description.getMethodName() != null) {
            methodName = description.getMethodName();
        }
        Trace.beginSection(sanitizeSpanName(simpleName + "#" + methodName));
    }
}

package androidx.test.internal.util;

import android.app.Instrumentation;
import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class AndroidRunnerParams {
    private final Bundle bundle;
    private final boolean ignoreSuiteMethods;
    private final Instrumentation instrumentation;
    private final long perTestTimeout;
    private final boolean skipExecution;

    @Deprecated
    public AndroidRunnerParams(Instrumentation instrumentation, Bundle bundle, boolean skipExecution, long perTestTimeout, boolean ignoreSuiteMethods) {
        this.instrumentation = instrumentation;
        this.bundle = bundle;
        this.skipExecution = skipExecution;
        this.perTestTimeout = perTestTimeout;
        this.ignoreSuiteMethods = ignoreSuiteMethods;
    }

    public Bundle getBundle() {
        return this.bundle;
    }

    public Instrumentation getInstrumentation() {
        return this.instrumentation;
    }

    public long getPerTestTimeout() {
        return this.perTestTimeout;
    }

    public boolean isIgnoreSuiteMethods() {
        return this.ignoreSuiteMethods;
    }

    @Deprecated
    public boolean isSkipExecution() {
        return this.skipExecution;
    }

    public AndroidRunnerParams(Instrumentation instrumentation, Bundle bundle, long perTestTimeout, boolean ignoreSuiteMethods) {
        this.instrumentation = instrumentation;
        this.bundle = bundle;
        this.skipExecution = false;
        this.perTestTimeout = perTestTimeout;
        this.ignoreSuiteMethods = ignoreSuiteMethods;
    }
}

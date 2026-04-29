package androidx.test.espresso;

import androidx.test.internal.platform.util.TestOutputEmitter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class InjectEventSecurityException extends androidx.test.platform.p026ui.InjectEventSecurityException implements EspressoException {
    public InjectEventSecurityException(String str) {
        super(str);
        dumpThreads();
    }

    private void dumpThreads() {
        TestOutputEmitter.dumpThreadStates("ThreadState-InjectEventSecurityException.txt");
    }

    public InjectEventSecurityException(String str, Throwable th2) {
        super(str, th2);
        dumpThreads();
    }

    public InjectEventSecurityException(Throwable th2) {
        super(th2);
        dumpThreads();
    }
}

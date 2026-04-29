package androidx.test.internal.runner.junit3;

import android.app.Instrumentation;
import android.os.Bundle;
import android.test.AndroidTestCase;
import android.test.InstrumentationTestCase;
import java.util.concurrent.TimeoutException;
import junit.framework.AbstractC35217g;
import junit.framework.AssertionFailedError;
import junit.framework.C35220j;
import junit.framework.InterfaceC35215e;
import junit.framework.InterfaceC35216f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class AndroidTestResult extends DelegatingTestResult {
    private final Bundle bundle;
    private final Instrumentation instr;
    private long timeout;

    @Override // junit.framework.C35220j
    public void run(final AbstractC35217g test) {
        if (test instanceof AndroidTestCase) {
            ((AndroidTestCase) test).setContext(this.instr.getTargetContext());
        }
        if (test instanceof InstrumentationTestCase) {
            ((InstrumentationTestCase) test).injectInstrumentation(this.instr);
        }
        super.run(test);
    }

    public void setCurrentTimeout(long timeout) {
        this.timeout = timeout;
    }

    public AndroidTestResult(Bundle bundle, Instrumentation instr, C35220j result) {
        super(result);
        this.bundle = bundle;
        this.instr = instr;
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestResult, junit.framework.C35220j
    public void runProtected(final InterfaceC35216f test, InterfaceC35215e p11) {
        try {
            p11.mo140043a();
        } catch (InterruptedException unused) {
            super.addError(test, new TimeoutException(String.format("Test timed out after %d milliseconds", Long.valueOf(this.timeout))));
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (AssertionFailedError e12) {
            super.addFailure(test, e12);
        } catch (Throwable th2) {
            super.addError(test, th2);
        }
    }
}

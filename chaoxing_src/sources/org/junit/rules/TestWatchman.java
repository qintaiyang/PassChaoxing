package org.junit.rules;

import org.junit.internal.AssumptionViolatedException;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TestWatchman implements MethodRule {
    @Override // org.junit.rules.MethodRule
    public Statement apply(final Statement statement, final FrameworkMethod frameworkMethod, Object obj) {
        return new Statement() { // from class: org.junit.rules.TestWatchman.1
            @Override // org.junit.runners.model.Statement
            public void evaluate() throws Throwable {
                TestWatchman.this.starting(frameworkMethod);
                try {
                    try {
                        try {
                            statement.evaluate();
                            TestWatchman.this.succeeded(frameworkMethod);
                            TestWatchman.this.finished(frameworkMethod);
                        } catch (AssumptionViolatedException e11) {
                            throw e11;
                        }
                    } catch (Throwable th2) {
                        TestWatchman.this.failed(th2, frameworkMethod);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    TestWatchman.this.finished(frameworkMethod);
                    throw th3;
                }
            }
        };
    }

    public void finished(FrameworkMethod frameworkMethod) {
    }

    public void starting(FrameworkMethod frameworkMethod) {
    }

    public void succeeded(FrameworkMethod frameworkMethod) {
    }

    public void failed(Throwable th2, FrameworkMethod frameworkMethod) {
    }
}

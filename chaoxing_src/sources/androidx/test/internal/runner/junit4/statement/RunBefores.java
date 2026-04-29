package androidx.test.internal.runner.junit4.statement;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunBefores extends UiThreadStatement {
    private final List<FrameworkMethod> befores;
    private final Statement next;
    private final Object target;

    @Override // androidx.test.internal.runner.junit4.statement.UiThreadStatement, org.junit.runners.model.Statement
    public void evaluate() throws Throwable {
        final AtomicReference atomicReference = new AtomicReference();
        for (final FrameworkMethod frameworkMethod : this.befores) {
            if (UiThreadStatement.shouldRunOnUiThread(frameworkMethod)) {
                UiThreadStatement.runOnUiThread(new Runnable() { // from class: androidx.test.internal.runner.junit4.statement.RunBefores.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            frameworkMethod.invokeExplosively(RunBefores.this.target, new Object[0]);
                        } catch (Throwable th2) {
                            atomicReference.set(th2);
                        }
                    }
                });
                Throwable th2 = (Throwable) atomicReference.get();
                if (th2 != null) {
                    throw th2;
                }
            } else {
                frameworkMethod.invokeExplosively(this.target, new Object[0]);
            }
        }
        this.next.evaluate();
    }

    public RunBefores(FrameworkMethod method, Statement next, List<FrameworkMethod> befores, Object target) {
        super(next, UiThreadStatement.shouldRunOnUiThread(method));
        this.next = next;
        this.befores = befores;
        this.target = target;
    }
}

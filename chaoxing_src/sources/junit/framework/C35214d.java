package junit.framework;

import org.junit.runner.Describable;
import org.junit.runner.Description;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: junit.framework.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35214d implements InterfaceC35216f, Describable {

    /* renamed from: a */
    public final Description f133055a;

    @Override // junit.framework.InterfaceC35216f
    public int countTestCases() {
        return 1;
    }

    @Override // org.junit.runner.Describable
    public Description getDescription() {
        return this.f133055a;
    }

    @Override // junit.framework.InterfaceC35216f
    public void run(C35220j c35220j) {
        throw new RuntimeException("This test stub created only for informational purposes.");
    }

    public C35214d(Description description) {
        this.f133055a = description;
    }

    public String toString() {
        return getDescription().toString();
    }
}

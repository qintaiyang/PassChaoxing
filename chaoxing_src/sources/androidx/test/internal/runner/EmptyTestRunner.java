package androidx.test.internal.runner;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class EmptyTestRunner extends ErrorReportingRunner {
    public EmptyTestRunner(Class<?> clazz) {
        super(clazz.getName(), new RuntimeException(String.format("Invalid test class '%s': No test methods found", clazz.getName())));
    }
}

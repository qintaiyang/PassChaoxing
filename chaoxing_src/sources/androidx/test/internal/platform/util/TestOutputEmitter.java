package androidx.test.internal.platform.util;

import androidx.annotation.RestrictTo;
import androidx.test.internal.platform.ServiceLoaderWrapper;
import java.io.Serializable;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class TestOutputEmitter {
    private static final TestOutputHandler debugHandler = (TestOutputHandler) ServiceLoaderWrapper.loadSingleService(TestOutputHandler.class, new ServiceLoaderWrapper.Factory() { // from class: androidx.test.internal.platform.util.TestOutputEmitter$$ExternalSyntheticLambda0
        @Override // androidx.test.internal.platform.ServiceLoaderWrapper.Factory
        public final Object create() {
            return TestOutputEmitter.lambda$static$0();
        }
    });

    public static boolean addOutputProperties(Map<String, Serializable> properties) {
        return debugHandler.addOutputProperties(properties);
    }

    public static boolean captureWindowHierarchy(String outputName) {
        return debugHandler.captureWindowHierarchy(outputName);
    }

    public static void dumpThreadStates(String outputName) {
        debugHandler.dumpThreadStates(outputName);
    }

    public static /* synthetic */ TestOutputHandler lambda$static$0() {
        return new TestOutputHandler() { // from class: androidx.test.internal.platform.util.TestOutputEmitter.1
            @Override // androidx.test.internal.platform.util.TestOutputHandler
            public boolean addOutputProperties(Map<String, Serializable> properties) {
                return false;
            }

            @Override // androidx.test.internal.platform.util.TestOutputHandler
            public boolean captureWindowHierarchy(String outputName) {
                return false;
            }

            @Override // androidx.test.internal.platform.util.TestOutputHandler
            public boolean takeScreenshot(String outputName) {
                return false;
            }

            @Override // androidx.test.internal.platform.util.TestOutputHandler
            public void dumpThreadStates(String outputName) {
            }
        };
    }

    public static boolean takeScreenshot(String outputName) {
        return debugHandler.takeScreenshot(outputName);
    }

    private TestOutputEmitter() {
    }
}

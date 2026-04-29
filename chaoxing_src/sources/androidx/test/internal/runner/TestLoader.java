package androidx.test.internal.runner;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class TestLoader {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Factory {
        public static TestLoader create(@Nullable ClassLoader classLoader, RunnerBuilder runnerBuilder, boolean scanningPath) {
            if (classLoader == null) {
                classLoader = TestLoader.class.getClassLoader();
            }
            return scanningPath ? new ScanningTestLoader(classLoader, runnerBuilder) : new DirectTestLoader(classLoader, runnerBuilder);
        }

        private Factory() {
        }
    }

    public abstract Runner doCreateRunner(String className);

    public List<Runner> getRunnersFor(Collection<String> classNames) {
        Runner runnerDoCreateRunner;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : classNames) {
            if (!linkedHashMap.containsKey(str) && (runnerDoCreateRunner = doCreateRunner(str)) != null) {
                linkedHashMap.put(str, runnerDoCreateRunner);
            }
        }
        return new ArrayList(linkedHashMap.values());
    }
}

package androidx.test.platform.p025io;

import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.internal.platform.ServiceLoaderWrapper;
import androidx.test.internal.util.Checks;
import androidx.test.platform.p025io.PlatformTestStorageRegistry;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@ExperimentalTestApi
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PlatformTestStorageRegistry {
    private static PlatformTestStorage testStorageInstance = (PlatformTestStorage) ServiceLoaderWrapper.loadSingleService(PlatformTestStorage.class, new ServiceLoaderWrapper.Factory() { // from class: androidx.test.platform.io.PlatformTestStorageRegistry$$ExternalSyntheticLambda0
        @Override // androidx.test.internal.platform.ServiceLoaderWrapper.Factory
        public final Object create() {
            return new PlatformTestStorageRegistry.NoOpPlatformTestStorage();
        }
    });

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NoOpPlatformTestStorage implements PlatformTestStorage {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class NullInputStream extends InputStream {
            @Override // java.io.InputStream
            public int read() {
                return -1;
            }
        }

        @Override // androidx.test.platform.p025io.PlatformTestStorage
        public String getInputArg(String argName) {
            return null;
        }

        @Override // androidx.test.platform.p025io.PlatformTestStorage
        public OutputStream openOutputFile(String pathname) {
            return new NullOutputStream();
        }

        @Override // androidx.test.platform.p025io.PlatformTestStorage
        public Map<String, String> getInputArgs() {
            return new HashMap();
        }

        @Override // androidx.test.platform.p025io.PlatformTestStorage
        public Map<String, Serializable> getOutputProperties() {
            return new HashMap();
        }

        @Override // androidx.test.platform.p025io.PlatformTestStorage
        public InputStream openInputFile(String pathname) {
            return new NullInputStream();
        }

        @Override // androidx.test.platform.p025io.PlatformTestStorage
        public InputStream openInternalInputFile(String pathname) throws IOException {
            return new NullInputStream();
        }

        @Override // androidx.test.platform.p025io.PlatformTestStorage
        public OutputStream openInternalOutputFile(String pathname) throws IOException {
            return new NullOutputStream();
        }

        @Override // androidx.test.platform.p025io.PlatformTestStorage
        public OutputStream openOutputFile(String pathname, boolean append) {
            return new NullOutputStream();
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class NullOutputStream extends OutputStream {
            @Override // java.io.OutputStream
            public void write(int b11) {
            }
        }

        @Override // androidx.test.platform.p025io.PlatformTestStorage
        public void addOutputProperties(Map<String, Serializable> properties) {
        }
    }

    public static synchronized PlatformTestStorage getInstance() {
        return testStorageInstance;
    }

    public static synchronized void registerInstance(PlatformTestStorage instance) {
        testStorageInstance = (PlatformTestStorage) Checks.checkNotNull(instance);
    }

    private PlatformTestStorageRegistry() {
    }
}

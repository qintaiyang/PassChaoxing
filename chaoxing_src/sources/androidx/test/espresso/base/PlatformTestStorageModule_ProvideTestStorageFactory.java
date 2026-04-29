package androidx.test.espresso.base;

import androidx.test.espresso.core.internal.deps.dagger.internal.Preconditions;
import androidx.test.platform.p025io.PlatformTestStorage;
import javax.inject.Provider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PlatformTestStorageModule_ProvideTestStorageFactory implements Provider<PlatformTestStorage> {
    private final PlatformTestStorageModule module;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // javax.inject.Provider
    public PlatformTestStorage get() {
        return provideTestStorage(this.module);
    }

    public static PlatformTestStorageModule_ProvideTestStorageFactory create(PlatformTestStorageModule platformTestStorageModule) {
        return new PlatformTestStorageModule_ProvideTestStorageFactory(platformTestStorageModule);
    }

    public PlatformTestStorageModule_ProvideTestStorageFactory(PlatformTestStorageModule platformTestStorageModule) {
        this.module = platformTestStorageModule;
    }

    public static PlatformTestStorage provideTestStorage(PlatformTestStorageModule platformTestStorageModule) {
        return (PlatformTestStorage) Preconditions.checkNotNullFromProvides(platformTestStorageModule.provideTestStorage());
    }
}

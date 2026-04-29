package androidx.test.espresso.base;

import android.content.Context;
import androidx.test.platform.p025io.PlatformTestStorage;
import javax.inject.Provider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class DefaultFailureHandler_Factory implements Provider<DefaultFailureHandler> {
    private final Provider<Context> appContextProvider;
    private final Provider<PlatformTestStorage> testStorageProvider;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // javax.inject.Provider
    /* renamed from: get */
    public DefaultFailureHandler get2() {
        return newInstance(this.appContextProvider.get2(), this.testStorageProvider.get2());
    }

    public static DefaultFailureHandler_Factory create(Provider<Context> provider, Provider<PlatformTestStorage> provider2) {
        return new DefaultFailureHandler_Factory(provider, provider2);
    }

    public static DefaultFailureHandler newInstance(Context context, PlatformTestStorage platformTestStorage) {
        return new DefaultFailureHandler(context, platformTestStorage);
    }

    public DefaultFailureHandler_Factory(Provider<Context> provider, Provider<PlatformTestStorage> provider2) {
        this.appContextProvider = provider;
        this.testStorageProvider = provider2;
    }
}

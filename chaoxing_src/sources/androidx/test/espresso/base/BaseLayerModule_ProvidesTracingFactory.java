package androidx.test.espresso.base;

import androidx.test.espresso.core.internal.deps.dagger.internal.Preconditions;
import androidx.test.platform.tracing.Tracing;
import javax.inject.Provider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class BaseLayerModule_ProvidesTracingFactory implements Provider<Tracing> {
    private final BaseLayerModule module;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // javax.inject.Provider
    /* renamed from: get */
    public Tracing get2() {
        return providesTracing(this.module);
    }

    public static BaseLayerModule_ProvidesTracingFactory create(BaseLayerModule baseLayerModule) {
        return new BaseLayerModule_ProvidesTracingFactory(baseLayerModule);
    }

    public BaseLayerModule_ProvidesTracingFactory(BaseLayerModule baseLayerModule) {
        this.module = baseLayerModule;
    }

    public static Tracing providesTracing(BaseLayerModule baseLayerModule) {
        return (Tracing) Preconditions.checkNotNullFromProvides(baseLayerModule.providesTracing());
    }
}

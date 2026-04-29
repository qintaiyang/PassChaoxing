package androidx.test.espresso.base;

import android.os.Looper;
import androidx.test.platform.tracing.Tracing;
import javax.inject.Provider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class IdlingResourceRegistry_Factory implements Provider<IdlingResourceRegistry> {
    private final Provider<Looper> looperProvider;
    private final Provider<Tracing> tracerProvider;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // javax.inject.Provider
    /* renamed from: get */
    public IdlingResourceRegistry get2() {
        return newInstance(this.looperProvider.get2(), this.tracerProvider.get2());
    }

    public static IdlingResourceRegistry_Factory create(Provider<Looper> provider, Provider<Tracing> provider2) {
        return new IdlingResourceRegistry_Factory(provider, provider2);
    }

    public static IdlingResourceRegistry newInstance(Looper looper, Tracing tracing) {
        return new IdlingResourceRegistry(looper, tracing);
    }

    public IdlingResourceRegistry_Factory(Provider<Looper> provider, Provider<Tracing> provider2) {
        this.looperProvider = provider;
        this.tracerProvider = provider2;
    }
}

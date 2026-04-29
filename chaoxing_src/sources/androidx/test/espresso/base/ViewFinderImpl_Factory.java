package androidx.test.espresso.base;

import android.view.View;
import javax.inject.Provider;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ViewFinderImpl_Factory implements Provider<ViewFinderImpl> {
    private final Provider<View> rootViewProvider;
    private final Provider<Matcher<View>> viewMatcherProvider;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // javax.inject.Provider
    /* renamed from: get */
    public ViewFinderImpl get2() {
        return newInstance(this.viewMatcherProvider.get2(), this.rootViewProvider);
    }

    public static ViewFinderImpl_Factory create(Provider<Matcher<View>> provider, Provider<View> provider2) {
        return new ViewFinderImpl_Factory(provider, provider2);
    }

    public static ViewFinderImpl newInstance(Matcher<View> matcher, Provider<View> provider) {
        return new ViewFinderImpl(matcher, provider);
    }

    public ViewFinderImpl_Factory(Provider<Matcher<View>> provider, Provider<View> provider2) {
        this.viewMatcherProvider = provider;
        this.rootViewProvider = provider2;
    }
}

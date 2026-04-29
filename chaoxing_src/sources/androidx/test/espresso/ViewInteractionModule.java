package androidx.test.espresso;

import android.view.View;
import androidx.test.espresso.base.RootViewPicker;
import androidx.test.espresso.base.ViewFinderImpl;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.internal.data.TestFlowVisualizer;
import androidx.test.espresso.matcher.RootMatchers;
import androidx.test.espresso.remote.RemoteInteraction;
import androidx.test.espresso.remote.RemoteInteractionRegistry;
import androidx.test.platform.p025io.PlatformTestStorage;
import java.util.concurrent.atomic.AtomicReference;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ViewInteractionModule {
    private final Matcher<View> viewMatcher;
    private final AtomicReference<Matcher<Root>> rootMatcher = new AtomicReference<>(RootMatchers.DEFAULT);
    private final AtomicReference<Boolean> needsActivity = new AtomicReference<>(Boolean.TRUE);

    public AtomicReference<Boolean> provideNeedsActivity() {
        return this.needsActivity;
    }

    public AtomicReference<Matcher<Root>> provideRootMatcher() {
        return this.rootMatcher;
    }

    public Matcher<View> provideViewMatcher() {
        return this.viewMatcher;
    }

    public ViewInteractionModule(Matcher<View> matcher) {
        this.viewMatcher = (Matcher) Preconditions.checkNotNull(matcher);
    }

    public RemoteInteraction provideRemoteInteraction() {
        return RemoteInteractionRegistry.getInstance();
    }

    public View provideRootView(RootViewPicker rootViewPicker) {
        return rootViewPicker.get2();
    }

    public TestFlowVisualizer provideTestFlowVisualizer(PlatformTestStorage platformTestStorage) {
        return TestFlowVisualizer.getInstance(platformTestStorage);
    }

    public ViewFinder provideViewFinder(ViewFinderImpl viewFinderImpl) {
        return viewFinderImpl;
    }
}

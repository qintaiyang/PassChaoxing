package androidx.test.espresso.base;

import android.view.View;
import androidx.test.espresso.FailureHandler;
import androidx.test.espresso.core.internal.deps.guava.base.Throwables;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ThrowableHandler implements FailureHandler {
    @Override // androidx.test.espresso.FailureHandler
    public void handle(Throwable th2, Matcher<View> matcher) {
        Throwables.throwIfUnchecked(th2);
        throw new RuntimeException(th2);
    }
}

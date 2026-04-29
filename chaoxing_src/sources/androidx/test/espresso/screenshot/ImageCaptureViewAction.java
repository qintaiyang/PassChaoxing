package androidx.test.espresso.screenshot;

import android.graphics.Bitmap;
import android.view.View;
import androidx.test.core.view.ViewCapture;
import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.core.internal.deps.guava.util.concurrent.SettableFuture;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class ImageCaptureViewAction implements ViewAction {
    private final SettableFuture<Bitmap> bitmapFuture;

    public ImageCaptureViewAction(SettableFuture<Bitmap> bitmapFuture) {
        C35645f0.m144276p(bitmapFuture, "bitmapFuture");
        this.bitmapFuture = bitmapFuture;
    }

    @Override // androidx.test.espresso.ViewAction
    public Matcher<View> getConstraints() {
        Matcher<View> matcherAny = Matchers.any(View.class);
        C35645f0.m144275o(matcherAny, "any(View::class.java)");
        return matcherAny;
    }

    @Override // androidx.test.espresso.ViewAction
    public String getDescription() {
        C35677v0 c35677v0 = C35677v0.f133720a;
        String str = String.format(Locale.ROOT, "capture view to image", Arrays.copyOf(new Object[0], 0));
        C35645f0.m144275o(str, "format(locale, format, *args)");
        return str;
    }

    @Override // androidx.test.espresso.ViewAction
    public void perform(UiController uiController, View view) {
        C35645f0.m144276p(uiController, "uiController");
        C35645f0.m144276p(view, "view");
        uiController.loopMainThreadUntilIdle();
        this.bitmapFuture.setFuture(ViewCapture.captureToBitmap(view));
    }
}

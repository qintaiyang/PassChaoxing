package androidx.test.espresso.screenshot;

import android.graphics.Bitmap;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.espresso.IdlingPolicies;
import androidx.test.espresso.ViewInteraction;
import androidx.test.espresso.core.internal.deps.guava.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.C35645f0;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "ViewInteractionCapture")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ViewInteractionCapture {
    @ExperimentalTestApi
    public static final Bitmap captureToBitmap(ViewInteraction viewInteraction) {
        C35645f0.m144276p(viewInteraction, "<this>");
        SettableFuture settableFutureCreate = SettableFuture.create();
        C35645f0.m144275o(settableFutureCreate, "create<Bitmap>()");
        viewInteraction.perform(new ImageCaptureViewAction(settableFutureCreate));
        try {
            Object obj = settableFutureCreate.get(IdlingPolicies.getMasterIdlingPolicy().getIdleTimeout(), IdlingPolicies.getMasterIdlingPolicy().getIdleTimeoutUnit());
            C35645f0.m144275o(obj, "bitmapFuture[\n      Idli…Policy().idleTimeoutUnit]");
            return (Bitmap) obj;
        } catch (InterruptedException e11) {
            throw new CaptureImageException("failed to capture image", e11);
        } catch (ExecutionException e12) {
            throw new CaptureImageException("failed to capture image", e12);
        } catch (TimeoutException e13) {
            throw new CaptureImageException("failed to capture image", e13);
        }
    }
}

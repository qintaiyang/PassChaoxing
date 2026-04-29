package androidx.test.core.app;

import android.app.UiAutomation;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.core.internal.p022os.HandlerExecutor;
import androidx.test.core.view.ViewCapture;
import androidx.test.internal.util.Checks;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.platform.graphics.HardwareRendererCompat;
import androidx.test.platform.view.inspector.WindowInspectorCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p1001uw.InterfaceFutureC40583a;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "DeviceCapture")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class DeviceCapture {
    @ExperimentalTestApi
    public static final boolean canTakeScreenshot() {
        if (InstrumentationRegistry.getInstrumentation().getUiAutomation() != null && !C35645f0.m144267g(Looper.myLooper(), Looper.getMainLooper())) {
            return true;
        }
        return false;
    }

    @RequiresApi(18)
    private static final InterfaceFutureC40583a<List<Void>> forceRedrawGlobalWindowViews(final Executor mainExecutor) {
        final ResolvableFuture resolvableFutureCreate = ResolvableFuture.create();
        C35645f0.m144275o(resolvableFutureCreate, "create()");
        mainExecutor.execute(new Runnable() { // from class: androidx.test.core.app.DeviceCapture.forceRedrawGlobalWindowViews.1
            @Override // java.lang.Runnable
            public final void run() throws WindowInspectorCompat.ViewRetrievalException {
                List<View> globalWindowViews = WindowInspectorCompat.getGlobalWindowViews();
                ArrayList arrayList = new ArrayList();
                for (View view : globalWindowViews) {
                    C35645f0.m144275o(view, "view");
                    arrayList.add(ViewCapture.forceRedraw(view));
                }
                Log.d("takeScreenshot", "Found " + globalWindowViews.size() + " global views to redraw");
                resolvableFutureCreate.setFuture(new ListFuture(arrayList, true, mainExecutor));
            }
        });
        return resolvableFutureCreate;
    }

    @ExperimentalTestApi
    @RequiresApi(18)
    @NotNull
    public static final Bitmap takeScreenshot() throws RuntimeException {
        InstrumentationRegistry.getInstrumentation().waitForIdleSync();
        return takeScreenshotNoSync();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ExperimentalTestApi
    @NotNull
    @RequiresApi(18)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final Bitmap takeScreenshotNoSync() throws ExecutionException, InterruptedException, TimeoutException, RuntimeException {
        Checks.checkState(canTakeScreenshot());
        final ResolvableFuture resolvableFutureCreate = ResolvableFuture.create();
        C35645f0.m144275o(resolvableFutureCreate, "create()");
        HandlerExecutor handlerExecutor = new HandlerExecutor(new Handler(Looper.getMainLooper()));
        final UiAutomation uiAutomation = InstrumentationRegistry.getInstrumentation().getUiAutomation();
        if (uiAutomation != null) {
            if (!HardwareRendererCompat.isDrawingEnabled()) {
                HardwareRendererCompat.setDrawingEnabled(true);
                resolvableFutureCreate.addListener(new Runnable() { // from class: androidx.test.core.app.DeviceCapture.takeScreenshotNoSync.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        HardwareRendererCompat.setDrawingEnabled(false);
                    }
                }, handlerExecutor);
            }
            try {
                forceRedrawGlobalWindowViews(handlerExecutor).get(5L, TimeUnit.SECONDS);
            } catch (Exception e11) {
                Log.w("takeScreenshot", "force redraw failed. Proceeding with screenshot", e11);
            }
            handlerExecutor.execute(new Runnable() { // from class: androidx.test.core.app.DeviceCapture.takeScreenshotNoSync.2
                @Override // java.lang.Runnable
                public final void run() {
                    Choreographer choreographer = Choreographer.getInstance();
                    final UiAutomation uiAutomation2 = uiAutomation;
                    final ResolvableFuture<Bitmap> resolvableFuture = resolvableFutureCreate;
                    choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.test.core.app.DeviceCapture.takeScreenshotNoSync.2.1
                        @Override // android.view.Choreographer.FrameCallback
                        public final void doFrame(long it) {
                            Bitmap bitmapTakeScreenshot = uiAutomation2.takeScreenshot();
                            if (bitmapTakeScreenshot == null) {
                                resolvableFuture.setException(new RuntimeException("uiAutomation.takeScreenshot returned null"));
                            } else {
                                resolvableFuture.set(bitmapTakeScreenshot);
                            }
                        }
                    });
                }
            });
            try {
                V v11 = resolvableFutureCreate.get(5L, TimeUnit.SECONDS);
                C35645f0.m144275o(v11, "bitmapFuture.get(5, TimeUnit.SECONDS)");
                return (Bitmap) v11;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Uiautomation.takeScreenshot was interrupted");
            } catch (ExecutionException e12) {
                if (e12.getCause() instanceof RuntimeException) {
                    Throwable cause = e12.getCause();
                    C35645f0.m144274n(cause, "null cannot be cast to non-null type java.lang.RuntimeException");
                    throw ((RuntimeException) cause);
                }
                throw new RuntimeException("UiAutomation.takeScreenshot failed with unrecognized exception", e12.getCause());
            } catch (TimeoutException e13) {
                throw new RuntimeException("Uiautomation.takeScreenshot failed to complete in 5 seconds", e13);
            }
        }
        throw new RuntimeException("uiautomation is null");
    }
}

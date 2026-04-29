package androidx.test.runner.screenshot;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.test.InstrumentationRegistry;
import androidx.test.internal.util.Checks;
import androidx.test.runner.screenshot.TakeScreenshotCallable;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class Screenshot {
    private static int androidRuntimeVersion = Build.VERSION.SDK_INT;
    private static UiAutomationWrapper uiWrapper = new UiAutomationWrapper();
    private static Set<ScreenCaptureProcessor> screenCaptureProcessorSet = new HashSet();
    private static TakeScreenshotCallable.Factory takeScreenshotCallableFactory = new TakeScreenshotCallable.Factory();

    public static ScreenCapture capture() throws ScreenShotException {
        try {
            return captureImpl(null);
        } catch (IOException e11) {
            throw new ScreenShotException(e11);
        } catch (InterruptedException e12) {
            throw new ScreenShotException(e12);
        } catch (NullPointerException e13) {
            throw new IllegalStateException(e13);
        } catch (ExecutionException e14) {
            throw new ScreenShotException(e14);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    public static final class ScreenShotException extends RuntimeException {
        public ScreenShotException(Throwable cause) {
            super(cause);
        }
    }

    public static void addScreenCaptureProcessors(Set<ScreenCaptureProcessor> screenCaptureProcessors) {
        screenCaptureProcessorSet.addAll(screenCaptureProcessors);
    }

    private static ScreenCapture captureImpl(View targetView) throws ExecutionException, InterruptedException, IOException {
        return new ScreenCapture((targetView != null || androidRuntimeVersion < 18) ? captureViewBasedImpl(targetView) : captureUiAutomatorImpl()).setProcessors(screenCaptureProcessorSet);
    }

    private static Bitmap captureUiAutomatorImpl() {
        return uiWrapper.takeScreenshot();
    }

    private static Bitmap captureViewBasedImpl(@NonNull final View view) throws ExecutionException, InterruptedException {
        Checks.checkNotNull(view, "Taking view based screenshot requires using either takeScreenshot(view) or takeScreenshot(activity) where view and activity are non-null.");
        FutureTask futureTask = new FutureTask(takeScreenshotCallableFactory.create(view));
        if (Looper.myLooper() == Looper.getMainLooper()) {
            futureTask.run();
        } else {
            InstrumentationRegistry.getInstrumentation().runOnMainSync(futureTask);
        }
        return (Bitmap) futureTask.get();
    }

    @VisibleForTesting
    public static void setAndroidRuntimeVersion(int sdkInt) {
        androidRuntimeVersion = sdkInt;
    }

    public static void setScreenshotProcessors(Set<ScreenCaptureProcessor> screenCaptureProcessors) {
        screenCaptureProcessorSet = screenCaptureProcessors;
    }

    @VisibleForTesting
    public static void setTakeScreenshotCallableFactory(TakeScreenshotCallable.Factory factory) {
        takeScreenshotCallableFactory = factory;
    }

    @VisibleForTesting
    public static void setUiAutomationWrapper(UiAutomationWrapper wrapper) {
        uiWrapper = wrapper;
    }

    public static ScreenCapture capture(@NonNull Activity activity) throws ScreenShotException {
        Checks.checkNotNull(activity, "activity cannot be null!");
        try {
            return captureImpl(activity.getWindow().getDecorView().getRootView());
        } catch (IOException e11) {
            throw new ScreenShotException(e11);
        } catch (InterruptedException e12) {
            throw new ScreenShotException(e12);
        } catch (ExecutionException e13) {
            throw new ScreenShotException(e13);
        }
    }

    public static ScreenCapture capture(@NonNull View view) throws ScreenShotException {
        Checks.checkNotNull(view, "view cannot be null!");
        try {
            return captureImpl(view);
        } catch (IOException e11) {
            throw new ScreenShotException(e11);
        } catch (InterruptedException e12) {
            throw new ScreenShotException(e12);
        } catch (ExecutionException e13) {
            throw new ScreenShotException(e13);
        }
    }
}

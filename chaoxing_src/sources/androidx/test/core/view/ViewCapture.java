package androidx.test.core.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.core.internal.p022os.HandlerExecutor;
import androidx.test.platform.graphics.HardwareRendererCompat;
import java.util.Arrays;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import org.jetbrains.annotations.NotNull;
import p1001uw.InterfaceFutureC40583a;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = com.ksyun.media.streamer.capture.ViewCapture.TAG)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ViewCapture {
    private static final void generateBitmapFromPixelCopy(View $this$generateBitmapFromPixelCopy, Window window, Bitmap destBitmap, ResolvableFuture<Bitmap> bitmapFuture) {
        int[] iArr = {0, 0};
        $this$generateBitmapFromPixelCopy.getLocationInWindow(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        WindowCapture.generateBitmapFromPixelCopy(window, new Rect(i11, i12, $this$generateBitmapFromPixelCopy.getWidth() + i11, $this$generateBitmapFromPixelCopy.getHeight() + i12), destBitmap, bitmapFuture);
    }

    @ExperimentalTestApi
    @NotNull
    @RequiresApi(16)
    public static final InterfaceFutureC40583a<Bitmap> captureToBitmap(@NotNull final View $this$captureToBitmap) {
        C35645f0.m144276p($this$captureToBitmap, "<this>");
        final ResolvableFuture resolvableFutureCreate = ResolvableFuture.create();
        C35645f0.m144275o(resolvableFutureCreate, "create()");
        final HandlerExecutor handlerExecutor = new HandlerExecutor(new Handler(Looper.getMainLooper()));
        if (!HardwareRendererCompat.isDrawingEnabled()) {
            HardwareRendererCompat.setDrawingEnabled(true);
            resolvableFutureCreate.addListener(new Runnable() { // from class: androidx.test.core.view.ViewCapture.captureToBitmap.1
                @Override // java.lang.Runnable
                public final void run() {
                    HardwareRendererCompat.setDrawingEnabled(false);
                }
            }, handlerExecutor);
        }
        handlerExecutor.execute(new Runnable() { // from class: androidx.test.core.view.ViewCapture.captureToBitmap.2
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceFutureC40583a<Void> interfaceFutureC40583aForceRedraw = ViewCapture.forceRedraw($this$captureToBitmap);
                final View view = $this$captureToBitmap;
                final ResolvableFuture<Bitmap> resolvableFuture = resolvableFutureCreate;
                interfaceFutureC40583aForceRedraw.addListener(new Runnable() { // from class: androidx.test.core.view.ViewCapture.captureToBitmap.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewCapture.generateBitmap(view, resolvableFuture);
                    }
                }, handlerExecutor);
            }
        });
        return resolvableFutureCreate;
    }

    @ExperimentalTestApi
    @NotNull
    @RequiresApi(16)
    public static final InterfaceFutureC40583a<Void> forceRedraw(@NotNull final View $this$forceRedraw) {
        C35645f0.m144276p($this$forceRedraw, "<this>");
        final ResolvableFuture resolvableFutureCreate = ResolvableFuture.create();
        C35645f0.m144275o(resolvableFutureCreate, "create()");
        if (Build.VERSION.SDK_INT < 29 || !$this$forceRedraw.isHardwareAccelerated()) {
            $this$forceRedraw.getViewTreeObserver().addOnDrawListener(new ViewTreeObserver.OnDrawListener() { // from class: androidx.test.core.view.ViewCapture.forceRedraw.2
                private boolean handled;

                public final boolean getHandled() {
                    return this.handled;
                }

                @Override // android.view.ViewTreeObserver.OnDrawListener
                public void onDraw() {
                    if (this.handled) {
                        return;
                    }
                    this.handled = true;
                    resolvableFutureCreate.set(null);
                    Handler handler = new Handler(Looper.getMainLooper());
                    final View view = $this$forceRedraw;
                    handler.post(new Runnable() { // from class: androidx.test.core.view.ViewCapture$forceRedraw$2$onDraw$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            view.getViewTreeObserver().removeOnDrawListener(this);
                        }
                    });
                }

                public final void setHandled(boolean z11) {
                    this.handled = z11;
                }
            });
        } else {
            $this$forceRedraw.getViewTreeObserver().registerFrameCommitCallback(new Runnable() { // from class: androidx.test.core.view.ViewCapture.forceRedraw.1
                @Override // java.lang.Runnable
                public final void run() {
                    resolvableFutureCreate.set(null);
                }
            });
        }
        $this$forceRedraw.invalidate();
        return resolvableFutureCreate;
    }

    public static final void generateBitmapFromDraw(@NotNull View $this$generateBitmapFromDraw, @NotNull Bitmap destBitmap, @NotNull ResolvableFuture<Bitmap> bitmapFuture) {
        C35645f0.m144276p($this$generateBitmapFromDraw, "<this>");
        C35645f0.m144276p(destBitmap, "destBitmap");
        C35645f0.m144276p(bitmapFuture, "bitmapFuture");
        destBitmap.setDensity($this$generateBitmapFromDraw.getResources().getDisplayMetrics().densityDpi);
        $this$generateBitmapFromDraw.computeScroll();
        Canvas canvas = new Canvas(destBitmap);
        canvas.translate(-$this$generateBitmapFromDraw.getScrollX(), -$this$generateBitmapFromDraw.getScrollY());
        $this$generateBitmapFromDraw.draw(canvas);
        bitmapFuture.set(destBitmap);
    }

    private static final void generateBitmapFromSurfaceViewPixelCopy(SurfaceView $this$generateBitmapFromSurfaceViewPixelCopy, final Bitmap destBitmap, final ResolvableFuture<Bitmap> bitmapFuture) {
        PixelCopy.request($this$generateBitmapFromSurfaceViewPixelCopy, (Rect) null, destBitmap, C2139a.m2156a(new PixelCopy.OnPixelCopyFinishedListener() { // from class: androidx.test.core.view.ViewCapture$generateBitmapFromSurfaceViewPixelCopy$onCopyFinished$1
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int result) {
                if (result == 0) {
                    bitmapFuture.set(destBitmap);
                    return;
                }
                ResolvableFuture<Bitmap> resolvableFuture = bitmapFuture;
                C35677v0 c35677v0 = C35677v0.f133720a;
                String str = String.format("PixelCopy failed: %d", Arrays.copyOf(new Object[]{Integer.valueOf(result)}, 1));
                C35645f0.m144275o(str, "format(format, *args)");
                resolvableFuture.setException(new RuntimeException(str));
            }
        }), $this$generateBitmapFromSurfaceViewPixelCopy.getHandler());
    }

    private static final Activity getActivity$getActivity(Context $this$getActivity_u24getActivity) {
        if ($this$getActivity_u24getActivity instanceof Activity) {
            return (Activity) $this$getActivity_u24getActivity;
        }
        if (!($this$getActivity_u24getActivity instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) $this$getActivity_u24getActivity).getBaseContext();
        C35645f0.m144275o(baseContext, "this.baseContext");
        return getActivity$getActivity(baseContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateBitmap(View $this$generateBitmap, ResolvableFuture<Bitmap> bitmapFuture) {
        Window window;
        if (bitmapFuture.isCancelled()) {
            return;
        }
        Bitmap destBitmap = Bitmap.createBitmap($this$generateBitmap.getWidth(), $this$generateBitmap.getHeight(), Bitmap.Config.ARGB_8888);
        if (Build.VERSION.SDK_INT < 26) {
            C35645f0.m144275o(destBitmap, "destBitmap");
            generateBitmapFromDraw($this$generateBitmap, destBitmap, bitmapFuture);
            return;
        }
        if ($this$generateBitmap instanceof SurfaceView) {
            C35645f0.m144275o(destBitmap, "destBitmap");
            generateBitmapFromSurfaceViewPixelCopy((SurfaceView) $this$generateBitmap, destBitmap, bitmapFuture);
            return;
        }
        Activity activity = getActivity($this$generateBitmap);
        if (activity != null) {
            window = activity.getWindow();
        } else {
            window = null;
        }
        if (window != null) {
            C35645f0.m144275o(destBitmap, "destBitmap");
            generateBitmapFromPixelCopy($this$generateBitmap, window, destBitmap, bitmapFuture);
        } else {
            Log.i("View.captureToImage", "Could not find window for view. Falling back to View#draw instead of PixelCopy");
            C35645f0.m144275o(destBitmap, "destBitmap");
            generateBitmapFromDraw($this$generateBitmap, destBitmap, bitmapFuture);
        }
    }

    private static final Activity getActivity(View $this$getActivity) {
        Context context = $this$getActivity.getContext();
        C35645f0.m144275o(context, "context");
        return getActivity$getActivity(context);
    }
}

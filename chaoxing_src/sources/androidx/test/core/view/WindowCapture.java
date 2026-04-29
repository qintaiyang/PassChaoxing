package androidx.test.core.view;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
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
import org.jetbrains.annotations.Nullable;
import p1001uw.InterfaceFutureC40583a;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "WindowCapture")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class WindowCapture {
    @ExperimentalTestApi
    @NotNull
    @RequiresApi(16)
    public static final InterfaceFutureC40583a<Bitmap> captureRegionToBitmap(@NotNull final Window $this$captureRegionToBitmap, @Nullable final Rect boundsInWindow) {
        C35645f0.m144276p($this$captureRegionToBitmap, "<this>");
        final ResolvableFuture resolvableFutureCreate = ResolvableFuture.create();
        C35645f0.m144275o(resolvableFutureCreate, "create()");
        final HandlerExecutor handlerExecutor = new HandlerExecutor(new Handler(Looper.getMainLooper()));
        if (!HardwareRendererCompat.isDrawingEnabled()) {
            HardwareRendererCompat.setDrawingEnabled(true);
            resolvableFutureCreate.addListener(new Runnable() { // from class: androidx.test.core.view.WindowCapture.captureRegionToBitmap.1
                @Override // java.lang.Runnable
                public final void run() {
                    HardwareRendererCompat.setDrawingEnabled(false);
                }
            }, handlerExecutor);
        }
        handlerExecutor.execute(new Runnable() { // from class: androidx.test.core.view.WindowCapture.captureRegionToBitmap.2
            @Override // java.lang.Runnable
            public final void run() {
                View decorView = $this$captureRegionToBitmap.getDecorView();
                C35645f0.m144275o(decorView, "decorView");
                InterfaceFutureC40583a<Void> interfaceFutureC40583aForceRedraw = ViewCapture.forceRedraw(decorView);
                final Window window = $this$captureRegionToBitmap;
                final Rect rect = boundsInWindow;
                final ResolvableFuture<Bitmap> resolvableFuture = resolvableFutureCreate;
                interfaceFutureC40583aForceRedraw.addListener(new Runnable() { // from class: androidx.test.core.view.WindowCapture.captureRegionToBitmap.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        WindowCapture.generateBitmap(window, rect, resolvableFuture);
                    }
                }, handlerExecutor);
            }
        });
        return resolvableFutureCreate;
    }

    public static /* synthetic */ InterfaceFutureC40583a captureRegionToBitmap$default(Window window, Rect rect, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            rect = null;
        }
        return captureRegionToBitmap(window, rect);
    }

    public static final void generateBitmap(@NotNull Window $this$generateBitmap, @Nullable Rect boundsInWindow, @NotNull ResolvableFuture<Bitmap> bitmapFuture) {
        C35645f0.m144276p($this$generateBitmap, "<this>");
        C35645f0.m144276p(bitmapFuture, "bitmapFuture");
        Bitmap destBitmap = Bitmap.createBitmap(boundsInWindow != null ? boundsInWindow.width() : $this$generateBitmap.getDecorView().getWidth(), boundsInWindow != null ? boundsInWindow.height() : $this$generateBitmap.getDecorView().getHeight(), Bitmap.Config.ARGB_8888);
        if (Build.VERSION.SDK_INT >= 26) {
            C35645f0.m144275o(destBitmap, "destBitmap");
            generateBitmapFromPixelCopy($this$generateBitmap, boundsInWindow, destBitmap, bitmapFuture);
        } else {
            View decorView = $this$generateBitmap.getDecorView();
            C35645f0.m144275o(decorView, "decorView");
            C35645f0.m144275o(destBitmap, "destBitmap");
            ViewCapture.generateBitmapFromDraw(decorView, destBitmap, bitmapFuture);
        }
    }

    public static /* synthetic */ void generateBitmap$default(Window window, Rect rect, ResolvableFuture resolvableFuture, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            rect = null;
        }
        generateBitmap(window, rect, resolvableFuture);
    }

    public static final void generateBitmapFromPixelCopy(@NotNull Window $this$generateBitmapFromPixelCopy, @Nullable Rect boundsInWindow, @NotNull final Bitmap destBitmap, @NotNull final ResolvableFuture<Bitmap> bitmapFuture) {
        C35645f0.m144276p($this$generateBitmapFromPixelCopy, "<this>");
        C35645f0.m144276p(destBitmap, "destBitmap");
        C35645f0.m144276p(bitmapFuture, "bitmapFuture");
        PixelCopy.request($this$generateBitmapFromPixelCopy, boundsInWindow, destBitmap, C2139a.m2156a(new PixelCopy.OnPixelCopyFinishedListener() { // from class: androidx.test.core.view.WindowCapture$generateBitmapFromPixelCopy$onCopyFinished$1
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
        }), new Handler(Looper.getMainLooper()));
    }

    public static /* synthetic */ void generateBitmapFromPixelCopy$default(Window window, Rect rect, Bitmap bitmap, ResolvableFuture resolvableFuture, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            rect = null;
        }
        generateBitmapFromPixelCopy(window, rect, bitmap, resolvableFuture);
    }
}

package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Point;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import androidx.annotation.RequiresApi;
import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class BitmapKt {
    public static final boolean contains(@NotNull Bitmap bitmap, @NotNull Point point) {
        int i11;
        int width = bitmap.getWidth();
        int i12 = point.x;
        return i12 >= 0 && i12 < width && (i11 = point.y) >= 0 && i11 < bitmap.getHeight();
    }

    @NotNull
    public static final Bitmap createBitmap(int i11, int i12, @NotNull Bitmap.Config config) {
        return Bitmap.createBitmap(i11, i12, config);
    }

    public static /* synthetic */ Bitmap createBitmap$default(int i11, int i12, Bitmap.Config config, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        return Bitmap.createBitmap(i11, i12, config);
    }

    @NotNull
    public static final Bitmap applyCanvas(@NotNull Bitmap bitmap, @NotNull InterfaceC39210l<? super Canvas, C35487h2> interfaceC39210l) {
        interfaceC39210l.invoke(new Canvas(bitmap));
        return bitmap;
    }

    public static final boolean contains(@NotNull Bitmap bitmap, @NotNull PointF pointF) {
        float f11 = pointF.x;
        if (f11 < 0.0f || f11 >= bitmap.getWidth()) {
            return false;
        }
        float f12 = pointF.y;
        return f12 >= 0.0f && f12 < ((float) bitmap.getHeight());
    }

    @RequiresApi(26)
    @SuppressLint({"ClassVerificationFailure"})
    @NotNull
    public static final Bitmap createBitmap(int i11, int i12, @NotNull Bitmap.Config config, boolean z11, @NotNull ColorSpace colorSpace) {
        return Bitmap.createBitmap(i11, i12, config, z11, colorSpace);
    }

    public static /* synthetic */ Bitmap scale$default(Bitmap bitmap, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            z11 = true;
        }
        return Bitmap.createScaledBitmap(bitmap, i11, i12, z11);
    }

    public static /* synthetic */ Bitmap createBitmap$default(int i11, int i12, Bitmap.Config config, boolean z11, ColorSpace colorSpace, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        if ((i13 & 8) != 0) {
            z11 = true;
        }
        if ((i13 & 16) != 0) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        return Bitmap.createBitmap(i11, i12, config, z11, colorSpace);
    }

    public static final int get(@NotNull Bitmap bitmap, int i11, int i12) {
        return bitmap.getPixel(i11, i12);
    }

    @NotNull
    public static final Bitmap scale(@NotNull Bitmap bitmap, int i11, int i12, boolean z11) {
        return Bitmap.createScaledBitmap(bitmap, i11, i12, z11);
    }

    public static final void set(@NotNull Bitmap bitmap, int i11, int i12, @ColorInt int i13) {
        bitmap.setPixel(i11, i12, i13);
    }
}

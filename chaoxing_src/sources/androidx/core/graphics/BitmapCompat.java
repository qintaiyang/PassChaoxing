package androidx.core.graphics;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class BitmapCompat {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(27)
    public static class Api27Impl {
        @DoNotInline
        public static boolean isAlreadyF16AndLinear(Bitmap bitmap) {
            return bitmap.getConfig() == Bitmap.Config.RGBA_F16 && bitmap.getColorSpace().equals(ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB));
        }

        private Api27Impl() {
        }

        @DoNotInline
        public static Bitmap copyBitmapIfHardware(Bitmap bitmap) {
            if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                Bitmap.Config hardwareBitmapConfig = Bitmap.Config.ARGB_8888;
                if (Build.VERSION.SDK_INT >= 31) {
                    hardwareBitmapConfig = Api31Impl.getHardwareBitmapConfig(bitmap);
                }
                return bitmap.copy(hardwareBitmapConfig, true);
            }
            return bitmap;
        }

        @DoNotInline
        public static Bitmap createBitmapWithSourceColorspace(int i11, int i12, Bitmap bitmap, boolean z11) {
            Bitmap.Config config = bitmap.getConfig();
            ColorSpace colorSpace = bitmap.getColorSpace();
            ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
            if (z11 && !bitmap.getColorSpace().equals(colorSpace2)) {
                config = Bitmap.Config.RGBA_F16;
                colorSpace = colorSpace2;
            } else if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                config = Bitmap.Config.ARGB_8888;
                if (Build.VERSION.SDK_INT >= 31) {
                    config = Api31Impl.getHardwareBitmapConfig(bitmap);
                }
            }
            return Bitmap.createBitmap(i11, i12, config, bitmap.hasAlpha(), colorSpace);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(29)
    public static class Api29Impl {
        @DoNotInline
        public static void setPaintBlendMode(Paint paint) {
            paint.setBlendMode(BlendMode.SRC);
        }

        private Api29Impl() {
        }
    }

    @NonNull
    public static Bitmap createScaledBitmap(@NonNull Bitmap bitmap, int i11, int i12, @Nullable Rect rect, boolean z11) {
        int i13;
        float f11;
        double dFloor;
        Bitmap bitmapCreateBitmap;
        int i14;
        int i15;
        boolean z12;
        if (i11 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("dstW and dstH must be > 0!");
        }
        if (rect != null && (rect.isEmpty() || rect.left < 0 || rect.right > bitmap.getWidth() || rect.top < 0 || rect.bottom > bitmap.getHeight())) {
            throw new IllegalArgumentException("srcRect must be contained by srcBm!");
        }
        int i16 = Build.VERSION.SDK_INT;
        Bitmap bitmapCopyBitmapIfHardware = i16 >= 27 ? Api27Impl.copyBitmapIfHardware(bitmap) : bitmap;
        int iWidth = rect != null ? rect.width() : bitmap.getWidth();
        int iHeight = rect != null ? rect.height() : bitmap.getHeight();
        float f12 = i11 / iWidth;
        float f13 = i12 / iHeight;
        int i17 = rect != null ? rect.left : 0;
        int i18 = rect != null ? rect.top : 0;
        if (i17 == 0 && i18 == 0 && i11 == bitmap.getWidth() && i12 == bitmap.getHeight()) {
            return (bitmap.isMutable() && bitmap == bitmapCopyBitmapIfHardware) ? bitmap.copy(bitmap.getConfig(), true) : bitmapCopyBitmapIfHardware;
        }
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        if (i16 >= 29) {
            Api29Impl.setPaintBlendMode(paint);
        } else {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        }
        if (iWidth == i11 && iHeight == i12) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i11, i12, bitmapCopyBitmapIfHardware.getConfig());
            new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapCopyBitmapIfHardware, -i17, -i18, paint);
            return bitmapCreateBitmap2;
        }
        double dLog = Math.log(2.0d);
        if (f12 > 1.0f) {
            i13 = i17;
            f11 = 1.0f;
            dFloor = Math.ceil(Math.log(f12) / dLog);
        } else {
            i13 = i17;
            f11 = 1.0f;
            dFloor = Math.floor(Math.log(f12) / dLog);
        }
        int i19 = (int) dFloor;
        int iCeil = (int) (f13 > f11 ? Math.ceil(Math.log(f13) / dLog) : Math.floor(Math.log(f13) / dLog));
        if (!z11 || i16 < 27 || Api27Impl.isAlreadyF16AndLinear(bitmap)) {
            bitmapCreateBitmap = null;
            i14 = i13;
            i15 = 0;
        } else {
            Bitmap bitmapCreateBitmapWithSourceColorspace = Api27Impl.createBitmapWithSourceColorspace(i19 > 0 ? sizeAtStep(iWidth, i11, 1, i19) : iWidth, iCeil > 0 ? sizeAtStep(iHeight, i12, 1, iCeil) : iHeight, bitmap, true);
            new Canvas(bitmapCreateBitmapWithSourceColorspace).drawBitmap(bitmapCopyBitmapIfHardware, -i13, -i18, paint);
            Bitmap bitmap2 = bitmapCopyBitmapIfHardware;
            bitmapCopyBitmapIfHardware = bitmapCreateBitmapWithSourceColorspace;
            bitmapCreateBitmap = bitmap2;
            i18 = 0;
            i15 = 1;
            i14 = 0;
        }
        Rect rect2 = new Rect(i14, i18, iWidth, iHeight);
        Rect rect3 = new Rect();
        int i21 = i19;
        int i22 = iCeil;
        while (true) {
            if (i21 == 0 && i22 == 0) {
                break;
            }
            if (i21 < 0) {
                i21++;
            } else if (i21 > 0) {
                i21--;
            }
            if (i22 < 0) {
                i22++;
            } else if (i22 > 0) {
                i22--;
            }
            int i23 = i22;
            int i24 = i15;
            int i25 = i21;
            rect3.set(0, 0, sizeAtStep(iWidth, i11, i21, i19), sizeAtStep(iHeight, i12, i23, iCeil));
            boolean z13 = i25 == 0 && i23 == 0;
            boolean z14 = bitmapCreateBitmap != null && bitmapCreateBitmap.getWidth() == i11 && bitmapCreateBitmap.getHeight() == i12;
            if (bitmapCreateBitmap == null || bitmapCreateBitmap == bitmap) {
                z12 = z13;
            } else {
                if (z11) {
                    z12 = z13;
                    if (Build.VERSION.SDK_INT < 27 || Api27Impl.isAlreadyF16AndLinear(bitmapCreateBitmap)) {
                    }
                    new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCopyBitmapIfHardware, rect2, rect3, paint);
                    rect2.set(rect3);
                    Bitmap bitmap3 = bitmapCopyBitmapIfHardware;
                    bitmapCopyBitmapIfHardware = bitmapCreateBitmap;
                    bitmapCreateBitmap = bitmap3;
                    i22 = i23;
                    i15 = i24;
                    i21 = i25;
                } else {
                    z12 = z13;
                }
                if (!z12 || (z14 && i24 == 0)) {
                }
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCopyBitmapIfHardware, rect2, rect3, paint);
                rect2.set(rect3);
                Bitmap bitmap32 = bitmapCopyBitmapIfHardware;
                bitmapCopyBitmapIfHardware = bitmapCreateBitmap;
                bitmapCreateBitmap = bitmap32;
                i22 = i23;
                i15 = i24;
                i21 = i25;
            }
            if (bitmapCreateBitmap != bitmap && bitmapCreateBitmap != null) {
                bitmapCreateBitmap.recycle();
            }
            int iSizeAtStep = sizeAtStep(iWidth, i11, i25 > 0 ? i24 : i25, i19);
            int iSizeAtStep2 = sizeAtStep(iHeight, i12, i23 > 0 ? i24 : i23, iCeil);
            if (Build.VERSION.SDK_INT >= 27) {
                bitmapCreateBitmap = Api27Impl.createBitmapWithSourceColorspace(iSizeAtStep, iSizeAtStep2, bitmap, z11 && !z12);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(iSizeAtStep, iSizeAtStep2, bitmapCopyBitmapIfHardware.getConfig());
            }
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCopyBitmapIfHardware, rect2, rect3, paint);
            rect2.set(rect3);
            Bitmap bitmap322 = bitmapCopyBitmapIfHardware;
            bitmapCopyBitmapIfHardware = bitmapCreateBitmap;
            bitmapCreateBitmap = bitmap322;
            i22 = i23;
            i15 = i24;
            i21 = i25;
        }
        if (bitmapCreateBitmap != bitmap && bitmapCreateBitmap != null) {
            bitmapCreateBitmap.recycle();
        }
        return bitmapCopyBitmapIfHardware;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(31)
    public static class Api31Impl {
        private Api31Impl() {
        }

        @DoNotInline
        public static Bitmap.Config getHardwareBitmapConfig(Bitmap bitmap) {
            if (bitmap.getHardwareBuffer().getFormat() == 22) {
                return Bitmap.Config.RGBA_F16;
            }
            return Bitmap.Config.ARGB_8888;
        }
    }

    @VisibleForTesting
    public static int sizeAtStep(int i11, int i12, int i13, int i14) {
        return i13 == 0 ? i12 : i13 > 0 ? i11 * (1 << (i14 - i13)) : i12 << ((-i13) - 1);
    }

    private BitmapCompat() {
    }

    public static int getAllocationByteCount(@NonNull Bitmap bitmap) {
        return bitmap.getAllocationByteCount();
    }

    public static boolean hasMipMap(@NonNull Bitmap bitmap) {
        return bitmap.hasMipMap();
    }

    public static void setHasMipMap(@NonNull Bitmap bitmap, boolean z11) {
        bitmap.setHasMipMap(z11);
    }
}

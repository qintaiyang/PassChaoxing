package com.nostra13.universalimageloader.utils;

import android.opengl.GLES10;
import com.nostra13.universalimageloader.core.assist.ImageSize;
import com.nostra13.universalimageloader.core.assist.ViewScaleType;
import com.nostra13.universalimageloader.core.imageaware.ImageAware;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ImageSizeUtils {
    private static final int DEFAULT_MAX_BITMAP_DIMENSION = 2048;
    private static ImageSize maxBitmapSize;

    static {
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        int iMax = Math.max(iArr[0], 2048);
        maxBitmapSize = new ImageSize(iMax, iMax);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.nostra13.universalimageloader.utils.ImageSizeUtils$1 */
    public static /* synthetic */ class C298371 {

        /* renamed from: $SwitchMap$com$nostra13$universalimageloader$core$assist$ViewScaleType */
        static final /* synthetic */ int[] f113056x841fdc36;

        static {
            int[] iArr = new int[ViewScaleType.values().length];
            f113056x841fdc36 = iArr;
            try {
                iArr[ViewScaleType.FIT_INSIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113056x841fdc36[ViewScaleType.CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static int considerMaxTextureSize(int i11, int i12, int i13, boolean z11) {
        int width = maxBitmapSize.getWidth();
        int height = maxBitmapSize.getHeight();
        while (true) {
            if (i11 / i13 <= width && i12 / i13 <= height) {
                return i13;
            }
            i13 = z11 ? i13 * 2 : i13 + 1;
        }
    }

    private ImageSizeUtils() {
    }

    public static int computeImageSampleSize(ImageSize imageSize, ImageSize imageSize2, ViewScaleType viewScaleType, boolean z11) {
        int iMax;
        int width = imageSize.getWidth();
        int height = imageSize.getHeight();
        int width2 = imageSize2.getWidth();
        int height2 = imageSize2.getHeight();
        int i11 = C298371.f113056x841fdc36[viewScaleType.ordinal()];
        int i12 = 1;
        if (i11 != 1) {
            if (i11 != 2) {
                iMax = 1;
            } else if (z11) {
                int i13 = width / 2;
                int i14 = height / 2;
                iMax = 1;
                while (i13 / iMax > width2 && i14 / iMax > height2) {
                    iMax *= 2;
                }
            } else {
                iMax = Math.min(width / width2, height / height2);
            }
        } else if (z11) {
            int i15 = width / 2;
            int i16 = height / 2;
            iMax = 1;
            while (true) {
                if (i15 / iMax <= width2 && i16 / iMax <= height2) {
                    break;
                }
                iMax *= 2;
            }
        } else {
            iMax = Math.max(width / width2, height / height2);
        }
        if (iMax >= 1) {
            i12 = iMax;
        }
        return considerMaxTextureSize(width, height, i12, z11);
    }

    public static float computeImageScale(ImageSize imageSize, ImageSize imageSize2, ViewScaleType viewScaleType, boolean z11) {
        int width = imageSize.getWidth();
        int height = imageSize.getHeight();
        int width2 = imageSize2.getWidth();
        int height2 = imageSize2.getHeight();
        float f11 = width;
        float f12 = f11 / width2;
        float f13 = height;
        float f14 = f13 / height2;
        if ((viewScaleType == ViewScaleType.FIT_INSIDE && f12 >= f14) || (viewScaleType == ViewScaleType.CROP && f12 < f14)) {
            height2 = (int) (f13 / f12);
        } else {
            width2 = (int) (f11 / f14);
        }
        if ((!z11 && width2 < width && height2 < height) || (z11 && width2 != width && height2 != height)) {
            return width2 / f11;
        }
        return 1.0f;
    }

    public static int computeMinImageSampleSize(ImageSize imageSize) {
        int width = imageSize.getWidth();
        int height = imageSize.getHeight();
        return Math.max((int) Math.ceil(width / maxBitmapSize.getWidth()), (int) Math.ceil(height / maxBitmapSize.getHeight()));
    }

    public static ImageSize defineTargetSizeForView(ImageAware imageAware, ImageSize imageSize) {
        int width = imageAware.getWidth();
        if (width <= 0) {
            width = imageSize.getWidth();
        }
        int height = imageAware.getHeight();
        if (height <= 0) {
            height = imageSize.getHeight();
        }
        return new ImageSize(width, height);
    }
}

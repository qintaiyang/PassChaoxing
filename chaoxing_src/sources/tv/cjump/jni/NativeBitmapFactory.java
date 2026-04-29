package tv.cjump.jni;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class NativeBitmapFactory {
    static Field nativeIntField;
    static boolean nativeLibLoaded;
    static boolean notLoadAgain;

    private static native Bitmap createBitmap(int i11, int i12, int i13, boolean z11);

    public static Bitmap createBitmap(int i11, int i12, Bitmap.Config config) {
        return createBitmap(i11, i12, config, config.equals(Bitmap.Config.ARGB_4444) || config.equals(Bitmap.Config.ARGB_8888));
    }

    private static native Bitmap createBitmap19(int i11, int i12, int i13, boolean z11);

    public static int getNativeConfig(Bitmap.Config config) {
        try {
            Field field = nativeIntField;
            if (field == null) {
                return 0;
            }
            return field.getInt(config);
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            return 0;
        } catch (IllegalArgumentException e12) {
            e12.printStackTrace();
            return 0;
        }
    }

    private static native boolean init();

    private static native boolean release();

    public static synchronized Bitmap createBitmap(int i11, int i12, Bitmap.Config config, boolean z11) {
        if (nativeLibLoaded && nativeIntField != null) {
            return createNativeBitmap(i11, i12, config, z11);
        }
        return Bitmap.createBitmap(i11, i12, config);
    }

    public static void initField() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = Bitmap.Config.class.getDeclaredField("nativeInt");
            nativeIntField = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e11) {
            nativeIntField = null;
            e11.printStackTrace();
        }
    }

    public static boolean isInNativeAlloc() {
        return nativeLibLoaded && nativeIntField != null;
    }

    public static void loadLibs() throws NoSuchFieldException, SecurityException {
        if (notLoadAgain) {
            return;
        }
        if (!DeviceUtils.isRealARMArch() && !DeviceUtils.isRealX86Arch()) {
            notLoadAgain = true;
            nativeLibLoaded = false;
            return;
        }
        if (nativeLibLoaded) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 23) {
                System.loadLibrary("ndkbitmap");
                nativeLibLoaded = true;
            } else {
                notLoadAgain = true;
                nativeLibLoaded = false;
            }
        } catch (Error e11) {
            e11.printStackTrace();
            notLoadAgain = true;
            nativeLibLoaded = false;
        } catch (Exception e12) {
            e12.printStackTrace();
            notLoadAgain = true;
            nativeLibLoaded = false;
        }
        if (nativeLibLoaded) {
            if (init()) {
                initField();
                if (!testLib()) {
                    release();
                    notLoadAgain = true;
                    nativeLibLoaded = false;
                }
            } else {
                release();
                notLoadAgain = true;
                nativeLibLoaded = false;
            }
        }
        Log.e("NativeBitmapFactory", "loaded" + nativeLibLoaded);
    }

    public static synchronized void releaseLibs() {
        boolean z11 = nativeLibLoaded;
        nativeIntField = null;
        nativeLibLoaded = false;
        if (z11) {
            release();
        }
    }

    @SuppressLint({"NewApi"})
    private static boolean testLib() {
        if (nativeIntField == null) {
            return false;
        }
        Bitmap bitmapCreateNativeBitmap = null;
        try {
            try {
                bitmapCreateNativeBitmap = createNativeBitmap(2, 2, Bitmap.Config.ARGB_8888, true);
                boolean zIsPremultiplied = bitmapCreateNativeBitmap != null && bitmapCreateNativeBitmap.getWidth() == 2 && bitmapCreateNativeBitmap.getHeight() == 2;
                if (zIsPremultiplied) {
                    if (!bitmapCreateNativeBitmap.isPremultiplied()) {
                        bitmapCreateNativeBitmap.setPremultiplied(true);
                    }
                    Canvas canvas = new Canvas(bitmapCreateNativeBitmap);
                    Paint paint = new Paint();
                    paint.setColor(SupportMenu.CATEGORY_MASK);
                    paint.setTextSize(20.0f);
                    canvas.drawRect(0.0f, 0.0f, bitmapCreateNativeBitmap.getWidth(), bitmapCreateNativeBitmap.getHeight(), paint);
                    canvas.drawText("TestLib", 0.0f, 0.0f, paint);
                    zIsPremultiplied = bitmapCreateNativeBitmap.isPremultiplied();
                }
                if (bitmapCreateNativeBitmap != null) {
                    bitmapCreateNativeBitmap.recycle();
                }
                return zIsPremultiplied;
            } catch (Error unused) {
                if (bitmapCreateNativeBitmap != null) {
                    bitmapCreateNativeBitmap.recycle();
                }
                return false;
            } catch (Exception e11) {
                Log.e("NativeBitmapFactory", "exception:" + e11.toString());
                if (bitmapCreateNativeBitmap != null) {
                    bitmapCreateNativeBitmap.recycle();
                }
                return false;
            }
        } catch (Throwable th2) {
            if (bitmapCreateNativeBitmap != null) {
                bitmapCreateNativeBitmap.recycle();
            }
            throw th2;
        }
    }

    private static Bitmap createNativeBitmap(int i11, int i12, Bitmap.Config config, boolean z11) {
        return createBitmap(i11, i12, getNativeConfig(config), z11);
    }

    public static void recycle(Bitmap bitmap) {
        bitmap.recycle();
    }
}

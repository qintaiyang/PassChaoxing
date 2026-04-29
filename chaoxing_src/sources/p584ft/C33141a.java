package p584ft;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33141a {
    /* renamed from: c */
    public static void m134559c(File saveDir, String jpgName, Bitmap bitmap) throws IOException {
        m134560d(saveDir, jpgName, bitmap, 0, 0);
    }

    /* renamed from: e */
    public static void m134561e(File saveDir, String pngName, Bitmap bitmap) throws IOException {
        m134562f(saveDir, pngName, bitmap, 0, 0);
    }

    /* renamed from: g */
    public static Bitmap m134563g(Bitmap bitmap, int newWidth, int newHeight) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(newWidth / width, newHeight / height);
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        } catch (OutOfMemoryError e11) {
            e11.printStackTrace();
            System.gc();
            return null;
        }
    }

    /* renamed from: d */
    public static void m134560d(File saveDir, String jpgName, Bitmap bitmap, int width, int height) throws IOException {
        m134558b(saveDir, jpgName, bitmap, Bitmap.CompressFormat.JPEG, width, height);
    }

    /* renamed from: f */
    public static void m134562f(File saveDir, String pngName, Bitmap bitmap, int width, int height) throws IOException {
        m134558b(saveDir, pngName, bitmap, Bitmap.CompressFormat.PNG, width, height);
    }

    /* renamed from: a */
    public static Bitmap m134557a(Drawable drawable) {
        Bitmap.Config config;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (drawable.getOpacity() != -1) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* renamed from: b */
    public static void m134558b(File saveDir, String jpgName, Bitmap bitmap, Bitmap.CompressFormat format, int width, int height) throws IOException {
        if (!saveDir.exists()) {
            saveDir.mkdirs();
        }
        File file = new File(saveDir, jpgName);
        try {
            file.createNewFile();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (width * height != 0) {
                Bitmap bitmapM134563g = m134563g(bitmap, width, height);
                if (bitmapM134563g != null) {
                    bitmapM134563g.compress(format, 100, fileOutputStream);
                }
            } else {
                bitmap.compress(format, 100, fileOutputStream);
            }
            try {
                fileOutputStream.flush();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
            try {
                fileOutputStream.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        } catch (FileNotFoundException e14) {
            e14.printStackTrace();
        }
    }

    /* renamed from: h */
    public static Bitmap m134564h(Bitmap bitmap, int newHeight) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f11 = newHeight / height;
        Matrix matrix = new Matrix();
        matrix.postScale(f11, f11);
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        } catch (OutOfMemoryError e11) {
            e11.printStackTrace();
            System.gc();
            return null;
        }
    }

    /* renamed from: i */
    public static Bitmap m134565i(Bitmap bitmap, int newWidth) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f11 = newWidth / width;
        Matrix matrix = new Matrix();
        matrix.postScale(f11, f11);
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        } catch (OutOfMemoryError e11) {
            e11.printStackTrace();
            System.gc();
            return null;
        }
    }
}

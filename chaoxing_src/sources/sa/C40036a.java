package sa;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: sa.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40036a {
    /* renamed from: c */
    public static void m162737c(File saveDir, String jpgName, Bitmap bitmap) throws IOException {
        m162738d(saveDir, jpgName, bitmap, 0, 0);
    }

    /* renamed from: e */
    public static void m162739e(File saveDir, String pngName, Bitmap bitmap) throws IOException {
        m162740f(saveDir, pngName, bitmap, 0, 0);
    }

    /* renamed from: a */
    public static Bitmap m162735a(byte[] imgData) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int length = imgData.length;
        options.inJustDecodeBounds = false;
        options.inDither = false;
        options.inPurgeable = true;
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        return NBSBitmapFactoryInstrumentation.decodeByteArray(imgData, 0, length, options);
    }

    /* renamed from: d */
    public static void m162738d(File saveDir, String jpgName, Bitmap bitmap, int width, int height) throws IOException {
        m162736b(saveDir, jpgName, bitmap, Bitmap.CompressFormat.JPEG, width, height);
    }

    /* renamed from: f */
    public static void m162740f(File saveDir, String pngName, Bitmap bitmap, int width, int height) throws IOException {
        m162736b(saveDir, pngName, bitmap, Bitmap.CompressFormat.PNG, width, height);
    }

    /* renamed from: b */
    public static void m162736b(File saveDir, String jpgName, Bitmap bitmap, Bitmap.CompressFormat format, int width, int height) throws IOException {
        FileOutputStream fileOutputStream;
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
            fileOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
            fileOutputStream = null;
        }
        if (fileOutputStream != null) {
            if (width * height != 0) {
                m162741g(bitmap, width, height).compress(format, 100, fileOutputStream);
            } else {
                bitmap.compress(format, 100, fileOutputStream);
            }
            try {
                fileOutputStream.flush();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
            try {
                fileOutputStream.close();
            } catch (IOException e14) {
                e14.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public static Bitmap m162741g(Bitmap bitmap, int newWidth, int newHeight) {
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

    /* renamed from: h */
    public static Bitmap m162742h(Bitmap bitmap, int newHeight) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f11 = newHeight / height;
        Matrix matrix = new Matrix();
        matrix.postScale(f11, f11);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    /* renamed from: i */
    public static Bitmap m162743i(Bitmap bitmap, int newWidth) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f11 = newWidth / width;
        Matrix matrix = new Matrix();
        matrix.postScale(f11, f11);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }
}

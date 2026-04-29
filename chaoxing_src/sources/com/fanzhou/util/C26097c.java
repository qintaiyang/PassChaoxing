package com.fanzhou.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.Base64;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.fanzhou.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26097c {

    /* renamed from: a */
    public static final String f100195a = "iconR_";

    /* renamed from: b */
    public static final String f100196b = "icon_";

    /* renamed from: c */
    public static final String f100197c = "c";

    /* renamed from: d */
    public static Bitmap m106578d(File imgFile) {
        return m106579e(imgFile, null);
    }

    /* renamed from: h */
    public static Bitmap m106582h(Bitmap bitmap, int reqWidth, int reqHeight) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f11 = reqWidth / width;
        float f12 = reqHeight / height;
        if (f11 == 1.0f && f12 == 1.0f) {
            return bitmap;
        }
        if (f11 > f12) {
            f11 = f12;
        }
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

    /* renamed from: m */
    public static void m106587m(File saveDir, String jpgName, Bitmap bitmap) throws IOException {
        m106588n(saveDir, jpgName, bitmap, 0, 0);
    }

    /* renamed from: o */
    public static void m106589o(File saveDir, String pngName, Bitmap bitmap) throws IOException {
        m106590p(saveDir, pngName, bitmap, 0, 0);
    }

    /* renamed from: q */
    public static Bitmap m106591q(Bitmap bitmap, int newWidth, int newHeight) {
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

    /* renamed from: r */
    public static Bitmap m106592r(Bitmap bitmap, int newHeight) {
        return m106593s(bitmap, newHeight, 0);
    }

    /* renamed from: t */
    public static Bitmap m106594t(Bitmap bitmap, int newWidth) {
        return m106595u(bitmap, newWidth, 0);
    }

    /* renamed from: v */
    public static Bitmap m106596v(String string) {
        try {
            byte[] bArrDecode = Base64.decode(string, 0);
            return NBSBitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: w */
    public static Bitmap m106597w(Bitmap bitmap, int pixels) throws Throwable {
        Bitmap bitmapCreateBitmap;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22907e(f100197c, "OOM!");
            System.gc();
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        float f11 = pixels;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        float width = bitmap.getWidth() < bitmap.getHeight() ? bitmap.getWidth() / 5 : bitmap.getHeight() / 5;
        if (width > f11) {
            f11 = width;
        }
        canvas.drawRoundRect(rectF, f11, f11, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    /* renamed from: x */
    public static Bitmap m106598x(Bitmap bitmap, int pixels) throws Throwable {
        Bitmap bitmapCreateBitmap;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22907e(f100197c, "OOM!");
            System.gc();
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        float f11 = pixels;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f11, f11, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    /* renamed from: a */
    public static String m106575a(Bitmap bitmap, int bitmapQuality) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, bitmapQuality, byteArrayOutputStream);
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
    }

    /* renamed from: b */
    public static int m106576b(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        int i11 = options.outHeight;
        int i12 = options.outWidth;
        if (i11 <= reqHeight && i12 <= reqWidth) {
            return 1;
        }
        int iRound = Math.round(i11 / reqHeight);
        int iRound2 = Math.round(i12 / reqWidth);
        return iRound < iRound2 ? iRound : iRound2;
    }

    /* renamed from: c */
    public static int[] m106577c(String path) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: f */
    public static Bitmap m106580f(String imgPath) {
        return m106578d(new File(imgPath));
    }

    /* renamed from: g */
    public static Bitmap m106581g(String imgPath, BitmapFactory.Options options) {
        return m106579e(new File(imgPath), options);
    }

    /* renamed from: i */
    public static Bitmap m106583i(String imgPath, int sampleSize) throws IOException {
        FileInputStream fileInputStream;
        File file = new File(imgPath);
        Bitmap bitmapDecodeStream = null;
        if (file.exists() && file.isFile()) {
            try {
                fileInputStream = new FileInputStream(imgPath);
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = sampleSize;
                    bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(fileInputStream, null, options);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        return bitmapDecodeStream;
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        }
        return bitmapDecodeStream;
    }

    /* renamed from: j */
    public static Bitmap m106584j(String imgPath, int reqWidth, int reqHeight) {
        File file = new File(imgPath);
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(imgPath, options);
        options.inSampleSize = m106576b(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        return NBSBitmapFactoryInstrumentation.decodeFile(imgPath, options);
    }

    /* renamed from: n */
    public static void m106588n(File saveDir, String jpgName, Bitmap bitmap, int width, int height) throws IOException {
        m106586l(saveDir, jpgName, bitmap, Bitmap.CompressFormat.JPEG, width, height);
    }

    /* renamed from: p */
    public static void m106590p(File saveDir, String pngName, Bitmap bitmap, int width, int height) throws IOException {
        m106586l(saveDir, pngName, bitmap, Bitmap.CompressFormat.PNG, width, height);
    }

    /* renamed from: e */
    public static Bitmap m106579e(File imgFile, BitmapFactory.Options options) throws IOException {
        FileInputStream fileInputStream;
        Bitmap bitmapDecodeStream = null;
        if (imgFile.exists() && imgFile.isFile()) {
            try {
                fileInputStream = new FileInputStream(imgFile.getAbsolutePath());
                try {
                    bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(fileInputStream, null, options);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        return bitmapDecodeStream;
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        }
        return bitmapDecodeStream;
    }

    /* renamed from: k */
    public static Bitmap m106585k(Context context, Bitmap source, int radius) {
        RenderScript renderScriptCreate = RenderScript.create(context);
        C6335d.m22919d().mo22909i(f100197c, "scale size:" + source.getWidth() + "*" + source.getHeight());
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, source);
        Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.setRadius((float) radius);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        allocationCreateTyped.copyTo(source);
        renderScriptCreate.destroy();
        return source;
    }

    /* renamed from: l */
    public static void m106586l(File saveDir, String jpgName, Bitmap bitmap, Bitmap.CompressFormat format, int width, int height) throws IOException {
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
                Bitmap bitmapM106591q = m106591q(bitmap, width, height);
                if (bitmapM106591q != null) {
                    bitmapM106591q.compress(format, 100, fileOutputStream);
                    bitmapM106591q.recycle();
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

    /* renamed from: s */
    public static Bitmap m106593s(Bitmap bitmap, int newHeight, int digree) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f11 = newHeight / height;
        Matrix matrix = new Matrix();
        matrix.postScale(f11, f11);
        if (digree != 0) {
            matrix.postRotate(digree);
        }
        try {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                bitmap.recycle();
                System.gc();
                return bitmapCreateBitmap;
            } catch (OutOfMemoryError e11) {
                e11.printStackTrace();
                bitmap.recycle();
                System.gc();
                return null;
            }
        } catch (Throwable th2) {
            bitmap.recycle();
            System.gc();
            throw th2;
        }
    }

    /* renamed from: u */
    public static Bitmap m106595u(Bitmap bitmap, int newWidth, int digree) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f11 = newWidth / width;
        Matrix matrix = new Matrix();
        matrix.postScale(f11, f11);
        if (digree != 0) {
            matrix.postRotate(digree);
        }
        try {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                bitmap.recycle();
                System.gc();
                return bitmapCreateBitmap;
            } catch (OutOfMemoryError e11) {
                e11.printStackTrace();
                bitmap.recycle();
                System.gc();
                return null;
            }
        } catch (Throwable th2) {
            bitmap.recycle();
            System.gc();
            throw th2;
        }
    }
}

package tc;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.Display;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import p946s9.C40035a;
import p984uc.C40494a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40270a {

    /* renamed from: a */
    public static final String f146643a = "BitmapUtils";

    /* renamed from: b */
    public static final long f146644b = 524288;

    /* renamed from: c */
    public static Bitmap m163488c(byte[] bArr) {
        return NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
    }

    /* renamed from: g */
    public static Bitmap m163492g(byte[] bArr) {
        Bitmap bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.postRotate(90.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
        bitmapDecodeByteArray.recycle();
        System.gc();
        return bitmapCreateBitmap;
    }

    /* renamed from: k */
    public static int m163496k(String str) {
        try {
            int attributeInt = new ExifInterface(new File(str).getAbsolutePath()).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: o */
    public static a m163500o(int i11, int i12, int i13) {
        float f11 = i11 / i12;
        double d11 = i13 / f11;
        return new a((int) (f11 * Math.sqrt(d11)), (int) Math.sqrt(d11));
    }

    /* renamed from: q */
    public static Bitmap m163502q(View view) {
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        return view.getDrawingCache();
    }

    /* renamed from: s */
    public static Bitmap m163503s(Bitmap bitmap, int i11, int i12) throws OutOfMemoryError {
        return m163504t(bitmap, i11, i12, 0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tc.a$a */
    public static class a {

        /* renamed from: a */
        public int f146645a;

        /* renamed from: b */
        public int f146646b;

        public a(int i11, int i12) {
            this.f146645a = i11;
            this.f146646b = i12;
        }
    }

    /* renamed from: a */
    public static byte[] m163486a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 30, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static byte[] m163487b(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: d */
    public static int m163489d(BitmapFactory.Options options, int i11, int i12) {
        int i13 = options.outHeight;
        int i14 = options.outWidth;
        int i15 = 1;
        if (i13 <= i12 && i14 <= i11) {
            return 1;
        }
        try {
            int i16 = i13 / 2;
            int i17 = i14 / 2;
            while (i16 / i15 >= i12 && i17 / i15 >= i11) {
                i15 *= 2;
            }
            return i15;
        } catch (Exception e11) {
            e11.printStackTrace();
            return i15;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m163490e(Bitmap bitmap) {
        int i11;
        float f11;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        bitmap.compress(compressFormat, 100, byteArrayOutputStream);
        if (byteArrayOutputStream.toByteArray().length / 1024 > 1024) {
            byteArrayOutputStream.reset();
            bitmap.compress(compressFormat, 50, byteArrayOutputStream);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeStream(byteArrayInputStream, null, options);
        options.inJustDecodeBounds = false;
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i12 > i13 && i12 > 480.0f) {
            f11 = i12 / 480.0f;
        } else {
            if (i12 >= i13 || i13 <= 800.0f) {
                i11 = 1;
                options.inSampleSize = i11 > 0 ? i11 : 1;
                return m163491f(NBSBitmapFactoryInstrumentation.decodeStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), null, options));
            }
            f11 = i13 / 800.0f;
        }
        i11 = (int) f11;
        options.inSampleSize = i11 > 0 ? i11 : 1;
        return m163491f(NBSBitmapFactoryInstrumentation.decodeStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), null, options));
    }

    /* renamed from: f */
    public static Bitmap m163491f(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        int i11 = 100;
        while (byteArrayOutputStream.toByteArray().length / 1024 > 100) {
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i11, byteArrayOutputStream);
            i11 -= 10;
        }
        return NBSBitmapFactoryInstrumentation.decodeStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), null, null);
    }

    /* renamed from: i */
    public static a m163494i(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(str, options);
        return new a(options.outWidth, options.outHeight);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m163495j(String str) {
        int i11;
        float f11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i12 > i13 && i12 > 480.0f) {
            f11 = i12 / 480.0f;
        } else {
            if (i12 >= i13 || i13 <= 800.0f) {
                i11 = 1;
                options.inSampleSize = i11 > 0 ? i11 : 1;
                return m163491f(NBSBitmapFactoryInstrumentation.decodeFile(str, options));
            }
            f11 = i13 / 800.0f;
        }
        i11 = (int) f11;
        options.inSampleSize = i11 > 0 ? i11 : 1;
        return m163491f(NBSBitmapFactoryInstrumentation.decodeFile(str, options));
    }

    /* renamed from: l */
    public static C40494a m163497l(String str, int i11, int i12, int i13) {
        try {
            C40494a c40494a = new C40494a();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeFile(str, options);
            c40494a.m164874f(options.outWidth);
            c40494a.m164873e(options.outHeight);
            options.inSampleSize = m163489d(options, i11, i12);
            if (i13 == 1) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            } else {
                options.inPreferredConfig = Bitmap.Config.RGB_565;
            }
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str, options);
            int iM163496k = m163496k(str);
            if (iM163496k > 0) {
                if (iM163496k % 360 == 90 || iM163496k % 360 == 270) {
                    int iM164876h = c40494a.m164876h();
                    c40494a.m164874f(c40494a.m164875g());
                    c40494a.m164873e(iM164876h);
                }
                Matrix matrix = new Matrix();
                matrix.postRotate(iM163496k);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
                bitmapDecodeFile.recycle();
                bitmapDecodeFile = bitmapCreateBitmap;
            }
            c40494a.m164872d(bitmapDecodeFile);
            return c40494a;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: n */
    public static Bitmap m163499n(String str, int i11, int i12) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeFile(str, options);
            options.inSampleSize = m163489d(options, i11, i12);
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str, options);
            int width = bitmapDecodeFile.getWidth();
            int height = bitmapDecodeFile.getHeight();
            Matrix matrix = new Matrix();
            int iM163496k = m163496k(str);
            if (iM163496k > 0) {
                matrix.setRotate(iM163496k, width >> 1, height >> 1);
            }
            float fMax = Math.max((i11 * 1.0f) / width, (i12 * 1.0f) / height);
            matrix.postScale(fMax, fMax);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, width, height, matrix, false);
            bitmapDecodeFile.recycle();
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: u */
    public static boolean m163505u(Bitmap bitmap, String str, int i11, int i12) throws IOException {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        } else {
            try {
                file.createNewFile();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        if (bitmap == null) {
            return false;
        }
        try {
            if (bitmap.isRecycled()) {
                return false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (i11 == 1) {
                bitmap.compress(Bitmap.CompressFormat.PNG, i12, fileOutputStream);
            } else {
                bitmap.compress(Bitmap.CompressFormat.JPEG, i12, fileOutputStream);
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
            return false;
        } catch (IOException e13) {
            e13.printStackTrace();
            return false;
        } catch (Exception e14) {
            e14.printStackTrace();
            return false;
        }
    }

    /* renamed from: v */
    public static boolean m163506v(Bitmap bitmap, String str) {
        FileOutputStream fileOutputStream;
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        try {
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            fileOutputStream = null;
        }
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return false;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory.getFreeSpace() < 10000) {
            Log.e("Utils", "存储空间不够");
            return false;
        }
        new File(externalStorageDirectory.getPath() + str).getParentFile().mkdirs();
        fileOutputStream = new FileOutputStream(externalStorageDirectory.getPath() + str);
        return bitmap.compress(compressFormat, 100, fileOutputStream);
    }

    /* renamed from: h */
    public static Bitmap m163493h(View view) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Drawable background = view.getBackground();
        if (background != null) {
            background.draw(canvas);
        } else {
            canvas.drawColor(-1);
        }
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0084 -> B:57:0x0097). Please report as a decompilation issue!!! */
    /* renamed from: m */
    public static Bitmap m163498m(Context context, Uri uri, int i11, int i12, int i13) throws Throwable {
        Bitmap bitmapDecodeFileDescriptor;
        Throwable th2;
        Exception exc;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Bitmap.Config config;
        Context applicationContext = context.getApplicationContext();
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        try {
            try {
                parcelFileDescriptorOpenFileDescriptor = applicationContext.getContentResolver().openFileDescriptor(uri, "r");
            } catch (Exception e12) {
                exc = e12;
                bitmapDecodeFileDescriptor = null;
            }
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                return null;
            }
            try {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                    options.inSampleSize = m163489d(options, i11, i12);
                    if (i13 == 1) {
                        config = Bitmap.Config.ARGB_8888;
                    } else {
                        config = Bitmap.Config.RGB_565;
                    }
                    options.inPreferredConfig = config;
                    options.inJustDecodeBounds = false;
                    bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                } catch (Exception e14) {
                    exc = e14;
                    bitmapDecodeFileDescriptor = null;
                }
                try {
                    int iM162733e = C40035a.m162733e(applicationContext, uri);
                    if (iM162733e > 0) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(iM162733e);
                        try {
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFileDescriptor, 0, 0, bitmapDecodeFileDescriptor.getWidth(), bitmapDecodeFileDescriptor.getHeight(), matrix, true);
                            bitmapDecodeFileDescriptor.recycle();
                            bitmapDecodeFileDescriptor = bitmapCreateBitmap;
                        } catch (OutOfMemoryError e15) {
                            e15.printStackTrace();
                            System.gc();
                        }
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Exception e16) {
                    exc = e16;
                    parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                    exc.printStackTrace();
                    if (parcelFileDescriptor != null) {
                        parcelFileDescriptor.close();
                    }
                    return bitmapDecodeFileDescriptor;
                }
                return bitmapDecodeFileDescriptor;
            } catch (Throwable th3) {
                th2 = th3;
                parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                if (parcelFileDescriptor != null) {
                    try {
                        parcelFileDescriptor.close();
                        throw th2;
                    } catch (IOException e17) {
                        e17.printStackTrace();
                        throw th2;
                    }
                }
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* renamed from: p */
    public static Bitmap m163501p(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        decorView.setDrawingCacheEnabled(true);
        decorView.buildDrawingCache();
        return decorView.getDrawingCache();
    }

    /* renamed from: t */
    public static Bitmap m163504t(Bitmap bitmap, int i11, int i12, int i13) throws OutOfMemoryError {
        int i14;
        int i15;
        boolean z11;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (i13 == 90 || i13 == 270) {
            i12 = i11;
            i11 = i12;
        }
        if (width <= i11 && height <= i12) {
            z11 = false;
            i15 = width;
            i14 = height;
        } else {
            if (width > height && width > i11) {
                i12 = (int) (height * (i11 / width));
            } else {
                i11 = (int) (width * (i12 / height));
            }
            i14 = i12;
            i15 = i11;
            z11 = true;
        }
        if (!z11 && i13 == 0) {
            return bitmap;
        }
        if (i13 == 0) {
            return Bitmap.createScaledBitmap(bitmap, i15, i14, true);
        }
        Matrix matrix = new Matrix();
        matrix.postScale(i15 / width, i14 / height);
        matrix.postRotate(i13);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    /* renamed from: r */
    public void m163507r(View view, Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        decorView.layout(0, 0, defaultDisplay.getWidth(), defaultDisplay.getHeight());
        decorView.setDrawingCacheEnabled(true);
        Bitmap.createBitmap(decorView.getDrawingCache());
    }
}

package p1063wv;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import bw.C3029b;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.util.C22800w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import p878q9.C39258a;
import p946s9.C40035a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: wv.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41244e {

    /* renamed from: a */
    public static final int f149771a = 1920;

    /* renamed from: b */
    public static final int f149772b = 720;

    /* renamed from: d */
    public static int m166802d(String path) {
        try {
            File file = new File(path);
            if (file.isFile() && file.exists()) {
                int attributeInt = new ExifInterface(path).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt == 3) {
                    return 180;
                }
                if (attributeInt == 6) {
                    return 90;
                }
                if (attributeInt == 8) {
                    return 270;
                }
            }
            return 0;
        } catch (IOException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0107 A[PHI: r1 r4
  0x0107: PHI (r1v3 java.lang.String) = (r1v8 java.lang.String), (r1v10 java.lang.String), (r1v5 java.lang.String) binds: [B:64:0x011a, B:71:0x0129, B:57:0x0105] A[DONT_GENERATE, DONT_INLINE]
  0x0107: PHI (r4v4 android.graphics.Bitmap) = (r4v2 android.graphics.Bitmap), (r4v3 android.graphics.Bitmap), (r4v17 android.graphics.Bitmap) binds: [B:64:0x011a, B:71:0x0129, B:57:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m166804f(Context context, Uri uri) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Throwable th2;
        OutOfMemoryError outOfMemoryError;
        Bitmap bitmapDecodeFileDescriptor;
        Exception exc;
        Bitmap bitmap = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        String str = null;
        if (context == null || uri == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            parcelFileDescriptorOpenFileDescriptor = applicationContext.getContentResolver().openFileDescriptor(uri, "r");
        } catch (IOException e11) {
            e11.printStackTrace();
            parcelFileDescriptorOpenFileDescriptor = null;
        }
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            return null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
            float fMax = Math.max(options.outWidth, options.outHeight) / 1920.0f;
            if (fMax > 8.0f) {
                fMax = 16.0f;
            } else if (fMax >= 6.0f) {
                fMax = 8.0f;
            } else if (fMax >= 3.0f) {
                fMax = 4.0f;
            } else if (fMax >= 1.5d) {
                fMax = 2.0f;
            }
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inJustDecodeBounds = true;
            if (fMax >= 2.0f) {
                options.inSampleSize = (int) fMax;
            }
            options.inJustDecodeBounds = false;
            bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
            try {
                try {
                    try {
                        int iM162733e = C40035a.m162733e(applicationContext, uri);
                        if (iM162733e > 0) {
                            Matrix matrix = new Matrix();
                            matrix.postRotate(iM162733e);
                            try {
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFileDescriptor, 0, 0, bitmapDecodeFileDescriptor.getWidth(), bitmapDecodeFileDescriptor.getHeight(), matrix, true);
                                bitmapDecodeFileDescriptor.recycle();
                                bitmapDecodeFileDescriptor = bitmapCreateBitmap;
                            } catch (OutOfMemoryError e12) {
                                e12.printStackTrace();
                                System.gc();
                            }
                        }
                        if (bitmapDecodeFileDescriptor != null) {
                            String absolutePath = new File(new File(C39258a.m159704f(applicationContext).getDirectory(), "images"), System.currentTimeMillis() + C19747o.f72588d).getAbsolutePath();
                            if (C26119y.m106933l0(bitmapDecodeFileDescriptor, absolutePath, Bitmap.CompressFormat.JPEG, 80)) {
                                str = absolutePath;
                            }
                        }
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    } catch (Exception e14) {
                        exc = e14;
                        exc.printStackTrace();
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                        if (bitmapDecodeFileDescriptor != null) {
                        }
                        return str;
                    }
                } catch (OutOfMemoryError e16) {
                    outOfMemoryError = e16;
                    outOfMemoryError.printStackTrace();
                    System.gc();
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (IOException e17) {
                        e17.printStackTrace();
                    }
                    if (bitmapDecodeFileDescriptor != null) {
                    }
                    return str;
                }
            } catch (Throwable th3) {
                th2 = th3;
                bitmap = bitmapDecodeFileDescriptor;
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException e18) {
                    e18.printStackTrace();
                }
                if (bitmap == null) {
                    throw th2;
                }
                bitmap.recycle();
                throw th2;
            }
        } catch (Exception e19) {
            exc = e19;
            bitmapDecodeFileDescriptor = null;
        } catch (OutOfMemoryError e21) {
            outOfMemoryError = e21;
            bitmapDecodeFileDescriptor = null;
        } catch (Throwable th4) {
            th2 = th4;
        }
        if (bitmapDecodeFileDescriptor != null) {
            bitmapDecodeFileDescriptor.recycle();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0118 A[PHI: r1 r3
  0x0118: PHI (r1v3 java.lang.String) = (r1v8 java.lang.String), (r1v10 java.lang.String), (r1v5 java.lang.String) binds: [B:70:0x012b, B:77:0x013a, B:63:0x0116] A[DONT_GENERATE, DONT_INLINE]
  0x0118: PHI (r3v4 android.graphics.Bitmap) = (r3v2 android.graphics.Bitmap), (r3v3 android.graphics.Bitmap), (r3v9 android.graphics.Bitmap) binds: [B:70:0x012b, B:77:0x013a, B:63:0x0116] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m166805g(Context context, Uri uri, double d11, int i11) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Throwable th2;
        OutOfMemoryError outOfMemoryError;
        Bitmap bitmapDecodeFileDescriptor;
        Exception exc;
        Bitmap bitmap = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        String str = null;
        if (context == null || uri == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            parcelFileDescriptorOpenFileDescriptor = applicationContext.getContentResolver().openFileDescriptor(uri, "r");
        } catch (IOException e11) {
            e11.printStackTrace();
            parcelFileDescriptorOpenFileDescriptor = null;
        }
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            return null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
            float fMax = Math.max(options.outWidth, options.outHeight) / i11;
            if (fMax > 8.0f) {
                fMax = 16.0f;
            } else if (fMax >= 6.0f) {
                fMax = 8.0f;
            } else if (fMax >= 3.0f) {
                fMax = 4.0f;
            } else if (fMax >= 1.5d) {
                fMax = 2.0f;
            }
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inJustDecodeBounds = true;
            if (fMax >= 2.0f) {
                options.inSampleSize = (int) fMax;
            }
            options.inJustDecodeBounds = false;
            bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
            try {
                try {
                    try {
                        int iM162733e = C40035a.m162733e(applicationContext, uri);
                        if (iM162733e > 0) {
                            Matrix matrix = new Matrix();
                            matrix.postRotate(iM162733e);
                            try {
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFileDescriptor, 0, 0, bitmapDecodeFileDescriptor.getWidth(), bitmapDecodeFileDescriptor.getHeight(), matrix, true);
                                bitmapDecodeFileDescriptor.recycle();
                                bitmapDecodeFileDescriptor = bitmapCreateBitmap;
                            } catch (OutOfMemoryError e12) {
                                e12.printStackTrace();
                                System.gc();
                            }
                        }
                        if (bitmapDecodeFileDescriptor != null) {
                            String absolutePath = new File(new File(C39258a.m159704f(applicationContext).getDirectory(), "images"), System.currentTimeMillis() + C19747o.f72588d).getAbsolutePath();
                            if (C26119y.m106933l0(bitmapDecodeFileDescriptor, absolutePath, Bitmap.CompressFormat.JPEG, (d11 == -1.0d || d11 > 1.0d) ? 30 : (int) (d11 * 100.0d))) {
                                str = absolutePath;
                            }
                        }
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    } catch (Exception e14) {
                        exc = e14;
                        exc.printStackTrace();
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                        if (bitmapDecodeFileDescriptor != null) {
                        }
                        return str;
                    }
                } catch (OutOfMemoryError e16) {
                    outOfMemoryError = e16;
                    outOfMemoryError.printStackTrace();
                    System.gc();
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (IOException e17) {
                        e17.printStackTrace();
                    }
                    if (bitmapDecodeFileDescriptor != null) {
                    }
                    return str;
                }
            } catch (Throwable th3) {
                th2 = th3;
                bitmap = bitmapDecodeFileDescriptor;
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException e18) {
                    e18.printStackTrace();
                }
                if (bitmap == null) {
                    throw th2;
                }
                bitmap.recycle();
                throw th2;
            }
        } catch (Exception e19) {
            exc = e19;
            bitmapDecodeFileDescriptor = null;
        } catch (OutOfMemoryError e21) {
            outOfMemoryError = e21;
            bitmapDecodeFileDescriptor = null;
        } catch (Throwable th4) {
            th2 = th4;
        }
        if (bitmapDecodeFileDescriptor != null) {
            bitmapDecodeFileDescriptor.recycle();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f4 A[PHI: r1 r10
  0x00f4: PHI (r1v3 android.graphics.Bitmap) = (r1v2 android.graphics.Bitmap), (r1v5 android.graphics.Bitmap) binds: [B:57:0x00f2, B:61:0x00fc] A[DONT_GENERATE, DONT_INLINE]
  0x00f4: PHI (r10v4 java.lang.String) = (r10v3 java.lang.String), (r10v6 java.lang.String) binds: [B:57:0x00f2, B:61:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m166806h(Context context, String str) throws Throwable {
        Throwable th2;
        OutOfMemoryError outOfMemoryError;
        String str2;
        Exception exc;
        Bitmap bitmap = null;
        str = null;
        String str3 = null;
        bitmap = null;
        Bitmap bitmap2 = null;
        if (context != null) {
            try {
                if (str != null) {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inPreferredConfig = Bitmap.Config.RGB_565;
                        options.inJustDecodeBounds = true;
                        NBSBitmapFactoryInstrumentation.decodeFile(str, options);
                        float fMax = Math.max(options.outWidth, options.outHeight) / 1920.0f;
                        if (fMax > 8.0f) {
                            fMax = 16.0f;
                        } else if (fMax >= 6.0f) {
                            fMax = 8.0f;
                        } else if (fMax >= 3.0f) {
                            fMax = 4.0f;
                        } else if (fMax >= 1.5d) {
                            fMax = 2.0f;
                        }
                        if (fMax >= 2.0f) {
                            options.inSampleSize = (int) fMax;
                        }
                        options.inJustDecodeBounds = false;
                        Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str, options);
                        try {
                            try {
                                try {
                                    int iM166802d = m166802d(str);
                                    if (iM166802d > 0) {
                                        Matrix matrix = new Matrix();
                                        matrix.postRotate(iM166802d);
                                        try {
                                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
                                            bitmapDecodeFile.recycle();
                                            bitmapDecodeFile = bitmapCreateBitmap;
                                        } catch (OutOfMemoryError e11) {
                                            e11.printStackTrace();
                                            System.gc();
                                        }
                                    }
                                    if (bitmapDecodeFile != null) {
                                        String string = new File(C3029b.m4691j().m4686e("images"), System.currentTimeMillis() + C19747o.f72588d).toString();
                                        try {
                                            if (C26119y.m106933l0(bitmapDecodeFile, string, Bitmap.CompressFormat.JPEG, 80)) {
                                                str3 = string;
                                            }
                                        } catch (Exception e12) {
                                            str2 = string;
                                            exc = e12;
                                            bitmap2 = bitmapDecodeFile;
                                            exc.printStackTrace();
                                            if (bitmap2 != null) {
                                                bitmap2.recycle();
                                            }
                                            return str2;
                                        } catch (OutOfMemoryError e13) {
                                            str2 = string;
                                            outOfMemoryError = e13;
                                            bitmap2 = bitmapDecodeFile;
                                            outOfMemoryError.printStackTrace();
                                            System.gc();
                                            if (bitmap2 != null) {
                                            }
                                            return str2;
                                        }
                                    }
                                    if (bitmapDecodeFile == null) {
                                        return str3;
                                    }
                                    bitmapDecodeFile.recycle();
                                    return str3;
                                } catch (Exception e14) {
                                    exc = e14;
                                    str2 = null;
                                }
                            } catch (OutOfMemoryError e15) {
                                outOfMemoryError = e15;
                                str2 = null;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            bitmap = bitmapDecodeFile;
                            if (bitmap == null) {
                                throw th2;
                            }
                            bitmap.recycle();
                            throw th2;
                        }
                    } catch (Exception e16) {
                        exc = e16;
                        str2 = null;
                    } catch (OutOfMemoryError e17) {
                        outOfMemoryError = e17;
                        str2 = null;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d1 A[PHI: r1 r10
  0x00d1: PHI (r1v3 android.graphics.Bitmap) = (r1v2 android.graphics.Bitmap), (r1v5 android.graphics.Bitmap) binds: [B:46:0x00cf, B:50:0x00d9] A[DONT_GENERATE, DONT_INLINE]
  0x00d1: PHI (r10v4 java.lang.String) = (r10v3 java.lang.String), (r10v6 java.lang.String) binds: [B:46:0x00cf, B:50:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m166807i(Context context, String str) throws Throwable {
        OutOfMemoryError outOfMemoryError;
        String str2;
        Exception exc;
        Throwable th2;
        Bitmap bitmap = null;
        str = null;
        String str3 = null;
        Bitmap bitmap2 = null;
        bitmap = null;
        if (context == null || str == null) {
            return null;
        }
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                options.inJustDecodeBounds = true;
                NBSBitmapFactoryInstrumentation.decodeFile(str, options);
                int iMin = Math.min(options.outWidth, options.outHeight);
                options.inSampleSize = Math.round(iMin > 720 ? iMin / 720.0f : 1.0f);
                options.inJustDecodeBounds = false;
                Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str, options);
                try {
                    try {
                        try {
                            int iM166802d = m166802d(str);
                            if (iM166802d > 0) {
                                Matrix matrix = new Matrix();
                                matrix.postRotate(iM166802d);
                                try {
                                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
                                    bitmapDecodeFile.recycle();
                                    bitmapDecodeFile = bitmapCreateBitmap;
                                } catch (OutOfMemoryError e11) {
                                    e11.printStackTrace();
                                    System.gc();
                                }
                            }
                            if (bitmapDecodeFile != null) {
                                String string = new File(C3029b.m4691j().m4686e("images"), System.currentTimeMillis() + C19747o.f72588d).toString();
                                try {
                                    if (C26119y.m106933l0(bitmapDecodeFile, string, Bitmap.CompressFormat.JPEG, 80)) {
                                        str3 = string;
                                    }
                                } catch (Exception e12) {
                                    str2 = string;
                                    exc = e12;
                                    bitmap = bitmapDecodeFile;
                                    exc.printStackTrace();
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                    }
                                    return str2;
                                } catch (OutOfMemoryError e13) {
                                    str2 = string;
                                    outOfMemoryError = e13;
                                    bitmap = bitmapDecodeFile;
                                    outOfMemoryError.printStackTrace();
                                    System.gc();
                                    if (bitmap != null) {
                                    }
                                    return str2;
                                }
                            }
                            if (bitmapDecodeFile == null) {
                                return str3;
                            }
                            bitmapDecodeFile.recycle();
                            return str3;
                        } catch (Exception e14) {
                            exc = e14;
                            str2 = null;
                        }
                    } catch (OutOfMemoryError e15) {
                        outOfMemoryError = e15;
                        str2 = null;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    bitmap2 = bitmapDecodeFile;
                    if (bitmap2 == null) {
                        throw th2;
                    }
                    bitmap2.recycle();
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Exception e16) {
            exc = e16;
            str2 = null;
        } catch (OutOfMemoryError e17) {
            outOfMemoryError = e17;
            str2 = null;
        }
    }

    /* renamed from: a */
    public static Bitmap m166799a(Bitmap image) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        image.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        int i11 = 100;
        while (byteArrayOutputStream.toByteArray().length / 1024 > 200) {
            byteArrayOutputStream.reset();
            image.compress(Bitmap.CompressFormat.JPEG, i11, byteArrayOutputStream);
            i11 -= 10;
        }
        return NBSBitmapFactoryInstrumentation.decodeStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m166800b(String path) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i13 < i12) {
            i11 = i13 > 720 ? i13 / 720 : 1;
        } else if (i12 > 720) {
            i11 = i12 / 720;
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i11;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return NBSBitmapFactoryInstrumentation.decodeFile(path, options);
    }

    /* renamed from: c */
    public static int m166801c(String filepath) {
        ExifInterface exifInterface;
        int attributeInt;
        try {
            exifInterface = new ExifInterface(filepath);
        } catch (IOException unused) {
            exifInterface = null;
        }
        if (exifInterface != null && (attributeInt = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, -1)) != -1) {
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt == 6) {
                return 90;
            }
            if (attributeInt == 8) {
                return 270;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0148 A[PHI: r2
  0x0148: PHI (r2v4 android.graphics.Bitmap) = (r2v3 android.graphics.Bitmap), (r2v5 android.graphics.Bitmap) binds: [B:84:0x0146, B:87:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m166803e(String path) throws Throwable {
        Throwable th2;
        String str;
        Bitmap bitmapM166800b;
        if (TextUtils.isEmpty(path)) {
            return path;
        }
        Bitmap bitmap = null;
        try {
            try {
                if (path.contains("chaoxing")) {
                    str = null;
                } else {
                    File file = new File(path);
                    if (!file.isFile()) {
                        System.gc();
                        return path;
                    }
                    String name = file.getName();
                    if (name.lastIndexOf(C3734b.f7400h) != -1) {
                        name = name.substring(0, name.lastIndexOf(C3734b.f7400h));
                    }
                    String strM4697f = C3030c.m4697f(path.replace(name, name + "_rotate_" + file.lastModified()));
                    if (new File(strM4697f).isFile()) {
                        System.gc();
                        return strM4697f;
                    }
                    if (!C22800w.m91530e(strM4697f)) {
                        strM4697f = strM4697f + C19747o.f72588d;
                    }
                    str = strM4697f;
                }
                bitmapM166800b = m166800b(path);
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (IOException e11) {
            e = e11;
        } catch (OutOfMemoryError e12) {
            e = e12;
        }
        if (bitmapM166800b == null) {
            if (bitmapM166800b != null) {
                bitmapM166800b.recycle();
            }
            System.gc();
            return path;
        }
        try {
            try {
                int iM166801c = m166801c(path);
                Matrix matrix = new Matrix();
                if (iM166801c != 0) {
                    matrix.postRotate(iM166801c);
                } else {
                    if (path.contains("chaoxing")) {
                        bitmapM166800b.recycle();
                        System.gc();
                        return path;
                    }
                    try {
                        InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(C38239s0.m157779n(new File(str)));
                        try {
                            InterfaceC38198g1 interfaceC38198g1M157785t = C38239s0.m157785t(new File(path));
                            try {
                                interfaceC38226mM157769d.mo157239X(interfaceC38198g1M157785t);
                                interfaceC38226mM157769d.flush();
                                if (interfaceC38198g1M157785t != null) {
                                    interfaceC38198g1M157785t.close();
                                }
                                interfaceC38226mM157769d.close();
                                bitmapM166800b.recycle();
                                System.gc();
                                return str;
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    path = str;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapM166800b, 0, 0, bitmapM166800b.getWidth(), bitmapM166800b.getHeight(), matrix, true);
                FileOutputStream fileOutputStream = new FileOutputStream(path);
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                bitmapM166800b.recycle();
            } catch (IOException e14) {
                e = e14;
                bitmap = bitmapM166800b;
                e.printStackTrace();
                if (bitmap != null) {
                    bitmap.recycle();
                }
                System.gc();
                return path;
            }
        } catch (OutOfMemoryError e15) {
            e = e15;
            bitmap = bitmapM166800b;
            e.printStackTrace();
            if (bitmap != null) {
            }
            System.gc();
            return path;
        } catch (Throwable th4) {
            th2 = th4;
            bitmap = bitmapM166800b;
            if (bitmap != null) {
                bitmap.recycle();
            }
            System.gc();
            throw th2;
        }
        System.gc();
        return path;
    }
}

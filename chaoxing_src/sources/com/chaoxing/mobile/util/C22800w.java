package com.chaoxing.mobile.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C19747o;
import com.fanzhou.util.C26104j;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import p878q9.C39258a;
import p946s9.C40035a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.util.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22800w {

    /* renamed from: a */
    public static final int f84251a = 1920;

    /* renamed from: a */
    public static boolean m91526a(Bitmap bitmap, int quality, File destFile) throws IOException {
        if (bitmap == null) {
            return false;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(destFile);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, quality, fileOutputStream);
                fileOutputStream.close();
                return true;
            } finally {
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22935D("------compressBitmap----quality==" + quality + "--destFile==" + destFile.getAbsolutePath() + "---e" + e11);
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public static String m91528c(ParcelFileDescriptor fd2, File dest) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(fd2.getFileDescriptor());
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(dest);
                try {
                    byte[] bArr = new byte[524288];
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        if (i11 == -1) {
                            String absolutePath = dest.getAbsolutePath();
                            fileOutputStream.close();
                            fileInputStream.close();
                            return absolutePath;
                        }
                        fileOutputStream.write(bArr, 0, i11);
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m91527b(Context context, UriFile imageUriFile) {
        Bitmap bitmap;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Bitmap bitmap2;
        String strM91528c;
        String strM91528c2;
        C6335d.m22919d().m23008u().mo22935D("------compressImage4Editor----");
        Bitmap bitmap3 = null;
        try {
            Uri uri = imageUriFile.getUri();
            Context applicationContext = context.getApplicationContext();
            parcelFileDescriptorOpenFileDescriptor = applicationContext.getContentResolver().openFileDescriptor(uri, "r");
            try {
                File file = new File(new File(C39258a.m159707i(applicationContext, "note", "images").getDirectory().getAbsolutePath()), m91529d(uri, imageUriFile.getName(), "compress", imageUriFile.lastModified()));
                if (file.exists()) {
                    strM91528c2 = file.getAbsolutePath();
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                    return strM91528c2;
                }
                Bitmap bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, new BitmapFactory.Options());
                try {
                    if (bitmapDecodeFileDescriptor == null) {
                        strM91528c2 = m91528c(parcelFileDescriptorOpenFileDescriptor, file);
                        if (bitmapDecodeFileDescriptor != null) {
                            bitmapDecodeFileDescriptor.recycle();
                        }
                    } else {
                        Bitmap bitmapM91532g = m91532g(bitmapDecodeFileDescriptor, 1920, C40035a.m162733e(applicationContext, uri));
                        try {
                            if (m91526a(bitmapM91532g, 80, file)) {
                                strM91528c = file.getAbsolutePath();
                                bitmapDecodeFileDescriptor.recycle();
                                if (bitmapM91532g != null) {
                                    bitmapM91532g.recycle();
                                }
                            } else {
                                strM91528c = m91528c(parcelFileDescriptorOpenFileDescriptor, file);
                                bitmapDecodeFileDescriptor.recycle();
                                if (bitmapM91532g != null) {
                                    bitmapM91532g.recycle();
                                }
                            }
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                                return strM91528c;
                            } catch (IOException e11) {
                                e11.printStackTrace();
                                return strM91528c;
                            }
                        } catch (Exception e12) {
                            bitmap = bitmapM91532g;
                            e = e12;
                            bitmap2 = bitmapDecodeFileDescriptor;
                            try {
                                e.printStackTrace();
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                }
                                if (bitmap != null) {
                                    bitmap.recycle();
                                }
                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    try {
                                        parcelFileDescriptorOpenFileDescriptor.close();
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                return null;
                            } catch (Throwable th2) {
                                th = th2;
                                bitmap3 = bitmap2;
                                if (bitmap3 != null) {
                                    bitmap3.recycle();
                                }
                                if (bitmap != null) {
                                    bitmap.recycle();
                                }
                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    try {
                                        parcelFileDescriptorOpenFileDescriptor.close();
                                    } catch (IOException e14) {
                                        e14.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            bitmap = bitmapM91532g;
                            th = th3;
                            bitmap3 = bitmapDecodeFileDescriptor;
                            if (bitmap3 != null) {
                            }
                            if (bitmap != null) {
                            }
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                            }
                            throw th;
                        }
                    }
                } catch (Exception e15) {
                    e = e15;
                    bitmap2 = bitmapDecodeFileDescriptor;
                    bitmap = null;
                } catch (Throwable th4) {
                    th = th4;
                    bitmap3 = bitmapDecodeFileDescriptor;
                    bitmap = null;
                }
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return strM91528c2;
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            } catch (Exception e17) {
                e = e17;
                bitmap = null;
                bitmap2 = null;
            } catch (Throwable th5) {
                th = th5;
                bitmap = null;
            }
        } catch (Exception e18) {
            e = e18;
            bitmap = null;
            bitmap2 = null;
            parcelFileDescriptorOpenFileDescriptor = null;
        } catch (Throwable th6) {
            th = th6;
            bitmap = null;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
    }

    /* renamed from: d */
    public static String m91529d(Uri uri, String originalName, String type, long lastModify) {
        String strSubstring;
        int iLastIndexOf;
        if (C33960f.m137137m(originalName) && (iLastIndexOf = originalName.lastIndexOf(C3734b.f7400h)) != -1) {
            strSubstring = originalName.substring(iLastIndexOf + 1);
        } else {
            strSubstring = null;
        }
        String str = "jpg";
        if (C33960f.m137127c(strSubstring)) {
            strSubstring = "jpg";
        }
        if (!strSubstring.toLowerCase().equals("heic")) {
            str = strSubstring;
        }
        return C26104j.m106658d(uri.toString() + "_" + type + "_" + lastModify) + C3734b.f7400h + str;
    }

    /* renamed from: e */
    public static boolean m91530e(String name) {
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        String lowerCase = name.toLowerCase();
        if (!lowerCase.endsWith(C19747o.f72588d) && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".bmp") && !lowerCase.endsWith(".heic")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m91531f(Context context, UriFile imageUriFile) {
        Bitmap bitmap;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Bitmap bitmapDecodeFileDescriptor;
        Uri uri;
        Context applicationContext;
        Bitmap bitmapM91533h;
        String absolutePath;
        String absolutePath2;
        C6335d.m22919d().m23008u().mo22935D("------rotateImage4Editor----");
        Bitmap bitmap2 = null;
        try {
            uri = imageUriFile.getUri();
            applicationContext = context.getApplicationContext();
            parcelFileDescriptorOpenFileDescriptor = applicationContext.getContentResolver().openFileDescriptor(uri, "r");
        } catch (Exception e11) {
            e = e11;
            bitmap = null;
            parcelFileDescriptorOpenFileDescriptor = null;
            bitmapDecodeFileDescriptor = null;
        } catch (Throwable th2) {
            th = th2;
            bitmap = null;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
        try {
            File file = new File(new File(C39258a.m159707i(applicationContext, "note", "images").getDirectory().getAbsolutePath()), m91529d(uri, imageUriFile.getName(), "rotate", imageUriFile.lastModified()));
            if (file.exists()) {
                absolutePath2 = file.getAbsolutePath();
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                }
                return absolutePath2;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
            try {
                if (bitmapDecodeFileDescriptor == null) {
                    absolutePath2 = m91528c(parcelFileDescriptorOpenFileDescriptor, file);
                    if (bitmapDecodeFileDescriptor != null) {
                        bitmapDecodeFileDescriptor.recycle();
                    }
                } else {
                    try {
                        if (TextUtils.equals("image/heif", options.outMimeType)) {
                            C6335d.m22919d().m23008u().mo22935D("------rotateImage4Editor----image/heif---");
                            if (m91526a(bitmapDecodeFileDescriptor, 100, file)) {
                                absolutePath2 = file.getAbsolutePath();
                                bitmapDecodeFileDescriptor.recycle();
                            }
                        } else {
                            int iM162733e = C40035a.m162733e(applicationContext, uri);
                            if (iM162733e > 0) {
                                Matrix matrix = new Matrix();
                                matrix.postRotate(iM162733e);
                                bitmapM91533h = m91533h(bitmapDecodeFileDescriptor, matrix);
                                try {
                                    if (m91526a(bitmapM91533h, 100, file)) {
                                        absolutePath = file.getAbsolutePath();
                                        bitmapDecodeFileDescriptor.recycle();
                                        if (bitmapM91533h != null) {
                                            bitmapM91533h.recycle();
                                        }
                                    }
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                    return absolutePath;
                                } catch (Exception e12) {
                                    bitmap = bitmapM91533h;
                                    e = e12;
                                    try {
                                        e.printStackTrace();
                                        if (bitmapDecodeFileDescriptor != null) {
                                            bitmapDecodeFileDescriptor.recycle();
                                        }
                                        if (bitmap != null) {
                                            bitmap.recycle();
                                        }
                                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                                            try {
                                                parcelFileDescriptorOpenFileDescriptor.close();
                                            } catch (IOException e13) {
                                                e13.printStackTrace();
                                            }
                                        }
                                        return null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bitmap2 = bitmapDecodeFileDescriptor;
                                        if (bitmap2 != null) {
                                            bitmap2.recycle();
                                        }
                                        if (bitmap != null) {
                                            bitmap.recycle();
                                        }
                                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                                            try {
                                                parcelFileDescriptorOpenFileDescriptor.close();
                                            } catch (IOException e14) {
                                                e14.printStackTrace();
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    bitmap = bitmapM91533h;
                                    th = th4;
                                    bitmap2 = bitmapDecodeFileDescriptor;
                                    if (bitmap2 != null) {
                                    }
                                    if (bitmap != null) {
                                    }
                                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    }
                                    throw th;
                                }
                            }
                            absolutePath = m91528c(parcelFileDescriptorOpenFileDescriptor, file);
                            bitmapDecodeFileDescriptor.recycle();
                            if (bitmapM91533h != null) {
                                bitmapM91533h.recycle();
                            }
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return absolutePath;
                        }
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return absolutePath;
                    } catch (IOException e15) {
                        e15.printStackTrace();
                        return absolutePath;
                    }
                    bitmapM91533h = null;
                    absolutePath = m91528c(parcelFileDescriptorOpenFileDescriptor, file);
                    bitmapDecodeFileDescriptor.recycle();
                    if (bitmapM91533h != null) {
                    }
                }
            } catch (Exception e16) {
                e = e16;
                bitmap = null;
            } catch (Throwable th5) {
                th = th5;
                bitmap = null;
            }
            try {
                parcelFileDescriptorOpenFileDescriptor.close();
                return absolutePath2;
            } catch (IOException e17) {
                e17.printStackTrace();
            }
        } catch (Exception e18) {
            e = e18;
            bitmap = null;
            bitmapDecodeFileDescriptor = null;
        } catch (Throwable th6) {
            th = th6;
            bitmap = null;
            if (bitmap2 != null) {
            }
            if (bitmap != null) {
            }
            if (parcelFileDescriptorOpenFileDescriptor != null) {
            }
            throw th;
        }
    }

    /* renamed from: g */
    public static Bitmap m91532g(Bitmap bitmap, int requiredSize, int degree) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (height >= width ? width <= requiredSize : height <= requiredSize) {
            requiredSize = height;
        }
        if (requiredSize == 0) {
            return bitmap;
        }
        float f11 = requiredSize / height;
        Matrix matrix = new Matrix();
        matrix.postScale(f11, f11);
        if (degree != 0) {
            matrix.postRotate(degree);
        }
        return m91533h(bitmap, matrix);
    }

    /* renamed from: h */
    public static Bitmap m91533h(Bitmap bitmap, Matrix matrix) {
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (OutOfMemoryError e11) {
            e11.printStackTrace();
            System.gc();
            return null;
        }
    }
}

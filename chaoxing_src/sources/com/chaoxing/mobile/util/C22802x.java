package com.chaoxing.mobile.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.opengl.GLES10;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C19747o;
import com.fanzhou.util.C26097c;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;
import p849p3.C38883g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.util.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22802x {

    /* renamed from: a */
    public static final int f84252a = 1920;

    /* renamed from: b */
    public static final int f84253b = 2048;

    /* renamed from: c */
    public static int f84254c = m91547l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.x$a */
    public class a extends AbstractC41861n<File> {

        /* renamed from: d */
        public final /* synthetic */ String f84255d;

        /* renamed from: e */
        public final /* synthetic */ MutableLiveData f84256e;

        public a(final String val$oriPath, final MutableLiveData val$liveData) {
            this.f84255d = val$oriPath;
            this.f84256e = val$liveData;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(File file, InterfaceC0070f<? super File> transition) {
            if (file == null || !file.isFile() || !file.exists() || C26117w.m106867s(this.f84255d)) {
                this.f84256e.postValue(null);
                return;
            }
            File file2 = new File(this.f84255d);
            C26119y.m106922g(file, file2);
            this.f84256e.postValue(file2);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            this.f84256e.postValue(null);
        }

        @Override // p1144z3.AbstractC41849b, com.bumptech.glide.manager.InterfaceC5559m
        public void onStart() {
        }
    }

    /* renamed from: a */
    public static int[] m91536a(int width, int height) {
        int[] iArr = {width, height};
        if (height > m91548m()) {
            int iM91548m = m91548m();
            iArr[1] = iM91548m;
            iArr[0] = (width * iM91548m) / height;
        }
        if (iArr[1] == 0) {
            iArr[1] = 1;
        }
        return iArr;
    }

    /* renamed from: d */
    public static boolean m91539d(String imgStr, String imgFilePath) {
        if (imgStr == null) {
            return false;
        }
        try {
            byte[] bArrM91316a = C22762d.m91316a(imgStr);
            for (int i11 = 0; i11 < bArrM91316a.length; i11++) {
                byte b11 = bArrM91316a[i11];
                if (b11 < 0) {
                    bArrM91316a[i11] = (byte) (b11 + 256);
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(imgFilePath);
            fileOutputStream.write(bArrM91316a);
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: g */
    public static String m91542g(Bitmap bitmap, String cid) {
        if (bitmap == null) {
            return null;
        }
        if (TextUtils.isEmpty(cid)) {
            cid = UUID.randomUUID().toString();
        }
        String strM4697f = C3030c.m4697f(cid);
        if (!TextUtils.isEmpty(strM4697f)) {
            if (new File(strM4697f).isFile()) {
                return strM4697f;
            }
            if (strM4697f.endsWith(C3734b.f7400h)) {
                strM4697f.contains("jpg");
            } else {
                strM4697f = strM4697f + C19747o.f72588d;
            }
        }
        Bitmap bitmapM91553r = m91553r(bitmap, 0);
        if (bitmapM91553r == null) {
            return null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(strM4697f);
            bitmapM91553r.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return strM4697f;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: k */
    public static int m91546k() {
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        return iArr[0];
    }

    /* renamed from: b */
    public static int[] m91537b(String filePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(filePath, options);
        options.inSampleSize = 1;
        options.inJustDecodeBounds = false;
        return m91536a(options.outWidth, options.outHeight);
    }

    /* renamed from: c */
    public static ByteArrayOutputStream m91538c(Bitmap photoBM) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        photoBM.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        return byteArrayOutputStream;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m91540e(String path) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i13 < i12) {
            i11 = i13 > 1920 ? i13 / 1920 : 1;
        } else if (i12 > 1920) {
            i11 = i12 / 1920;
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i11;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return NBSBitmapFactoryInstrumentation.decodeFile(path, options);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m91541f(String path, int baseSize) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i13 < i12) {
            i11 = i13 > baseSize ? i13 / baseSize : 1;
        } else if (i12 > baseSize) {
            i11 = i12 / baseSize;
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i11;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return NBSBitmapFactoryInstrumentation.decodeFile(path, options);
    }

    /* renamed from: h */
    public static String m91543h(String path) throws IOException {
        Bitmap bitmapM91553r;
        File file = new File(path);
        if (!file.isFile()) {
            return path;
        }
        String name = file.getName();
        if (name.lastIndexOf(C3734b.f7400h) != -1) {
            name = name.substring(0, name.lastIndexOf(C3734b.f7400h));
        }
        String strM4697f = C3030c.m4697f(path.replace(name, name + "_" + file.lastModified()));
        if (!TextUtils.isEmpty(strM4697f)) {
            if (new File(strM4697f).isFile()) {
                return strM4697f;
            }
            if (!C22800w.m91530e(strM4697f)) {
                strM4697f = strM4697f + C19747o.f72588d;
            }
        }
        Bitmap bitmapM91540e = m91540e(path);
        if (bitmapM91540e != null && (bitmapM91553r = m91553r(bitmapM91540e, m91545j(path))) != null && bitmapM91540e != bitmapM91553r) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(strM4697f);
                bitmapM91553r.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return strM4697f;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return path;
    }

    /* renamed from: i */
    public static String m91544i(String path, int baseSize, int quality) throws IOException {
        Bitmap bitmapM91554s;
        File file = new File(path);
        if (!file.isFile()) {
            return path;
        }
        String name = file.getName();
        if (name.lastIndexOf(C3734b.f7400h) != -1) {
            name = name.substring(0, name.lastIndexOf(C3734b.f7400h));
        }
        String strM4697f = C3030c.m4697f(path.replace(name, name + "_" + file.lastModified()));
        if (!TextUtils.isEmpty(strM4697f)) {
            if (new File(strM4697f).isFile()) {
                return strM4697f;
            }
            if (!C22800w.m91530e(strM4697f)) {
                strM4697f = strM4697f + C19747o.f72588d;
            }
        }
        Bitmap bitmapM91541f = m91541f(path, baseSize);
        if (bitmapM91541f != null && (bitmapM91554s = m91554s(bitmapM91541f, baseSize, m91545j(path))) != null && bitmapM91541f != bitmapM91554s) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(strM4697f);
                bitmapM91554s.compress(Bitmap.CompressFormat.JPEG, quality, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return strM4697f;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return path;
    }

    /* renamed from: j */
    public static int m91545j(String filepath) {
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

    /* renamed from: m */
    public static int m91548m() {
        return f84254c;
    }

    /* renamed from: n */
    public static int[] m91549n(String filePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(filePath, options);
        options.inSampleSize = 1;
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0150 A[PHI: r2 r12
  0x0150: PHI (r2v4 android.graphics.Bitmap) = (r2v3 android.graphics.Bitmap), (r2v5 android.graphics.Bitmap) binds: [B:86:0x014e, B:89:0x0157] A[DONT_GENERATE, DONT_INLINE]
  0x0150: PHI (r12v3 'path' java.lang.String) = (r12v0 'path' java.lang.String), (r12v4 'path' java.lang.String) binds: [B:86:0x014e, B:89:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m91552q(String path) throws Throwable {
        Throwable th2;
        File file;
        String str;
        Bitmap bitmapDecodeFile;
        if (TextUtils.isEmpty(path)) {
            return path;
        }
        Bitmap bitmap = null;
        try {
            try {
                file = new File(path);
                if (path.contains("chaoxing")) {
                    str = null;
                } else {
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
                bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(path);
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (IOException e11) {
            e = e11;
        } catch (OutOfMemoryError e12) {
            e = e12;
        }
        if (bitmapDecodeFile == null) {
            if (bitmapDecodeFile != null) {
                bitmapDecodeFile.recycle();
            }
            System.gc();
            return path;
        }
        try {
            try {
                int iM91545j = m91545j(path);
                Matrix matrix = new Matrix();
                if (!C26099e.m106610h(file)) {
                    if (iM91545j != 0) {
                        matrix.postRotate(iM91545j);
                    } else {
                        if (path.contains("chaoxing")) {
                            bitmapDecodeFile.recycle();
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
                                    bitmapDecodeFile.recycle();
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
                }
                if (!TextUtils.isEmpty(str)) {
                    path = str;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
                FileOutputStream fileOutputStream = new FileOutputStream(path);
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                bitmapDecodeFile.recycle();
            } catch (IOException e14) {
                e = e14;
                bitmap = bitmapDecodeFile;
                e.printStackTrace();
                if (bitmap != null) {
                    bitmap.recycle();
                }
                System.gc();
                return path;
            }
        } catch (OutOfMemoryError e15) {
            e = e15;
            bitmap = bitmapDecodeFile;
            e.printStackTrace();
            if (bitmap != null) {
            }
            System.gc();
            return path;
        } catch (Throwable th4) {
            th2 = th4;
            bitmap = bitmapDecodeFile;
            if (bitmap != null) {
                bitmap.recycle();
            }
            System.gc();
            throw th2;
        }
        System.gc();
        return path;
    }

    /* renamed from: r */
    public static Bitmap m91553r(Bitmap photoBM, int degree) {
        return m91554s(photoBM, 1920, degree);
    }

    /* renamed from: l */
    public static int m91547l() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12351, 12430, 12329, 0, 12339, 1, 12344}, eGLConfigArr, 1, new int[1]);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLSurface eGLSurfaceEglCreatePbufferSurface = egl10.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, 64, 12374, 64, 12344});
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, eGLContext, new int[]{12440, 1, 12344});
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, eGLContext);
        egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
        egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        egl10.eglTerminate(eGLDisplayEglGetDisplay);
        return iArr[0];
    }

    /* renamed from: o */
    public static LiveData<File> m91550o(Context context, final String oriPath, String url) {
        if (!C26119y.m106919e0(context) && !TextUtils.isEmpty(oriPath) && !TextUtils.isEmpty(url)) {
            return m91551p(context, oriPath, new C38883g(url));
        }
        return null;
    }

    /* renamed from: p */
    public static LiveData<File> m91551p(Context context, final String oriPath, C38883g url) {
        if (!C26119y.m106919e0(context) && !TextUtils.isEmpty(oriPath) && url != null) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            ComponentCallbacks2C5403c.m17354E(context).mo17508j(url).m17536b1(new a(oriPath, mutableLiveData));
            return mutableLiveData;
        }
        return null;
    }

    /* renamed from: s */
    public static Bitmap m91554s(Bitmap photoBM, int size, int degree) {
        int width = photoBM.getWidth();
        int height = photoBM.getHeight();
        if (height < width) {
            if (height > size) {
                return C26097c.m106593s(photoBM, size, degree);
            }
            return photoBM;
        }
        if (width > size) {
            return C26097c.m106595u(photoBM, size, degree);
        }
        return photoBM;
    }

    /* renamed from: t */
    public static String m91555t(String path) throws IOException {
        Bitmap bitmapM91553r;
        Bitmap bitmapM91540e = m91540e(path);
        if (bitmapM91540e != null && (bitmapM91553r = m91553r(bitmapM91540e, m91545j(path))) != null && bitmapM91540e != bitmapM91553r) {
            String strM4697f = C3030c.m4697f(path);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(strM4697f);
                bitmapM91553r.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return strM4697f;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return path;
    }
}

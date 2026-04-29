package com.chaoxing.mobile.exam.collect;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.hardware.Camera;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.facedetection.p211rw.util.C6894e;
import com.hyphenate.util.ImageUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33959e;
import ie.C33960f;
import java.io.File;
import p627hh.C33636a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.collect.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12183g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.collect.g$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C33636a val$data;
        final /* synthetic */ String val$name;
        final /* synthetic */ String val$parent;
        final /* synthetic */ MutableLiveData val$saveLiveData;

        public a(final C33636a val$data, final String val$parent, final String val$name, final MutableLiveData val$saveLiveData) {
            this.val$data = val$data;
            this.val$parent = val$parent;
            this.val$name = val$name;
            this.val$saveLiveData = val$saveLiveData;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM46989d = C12183g.m46989d(this.val$data, this.val$parent, this.val$name);
            MutableLiveData mutableLiveData = this.val$saveLiveData;
            if (C33960f.m137137m(strM46989d)) {
                file = new File(strM46989d);
            } else {
                file = null;
            }
            mutableLiveData.postValue(file);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: c */
    public static Bitmap m46988c(Bitmap bitmap, int reqWidth, int reqHeight) {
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

    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m46989d(C33636a data, String parent, String name) throws Throwable {
        Bitmap bitmapM46988c;
        File file;
        Bitmap bitmap = null;
        try {
            boolean z11 = data.f128512a;
            int i11 = z11 ? (360 - data.f128516e) % 360 : data.f128516e;
            byte[] bArr = data.f128513b;
            Camera.Size size = data.f128514c;
            Bitmap bitmapM25373a = C6894e.m25373a(bArr, size.width, size.height, i11, z11);
            try {
                File file2 = new File(parent);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file = new File(file2, name);
                bitmapM46988c = (i11 == 90 || i11 == 270) ? m46988c(bitmapM25373a, 540, ImageUtils.SCALE_IMAGE_HEIGHT) : m46988c(bitmapM25373a, ImageUtils.SCALE_IMAGE_HEIGHT, 540);
                if (bitmapM25373a != null) {
                    try {
                        bitmapM25373a.recycle();
                    } catch (Exception e11) {
                        e = e11;
                        bitmap = bitmapM25373a;
                        e = e;
                        e.printStackTrace();
                        if (bitmap != null) {
                        }
                        if (bitmapM46988c == null) {
                        }
                        bitmapM46988c.recycle();
                        return "";
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = bitmapM25373a;
                        th = th;
                        if (bitmap != null) {
                        }
                        if (bitmapM46988c != null) {
                        }
                        throw th;
                    }
                } else {
                    bitmap = bitmapM25373a;
                }
                try {
                    try {
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        if (bitmapM46988c == null) {
                            return "";
                        }
                        bitmapM46988c.recycle();
                        return "";
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    if (bitmapM46988c != null) {
                        bitmapM46988c.recycle();
                    }
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
                bitmapM46988c = null;
            } catch (Throwable th4) {
                th = th4;
                bitmapM46988c = null;
            }
        } catch (Exception e14) {
            e = e14;
            bitmapM46988c = null;
        } catch (Throwable th5) {
            th = th5;
            bitmapM46988c = null;
        }
        if (C33959e.m137124e(bitmapM46988c, file, Bitmap.CompressFormat.JPEG, 60)) {
            String absolutePath = file.getAbsolutePath();
            if (bitmap != null) {
                bitmap.recycle();
            }
            if (bitmapM46988c != null) {
                bitmapM46988c.recycle();
            }
            return absolutePath;
        }
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (bitmapM46988c == null) {
            return "";
        }
        bitmapM46988c.recycle();
        return "";
    }

    /* renamed from: a */
    public static LiveData<File> m46986a(C33636a data, String parent, String name) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new a(data, parent, name, mutableLiveData)).start();
        return mutableLiveData;
    }

    /* renamed from: b */
    public static void m46987b(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            m46987b(file2);
        }
    }
}

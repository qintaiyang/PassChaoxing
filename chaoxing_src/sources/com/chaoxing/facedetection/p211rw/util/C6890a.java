package com.chaoxing.facedetection.p211rw.util;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.facedetection.p211rw.capture.picture.C6885c;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33959e;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.rw.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6890a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.facedetection.rw.util.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ byte[] val$data;
        final /* synthetic */ String val$name;
        final /* synthetic */ String val$parent;
        final /* synthetic */ MutableLiveData val$saveLiveData;

        public a(byte[] bArr, String str, String str2, MutableLiveData mutableLiveData) {
            this.val$data = bArr;
            this.val$parent = str;
            this.val$name = str2;
            this.val$saveLiveData = mutableLiveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmap;
            Bitmap bitmapDecodeByteArray;
            File file;
            boolean zM137124e;
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapCreateBitmap = null;
            try {
                byte[] bArr = this.val$data;
                bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArr, 0, bArr.length);
                try {
                    int width = bitmapDecodeByteArray.getWidth();
                    int height = bitmapDecodeByteArray.getHeight();
                    Matrix matrix = new Matrix();
                    matrix.postScale(-1.0f, 1.0f);
                    if (width > height) {
                        matrix.postRotate(90.0f);
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
                    bitmapDecodeByteArray.recycle();
                    File file2 = new File(this.val$parent);
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    file = new File(file2, this.val$name);
                    zM137124e = C33959e.m137124e(bitmapCreateBitmap, file, Bitmap.CompressFormat.JPEG, 70);
                    bitmapCreateBitmap.recycle();
                } catch (Throwable th2) {
                    th = th2;
                    bitmap = bitmapCreateBitmap;
                    bitmapCreateBitmap = bitmapDecodeByteArray;
                    try {
                        th.printStackTrace();
                        if (bitmapCreateBitmap != null) {
                            bitmapCreateBitmap.recycle();
                        }
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        this.val$saveLiveData.postValue("");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th3) {
                        if (bitmapCreateBitmap != null) {
                            bitmapCreateBitmap.recycle();
                        }
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                bitmap = null;
            }
            if (zM137124e) {
                this.val$saveLiveData.postValue(file.getAbsolutePath());
                bitmapDecodeByteArray.recycle();
                bitmapCreateBitmap.recycle();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            bitmapDecodeByteArray.recycle();
            bitmapCreateBitmap.recycle();
            this.val$saveLiveData.postValue("");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.facedetection.rw.util.a$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C6885c val$data;
        final /* synthetic */ boolean val$isMirror;
        final /* synthetic */ String val$name;
        final /* synthetic */ String val$parent;
        final /* synthetic */ MutableLiveData val$saveLiveData;

        public b(C6885c c6885c, String str, String str2, boolean z11, MutableLiveData mutableLiveData) {
            this.val$data = c6885c;
            this.val$parent = str;
            this.val$name = str2;
            this.val$isMirror = z11;
            this.val$saveLiveData = mutableLiveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$saveLiveData.postValue(C6890a.m25356d(this.val$data, this.val$parent, this.val$name, this.val$isMirror));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: c */
    public static Bitmap m25355c(Bitmap bitmap, int i11, int i12) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f11 = i11 / width;
        float f12 = i12 / height;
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

    /* renamed from: d */
    public static String m25356d(C6885c c6885c, String str, String str2, boolean z11) {
        File file;
        Bitmap bitmapM25373a = null;
        try {
            try {
                bitmapM25373a = C6894e.m25373a(c6885c.m25304b(), c6885c.m25308f(), c6885c.m25307e(), c6885c.m25310h() ? (360 - c6885c.m25305c()) % 360 : c6885c.m25305c(), z11);
                File file2 = new File(str);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file = new File(file2, str2);
            } catch (Exception e11) {
                e11.printStackTrace();
                if (bitmapM25373a == null) {
                    return "";
                }
            }
            if (C33959e.m137124e(bitmapM25373a, file, Bitmap.CompressFormat.JPEG, 70)) {
                String absolutePath = file.getAbsolutePath();
                if (bitmapM25373a != null) {
                    bitmapM25373a.recycle();
                }
                return absolutePath;
            }
            if (bitmapM25373a == null) {
                return "";
            }
            bitmapM25373a.recycle();
            return "";
        } catch (Throwable th2) {
            if (bitmapM25373a != null) {
                bitmapM25373a.recycle();
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public static LiveData<String> m25353a(C6885c c6885c, String str, String str2, boolean z11) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new b(c6885c, str, str2, z11, mutableLiveData)).start();
        return mutableLiveData;
    }

    /* renamed from: b */
    public static LiveData<String> m25354b(byte[] bArr, String str, String str2) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new a(bArr, str, str2, mutableLiveData)).start();
        return mutableLiveData;
    }
}

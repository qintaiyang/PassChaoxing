package com.chaoxing.android.cxcamera;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ba.C2934b;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxcamera.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6200a implements InterfaceC6216n<Bitmap> {

    /* renamed from: f */
    public static final String f19076f = "BitmapImageCapture";

    /* renamed from: a */
    public final Context f19077a;

    /* renamed from: b */
    public final C6212j f19078b;

    /* renamed from: c */
    public final Size f19079c;

    /* renamed from: d */
    public final Rect f19080d;

    /* renamed from: e */
    public final boolean f19081e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxcamera.a$a */
    public class a implements Camera.PictureCallback {

        /* renamed from: a */
        public final /* synthetic */ Camera.CameraInfo f19082a;

        /* renamed from: b */
        public final /* synthetic */ int f19083b;

        /* renamed from: c */
        public final /* synthetic */ boolean f19084c;

        /* renamed from: d */
        public final /* synthetic */ int f19085d;

        /* renamed from: e */
        public final /* synthetic */ MutableLiveData f19086e;

        public a(Camera.CameraInfo cameraInfo, int i11, boolean z11, int i12, MutableLiveData mutableLiveData) {
            this.f19082a = cameraInfo;
            this.f19083b = i11;
            this.f19084c = z11;
            this.f19085d = i12;
            this.f19086e = mutableLiveData;
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) throws IOException {
            try {
                C6200a.this.m22384e();
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(byteArrayInputStream);
                    byteArrayInputStream.close();
                    byteArrayInputStream = new ByteArrayInputStream(bArr);
                    try {
                        int rotationDegrees = new ExifInterface(byteArrayInputStream).getRotationDegrees();
                        boolean z11 = true;
                        if (this.f19082a.facing != 1) {
                            z11 = false;
                        }
                        Matrix matrixM22534a = C6224w.m22534a(rotationDegrees, z11);
                        if (matrixM22534a != null) {
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrixM22534a, false);
                            bitmapDecodeStream.recycle();
                            bitmapDecodeStream = bitmapCreateBitmap;
                        }
                        byteArrayInputStream.close();
                        if (C6200a.this.f19079c != null && C6200a.this.f19080d != null) {
                            Size size = C6200a.this.f19079c;
                            Rect rect = new Rect(C6200a.this.f19080d);
                            int i11 = this.f19083b;
                            Bitmap bitmapM22535b = C6224w.m22535b(bitmapDecodeStream, size, rect, i11, this.f19084c ? this.f19085d : i11);
                            if (bitmapDecodeStream != bitmapM22535b) {
                                bitmapDecodeStream.recycle();
                                bitmapDecodeStream = bitmapM22535b;
                            }
                        }
                        C2934b.m4126j().m4162i(C6200a.f19076f).m4159f("takePicture success: " + bitmapDecodeStream.getWidth() + "x" + bitmapDecodeStream.getHeight());
                        this.f19086e.postValue(C6211i.m22409c(CaptureType.PICTURE, bitmapDecodeStream));
                    } finally {
                    }
                } finally {
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f19086e.postValue(C6211i.m22408a(CaptureType.PICTURE, e11));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.a$b */
    public static class b {

        /* renamed from: a */
        public Context f19088a;

        /* renamed from: b */
        public C6212j f19089b;

        /* renamed from: c */
        public Size f19090c;

        /* renamed from: d */
        public Rect f19091d;

        /* renamed from: e */
        public boolean f19092e = true;

        /* renamed from: f */
        public C6200a m22390f() {
            return new C6200a(this, null);
        }

        /* renamed from: g */
        public b m22391g(boolean z11) {
            this.f19092e = z11;
            return this;
        }

        /* renamed from: h */
        public b m22392h(@Nullable Size size, @Nullable Rect rect) {
            this.f19090c = size;
            this.f19091d = rect;
            return this;
        }

        public b(@NonNull Context context, @NonNull C6212j c6212j) {
            this.f19088a = context.getApplicationContext();
            this.f19089b = c6212j;
        }
    }

    public /* synthetic */ C6200a(b bVar, a aVar) {
        this(bVar);
    }

    public C6200a(b bVar) {
        this.f19077a = bVar.f19088a;
        this.f19078b = bVar.f19089b;
        this.f19079c = bVar.f19090c;
        this.f19080d = bVar.f19091d;
        this.f19081e = bVar.f19092e;
    }

    @Override // com.chaoxing.android.cxcamera.InterfaceC6216n
    /* renamed from: a */
    public LiveData<C6211i<Bitmap>> mo22383a() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (!this.f19078b.m22438J() || this.f19078b.m22446N() || (this.f19078b.m22448O() && !this.f19078b.m22450P())) {
            mutableLiveData.postValue(C6211i.m22408a(CaptureType.PICTURE, new IllegalStateException("拍摄失败")));
            return mutableLiveData;
        }
        try {
            int iM22399g = C6202b.m22399g(this.f19077a);
            int iM22485p = this.f19078b.m22485p();
            boolean zM22430F = this.f19078b.m22430F();
            Camera.CameraInfo cameraInfoM22483o = this.f19078b.m22483o();
            this.f19078b.m22427D0();
            if (!this.f19078b.m22436I()) {
                this.f19078b.m22441K0();
            }
            this.f19078b.m22476k0(false);
            this.f19078b.m22451P0(null, null, new a(cameraInfoM22483o, iM22399g, zM22430F, iM22485p, mutableLiveData));
            return mutableLiveData;
        } catch (Exception e11) {
            e11.printStackTrace();
            C2934b.m4126j().m4162i(f19076f).m4157d("takePicture error", e11);
            m22384e();
            mutableLiveData.postValue(C6211i.m22408a(CaptureType.PICTURE, e11));
            return mutableLiveData;
        }
    }

    /* renamed from: e */
    public final void m22384e() {
        this.f19078b.m22429E0();
        if (this.f19081e && this.f19078b.m22438J() && !this.f19078b.m22448O()) {
            this.f19078b.m22441K0();
        }
    }
}

package com.theartofdev.edmodo.cropper;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.theartofdev.edmodo.cropper.C30452c;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.theartofdev.edmodo.cropper.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AsyncTaskC30451b extends AsyncTask<Void, Void, a> {
    private final Context mContext;
    private final WeakReference<CropImageView> mCropImageViewReference;
    private final int mHeight;
    private final Uri mUri;
    private final int mWidth;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ a doInBackground(Void[] voidArr) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVarDoInBackground2 = doInBackground2(voidArr);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVarDoInBackground2;
    }

    public AsyncTaskC30451b(CropImageView cropImageView, Uri uri) {
        this.mUri = uri;
        this.mCropImageViewReference = new WeakReference<>(cropImageView);
        this.mContext = cropImageView.getContext();
        double d11 = cropImageView.getResources().getDisplayMetrics().density > 1.0f ? 1.0f / r6 : 1.0d;
        this.mWidth = (int) (r5.widthPixels * d11);
        this.mHeight = (int) (r5.heightPixels * d11);
    }

    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public a doInBackground2(Void... voidArr) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            if (!isCancelled()) {
                C30452c.a aVarM123518l = C30452c.m123518l(this.mContext, this.mUri, this.mWidth, this.mHeight);
                if (!isCancelled()) {
                    C30452c.b bVarM123503A = C30452c.m123503A(aVarM123518l.f115959a, this.mContext, this.mUri);
                    a aVar = new a(this.mUri, bVarM123503A.f115961a, aVarM123518l.f115960b, bVarM123503A.f115962b);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return aVar;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        } catch (Exception e11) {
            a aVar2 = new a(this.mUri, e11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return aVar2;
        }
    }

    public Uri getUri() {
        return this.mUri;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(a aVar) {
        CropImageView cropImageView;
        if (aVar != null) {
            if (!isCancelled() && (cropImageView = this.mCropImageViewReference.get()) != null) {
                cropImageView.m123456y(aVar);
                return;
            }
            Bitmap bitmap = aVar.f115948b;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.b$a */
    public static final class a {

        /* renamed from: a */
        public final Uri f115947a;

        /* renamed from: b */
        public final Bitmap f115948b;

        /* renamed from: c */
        public final int f115949c;

        /* renamed from: d */
        public final int f115950d;

        /* renamed from: e */
        public final Exception f115951e;

        public a(Uri uri, Bitmap bitmap, int i11, int i12) {
            this.f115947a = uri;
            this.f115948b = bitmap;
            this.f115949c = i11;
            this.f115950d = i12;
            this.f115951e = null;
        }

        public a(Uri uri, Exception exc) {
            this.f115947a = uri;
            this.f115948b = null;
            this.f115949c = 0;
            this.f115950d = 0;
            this.f115951e = exc;
        }
    }
}

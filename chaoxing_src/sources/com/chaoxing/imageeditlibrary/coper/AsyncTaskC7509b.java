package com.chaoxing.imageeditlibrary.coper;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import com.chaoxing.imageeditlibrary.coper.C7510c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.imageeditlibrary.coper.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class AsyncTaskC7509b extends AsyncTask<Void, Void, a> {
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

    public AsyncTaskC7509b(CropImageView cropImageView, Uri uri) {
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
                C7510c.a aVarM28051l = C7510c.m28051l(this.mContext, this.mUri, this.mWidth, this.mHeight);
                if (!isCancelled()) {
                    C7510c.b bVarM28036A = C7510c.m28036A(aVarM28051l.f23932a, this.mContext, this.mUri);
                    a aVar = new a(this.mUri, bVarM28036A.f23934a, aVarM28051l.f23933b, bVarM28036A.f23935b);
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
                cropImageView.m27990y(aVar);
                return;
            }
            Bitmap bitmap = aVar.f23921b;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.b$a */
    public static final class a {

        /* renamed from: a */
        public final Uri f23920a;

        /* renamed from: b */
        public final Bitmap f23921b;

        /* renamed from: c */
        public final int f23922c;

        /* renamed from: d */
        public final int f23923d;

        /* renamed from: e */
        public final Exception f23924e;

        public a(Uri uri, Bitmap bitmap, int i11, int i12) {
            this.f23920a = uri;
            this.f23921b = bitmap;
            this.f23922c = i11;
            this.f23923d = i12;
            this.f23924e = null;
        }

        public a(Uri uri, Exception exc) {
            this.f23920a = uri;
            this.f23921b = null;
            this.f23922c = 0;
            this.f23923d = 0;
            this.f23924e = exc;
        }
    }
}

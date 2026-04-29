package com.theartofdev.edmodo.cropper;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.theartofdev.edmodo.cropper.C30452c;
import com.theartofdev.edmodo.cropper.CropImageView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.theartofdev.edmodo.cropper.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AsyncTaskC30450a extends AsyncTask<Void, Void, a> {
    private final int mAspectRatioX;
    private final int mAspectRatioY;
    private final Bitmap mBitmap;
    private final Context mContext;
    private final WeakReference<CropImageView> mCropImageViewReference;
    private final float[] mCropPoints;
    private final int mDegreesRotated;
    private final boolean mFixAspectRatio;
    private final boolean mFlipHorizontally;
    private final boolean mFlipVertically;
    private final int mOrgHeight;
    private final int mOrgWidth;
    private final int mReqHeight;
    private final CropImageView.RequestSizeOptions mReqSizeOptions;
    private final int mReqWidth;
    private final Bitmap.CompressFormat mSaveCompressFormat;
    private final int mSaveCompressQuality;
    private final Uri mSaveUri;
    private final Uri mUri;
    public transient NBSRunnableInspect nbsHandler;

    public AsyncTaskC30450a(CropImageView cropImageView, Bitmap bitmap, float[] fArr, int i11, boolean z11, int i12, int i13, int i14, int i15, boolean z12, boolean z13, CropImageView.RequestSizeOptions requestSizeOptions, Uri uri, Bitmap.CompressFormat compressFormat, int i16) {
        this.nbsHandler = new NBSRunnableInspect();
        this.mCropImageViewReference = new WeakReference<>(cropImageView);
        this.mContext = cropImageView.getContext();
        this.mBitmap = bitmap;
        this.mCropPoints = fArr;
        this.mUri = null;
        this.mDegreesRotated = i11;
        this.mFixAspectRatio = z11;
        this.mAspectRatioX = i12;
        this.mAspectRatioY = i13;
        this.mReqWidth = i14;
        this.mReqHeight = i15;
        this.mFlipHorizontally = z12;
        this.mFlipVertically = z13;
        this.mReqSizeOptions = requestSizeOptions;
        this.mSaveUri = uri;
        this.mSaveCompressFormat = compressFormat;
        this.mSaveCompressQuality = i16;
        this.mOrgWidth = 0;
        this.mOrgHeight = 0;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ a doInBackground(Void[] voidArr) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVarDoInBackground2 = doInBackground2(voidArr);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVarDoInBackground2;
    }

    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public a doInBackground2(Void... voidArr) {
        C30452c.a aVarM123513g;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            if (isCancelled()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            Uri uri = this.mUri;
            if (uri != null) {
                aVarM123513g = C30452c.m123510d(this.mContext, uri, this.mCropPoints, this.mDegreesRotated, this.mOrgWidth, this.mOrgHeight, this.mFixAspectRatio, this.mAspectRatioX, this.mAspectRatioY, this.mReqWidth, this.mReqHeight, this.mFlipHorizontally, this.mFlipVertically);
            } else {
                Bitmap bitmap = this.mBitmap;
                if (bitmap == null) {
                    a aVar = new a((Bitmap) null, 1);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return aVar;
                }
                aVarM123513g = C30452c.m123513g(bitmap, this.mCropPoints, this.mDegreesRotated, this.mFixAspectRatio, this.mAspectRatioX, this.mAspectRatioY, this.mFlipHorizontally, this.mFlipVertically);
            }
            Bitmap bitmapM123531y = C30452c.m123531y(aVarM123513g.f115959a, this.mReqWidth, this.mReqHeight, this.mReqSizeOptions);
            Uri uri2 = this.mSaveUri;
            if (uri2 == null) {
                a aVar2 = new a(bitmapM123531y, aVarM123513g.f115960b);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return aVar2;
            }
            C30452c.m123505C(this.mContext, bitmapM123531y, uri2, this.mSaveCompressFormat, this.mSaveCompressQuality);
            if (bitmapM123531y != null) {
                bitmapM123531y.recycle();
            }
            a aVar3 = new a(this.mSaveUri, aVarM123513g.f115960b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return aVar3;
        } catch (Exception e11) {
            a aVar4 = new a(e11, this.mSaveUri != null);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return aVar4;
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
                cropImageView.m123455x(aVar);
                return;
            }
            Bitmap bitmap = aVar.f115942a;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.a$a */
    public static final class a {

        /* renamed from: a */
        public final Bitmap f115942a;

        /* renamed from: b */
        public final Uri f115943b;

        /* renamed from: c */
        public final Exception f115944c;

        /* renamed from: d */
        public final boolean f115945d;

        /* renamed from: e */
        public final int f115946e;

        public a(Bitmap bitmap, int i11) {
            this.f115942a = bitmap;
            this.f115943b = null;
            this.f115944c = null;
            this.f115945d = false;
            this.f115946e = i11;
        }

        public a(Uri uri, int i11) {
            this.f115942a = null;
            this.f115943b = uri;
            this.f115944c = null;
            this.f115945d = true;
            this.f115946e = i11;
        }

        public a(Exception exc, boolean z11) {
            this.f115942a = null;
            this.f115943b = null;
            this.f115944c = exc;
            this.f115945d = z11;
            this.f115946e = 1;
        }
    }

    public AsyncTaskC30450a(CropImageView cropImageView, Uri uri, float[] fArr, int i11, int i12, int i13, boolean z11, int i14, int i15, int i16, int i17, boolean z12, boolean z13, CropImageView.RequestSizeOptions requestSizeOptions, Uri uri2, Bitmap.CompressFormat compressFormat, int i18) {
        this.nbsHandler = new NBSRunnableInspect();
        this.mCropImageViewReference = new WeakReference<>(cropImageView);
        this.mContext = cropImageView.getContext();
        this.mUri = uri;
        this.mCropPoints = fArr;
        this.mDegreesRotated = i11;
        this.mFixAspectRatio = z11;
        this.mAspectRatioX = i14;
        this.mAspectRatioY = i15;
        this.mOrgWidth = i12;
        this.mOrgHeight = i13;
        this.mReqWidth = i16;
        this.mReqHeight = i17;
        this.mFlipHorizontally = z12;
        this.mFlipVertically = z13;
        this.mReqSizeOptions = requestSizeOptions;
        this.mSaveUri = uri2;
        this.mSaveCompressFormat = compressFormat;
        this.mSaveCompressQuality = i18;
        this.mBitmap = null;
    }
}

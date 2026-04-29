package com.chaoxing.imageeditlibrary.coper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.coper.AsyncTaskC7508a;
import com.chaoxing.imageeditlibrary.coper.AsyncTaskC7509b;
import com.chaoxing.imageeditlibrary.coper.C7510c;
import com.chaoxing.imageeditlibrary.coper.CropOverlayView;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.ref.WeakReference;
import java.util.UUID;
import p714kc.AnimationAnimationListenerC35299b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CropImageView extends FrameLayout {

    /* renamed from: A */
    public InterfaceC7499c f23837A;

    /* renamed from: B */
    public Uri f23838B;

    /* renamed from: C */
    public int f23839C;

    /* renamed from: D */
    public float f23840D;

    /* renamed from: E */
    public float f23841E;

    /* renamed from: F */
    public float f23842F;

    /* renamed from: G */
    public RectF f23843G;

    /* renamed from: H */
    public int f23844H;

    /* renamed from: I */
    public boolean f23845I;

    /* renamed from: J */
    public Uri f23846J;

    /* renamed from: K */
    public WeakReference<AsyncTaskC7509b> f23847K;

    /* renamed from: L */
    public WeakReference<AsyncTaskC7508a> f23848L;

    /* renamed from: a */
    public final ImageView f23849a;

    /* renamed from: b */
    public final CropOverlayView f23850b;

    /* renamed from: c */
    public final Matrix f23851c;

    /* renamed from: d */
    public final Matrix f23852d;

    /* renamed from: e */
    public final ProgressBar f23853e;

    /* renamed from: f */
    public final float[] f23854f;

    /* renamed from: g */
    public final float[] f23855g;

    /* renamed from: h */
    public AnimationAnimationListenerC35299b f23856h;

    /* renamed from: i */
    public Bitmap f23857i;

    /* renamed from: j */
    public int f23858j;

    /* renamed from: k */
    public int f23859k;

    /* renamed from: l */
    public boolean f23860l;

    /* renamed from: m */
    public boolean f23861m;

    /* renamed from: n */
    public int f23862n;

    /* renamed from: o */
    public int f23863o;

    /* renamed from: p */
    public int f23864p;

    /* renamed from: q */
    public ScaleType f23865q;

    /* renamed from: r */
    public boolean f23866r;

    /* renamed from: s */
    public boolean f23867s;

    /* renamed from: t */
    public boolean f23868t;

    /* renamed from: u */
    public boolean f23869u;

    /* renamed from: v */
    public int f23870v;

    /* renamed from: w */
    public InterfaceC7501e f23871w;

    /* renamed from: x */
    public InterfaceC7500d f23872x;

    /* renamed from: y */
    public InterfaceC7502f f23873y;

    /* renamed from: z */
    public InterfaceC7503g f23874z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CropShape {
        RECTANGLE,
        OVAL
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Guidelines {
        OFF,
        ON_TOUCH,
        ON
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RequestSizeOptions {
        NONE,
        SAMPLING,
        RESIZE_INSIDE,
        RESIZE_FIT,
        RESIZE_EXACT
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ScaleType {
        FIT_CENTER,
        CENTER,
        CENTER_CROP,
        CENTER_INSIDE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImageView$a */
    public class C7497a implements CropOverlayView.InterfaceC7505b {
        public C7497a() {
        }

        @Override // com.chaoxing.imageeditlibrary.coper.CropOverlayView.InterfaceC7505b
        /* renamed from: a */
        public void mo27992a(boolean z11) {
            CropImageView.this.m27980o(z11, true);
            InterfaceC7501e interfaceC7501e = CropImageView.this.f23871w;
            if (interfaceC7501e != null && !z11) {
                interfaceC7501e.m27993a(CropImageView.this.getCropRect());
            }
            InterfaceC7500d interfaceC7500d = CropImageView.this.f23872x;
            if (interfaceC7500d == null || !z11) {
                return;
            }
            interfaceC7500d.mo27949a(CropImageView.this.getCropRect());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImageView$b */
    public static class C7498b {
        private final Bitmap mBitmap;
        private final float[] mCropPoints;
        private final Rect mCropRect;
        private final Exception mError;
        private final Bitmap mOriginalBitmap;
        private final Uri mOriginalUri;
        private final int mRotation;
        private final int mSampleSize;
        private final Uri mUri;
        private final Rect mWholeImageRect;

        public Bitmap getBitmap() {
            return this.mBitmap;
        }

        public float[] getCropPoints() {
            return this.mCropPoints;
        }

        public Rect getCropRect() {
            return this.mCropRect;
        }

        public Exception getError() {
            return this.mError;
        }

        public Bitmap getOriginalBitmap() {
            return this.mOriginalBitmap;
        }

        public Uri getOriginalUri() {
            return this.mOriginalUri;
        }

        public int getRotation() {
            return this.mRotation;
        }

        public int getSampleSize() {
            return this.mSampleSize;
        }

        public Uri getUri() {
            return this.mUri;
        }

        public Rect getWholeImageRect() {
            return this.mWholeImageRect;
        }

        public boolean isSuccessful() {
            return this.mError == null;
        }

        public C7498b(Bitmap bitmap, Uri uri, Bitmap bitmap2, Uri uri2, Exception exc, float[] fArr, Rect rect, Rect rect2, int i11, int i12) {
            this.mOriginalBitmap = bitmap;
            this.mOriginalUri = uri;
            this.mBitmap = bitmap2;
            this.mUri = uri2;
            this.mError = exc;
            this.mCropPoints = fArr;
            this.mCropRect = rect;
            this.mWholeImageRect = rect2;
            this.mRotation = i11;
            this.mSampleSize = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImageView$c */
    public interface InterfaceC7499c {
        /* renamed from: B3 */
        void mo27938B3(CropImageView cropImageView, C7498b c7498b);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImageView$d */
    public interface InterfaceC7500d {
        /* renamed from: a */
        void mo27949a(Rect rect);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImageView$e */
    public interface InterfaceC7501e {
        /* renamed from: a */
        void m27993a(Rect rect);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImageView$f */
    public interface InterfaceC7502f {
        /* renamed from: a */
        void m27994a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.coper.CropImageView$g */
    public interface InterfaceC7503g {
        /* renamed from: N0 */
        void mo27939N0(CropImageView cropImageView, Uri uri, Exception exc);
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    /* renamed from: C */
    public void m27958C(Uri uri, Bitmap.CompressFormat compressFormat, int i11) {
        m27960E(uri, compressFormat, i11, 0, 0, RequestSizeOptions.NONE);
    }

    public Bitmap getCroppedImage() {
        return m27977k(0, 0, RequestSizeOptions.NONE);
    }

    public void getCroppedImageAsync() {
        m27979m(0, 0, RequestSizeOptions.NONE);
    }

    public void setSnapRadius(float f11) {
        if (f11 >= 0.0f) {
            this.f23850b.setSnapRadius(f11);
        }
    }

    /* renamed from: x */
    public void m27989x(AsyncTaskC7508a.a aVar) {
        this.f23848L = null;
        m27967L();
        InterfaceC7499c interfaceC7499c = this.f23837A;
        if (interfaceC7499c != null) {
            interfaceC7499c.mo27938B3(this, new C7498b(this.f23857i, this.f23838B, aVar.f23915a, aVar.f23916b, aVar.f23917c, getCropPoints(), getCropRect(), getWholeImageRect(), getRotatedDegrees(), aVar.f23919e));
        }
    }

    /* renamed from: y */
    public void m27990y(AsyncTaskC7509b.a aVar) {
        CropImageView cropImageView;
        this.f23847K = null;
        m27967L();
        if (aVar.f23924e == null) {
            int i11 = aVar.f23923d;
            this.f23858j = i11;
            cropImageView = this;
            cropImageView.m27962G(aVar.f23921b, 0, aVar.f23920a, aVar.f23922c, i11);
        } else {
            cropImageView = this;
        }
        InterfaceC7503g interfaceC7503g = cropImageView.f23874z;
        if (interfaceC7503g != null) {
            interfaceC7503g.mo27939N0(this, aVar.f23920a, aVar.f23924e);
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        Bundle bundleExtra;
        super(context, attributeSet);
        this.f23851c = new Matrix();
        this.f23852d = new Matrix();
        this.f23854f = new float[8];
        this.f23855g = new float[8];
        this.f23866r = false;
        this.f23867s = true;
        this.f23868t = true;
        this.f23869u = true;
        this.f23839C = 1;
        this.f23840D = 1.0f;
        CropImageOptions cropImageOptions = null;
        Intent intent = context instanceof Activity ? ((Activity) context).getIntent() : null;
        if (intent != null && (bundleExtra = intent.getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE")) != null) {
            cropImageOptions = (CropImageOptions) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        }
        if (cropImageOptions == null) {
            cropImageOptions = new CropImageOptions();
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7489R.styleable.image_edit_CropImageView, 0, 0);
                try {
                    cropImageOptions.fixAspectRatio = typedArrayObtainStyledAttributes.getBoolean(C7489R.styleable.image_edit_CropImageView_image_edit_cropFixAspectRatio, cropImageOptions.fixAspectRatio);
                    cropImageOptions.aspectRatioX = typedArrayObtainStyledAttributes.getInteger(C7489R.styleable.image_edit_CropImageView_image_edit_cropAspectRatioX, cropImageOptions.aspectRatioX);
                    cropImageOptions.aspectRatioY = typedArrayObtainStyledAttributes.getInteger(C7489R.styleable.image_edit_CropImageView_image_edit_cropAspectRatioY, cropImageOptions.aspectRatioY);
                    cropImageOptions.scaleType = ScaleType.values()[typedArrayObtainStyledAttributes.getInt(C7489R.styleable.image_edit_CropImageView_image_edit_cropScaleType, cropImageOptions.scaleType.ordinal())];
                    cropImageOptions.autoZoomEnabled = typedArrayObtainStyledAttributes.getBoolean(C7489R.styleable.image_edit_CropImageView_image_edit_cropAutoZoomEnabled, cropImageOptions.autoZoomEnabled);
                    cropImageOptions.multiTouchEnabled = typedArrayObtainStyledAttributes.getBoolean(C7489R.styleable.image_edit_CropImageView_image_edit_cropMultiTouchEnabled, cropImageOptions.multiTouchEnabled);
                    cropImageOptions.maxZoom = typedArrayObtainStyledAttributes.getInteger(C7489R.styleable.image_edit_CropImageView_image_edit_cropMaxZoom, cropImageOptions.maxZoom);
                    cropImageOptions.cropShape = CropShape.values()[typedArrayObtainStyledAttributes.getInt(C7489R.styleable.image_edit_CropImageView_image_edit_cropShape, cropImageOptions.cropShape.ordinal())];
                    cropImageOptions.guidelines = Guidelines.values()[typedArrayObtainStyledAttributes.getInt(C7489R.styleable.image_edit_CropImageView_image_edit_cropGuidelines, cropImageOptions.guidelines.ordinal())];
                    cropImageOptions.snapRadius = typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CropImageView_image_edit_cropSnapRadius, cropImageOptions.snapRadius);
                    cropImageOptions.touchRadius = typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CropImageView_image_edit_cropTouchRadius, cropImageOptions.touchRadius);
                    cropImageOptions.initialCropWindowPaddingRatio = typedArrayObtainStyledAttributes.getFloat(C7489R.styleable.f23808x1c7739dd, cropImageOptions.initialCropWindowPaddingRatio);
                    cropImageOptions.borderLineThickness = typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CropImageView_image_edit_cropBorderLineThickness, cropImageOptions.borderLineThickness);
                    cropImageOptions.borderLineColor = typedArrayObtainStyledAttributes.getInteger(C7489R.styleable.image_edit_CropImageView_image_edit_cropBorderLineColor, cropImageOptions.borderLineColor);
                    cropImageOptions.borderCornerThickness = typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CropImageView_image_edit_cropBorderCornerThickness, cropImageOptions.borderCornerThickness);
                    cropImageOptions.borderCornerOffset = typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CropImageView_image_edit_cropBorderCornerOffset, cropImageOptions.borderCornerOffset);
                    cropImageOptions.borderCornerLength = typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CropImageView_image_edit_cropBorderCornerLength, cropImageOptions.borderCornerLength);
                    cropImageOptions.borderCornerColor = typedArrayObtainStyledAttributes.getInteger(C7489R.styleable.image_edit_CropImageView_image_edit_cropBorderCornerColor, cropImageOptions.borderCornerColor);
                    cropImageOptions.guidelinesThickness = typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CropImageView_image_edit_cropGuidelinesThickness, cropImageOptions.guidelinesThickness);
                    cropImageOptions.guidelinesColor = typedArrayObtainStyledAttributes.getInteger(C7489R.styleable.image_edit_CropImageView_image_edit_cropGuidelinesColor, cropImageOptions.guidelinesColor);
                    cropImageOptions.backgroundColor = typedArrayObtainStyledAttributes.getInteger(C7489R.styleable.image_edit_CropImageView_image_edit_cropBackgroundColor, cropImageOptions.backgroundColor);
                    cropImageOptions.showCropOverlay = typedArrayObtainStyledAttributes.getBoolean(C7489R.styleable.image_edit_CropImageView_image_edit_cropShowCropOverlay, this.f23867s);
                    cropImageOptions.showProgressBar = typedArrayObtainStyledAttributes.getBoolean(C7489R.styleable.image_edit_CropImageView_image_edit_cropShowProgressBar, this.f23868t);
                    cropImageOptions.borderCornerThickness = typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CropImageView_image_edit_cropBorderCornerThickness, cropImageOptions.borderCornerThickness);
                    cropImageOptions.minCropWindowWidth = (int) typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CropImageView_image_edit_cropMinCropWindowWidth, cropImageOptions.minCropWindowWidth);
                    cropImageOptions.minCropWindowHeight = (int) typedArrayObtainStyledAttributes.getDimension(C7489R.styleable.image_edit_CropImageView_image_edit_cropMinCropWindowHeight, cropImageOptions.minCropWindowHeight);
                    cropImageOptions.minCropResultWidth = (int) typedArrayObtainStyledAttributes.getFloat(C7489R.styleable.image_edit_CropImageView_image_edit_cropMinCropResultWidthPX, cropImageOptions.minCropResultWidth);
                    cropImageOptions.minCropResultHeight = (int) typedArrayObtainStyledAttributes.getFloat(C7489R.styleable.image_edit_CropImageView_image_edit_cropMinCropResultHeightPX, cropImageOptions.minCropResultHeight);
                    cropImageOptions.maxCropResultWidth = (int) typedArrayObtainStyledAttributes.getFloat(C7489R.styleable.image_edit_CropImageView_image_edit_cropMaxCropResultWidthPX, cropImageOptions.maxCropResultWidth);
                    cropImageOptions.maxCropResultHeight = (int) typedArrayObtainStyledAttributes.getFloat(C7489R.styleable.image_edit_CropImageView_image_edit_cropMaxCropResultHeightPX, cropImageOptions.maxCropResultHeight);
                    cropImageOptions.flipHorizontally = typedArrayObtainStyledAttributes.getBoolean(C7489R.styleable.image_edit_CropImageView_image_edit_cropFlipHorizontally, cropImageOptions.flipHorizontally);
                    cropImageOptions.flipVertically = typedArrayObtainStyledAttributes.getBoolean(C7489R.styleable.image_edit_CropImageView_image_edit_cropFlipHorizontally, cropImageOptions.flipVertically);
                    this.f23866r = typedArrayObtainStyledAttributes.getBoolean(C7489R.styleable.f23809xafb83f54, this.f23866r);
                    if (typedArrayObtainStyledAttributes.hasValue(C7489R.styleable.image_edit_CropImageView_image_edit_cropAspectRatioX) && typedArrayObtainStyledAttributes.hasValue(C7489R.styleable.image_edit_CropImageView_image_edit_cropAspectRatioX) && !typedArrayObtainStyledAttributes.hasValue(C7489R.styleable.image_edit_CropImageView_image_edit_cropFixAspectRatio)) {
                        cropImageOptions.fixAspectRatio = true;
                    }
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
        }
        cropImageOptions.validate();
        this.f23865q = cropImageOptions.scaleType;
        this.f23869u = cropImageOptions.autoZoomEnabled;
        this.f23870v = cropImageOptions.maxZoom;
        this.f23867s = cropImageOptions.showCropOverlay;
        this.f23868t = cropImageOptions.showProgressBar;
        this.f23860l = cropImageOptions.flipHorizontally;
        this.f23861m = cropImageOptions.flipVertically;
        View viewInflate = LayoutInflater.from(context).inflate(C7489R.layout.image_edit_crop_image_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) viewInflate.findViewById(C7489R.id.ImageView_image);
        this.f23849a = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        CropOverlayView cropOverlayView = (CropOverlayView) viewInflate.findViewById(C7489R.id.CropOverlayView);
        this.f23850b = cropOverlayView;
        cropOverlayView.setCropWindowChangeListener(new C7497a());
        cropOverlayView.setInitialAttributeValues(cropImageOptions);
        this.f23853e = (ProgressBar) viewInflate.findViewById(C7489R.id.CropProgressBar);
        m27967L();
    }

    /* renamed from: n */
    public static int m27955n(int i11, int i12, int i13) {
        return i11 == 1073741824 ? i12 : i11 == Integer.MIN_VALUE ? Math.min(i13, i12) : i13;
    }

    /* renamed from: A */
    public void m27956A(int i11) {
        if (this.f23857i != null) {
            int i12 = i11 < 0 ? (i11 % 360) + 360 : i11 % 360;
            boolean z11 = !this.f23850b.m28007m() && ((i12 > 45 && i12 < 135) || (i12 > 215 && i12 < 305));
            RectF rectF = C7510c.f23927c;
            rectF.set(this.f23850b.getCropWindowRect());
            float fHeight = (z11 ? rectF.height() : rectF.width()) / 2.0f;
            float fWidth = (z11 ? rectF.width() : rectF.height()) / 2.0f;
            if (z11) {
                boolean z12 = this.f23860l;
                this.f23860l = this.f23861m;
                this.f23861m = z12;
            }
            this.f23851c.invert(this.f23852d);
            float[] fArr = C7510c.f23928d;
            fArr[0] = rectF.centerX();
            fArr[1] = rectF.centerY();
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 1.0f;
            fArr[5] = 0.0f;
            this.f23852d.mapPoints(fArr);
            this.f23859k = (this.f23859k + i12) % 360;
            m27970d(getWidth(), getHeight(), true, false);
            Matrix matrix = this.f23851c;
            float[] fArr2 = C7510c.f23929e;
            matrix.mapPoints(fArr2, fArr);
            float fSqrt = (float) (this.f23840D / Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d)));
            this.f23840D = fSqrt;
            this.f23840D = Math.max(fSqrt, 1.0f);
            m27970d(getWidth(), getHeight(), true, false);
            this.f23851c.mapPoints(fArr2, fArr);
            double dSqrt = Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d));
            float f11 = (float) (fHeight * dSqrt);
            float f12 = (float) (fWidth * dSqrt);
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            rectF.set(f13 - f11, f14 - f12, f13 + f11, f14 + f12);
            this.f23850b.m28012r();
            this.f23850b.setCropWindowRect(rectF);
            m27970d(getWidth(), getHeight(), true, false);
            m27980o(false, false);
            this.f23850b.m28005i();
        }
    }

    /* renamed from: B */
    public void m27957B(Uri uri) {
        m27960E(uri, Bitmap.CompressFormat.JPEG, 90, 0, 0, RequestSizeOptions.NONE);
    }

    /* renamed from: D */
    public void m27959D(Uri uri, Bitmap.CompressFormat compressFormat, int i11, int i12, int i13) {
        m27960E(uri, compressFormat, i11, i12, i13, RequestSizeOptions.RESIZE_INSIDE);
    }

    /* renamed from: E */
    public void m27960E(Uri uri, Bitmap.CompressFormat compressFormat, int i11, int i12, int i13, RequestSizeOptions requestSizeOptions) {
        if (this.f23837A == null) {
            throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
        }
        m27968M(i12, i13, requestSizeOptions, uri, compressFormat, i11);
    }

    /* renamed from: F */
    public void m27961F(int i11, int i12) {
        this.f23850b.setAspectRatioX(i11);
        this.f23850b.setAspectRatioY(i12);
        setFixedAspectRatio(true);
    }

    /* renamed from: G */
    public final void m27962G(Bitmap bitmap, int i11, Uri uri, int i12, int i13) {
        Bitmap bitmap2 = this.f23857i;
        if (bitmap2 == null || !bitmap2.equals(bitmap)) {
            this.f23849a.clearAnimation();
            m27973g();
            this.f23857i = bitmap;
            this.f23849a.setImageBitmap(bitmap);
            this.f23838B = uri;
            this.f23864p = i11;
            this.f23839C = i12;
            this.f23859k = i13;
            m27970d(getWidth(), getHeight(), true, false);
            CropOverlayView cropOverlayView = this.f23850b;
            if (cropOverlayView != null) {
                cropOverlayView.m28012r();
                m27963H();
            }
        }
    }

    /* renamed from: H */
    public final void m27963H() {
        CropOverlayView cropOverlayView = this.f23850b;
        if (cropOverlayView != null) {
            cropOverlayView.setVisibility((!this.f23867s || this.f23857i == null) ? 4 : 0);
        }
    }

    /* renamed from: I */
    public void m27964I(Bitmap bitmap, ExifInterface exifInterface) {
        Bitmap bitmap2;
        int i11;
        if (bitmap == null || exifInterface == null) {
            bitmap2 = bitmap;
            i11 = 0;
        } else {
            C7510c.b bVarM28037B = C7510c.m28037B(bitmap, exifInterface);
            Bitmap bitmap3 = bVarM28037B.f23934a;
            int i12 = bVarM28037B.f23935b;
            this.f23858j = i12;
            i11 = i12;
            bitmap2 = bitmap3;
        }
        this.f23850b.setInitialCropWindowRect(null);
        m27962G(bitmap2, 0, null, 1, i11);
    }

    /* renamed from: J */
    public void m27965J(int i11, int i12) {
        this.f23850b.m28016v(i11, i12);
    }

    /* renamed from: K */
    public void m27966K(int i11, int i12) {
        this.f23850b.m28017w(i11, i12);
    }

    /* renamed from: L */
    public final void m27967L() {
        this.f23853e.setVisibility(this.f23868t && ((this.f23857i == null && this.f23847K != null) || this.f23848L != null) ? 0 : 4);
    }

    /* renamed from: M */
    public void m27968M(int i11, int i12, RequestSizeOptions requestSizeOptions, Uri uri, Bitmap.CompressFormat compressFormat, int i13) {
        Bitmap bitmap = this.f23857i;
        if (bitmap != null) {
            this.f23849a.clearAnimation();
            WeakReference<AsyncTaskC7508a> weakReference = this.f23848L;
            AsyncTaskC7508a asyncTaskC7508a = weakReference != null ? weakReference.get() : null;
            if (asyncTaskC7508a != null) {
                asyncTaskC7508a.cancel(true);
            }
            RequestSizeOptions requestSizeOptions2 = RequestSizeOptions.NONE;
            int i14 = requestSizeOptions != requestSizeOptions2 ? i11 : 0;
            int i15 = requestSizeOptions != requestSizeOptions2 ? i12 : 0;
            int width = this.f23839C * bitmap.getWidth();
            int height = bitmap.getHeight();
            int i16 = this.f23839C;
            int i17 = height * i16;
            if (this.f23838B == null || (i16 <= 1 && requestSizeOptions != RequestSizeOptions.SAMPLING)) {
                this.f23848L = new WeakReference<>(new AsyncTaskC7508a(this, bitmap, getCropPoints(), this.f23859k, this.f23850b.m28007m(), this.f23850b.getAspectRatioX(), this.f23850b.getAspectRatioY(), i14, i15, this.f23860l, this.f23861m, requestSizeOptions, uri, compressFormat, i13));
            } else {
                this.f23848L = new WeakReference<>(new AsyncTaskC7508a(this, this.f23838B, getCropPoints(), this.f23859k, width, i17, this.f23850b.m28007m(), this.f23850b.getAspectRatioX(), this.f23850b.getAspectRatioY(), i14, i15, this.f23860l, this.f23861m, requestSizeOptions, uri, compressFormat, i13));
            }
            this.f23848L.get().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            m27967L();
        }
    }

    /* renamed from: N */
    public final void m27969N(boolean z11) {
        if (this.f23857i != null && !z11) {
            this.f23850b.m28015u(getWidth(), getHeight(), (this.f23839C * 100.0f) / C7510c.m28063x(this.f23855g), (this.f23839C * 100.0f) / C7510c.m28059t(this.f23855g));
        }
        this.f23850b.m28014t(z11 ? null : this.f23854f, getWidth(), getHeight());
    }

    /* renamed from: d */
    public final void m27970d(float f11, float f12, boolean z11, boolean z12) {
        if (this.f23857i != null) {
            if (f11 <= 0.0f || f12 <= 0.0f) {
                return;
            }
            this.f23851c.invert(this.f23852d);
            RectF cropWindowRect = this.f23850b.getCropWindowRect();
            this.f23852d.mapRect(cropWindowRect);
            this.f23851c.reset();
            this.f23851c.postTranslate((f11 - this.f23857i.getWidth()) / 2.0f, (f12 - this.f23857i.getHeight()) / 2.0f);
            m27988w();
            int i11 = this.f23859k;
            if (i11 > 0) {
                this.f23851c.postRotate(i11, C7510c.m28056q(this.f23854f), C7510c.m28057r(this.f23854f));
                m27988w();
            }
            float fMin = Math.min(f11 / C7510c.m28063x(this.f23854f), f12 / C7510c.m28059t(this.f23854f));
            ScaleType scaleType = this.f23865q;
            if (scaleType == ScaleType.FIT_CENTER || ((scaleType == ScaleType.CENTER_INSIDE && fMin < 1.0f) || (fMin > 1.0f && this.f23869u))) {
                this.f23851c.postScale(fMin, fMin, C7510c.m28056q(this.f23854f), C7510c.m28057r(this.f23854f));
                m27988w();
            }
            float f13 = this.f23860l ? -this.f23840D : this.f23840D;
            float f14 = this.f23861m ? -this.f23840D : this.f23840D;
            this.f23851c.postScale(f13, f14, C7510c.m28056q(this.f23854f), C7510c.m28057r(this.f23854f));
            m27988w();
            this.f23851c.mapRect(cropWindowRect);
            if (z11) {
                this.f23841E = f11 > C7510c.m28063x(this.f23854f) ? 0.0f : Math.max(Math.min((f11 / 2.0f) - cropWindowRect.centerX(), -C7510c.m28060u(this.f23854f)), getWidth() - C7510c.m28061v(this.f23854f)) / f13;
                this.f23842F = f12 <= C7510c.m28059t(this.f23854f) ? Math.max(Math.min((f12 / 2.0f) - cropWindowRect.centerY(), -C7510c.m28062w(this.f23854f)), getHeight() - C7510c.m28055p(this.f23854f)) / f14 : 0.0f;
            } else {
                this.f23841E = Math.min(Math.max(this.f23841E * f13, -cropWindowRect.left), (-cropWindowRect.right) + f11) / f13;
                this.f23842F = Math.min(Math.max(this.f23842F * f14, -cropWindowRect.top), (-cropWindowRect.bottom) + f12) / f14;
            }
            this.f23851c.postTranslate(this.f23841E * f13, this.f23842F * f14);
            cropWindowRect.offset(this.f23841E * f13, this.f23842F * f14);
            this.f23850b.setCropWindowRect(cropWindowRect);
            m27988w();
            this.f23850b.invalidate();
            if (z12) {
                this.f23856h.m140466a(this.f23854f, this.f23851c);
                this.f23849a.startAnimation(this.f23856h);
            } else {
                this.f23849a.setImageMatrix(this.f23851c);
            }
            m27969N(false);
        }
    }

    /* renamed from: e */
    public void m27971e() {
        this.f23850b.setAspectRatioX(1);
        this.f23850b.setAspectRatioY(1);
        setFixedAspectRatio(false);
    }

    /* renamed from: g */
    public final void m27973g() {
        Bitmap bitmap = this.f23857i;
        if (bitmap != null && (this.f23864p > 0 || this.f23838B != null)) {
            bitmap.recycle();
        }
        this.f23857i = null;
        this.f23864p = 0;
        this.f23838B = null;
        this.f23839C = 1;
        this.f23859k = 0;
        this.f23840D = 1.0f;
        this.f23841E = 0.0f;
        this.f23842F = 0.0f;
        this.f23851c.reset();
        this.f23846J = null;
        this.f23849a.setImageBitmap(null);
        m27963H();
    }

    public Pair<Integer, Integer> getAspectRatio() {
        return new Pair<>(Integer.valueOf(this.f23850b.getAspectRatioX()), Integer.valueOf(this.f23850b.getAspectRatioY()));
    }

    public float[] getCropPoints() {
        RectF cropWindowRect = this.f23850b.getCropWindowRect();
        float[] fArr = new float[8];
        float f11 = cropWindowRect.left;
        fArr[0] = f11;
        float f12 = cropWindowRect.top;
        fArr[1] = f12;
        float f13 = cropWindowRect.right;
        fArr[2] = f13;
        fArr[3] = f12;
        fArr[4] = f13;
        float f14 = cropWindowRect.bottom;
        fArr[5] = f14;
        fArr[6] = f11;
        fArr[7] = f14;
        this.f23851c.invert(this.f23852d);
        this.f23852d.mapPoints(fArr);
        for (int i11 = 0; i11 < 8; i11++) {
            fArr[i11] = fArr[i11] * this.f23839C;
        }
        return fArr;
    }

    public Rect getCropRect() {
        int i11 = this.f23839C;
        Bitmap bitmap = this.f23857i;
        if (bitmap == null) {
            return null;
        }
        return C7510c.m28058s(getCropPoints(), bitmap.getWidth() * i11, bitmap.getHeight() * i11, this.f23850b.m28007m(), this.f23850b.getAspectRatioX(), this.f23850b.getAspectRatioY());
    }

    public CropShape getCropShape() {
        return this.f23850b.getCropShape();
    }

    public RectF getCropWindowRect() {
        CropOverlayView cropOverlayView = this.f23850b;
        if (cropOverlayView == null) {
            return null;
        }
        return cropOverlayView.getCropWindowRect();
    }

    public Guidelines getGuidelines() {
        return this.f23850b.getGuidelines();
    }

    public int getImageResource() {
        return this.f23864p;
    }

    public Uri getImageUri() {
        return this.f23838B;
    }

    public int getMaxZoom() {
        return this.f23870v;
    }

    public int getRotatedDegrees() {
        return this.f23859k;
    }

    public ScaleType getScaleType() {
        return this.f23865q;
    }

    public Rect getWholeImageRect() {
        int i11 = this.f23839C;
        Bitmap bitmap = this.f23857i;
        if (bitmap == null) {
            return null;
        }
        return new Rect(0, 0, bitmap.getWidth() * i11, bitmap.getHeight() * i11);
    }

    /* renamed from: h */
    public void m27974h() {
        this.f23860l = !this.f23860l;
        m27970d(getWidth(), getHeight(), true, false);
    }

    /* renamed from: i */
    public void m27975i() {
        this.f23861m = !this.f23861m;
        m27970d(getWidth(), getHeight(), true, false);
    }

    /* renamed from: j */
    public Bitmap m27976j(int i11, int i12) {
        return m27977k(i11, i12, RequestSizeOptions.RESIZE_INSIDE);
    }

    /* renamed from: k */
    public Bitmap m27977k(int i11, int i12, RequestSizeOptions requestSizeOptions) {
        if (this.f23857i == null) {
            return null;
        }
        this.f23849a.clearAnimation();
        RequestSizeOptions requestSizeOptions2 = RequestSizeOptions.NONE;
        int i13 = requestSizeOptions != requestSizeOptions2 ? i11 : 0;
        int i14 = requestSizeOptions != requestSizeOptions2 ? i12 : 0;
        return C7510c.m28064y((this.f23838B == null || (this.f23839C <= 1 && requestSizeOptions != RequestSizeOptions.SAMPLING)) ? C7510c.m28046g(this.f23857i, getCropPoints(), this.f23859k, this.f23850b.m28007m(), this.f23850b.getAspectRatioX(), this.f23850b.getAspectRatioY(), this.f23860l, this.f23861m).f23932a : C7510c.m28043d(getContext(), this.f23838B, getCropPoints(), this.f23859k, this.f23857i.getWidth() * this.f23839C, this.f23857i.getHeight() * this.f23839C, this.f23850b.m28007m(), this.f23850b.getAspectRatioX(), this.f23850b.getAspectRatioY(), i13, i14, this.f23860l, this.f23861m).f23932a, i13, i14, requestSizeOptions);
    }

    /* renamed from: l */
    public void m27978l(int i11, int i12) {
        m27979m(i11, i12, RequestSizeOptions.RESIZE_INSIDE);
    }

    /* renamed from: m */
    public void m27979m(int i11, int i12, RequestSizeOptions requestSizeOptions) {
        if (this.f23837A == null) {
            throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
        }
        m27968M(i11, i12, requestSizeOptions, null, null, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onRestoreInstanceState(Parcelable parcelable) {
        CropImageView cropImageView;
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        if (this.f23847K == null && this.f23838B == null && this.f23857i == null && this.f23864p == 0) {
            Uri uri = (Uri) bundle.getParcelable("LOADED_IMAGE_URI");
            if (uri != null) {
                String string = bundle.getString("LOADED_IMAGE_STATE_BITMAP_KEY");
                if (string == null) {
                    cropImageView = this;
                    if (cropImageView.f23838B == null) {
                        setImageUriAsync(uri);
                    }
                } else {
                    Pair<String, WeakReference<Bitmap>> pair = C7510c.f23931g;
                    Bitmap bitmap = (pair == null || !((String) pair.first).equals(string)) ? null : (Bitmap) ((WeakReference) C7510c.f23931g.second).get();
                    C7510c.f23931g = null;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        cropImageView = this;
                        cropImageView.m27962G(bitmap, 0, uri, bundle.getInt("LOADED_SAMPLE_SIZE"), 0);
                    }
                    if (cropImageView.f23838B == null) {
                    }
                }
            } else {
                cropImageView = this;
                int i11 = bundle.getInt("LOADED_IMAGE_RESOURCE");
                if (i11 > 0) {
                    setImageResource(i11);
                } else {
                    Uri uri2 = (Uri) bundle.getParcelable("LOADING_IMAGE_URI");
                    if (uri2 != null) {
                        setImageUriAsync(uri2);
                    }
                }
            }
            int i12 = bundle.getInt("DEGREES_ROTATED");
            cropImageView.f23844H = i12;
            cropImageView.f23859k = i12;
            Rect rect = (Rect) bundle.getParcelable("INITIAL_CROP_RECT");
            if (rect != null && (rect.width() > 0 || rect.height() > 0)) {
                cropImageView.f23850b.setInitialCropWindowRect(rect);
            }
            RectF rectF = (RectF) bundle.getParcelable("CROP_WINDOW_RECT");
            if (rectF != null && (rectF.width() > 0.0f || rectF.height() > 0.0f)) {
                cropImageView.f23843G = rectF;
            }
            cropImageView.f23850b.setCropShape(CropShape.valueOf(bundle.getString("CROP_SHAPE")));
            cropImageView.f23869u = bundle.getBoolean("CROP_AUTO_ZOOM_ENABLED");
            cropImageView.f23870v = bundle.getInt("CROP_MAX_ZOOM");
            cropImageView.f23860l = bundle.getBoolean("CROP_FLIP_HORIZONTALLY");
            cropImageView.f23861m = bundle.getBoolean("CROP_FLIP_VERTICALLY");
        }
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        AsyncTaskC7509b asyncTaskC7509b;
        if (this.f23838B == null && this.f23857i == null && this.f23864p < 1) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        Uri uriM28039D = this.f23838B;
        if (this.f23866r && uriM28039D == null && this.f23864p < 1) {
            uriM28039D = C7510c.m28039D(getContext(), this.f23857i, this.f23846J);
            this.f23846J = uriM28039D;
        }
        if (uriM28039D != null && this.f23857i != null) {
            String string = UUID.randomUUID().toString();
            C7510c.f23931g = new Pair<>(string, new WeakReference(this.f23857i));
            bundle.putString("LOADED_IMAGE_STATE_BITMAP_KEY", string);
        }
        WeakReference<AsyncTaskC7509b> weakReference = this.f23847K;
        if (weakReference != null && (asyncTaskC7509b = weakReference.get()) != null) {
            bundle.putParcelable("LOADING_IMAGE_URI", asyncTaskC7509b.getUri());
        }
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("LOADED_IMAGE_URI", uriM28039D);
        bundle.putInt("LOADED_IMAGE_RESOURCE", this.f23864p);
        bundle.putInt("LOADED_SAMPLE_SIZE", this.f23839C);
        bundle.putInt("DEGREES_ROTATED", this.f23859k);
        bundle.putParcelable("INITIAL_CROP_RECT", this.f23850b.getInitialCropWindowRect());
        RectF rectF = C7510c.f23927c;
        rectF.set(this.f23850b.getCropWindowRect());
        this.f23851c.invert(this.f23852d);
        this.f23852d.mapRect(rectF);
        bundle.putParcelable("CROP_WINDOW_RECT", rectF);
        bundle.putString("CROP_SHAPE", this.f23850b.getCropShape().name());
        bundle.putBoolean("CROP_AUTO_ZOOM_ENABLED", this.f23869u);
        bundle.putInt("CROP_MAX_ZOOM", this.f23870v);
        bundle.putBoolean("CROP_FLIP_HORIZONTALLY", this.f23860l);
        bundle.putBoolean("CROP_FLIP_VERTICALLY", this.f23861m);
        return bundle;
    }

    /* renamed from: p */
    public boolean m27981p() {
        return this.f23869u;
    }

    /* renamed from: q */
    public boolean m27982q() {
        return this.f23850b.m28007m();
    }

    /* renamed from: r */
    public boolean m27983r() {
        return this.f23860l;
    }

    /* renamed from: s */
    public boolean m27984s() {
        return this.f23861m;
    }

    public void setAutoZoomEnabled(boolean z11) {
        if (this.f23869u != z11) {
            this.f23869u = z11;
            m27980o(false, false);
            this.f23850b.invalidate();
        }
    }

    public void setCropRect(Rect rect) {
        this.f23850b.setInitialCropWindowRect(rect);
    }

    public void setCropShape(CropShape cropShape) {
        this.f23850b.setCropShape(cropShape);
    }

    public void setFixedAspectRatio(boolean z11) {
        this.f23850b.setFixedAspectRatio(z11);
    }

    public void setFlippedHorizontally(boolean z11) {
        if (this.f23860l != z11) {
            this.f23860l = z11;
            m27970d(getWidth(), getHeight(), true, false);
        }
    }

    public void setFlippedVertically(boolean z11) {
        if (this.f23861m != z11) {
            this.f23861m = z11;
            m27970d(getWidth(), getHeight(), true, false);
        }
    }

    public void setGuidelines(Guidelines guidelines) {
        this.f23850b.setGuidelines(guidelines);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f23850b.setInitialCropWindowRect(null);
        m27962G(bitmap, 0, null, 1, 0);
    }

    public void setImageResource(int i11) {
        if (i11 != 0) {
            this.f23850b.setInitialCropWindowRect(null);
            m27962G(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), i11), i11, null, 1, 0);
        }
    }

    public void setImageUriAsync(Uri uri) {
        if (uri != null) {
            WeakReference<AsyncTaskC7509b> weakReference = this.f23847K;
            AsyncTaskC7509b asyncTaskC7509b = weakReference != null ? weakReference.get() : null;
            if (asyncTaskC7509b != null) {
                asyncTaskC7509b.cancel(true);
            }
            m27973g();
            this.f23843G = null;
            this.f23844H = 0;
            this.f23850b.setInitialCropWindowRect(null);
            WeakReference<AsyncTaskC7509b> weakReference2 = new WeakReference<>(new AsyncTaskC7509b(this, uri));
            this.f23847K = weakReference2;
            weakReference2.get().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            m27967L();
        }
    }

    public void setMaxZoom(int i11) {
        if (this.f23870v == i11 || i11 <= 0) {
            return;
        }
        this.f23870v = i11;
        m27980o(false, false);
        this.f23850b.invalidate();
    }

    public void setMultiTouchEnabled(boolean z11) {
        if (this.f23850b.m28018x(z11)) {
            m27980o(false, false);
            this.f23850b.invalidate();
        }
    }

    public void setOnCropImageCompleteListener(InterfaceC7499c interfaceC7499c) {
        this.f23837A = interfaceC7499c;
    }

    public void setOnCropWindowChangedListener(InterfaceC7502f interfaceC7502f) {
        this.f23873y = interfaceC7502f;
    }

    public void setOnSetCropOverlayMovedListener(InterfaceC7500d interfaceC7500d) {
        this.f23872x = interfaceC7500d;
    }

    public void setOnSetCropOverlayReleasedListener(InterfaceC7501e interfaceC7501e) {
        this.f23871w = interfaceC7501e;
    }

    public void setOnSetImageUriCompleteListener(InterfaceC7503g interfaceC7503g) {
        this.f23874z = interfaceC7503g;
    }

    public void setRotatedDegrees(int i11) {
        int i12 = this.f23859k;
        if (i12 != i11) {
            m27956A(i11 - i12);
        }
    }

    public void setSaveBitmapToInstanceState(boolean z11) {
        this.f23866r = z11;
    }

    public void setScaleType(ScaleType scaleType) {
        if (scaleType != this.f23865q) {
            this.f23865q = scaleType;
            this.f23840D = 1.0f;
            this.f23842F = 0.0f;
            this.f23841E = 0.0f;
            this.f23850b.m28012r();
            requestLayout();
        }
    }

    public void setShowCropOverlay(boolean z11) {
        if (this.f23867s != z11) {
            this.f23867s = z11;
            m27963H();
        }
    }

    public void setShowProgressBar(boolean z11) {
        if (this.f23868t != z11) {
            this.f23868t = z11;
            m27967L();
        }
    }

    /* renamed from: t */
    public boolean m27985t() {
        return this.f23866r;
    }

    /* renamed from: u */
    public boolean m27986u() {
        return this.f23867s;
    }

    /* renamed from: v */
    public boolean m27987v() {
        return this.f23868t;
    }

    /* renamed from: w */
    public final void m27988w() {
        float[] fArr = this.f23854f;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = this.f23857i.getWidth();
        float[] fArr2 = this.f23854f;
        fArr2[3] = 0.0f;
        fArr2[4] = this.f23857i.getWidth();
        this.f23854f[5] = this.f23857i.getHeight();
        float[] fArr3 = this.f23854f;
        fArr3[6] = 0.0f;
        fArr3[7] = this.f23857i.getHeight();
        this.f23851c.mapPoints(this.f23854f);
        float[] fArr4 = this.f23855g;
        fArr4[0] = 0.0f;
        fArr4[1] = 0.0f;
        fArr4[2] = 100.0f;
        fArr4[3] = 0.0f;
        fArr4[4] = 100.0f;
        fArr4[5] = 100.0f;
        fArr4[6] = 0.0f;
        fArr4[7] = 100.0f;
        this.f23851c.mapPoints(fArr4);
    }

    /* renamed from: z */
    public void m27991z() {
        this.f23840D = 1.0f;
        this.f23841E = 0.0f;
        this.f23842F = 0.0f;
        this.f23859k = this.f23858j;
        this.f23860l = false;
        this.f23861m = false;
        m27970d(getWidth(), getHeight(), false, false);
        this.f23850b.m28013s();
    }

    /* renamed from: f */
    public void m27972f() {
        m27973g();
        this.f23850b.setInitialCropWindowRect(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m27980o(boolean z11, boolean z12) {
        float fMax;
        int width = getWidth();
        int height = getHeight();
        if (this.f23857i != null && width > 0 && height > 0) {
            RectF cropWindowRect = this.f23850b.getCropWindowRect();
            if (z11) {
                if (cropWindowRect.left < 0.0f || cropWindowRect.top < 0.0f || cropWindowRect.right > width || cropWindowRect.bottom > height) {
                    m27970d(width, height, false, false);
                }
            } else {
                float f11 = 1.0f;
                if (this.f23869u || this.f23840D > 1.0f) {
                    if (this.f23840D < this.f23870v) {
                        float f12 = width;
                        if (cropWindowRect.width() < f12 * 0.5f) {
                            float f13 = height;
                            if (cropWindowRect.height() < 0.5f * f13) {
                                fMax = Math.min(this.f23870v, Math.min(f12 / ((cropWindowRect.width() / this.f23840D) / 0.64f), f13 / ((cropWindowRect.height() / this.f23840D) / 0.64f)));
                            } else {
                                fMax = 0.0f;
                            }
                            if (this.f23840D > 1.0f) {
                                float f14 = width;
                                if (cropWindowRect.width() > f14 * 0.65f || cropWindowRect.height() > height * 0.65f) {
                                    fMax = Math.max(1.0f, Math.min(f14 / ((cropWindowRect.width() / this.f23840D) / 0.51f), height / ((cropWindowRect.height() / this.f23840D) / 0.51f)));
                                }
                            }
                            if (this.f23869u) {
                                f11 = fMax;
                            }
                            if (f11 > 0.0f && f11 != this.f23840D) {
                                if (z12) {
                                    if (this.f23856h == null) {
                                        this.f23856h = new AnimationAnimationListenerC35299b(this.f23849a, this.f23850b);
                                    }
                                    this.f23856h.m140467b(this.f23854f, this.f23851c);
                                }
                                this.f23840D = f11;
                                m27970d(width, height, true, z12);
                            }
                        }
                    }
                }
            }
            InterfaceC7502f interfaceC7502f = this.f23873y;
            if (interfaceC7502f != null && !z11) {
                interfaceC7502f.m27994a();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f23862n > 0 && this.f23863o > 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.width = this.f23862n;
            layoutParams.height = this.f23863o;
            setLayoutParams(layoutParams);
            if (this.f23857i != null) {
                float f11 = i13 - i11;
                float f12 = i14 - i12;
                m27970d(f11, f12, true, false);
                if (this.f23843G != null) {
                    int i15 = this.f23844H;
                    if (i15 != this.f23858j) {
                        this.f23859k = i15;
                        m27970d(f11, f12, true, false);
                    }
                    this.f23851c.mapRect(this.f23843G);
                    this.f23850b.setCropWindowRect(this.f23843G);
                    m27980o(false, false);
                    this.f23850b.m28005i();
                    this.f23843G = null;
                    return;
                }
                if (this.f23845I) {
                    this.f23845I = false;
                    m27980o(false, false);
                    return;
                }
                return;
            }
            m27969N(true);
            return;
        }
        m27969N(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        double width;
        double height;
        int width2;
        int height2;
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        Bitmap bitmap = this.f23857i;
        if (bitmap != null) {
            if (size2 == 0) {
                size2 = bitmap.getHeight();
            }
            if (size < this.f23857i.getWidth()) {
                width = size / this.f23857i.getWidth();
            } else {
                width = Double.POSITIVE_INFINITY;
            }
            if (size2 < this.f23857i.getHeight()) {
                height = size2 / this.f23857i.getHeight();
            } else {
                height = Double.POSITIVE_INFINITY;
            }
            if (width == Double.POSITIVE_INFINITY && height == Double.POSITIVE_INFINITY) {
                width2 = this.f23857i.getWidth();
                height2 = this.f23857i.getHeight();
            } else if (width <= height) {
                height2 = (int) (this.f23857i.getHeight() * width);
                width2 = size;
            } else {
                width2 = (int) (this.f23857i.getWidth() * height);
                height2 = size2;
            }
            int iM27955n = m27955n(mode, size, width2);
            int iM27955n2 = m27955n(mode2, size2, height2);
            this.f23862n = iM27955n;
            this.f23863o = iM27955n2;
            setMeasuredDimension(iM27955n, iM27955n2);
            return;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        boolean z11;
        super.onSizeChanged(i11, i12, i13, i14);
        if (i13 > 0 && i14 > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f23845I = z11;
    }
}

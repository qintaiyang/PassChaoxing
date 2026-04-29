package com.theartofdev.edmodo.cropper;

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
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.theartofdev.edmodo.cropper.AsyncTaskC30450a;
import com.theartofdev.edmodo.cropper.AsyncTaskC30451b;
import com.theartofdev.edmodo.cropper.C30452c;
import com.theartofdev.edmodo.cropper.CropOverlayView;
import java.lang.ref.WeakReference;
import java.util.UUID;
import s20.AnimationAnimationListenerC39974c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CropImageView extends FrameLayout {

    /* renamed from: A */
    public InterfaceC30440c f115862A;

    /* renamed from: B */
    public Uri f115863B;

    /* renamed from: C */
    public int f115864C;

    /* renamed from: D */
    public float f115865D;

    /* renamed from: E */
    public float f115866E;

    /* renamed from: F */
    public float f115867F;

    /* renamed from: G */
    public RectF f115868G;

    /* renamed from: H */
    public int f115869H;

    /* renamed from: I */
    public boolean f115870I;

    /* renamed from: J */
    public Uri f115871J;

    /* renamed from: K */
    public WeakReference<AsyncTaskC30451b> f115872K;

    /* renamed from: L */
    public WeakReference<AsyncTaskC30450a> f115873L;

    /* renamed from: a */
    public final ImageView f115874a;

    /* renamed from: b */
    public final CropOverlayView f115875b;

    /* renamed from: c */
    public final Matrix f115876c;

    /* renamed from: d */
    public final Matrix f115877d;

    /* renamed from: e */
    public final ProgressBar f115878e;

    /* renamed from: f */
    public final float[] f115879f;

    /* renamed from: g */
    public final float[] f115880g;

    /* renamed from: h */
    public AnimationAnimationListenerC39974c f115881h;

    /* renamed from: i */
    public Bitmap f115882i;

    /* renamed from: j */
    public int f115883j;

    /* renamed from: k */
    public int f115884k;

    /* renamed from: l */
    public boolean f115885l;

    /* renamed from: m */
    public boolean f115886m;

    /* renamed from: n */
    public int f115887n;

    /* renamed from: o */
    public int f115888o;

    /* renamed from: p */
    public int f115889p;

    /* renamed from: q */
    public ScaleType f115890q;

    /* renamed from: r */
    public boolean f115891r;

    /* renamed from: s */
    public boolean f115892s;

    /* renamed from: t */
    public boolean f115893t;

    /* renamed from: u */
    public boolean f115894u;

    /* renamed from: v */
    public int f115895v;

    /* renamed from: w */
    public InterfaceC30442e f115896w;

    /* renamed from: x */
    public InterfaceC30441d f115897x;

    /* renamed from: y */
    public InterfaceC30443f f115898y;

    /* renamed from: z */
    public InterfaceC30444g f115899z;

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
    /* renamed from: com.theartofdev.edmodo.cropper.CropImageView$a */
    public class C30438a implements CropOverlayView.InterfaceC30446b {
        public C30438a() {
        }

        @Override // com.theartofdev.edmodo.cropper.CropOverlayView.InterfaceC30446b
        /* renamed from: a */
        public void mo123458a(boolean z11) {
            CropImageView.this.m123446o(z11, true);
            InterfaceC30442e interfaceC30442e = CropImageView.this.f115896w;
            if (interfaceC30442e != null && !z11) {
                interfaceC30442e.m123460a(CropImageView.this.getCropRect());
            }
            InterfaceC30441d interfaceC30441d = CropImageView.this.f115897x;
            if (interfaceC30441d == null || !z11) {
                return;
            }
            interfaceC30441d.m123459a(CropImageView.this.getCropRect());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.CropImageView$b */
    public static class C30439b {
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

        public C30439b(Bitmap bitmap, Uri uri, Bitmap bitmap2, Uri uri2, Exception exc, float[] fArr, Rect rect, Rect rect2, int i11, int i12) {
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
    /* renamed from: com.theartofdev.edmodo.cropper.CropImageView$c */
    public interface InterfaceC30440c {
        /* renamed from: k3 */
        void mo57198k3(CropImageView cropImageView, C30439b c30439b);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.CropImageView$d */
    public interface InterfaceC30441d {
        /* renamed from: a */
        void m123459a(Rect rect);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.CropImageView$e */
    public interface InterfaceC30442e {
        /* renamed from: a */
        void m123460a(Rect rect);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.CropImageView$f */
    public interface InterfaceC30443f {
        /* renamed from: a */
        void m123461a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.CropImageView$g */
    public interface InterfaceC30444g {
        /* renamed from: a2 */
        void mo57194a2(CropImageView cropImageView, Uri uri, Exception exc);
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    /* renamed from: C */
    public void m123424C(Uri uri, Bitmap.CompressFormat compressFormat, int i11) {
        m123426E(uri, compressFormat, i11, 0, 0, RequestSizeOptions.NONE);
    }

    public Bitmap getCroppedImage() {
        return m123443k(0, 0, RequestSizeOptions.NONE);
    }

    public void getCroppedImageAsync() {
        m123445m(0, 0, RequestSizeOptions.NONE);
    }

    public void setSnapRadius(float f11) {
        if (f11 >= 0.0f) {
            this.f115875b.setSnapRadius(f11);
        }
    }

    /* renamed from: x */
    public void m123455x(AsyncTaskC30450a.a aVar) {
        this.f115873L = null;
        m123433L();
        InterfaceC30440c interfaceC30440c = this.f115862A;
        if (interfaceC30440c != null) {
            interfaceC30440c.mo57198k3(this, new C30439b(this.f115882i, this.f115863B, aVar.f115942a, aVar.f115943b, aVar.f115944c, getCropPoints(), getCropRect(), getWholeImageRect(), getRotatedDegrees(), aVar.f115946e));
        }
    }

    /* renamed from: y */
    public void m123456y(AsyncTaskC30451b.a aVar) {
        CropImageView cropImageView;
        this.f115872K = null;
        m123433L();
        if (aVar.f115951e == null) {
            int i11 = aVar.f115950d;
            this.f115883j = i11;
            cropImageView = this;
            cropImageView.m123428G(aVar.f115948b, 0, aVar.f115947a, aVar.f115949c, i11);
        } else {
            cropImageView = this;
        }
        InterfaceC30444g interfaceC30444g = cropImageView.f115899z;
        if (interfaceC30444g != null) {
            interfaceC30444g.mo57194a2(this, aVar.f115947a, aVar.f115951e);
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        Bundle bundleExtra;
        super(context, attributeSet);
        this.f115876c = new Matrix();
        this.f115877d = new Matrix();
        this.f115879f = new float[8];
        this.f115880g = new float[8];
        this.f115891r = false;
        this.f115892s = true;
        this.f115893t = true;
        this.f115894u = true;
        this.f115864C = 1;
        this.f115865D = 1.0f;
        CropImageOptions cropImageOptions = null;
        Intent intent = context instanceof Activity ? ((Activity) context).getIntent() : null;
        if (intent != null && (bundleExtra = intent.getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE")) != null) {
            cropImageOptions = (CropImageOptions) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        }
        if (cropImageOptions == null) {
            cropImageOptions = new CropImageOptions();
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30449R.styleable.CropImageView, 0, 0);
                try {
                    cropImageOptions.fixAspectRatio = typedArrayObtainStyledAttributes.getBoolean(C30449R.styleable.CropImageView_cropFixAspectRatio, cropImageOptions.fixAspectRatio);
                    cropImageOptions.aspectRatioX = typedArrayObtainStyledAttributes.getInteger(C30449R.styleable.CropImageView_cropAspectRatioX, cropImageOptions.aspectRatioX);
                    cropImageOptions.aspectRatioY = typedArrayObtainStyledAttributes.getInteger(C30449R.styleable.CropImageView_cropAspectRatioY, cropImageOptions.aspectRatioY);
                    cropImageOptions.scaleType = ScaleType.values()[typedArrayObtainStyledAttributes.getInt(C30449R.styleable.CropImageView_cropScaleType, cropImageOptions.scaleType.ordinal())];
                    cropImageOptions.autoZoomEnabled = typedArrayObtainStyledAttributes.getBoolean(C30449R.styleable.CropImageView_cropAutoZoomEnabled, cropImageOptions.autoZoomEnabled);
                    cropImageOptions.multiTouchEnabled = typedArrayObtainStyledAttributes.getBoolean(C30449R.styleable.CropImageView_cropMultiTouchEnabled, cropImageOptions.multiTouchEnabled);
                    cropImageOptions.maxZoom = typedArrayObtainStyledAttributes.getInteger(C30449R.styleable.CropImageView_cropMaxZoom, cropImageOptions.maxZoom);
                    cropImageOptions.cropShape = CropShape.values()[typedArrayObtainStyledAttributes.getInt(C30449R.styleable.CropImageView_cropShape, cropImageOptions.cropShape.ordinal())];
                    cropImageOptions.guidelines = Guidelines.values()[typedArrayObtainStyledAttributes.getInt(C30449R.styleable.CropImageView_cropGuidelines, cropImageOptions.guidelines.ordinal())];
                    cropImageOptions.snapRadius = typedArrayObtainStyledAttributes.getDimension(C30449R.styleable.CropImageView_cropSnapRadius, cropImageOptions.snapRadius);
                    cropImageOptions.touchRadius = typedArrayObtainStyledAttributes.getDimension(C30449R.styleable.CropImageView_cropTouchRadius, cropImageOptions.touchRadius);
                    cropImageOptions.initialCropWindowPaddingRatio = typedArrayObtainStyledAttributes.getFloat(C30449R.styleable.CropImageView_cropInitialCropWindowPaddingRatio, cropImageOptions.initialCropWindowPaddingRatio);
                    cropImageOptions.borderLineThickness = typedArrayObtainStyledAttributes.getDimension(C30449R.styleable.CropImageView_cropBorderLineThickness, cropImageOptions.borderLineThickness);
                    cropImageOptions.borderLineColor = typedArrayObtainStyledAttributes.getInteger(C30449R.styleable.CropImageView_cropBorderLineColor, cropImageOptions.borderLineColor);
                    cropImageOptions.borderCornerThickness = typedArrayObtainStyledAttributes.getDimension(C30449R.styleable.CropImageView_cropBorderCornerThickness, cropImageOptions.borderCornerThickness);
                    cropImageOptions.borderCornerOffset = typedArrayObtainStyledAttributes.getDimension(C30449R.styleable.CropImageView_cropBorderCornerOffset, cropImageOptions.borderCornerOffset);
                    cropImageOptions.borderCornerLength = typedArrayObtainStyledAttributes.getDimension(C30449R.styleable.CropImageView_cropBorderCornerLength, cropImageOptions.borderCornerLength);
                    cropImageOptions.borderCornerColor = typedArrayObtainStyledAttributes.getInteger(C30449R.styleable.CropImageView_cropBorderCornerColor, cropImageOptions.borderCornerColor);
                    cropImageOptions.guidelinesThickness = typedArrayObtainStyledAttributes.getDimension(C30449R.styleable.CropImageView_cropGuidelinesThickness, cropImageOptions.guidelinesThickness);
                    cropImageOptions.guidelinesColor = typedArrayObtainStyledAttributes.getInteger(C30449R.styleable.CropImageView_cropGuidelinesColor, cropImageOptions.guidelinesColor);
                    cropImageOptions.backgroundColor = typedArrayObtainStyledAttributes.getInteger(C30449R.styleable.CropImageView_cropBackgroundColor, cropImageOptions.backgroundColor);
                    cropImageOptions.showCropOverlay = typedArrayObtainStyledAttributes.getBoolean(C30449R.styleable.CropImageView_cropShowCropOverlay, this.f115892s);
                    cropImageOptions.showProgressBar = typedArrayObtainStyledAttributes.getBoolean(C30449R.styleable.CropImageView_cropShowProgressBar, this.f115893t);
                    cropImageOptions.borderCornerThickness = typedArrayObtainStyledAttributes.getDimension(C30449R.styleable.CropImageView_cropBorderCornerThickness, cropImageOptions.borderCornerThickness);
                    cropImageOptions.minCropWindowWidth = (int) typedArrayObtainStyledAttributes.getDimension(C30449R.styleable.CropImageView_cropMinCropWindowWidth, cropImageOptions.minCropWindowWidth);
                    cropImageOptions.minCropWindowHeight = (int) typedArrayObtainStyledAttributes.getDimension(C30449R.styleable.CropImageView_cropMinCropWindowHeight, cropImageOptions.minCropWindowHeight);
                    cropImageOptions.minCropResultWidth = (int) typedArrayObtainStyledAttributes.getFloat(C30449R.styleable.CropImageView_cropMinCropResultWidthPX, cropImageOptions.minCropResultWidth);
                    cropImageOptions.minCropResultHeight = (int) typedArrayObtainStyledAttributes.getFloat(C30449R.styleable.CropImageView_cropMinCropResultHeightPX, cropImageOptions.minCropResultHeight);
                    cropImageOptions.maxCropResultWidth = (int) typedArrayObtainStyledAttributes.getFloat(C30449R.styleable.CropImageView_cropMaxCropResultWidthPX, cropImageOptions.maxCropResultWidth);
                    cropImageOptions.maxCropResultHeight = (int) typedArrayObtainStyledAttributes.getFloat(C30449R.styleable.CropImageView_cropMaxCropResultHeightPX, cropImageOptions.maxCropResultHeight);
                    cropImageOptions.flipHorizontally = typedArrayObtainStyledAttributes.getBoolean(C30449R.styleable.CropImageView_cropFlipHorizontally, cropImageOptions.flipHorizontally);
                    cropImageOptions.flipVertically = typedArrayObtainStyledAttributes.getBoolean(C30449R.styleable.CropImageView_cropFlipHorizontally, cropImageOptions.flipVertically);
                    this.f115891r = typedArrayObtainStyledAttributes.getBoolean(C30449R.styleable.CropImageView_cropSaveBitmapToInstanceState, this.f115891r);
                    if (typedArrayObtainStyledAttributes.hasValue(C30449R.styleable.CropImageView_cropAspectRatioX) && typedArrayObtainStyledAttributes.hasValue(C30449R.styleable.CropImageView_cropAspectRatioX) && !typedArrayObtainStyledAttributes.hasValue(C30449R.styleable.CropImageView_cropFixAspectRatio)) {
                        cropImageOptions.fixAspectRatio = true;
                    }
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
        }
        cropImageOptions.validate();
        this.f115890q = cropImageOptions.scaleType;
        this.f115894u = cropImageOptions.autoZoomEnabled;
        this.f115895v = cropImageOptions.maxZoom;
        this.f115892s = cropImageOptions.showCropOverlay;
        this.f115893t = cropImageOptions.showProgressBar;
        this.f115885l = cropImageOptions.flipHorizontally;
        this.f115886m = cropImageOptions.flipVertically;
        View viewInflate = LayoutInflater.from(context).inflate(C30449R.layout.crop_image_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) viewInflate.findViewById(C30449R.id.ImageView_image);
        this.f115874a = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        CropOverlayView cropOverlayView = (CropOverlayView) viewInflate.findViewById(C30449R.id.CropOverlayView);
        this.f115875b = cropOverlayView;
        cropOverlayView.setCropWindowChangeListener(new C30438a());
        cropOverlayView.setInitialAttributeValues(cropImageOptions);
        this.f115878e = (ProgressBar) viewInflate.findViewById(C30449R.id.CropProgressBar);
        m123433L();
    }

    /* renamed from: n */
    public static int m123421n(int i11, int i12, int i13) {
        return i11 == 1073741824 ? i12 : i11 == Integer.MIN_VALUE ? Math.min(i13, i12) : i13;
    }

    /* renamed from: A */
    public void m123422A(int i11) {
        if (this.f115882i != null) {
            int i12 = i11 < 0 ? (i11 % 360) + 360 : i11 % 360;
            boolean z11 = !this.f115875b.m123474m() && ((i12 > 45 && i12 < 135) || (i12 > 215 && i12 < 305));
            RectF rectF = C30452c.f115954c;
            rectF.set(this.f115875b.getCropWindowRect());
            float fHeight = (z11 ? rectF.height() : rectF.width()) / 2.0f;
            float fWidth = (z11 ? rectF.width() : rectF.height()) / 2.0f;
            if (z11) {
                boolean z12 = this.f115885l;
                this.f115885l = this.f115886m;
                this.f115886m = z12;
            }
            this.f115876c.invert(this.f115877d);
            float[] fArr = C30452c.f115955d;
            fArr[0] = rectF.centerX();
            fArr[1] = rectF.centerY();
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 1.0f;
            fArr[5] = 0.0f;
            this.f115877d.mapPoints(fArr);
            this.f115884k = (this.f115884k + i12) % 360;
            m123436d(getWidth(), getHeight(), true, false);
            Matrix matrix = this.f115876c;
            float[] fArr2 = C30452c.f115956e;
            matrix.mapPoints(fArr2, fArr);
            float fSqrt = (float) (this.f115865D / Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d)));
            this.f115865D = fSqrt;
            this.f115865D = Math.max(fSqrt, 1.0f);
            m123436d(getWidth(), getHeight(), true, false);
            this.f115876c.mapPoints(fArr2, fArr);
            double dSqrt = Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d));
            float f11 = (float) (fHeight * dSqrt);
            float f12 = (float) (fWidth * dSqrt);
            float f13 = fArr2[0];
            float f14 = fArr2[1];
            rectF.set(f13 - f11, f14 - f12, f13 + f11, f14 + f12);
            this.f115875b.m123479r();
            this.f115875b.setCropWindowRect(rectF);
            m123436d(getWidth(), getHeight(), true, false);
            m123446o(false, false);
            this.f115875b.m123472i();
        }
    }

    /* renamed from: B */
    public void m123423B(Uri uri) {
        m123426E(uri, Bitmap.CompressFormat.JPEG, 90, 0, 0, RequestSizeOptions.NONE);
    }

    /* renamed from: D */
    public void m123425D(Uri uri, Bitmap.CompressFormat compressFormat, int i11, int i12, int i13) {
        m123426E(uri, compressFormat, i11, i12, i13, RequestSizeOptions.RESIZE_INSIDE);
    }

    /* renamed from: E */
    public void m123426E(Uri uri, Bitmap.CompressFormat compressFormat, int i11, int i12, int i13, RequestSizeOptions requestSizeOptions) {
        if (this.f115862A == null) {
            throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
        }
        m123434M(i12, i13, requestSizeOptions, uri, compressFormat, i11);
    }

    /* renamed from: F */
    public void m123427F(int i11, int i12) {
        this.f115875b.setAspectRatioX(i11);
        this.f115875b.setAspectRatioY(i12);
        setFixedAspectRatio(true);
    }

    /* renamed from: G */
    public final void m123428G(Bitmap bitmap, int i11, Uri uri, int i12, int i13) {
        Bitmap bitmap2 = this.f115882i;
        if (bitmap2 == null || !bitmap2.equals(bitmap)) {
            this.f115874a.clearAnimation();
            m123439g();
            this.f115882i = bitmap;
            this.f115874a.setImageBitmap(bitmap);
            this.f115863B = uri;
            this.f115889p = i11;
            this.f115864C = i12;
            this.f115884k = i13;
            m123436d(getWidth(), getHeight(), true, false);
            CropOverlayView cropOverlayView = this.f115875b;
            if (cropOverlayView != null) {
                cropOverlayView.m123479r();
                m123429H();
            }
        }
    }

    /* renamed from: H */
    public final void m123429H() {
        CropOverlayView cropOverlayView = this.f115875b;
        if (cropOverlayView != null) {
            cropOverlayView.setVisibility((!this.f115892s || this.f115882i == null) ? 4 : 0);
        }
    }

    /* renamed from: I */
    public void m123430I(Bitmap bitmap, ExifInterface exifInterface) {
        Bitmap bitmap2;
        int i11;
        if (bitmap == null || exifInterface == null) {
            bitmap2 = bitmap;
            i11 = 0;
        } else {
            C30452c.b bVarM123504B = C30452c.m123504B(bitmap, exifInterface);
            Bitmap bitmap3 = bVarM123504B.f115961a;
            int i12 = bVarM123504B.f115962b;
            this.f115883j = i12;
            i11 = i12;
            bitmap2 = bitmap3;
        }
        this.f115875b.setInitialCropWindowRect(null);
        m123428G(bitmap2, 0, null, 1, i11);
    }

    /* renamed from: J */
    public void m123431J(int i11, int i12) {
        this.f115875b.m123483v(i11, i12);
    }

    /* renamed from: K */
    public void m123432K(int i11, int i12) {
        this.f115875b.m123484w(i11, i12);
    }

    /* renamed from: L */
    public final void m123433L() {
        this.f115878e.setVisibility(this.f115893t && ((this.f115882i == null && this.f115872K != null) || this.f115873L != null) ? 0 : 4);
    }

    /* renamed from: M */
    public void m123434M(int i11, int i12, RequestSizeOptions requestSizeOptions, Uri uri, Bitmap.CompressFormat compressFormat, int i13) {
        Bitmap bitmap = this.f115882i;
        if (bitmap != null) {
            this.f115874a.clearAnimation();
            WeakReference<AsyncTaskC30450a> weakReference = this.f115873L;
            AsyncTaskC30450a asyncTaskC30450a = weakReference != null ? weakReference.get() : null;
            if (asyncTaskC30450a != null) {
                asyncTaskC30450a.cancel(true);
            }
            RequestSizeOptions requestSizeOptions2 = RequestSizeOptions.NONE;
            int i14 = requestSizeOptions != requestSizeOptions2 ? i11 : 0;
            int i15 = requestSizeOptions != requestSizeOptions2 ? i12 : 0;
            int width = this.f115864C * bitmap.getWidth();
            int height = bitmap.getHeight();
            int i16 = this.f115864C;
            int i17 = height * i16;
            if (this.f115863B == null || (i16 <= 1 && requestSizeOptions != RequestSizeOptions.SAMPLING)) {
                this.f115873L = new WeakReference<>(new AsyncTaskC30450a(this, bitmap, getCropPoints(), this.f115884k, this.f115875b.m123474m(), this.f115875b.getAspectRatioX(), this.f115875b.getAspectRatioY(), i14, i15, this.f115885l, this.f115886m, requestSizeOptions, uri, compressFormat, i13));
            } else {
                this.f115873L = new WeakReference<>(new AsyncTaskC30450a(this, this.f115863B, getCropPoints(), this.f115884k, width, i17, this.f115875b.m123474m(), this.f115875b.getAspectRatioX(), this.f115875b.getAspectRatioY(), i14, i15, this.f115885l, this.f115886m, requestSizeOptions, uri, compressFormat, i13));
            }
            this.f115873L.get().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            m123433L();
        }
    }

    /* renamed from: N */
    public final void m123435N(boolean z11) {
        if (this.f115882i != null && !z11) {
            this.f115875b.m123482u(getWidth(), getHeight(), (this.f115864C * 100.0f) / C30452c.m123530x(this.f115880g), (this.f115864C * 100.0f) / C30452c.m123526t(this.f115880g));
        }
        this.f115875b.m123481t(z11 ? null : this.f115879f, getWidth(), getHeight());
    }

    /* renamed from: d */
    public final void m123436d(float f11, float f12, boolean z11, boolean z12) {
        if (this.f115882i != null) {
            if (f11 <= 0.0f || f12 <= 0.0f) {
                return;
            }
            this.f115876c.invert(this.f115877d);
            RectF cropWindowRect = this.f115875b.getCropWindowRect();
            this.f115877d.mapRect(cropWindowRect);
            this.f115876c.reset();
            this.f115876c.postTranslate((f11 - this.f115882i.getWidth()) / 2.0f, (f12 - this.f115882i.getHeight()) / 2.0f);
            m123454w();
            int i11 = this.f115884k;
            if (i11 > 0) {
                this.f115876c.postRotate(i11, C30452c.m123523q(this.f115879f), C30452c.m123524r(this.f115879f));
                m123454w();
            }
            float fMin = Math.min(f11 / C30452c.m123530x(this.f115879f), f12 / C30452c.m123526t(this.f115879f));
            ScaleType scaleType = this.f115890q;
            if (scaleType == ScaleType.FIT_CENTER || ((scaleType == ScaleType.CENTER_INSIDE && fMin < 1.0f) || (fMin > 1.0f && this.f115894u))) {
                this.f115876c.postScale(fMin, fMin, C30452c.m123523q(this.f115879f), C30452c.m123524r(this.f115879f));
                m123454w();
            }
            float f13 = this.f115885l ? -this.f115865D : this.f115865D;
            float f14 = this.f115886m ? -this.f115865D : this.f115865D;
            this.f115876c.postScale(f13, f14, C30452c.m123523q(this.f115879f), C30452c.m123524r(this.f115879f));
            m123454w();
            this.f115876c.mapRect(cropWindowRect);
            if (z11) {
                this.f115866E = f11 > C30452c.m123530x(this.f115879f) ? 0.0f : Math.max(Math.min((f11 / 2.0f) - cropWindowRect.centerX(), -C30452c.m123527u(this.f115879f)), getWidth() - C30452c.m123528v(this.f115879f)) / f13;
                this.f115867F = f12 <= C30452c.m123526t(this.f115879f) ? Math.max(Math.min((f12 / 2.0f) - cropWindowRect.centerY(), -C30452c.m123529w(this.f115879f)), getHeight() - C30452c.m123522p(this.f115879f)) / f14 : 0.0f;
            } else {
                this.f115866E = Math.min(Math.max(this.f115866E * f13, -cropWindowRect.left), (-cropWindowRect.right) + f11) / f13;
                this.f115867F = Math.min(Math.max(this.f115867F * f14, -cropWindowRect.top), (-cropWindowRect.bottom) + f12) / f14;
            }
            this.f115876c.postTranslate(this.f115866E * f13, this.f115867F * f14);
            cropWindowRect.offset(this.f115866E * f13, this.f115867F * f14);
            this.f115875b.setCropWindowRect(cropWindowRect);
            m123454w();
            this.f115875b.invalidate();
            if (z12) {
                this.f115881h.m162570a(this.f115879f, this.f115876c);
                this.f115874a.startAnimation(this.f115881h);
            } else {
                this.f115874a.setImageMatrix(this.f115876c);
            }
            m123435N(false);
        }
    }

    /* renamed from: e */
    public void m123437e() {
        this.f115875b.setAspectRatioX(1);
        this.f115875b.setAspectRatioY(1);
        setFixedAspectRatio(false);
    }

    /* renamed from: g */
    public final void m123439g() {
        Bitmap bitmap = this.f115882i;
        if (bitmap != null && (this.f115889p > 0 || this.f115863B != null)) {
            bitmap.recycle();
        }
        this.f115882i = null;
        this.f115889p = 0;
        this.f115863B = null;
        this.f115864C = 1;
        this.f115884k = 0;
        this.f115865D = 1.0f;
        this.f115866E = 0.0f;
        this.f115867F = 0.0f;
        this.f115876c.reset();
        this.f115871J = null;
        this.f115874a.setImageBitmap(null);
        m123429H();
    }

    public Pair<Integer, Integer> getAspectRatio() {
        return new Pair<>(Integer.valueOf(this.f115875b.getAspectRatioX()), Integer.valueOf(this.f115875b.getAspectRatioY()));
    }

    public float[] getCropPoints() {
        RectF cropWindowRect = this.f115875b.getCropWindowRect();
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
        this.f115876c.invert(this.f115877d);
        this.f115877d.mapPoints(fArr);
        for (int i11 = 0; i11 < 8; i11++) {
            fArr[i11] = fArr[i11] * this.f115864C;
        }
        return fArr;
    }

    public Rect getCropRect() {
        int i11 = this.f115864C;
        Bitmap bitmap = this.f115882i;
        if (bitmap == null) {
            return null;
        }
        return C30452c.m123525s(getCropPoints(), bitmap.getWidth() * i11, bitmap.getHeight() * i11, this.f115875b.m123474m(), this.f115875b.getAspectRatioX(), this.f115875b.getAspectRatioY());
    }

    public CropShape getCropShape() {
        return this.f115875b.getCropShape();
    }

    public RectF getCropWindowRect() {
        CropOverlayView cropOverlayView = this.f115875b;
        if (cropOverlayView == null) {
            return null;
        }
        return cropOverlayView.getCropWindowRect();
    }

    public Guidelines getGuidelines() {
        return this.f115875b.getGuidelines();
    }

    public int getImageResource() {
        return this.f115889p;
    }

    public Uri getImageUri() {
        return this.f115863B;
    }

    public int getMaxZoom() {
        return this.f115895v;
    }

    public int getRotatedDegrees() {
        return this.f115884k;
    }

    public ScaleType getScaleType() {
        return this.f115890q;
    }

    public Rect getWholeImageRect() {
        int i11 = this.f115864C;
        Bitmap bitmap = this.f115882i;
        if (bitmap == null) {
            return null;
        }
        return new Rect(0, 0, bitmap.getWidth() * i11, bitmap.getHeight() * i11);
    }

    /* renamed from: h */
    public void m123440h() {
        this.f115885l = !this.f115885l;
        m123436d(getWidth(), getHeight(), true, false);
    }

    /* renamed from: i */
    public void m123441i() {
        this.f115886m = !this.f115886m;
        m123436d(getWidth(), getHeight(), true, false);
    }

    /* renamed from: j */
    public Bitmap m123442j(int i11, int i12) {
        return m123443k(i11, i12, RequestSizeOptions.RESIZE_INSIDE);
    }

    /* renamed from: k */
    public Bitmap m123443k(int i11, int i12, RequestSizeOptions requestSizeOptions) {
        if (this.f115882i == null) {
            return null;
        }
        this.f115874a.clearAnimation();
        RequestSizeOptions requestSizeOptions2 = RequestSizeOptions.NONE;
        int i13 = requestSizeOptions != requestSizeOptions2 ? i11 : 0;
        int i14 = requestSizeOptions != requestSizeOptions2 ? i12 : 0;
        return C30452c.m123531y((this.f115863B == null || (this.f115864C <= 1 && requestSizeOptions != RequestSizeOptions.SAMPLING)) ? C30452c.m123513g(this.f115882i, getCropPoints(), this.f115884k, this.f115875b.m123474m(), this.f115875b.getAspectRatioX(), this.f115875b.getAspectRatioY(), this.f115885l, this.f115886m).f115959a : C30452c.m123510d(getContext(), this.f115863B, getCropPoints(), this.f115884k, this.f115882i.getWidth() * this.f115864C, this.f115882i.getHeight() * this.f115864C, this.f115875b.m123474m(), this.f115875b.getAspectRatioX(), this.f115875b.getAspectRatioY(), i13, i14, this.f115885l, this.f115886m).f115959a, i13, i14, requestSizeOptions);
    }

    /* renamed from: l */
    public void m123444l(int i11, int i12) {
        m123445m(i11, i12, RequestSizeOptions.RESIZE_INSIDE);
    }

    /* renamed from: m */
    public void m123445m(int i11, int i12, RequestSizeOptions requestSizeOptions) {
        if (this.f115862A == null) {
            throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
        }
        m123434M(i11, i12, requestSizeOptions, null, null, 0);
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
        if (this.f115872K == null && this.f115863B == null && this.f115882i == null && this.f115889p == 0) {
            Uri uri = (Uri) bundle.getParcelable("LOADED_IMAGE_URI");
            if (uri != null) {
                String string = bundle.getString("LOADED_IMAGE_STATE_BITMAP_KEY");
                if (string == null) {
                    cropImageView = this;
                    if (cropImageView.f115863B == null) {
                        setImageUriAsync(uri);
                    }
                } else {
                    Pair<String, WeakReference<Bitmap>> pair = C30452c.f115958g;
                    Bitmap bitmap = (pair == null || !((String) pair.first).equals(string)) ? null : (Bitmap) ((WeakReference) C30452c.f115958g.second).get();
                    C30452c.f115958g = null;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        cropImageView = this;
                        cropImageView.m123428G(bitmap, 0, uri, bundle.getInt("LOADED_SAMPLE_SIZE"), 0);
                    }
                    if (cropImageView.f115863B == null) {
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
            cropImageView.f115869H = i12;
            cropImageView.f115884k = i12;
            Rect rect = (Rect) bundle.getParcelable("INITIAL_CROP_RECT");
            if (rect != null && (rect.width() > 0 || rect.height() > 0)) {
                cropImageView.f115875b.setInitialCropWindowRect(rect);
            }
            RectF rectF = (RectF) bundle.getParcelable("CROP_WINDOW_RECT");
            if (rectF != null && (rectF.width() > 0.0f || rectF.height() > 0.0f)) {
                cropImageView.f115868G = rectF;
            }
            cropImageView.f115875b.setCropShape(CropShape.valueOf(bundle.getString("CROP_SHAPE")));
            cropImageView.f115894u = bundle.getBoolean("CROP_AUTO_ZOOM_ENABLED");
            cropImageView.f115895v = bundle.getInt("CROP_MAX_ZOOM");
            cropImageView.f115885l = bundle.getBoolean("CROP_FLIP_HORIZONTALLY");
            cropImageView.f115886m = bundle.getBoolean("CROP_FLIP_VERTICALLY");
        }
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        AsyncTaskC30451b asyncTaskC30451b;
        if (this.f115863B == null && this.f115882i == null && this.f115889p < 1) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        Uri uriM123506D = this.f115863B;
        if (this.f115891r && uriM123506D == null && this.f115889p < 1) {
            uriM123506D = C30452c.m123506D(getContext(), this.f115882i, this.f115871J);
            this.f115871J = uriM123506D;
        }
        if (uriM123506D != null && this.f115882i != null) {
            String string = UUID.randomUUID().toString();
            C30452c.f115958g = new Pair<>(string, new WeakReference(this.f115882i));
            bundle.putString("LOADED_IMAGE_STATE_BITMAP_KEY", string);
        }
        WeakReference<AsyncTaskC30451b> weakReference = this.f115872K;
        if (weakReference != null && (asyncTaskC30451b = weakReference.get()) != null) {
            bundle.putParcelable("LOADING_IMAGE_URI", asyncTaskC30451b.getUri());
        }
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("LOADED_IMAGE_URI", uriM123506D);
        bundle.putInt("LOADED_IMAGE_RESOURCE", this.f115889p);
        bundle.putInt("LOADED_SAMPLE_SIZE", this.f115864C);
        bundle.putInt("DEGREES_ROTATED", this.f115884k);
        bundle.putParcelable("INITIAL_CROP_RECT", this.f115875b.getInitialCropWindowRect());
        RectF rectF = C30452c.f115954c;
        rectF.set(this.f115875b.getCropWindowRect());
        this.f115876c.invert(this.f115877d);
        this.f115877d.mapRect(rectF);
        bundle.putParcelable("CROP_WINDOW_RECT", rectF);
        bundle.putString("CROP_SHAPE", this.f115875b.getCropShape().name());
        bundle.putBoolean("CROP_AUTO_ZOOM_ENABLED", this.f115894u);
        bundle.putInt("CROP_MAX_ZOOM", this.f115895v);
        bundle.putBoolean("CROP_FLIP_HORIZONTALLY", this.f115885l);
        bundle.putBoolean("CROP_FLIP_VERTICALLY", this.f115886m);
        return bundle;
    }

    /* renamed from: p */
    public boolean m123447p() {
        return this.f115894u;
    }

    /* renamed from: q */
    public boolean m123448q() {
        return this.f115875b.m123474m();
    }

    /* renamed from: r */
    public boolean m123449r() {
        return this.f115885l;
    }

    /* renamed from: s */
    public boolean m123450s() {
        return this.f115886m;
    }

    public void setAutoZoomEnabled(boolean z11) {
        if (this.f115894u != z11) {
            this.f115894u = z11;
            m123446o(false, false);
            this.f115875b.invalidate();
        }
    }

    public void setCropRect(Rect rect) {
        this.f115875b.setInitialCropWindowRect(rect);
    }

    public void setCropShape(CropShape cropShape) {
        this.f115875b.setCropShape(cropShape);
    }

    public void setFixedAspectRatio(boolean z11) {
        this.f115875b.setFixedAspectRatio(z11);
    }

    public void setFlippedHorizontally(boolean z11) {
        if (this.f115885l != z11) {
            this.f115885l = z11;
            m123436d(getWidth(), getHeight(), true, false);
        }
    }

    public void setFlippedVertically(boolean z11) {
        if (this.f115886m != z11) {
            this.f115886m = z11;
            m123436d(getWidth(), getHeight(), true, false);
        }
    }

    public void setGuidelines(Guidelines guidelines) {
        this.f115875b.setGuidelines(guidelines);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f115875b.setInitialCropWindowRect(null);
        m123428G(bitmap, 0, null, 1, 0);
    }

    public void setImageResource(int i11) {
        if (i11 != 0) {
            this.f115875b.setInitialCropWindowRect(null);
            m123428G(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), i11), i11, null, 1, 0);
        }
    }

    public void setImageUriAsync(Uri uri) {
        if (uri != null) {
            WeakReference<AsyncTaskC30451b> weakReference = this.f115872K;
            AsyncTaskC30451b asyncTaskC30451b = weakReference != null ? weakReference.get() : null;
            if (asyncTaskC30451b != null) {
                asyncTaskC30451b.cancel(true);
            }
            m123439g();
            this.f115868G = null;
            this.f115869H = 0;
            this.f115875b.setInitialCropWindowRect(null);
            WeakReference<AsyncTaskC30451b> weakReference2 = new WeakReference<>(new AsyncTaskC30451b(this, uri));
            this.f115872K = weakReference2;
            weakReference2.get().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            m123433L();
        }
    }

    public void setMaxZoom(int i11) {
        if (this.f115895v == i11 || i11 <= 0) {
            return;
        }
        this.f115895v = i11;
        m123446o(false, false);
        this.f115875b.invalidate();
    }

    public void setMultiTouchEnabled(boolean z11) {
        if (this.f115875b.m123485x(z11)) {
            m123446o(false, false);
            this.f115875b.invalidate();
        }
    }

    public void setOnCropImageCompleteListener(InterfaceC30440c interfaceC30440c) {
        this.f115862A = interfaceC30440c;
    }

    public void setOnCropWindowChangedListener(InterfaceC30443f interfaceC30443f) {
        this.f115898y = interfaceC30443f;
    }

    public void setOnSetCropOverlayMovedListener(InterfaceC30441d interfaceC30441d) {
        this.f115897x = interfaceC30441d;
    }

    public void setOnSetCropOverlayReleasedListener(InterfaceC30442e interfaceC30442e) {
        this.f115896w = interfaceC30442e;
    }

    public void setOnSetImageUriCompleteListener(InterfaceC30444g interfaceC30444g) {
        this.f115899z = interfaceC30444g;
    }

    public void setRotatedDegrees(int i11) {
        int i12 = this.f115884k;
        if (i12 != i11) {
            m123422A(i11 - i12);
        }
    }

    public void setSaveBitmapToInstanceState(boolean z11) {
        this.f115891r = z11;
    }

    public void setScaleType(ScaleType scaleType) {
        if (scaleType != this.f115890q) {
            this.f115890q = scaleType;
            this.f115865D = 1.0f;
            this.f115867F = 0.0f;
            this.f115866E = 0.0f;
            this.f115875b.m123479r();
            requestLayout();
        }
    }

    public void setShowCropOverlay(boolean z11) {
        if (this.f115892s != z11) {
            this.f115892s = z11;
            m123429H();
        }
    }

    public void setShowProgressBar(boolean z11) {
        if (this.f115893t != z11) {
            this.f115893t = z11;
            m123433L();
        }
    }

    /* renamed from: t */
    public boolean m123451t() {
        return this.f115891r;
    }

    /* renamed from: u */
    public boolean m123452u() {
        return this.f115892s;
    }

    /* renamed from: v */
    public boolean m123453v() {
        return this.f115893t;
    }

    /* renamed from: w */
    public final void m123454w() {
        float[] fArr = this.f115879f;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = this.f115882i.getWidth();
        float[] fArr2 = this.f115879f;
        fArr2[3] = 0.0f;
        fArr2[4] = this.f115882i.getWidth();
        this.f115879f[5] = this.f115882i.getHeight();
        float[] fArr3 = this.f115879f;
        fArr3[6] = 0.0f;
        fArr3[7] = this.f115882i.getHeight();
        this.f115876c.mapPoints(this.f115879f);
        float[] fArr4 = this.f115880g;
        fArr4[0] = 0.0f;
        fArr4[1] = 0.0f;
        fArr4[2] = 100.0f;
        fArr4[3] = 0.0f;
        fArr4[4] = 100.0f;
        fArr4[5] = 100.0f;
        fArr4[6] = 0.0f;
        fArr4[7] = 100.0f;
        this.f115876c.mapPoints(fArr4);
    }

    /* renamed from: z */
    public void m123457z() {
        this.f115865D = 1.0f;
        this.f115866E = 0.0f;
        this.f115867F = 0.0f;
        this.f115884k = this.f115883j;
        this.f115885l = false;
        this.f115886m = false;
        m123436d(getWidth(), getHeight(), false, false);
        this.f115875b.m123480s();
    }

    /* renamed from: f */
    public void m123438f() {
        m123439g();
        this.f115875b.setInitialCropWindowRect(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m123446o(boolean z11, boolean z12) {
        float fMax;
        int width = getWidth();
        int height = getHeight();
        if (this.f115882i != null && width > 0 && height > 0) {
            RectF cropWindowRect = this.f115875b.getCropWindowRect();
            if (z11) {
                if (cropWindowRect.left < 0.0f || cropWindowRect.top < 0.0f || cropWindowRect.right > width || cropWindowRect.bottom > height) {
                    m123436d(width, height, false, false);
                }
            } else {
                float f11 = 1.0f;
                if (this.f115894u || this.f115865D > 1.0f) {
                    if (this.f115865D < this.f115895v) {
                        float f12 = width;
                        if (cropWindowRect.width() < f12 * 0.5f) {
                            float f13 = height;
                            if (cropWindowRect.height() < 0.5f * f13) {
                                fMax = Math.min(this.f115895v, Math.min(f12 / ((cropWindowRect.width() / this.f115865D) / 0.64f), f13 / ((cropWindowRect.height() / this.f115865D) / 0.64f)));
                            } else {
                                fMax = 0.0f;
                            }
                            if (this.f115865D > 1.0f) {
                                float f14 = width;
                                if (cropWindowRect.width() > f14 * 0.65f || cropWindowRect.height() > height * 0.65f) {
                                    fMax = Math.max(1.0f, Math.min(f14 / ((cropWindowRect.width() / this.f115865D) / 0.51f), height / ((cropWindowRect.height() / this.f115865D) / 0.51f)));
                                }
                            }
                            if (this.f115894u) {
                                f11 = fMax;
                            }
                            if (f11 > 0.0f && f11 != this.f115865D) {
                                if (z12) {
                                    if (this.f115881h == null) {
                                        this.f115881h = new AnimationAnimationListenerC39974c(this.f115874a, this.f115875b);
                                    }
                                    this.f115881h.m162571b(this.f115879f, this.f115876c);
                                }
                                this.f115865D = f11;
                                m123436d(width, height, true, z12);
                            }
                        }
                    }
                }
            }
            InterfaceC30443f interfaceC30443f = this.f115898y;
            if (interfaceC30443f != null && !z11) {
                interfaceC30443f.m123461a();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f115887n > 0 && this.f115888o > 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.width = this.f115887n;
            layoutParams.height = this.f115888o;
            setLayoutParams(layoutParams);
            if (this.f115882i != null) {
                float f11 = i13 - i11;
                float f12 = i14 - i12;
                m123436d(f11, f12, true, false);
                if (this.f115868G != null) {
                    int i15 = this.f115869H;
                    if (i15 != this.f115883j) {
                        this.f115884k = i15;
                        m123436d(f11, f12, true, false);
                    }
                    this.f115876c.mapRect(this.f115868G);
                    this.f115875b.setCropWindowRect(this.f115868G);
                    m123446o(false, false);
                    this.f115875b.m123472i();
                    this.f115868G = null;
                    return;
                }
                if (this.f115870I) {
                    this.f115870I = false;
                    m123446o(false, false);
                    return;
                }
                return;
            }
            m123435N(true);
            return;
        }
        m123435N(true);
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
        Bitmap bitmap = this.f115882i;
        if (bitmap != null) {
            if (size2 == 0) {
                size2 = bitmap.getHeight();
            }
            if (size < this.f115882i.getWidth()) {
                width = size / this.f115882i.getWidth();
            } else {
                width = Double.POSITIVE_INFINITY;
            }
            if (size2 < this.f115882i.getHeight()) {
                height = size2 / this.f115882i.getHeight();
            } else {
                height = Double.POSITIVE_INFINITY;
            }
            if (width == Double.POSITIVE_INFINITY && height == Double.POSITIVE_INFINITY) {
                width2 = this.f115882i.getWidth();
                height2 = this.f115882i.getHeight();
            } else if (width <= height) {
                height2 = (int) (this.f115882i.getHeight() * width);
                width2 = size;
            } else {
                width2 = (int) (this.f115882i.getWidth() * height);
                height2 = size2;
            }
            int iM123421n = m123421n(mode, size, width2);
            int iM123421n2 = m123421n(mode2, size2, height2);
            this.f115887n = iM123421n;
            this.f115888o = iM123421n2;
            setMeasuredDimension(iM123421n, iM123421n2);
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
        this.f115870I = z11;
    }
}

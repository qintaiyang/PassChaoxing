package pl.droidsonroids.gif;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Surface;
import android.view.TextureView;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.lang.ref.WeakReference;
import pl.droidsonroids.gif.AbstractC39100l;
import pl.droidsonroids.gif.C39099k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class GifTextureView extends TextureView {

    /* renamed from: g */
    public static final ImageView.ScaleType[] f142149g = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: a */
    public ImageView.ScaleType f142150a;

    /* renamed from: b */
    public final Matrix f142151b;

    /* renamed from: c */
    public AbstractC39100l f142152c;

    /* renamed from: d */
    public TextureViewSurfaceTextureListenerC39086c f142153d;

    /* renamed from: e */
    public float f142154e;

    /* renamed from: f */
    public C39099k.b f142155f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.GifTextureView$b */
    public interface InterfaceC39085b {
        /* renamed from: a */
        void m159115a(Canvas canvas);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.GifTextureView$c */
    public static class TextureViewSurfaceTextureListenerC39086c extends Thread implements TextureView.SurfaceTextureListener {
        final C39091c isSurfaceValid;
        private GifInfoHandle mGifInfoHandle;
        private final WeakReference<GifTextureView> mGifTextureViewReference;
        private IOException mIOException;
        long[] mSavedState;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: pl.droidsonroids.gif.GifTextureView$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ GifTextureView val$gifTextureView;

            public a(GifTextureView gifTextureView) {
                this.val$gifTextureView = gifTextureView;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$gifTextureView.m159114j(TextureViewSurfaceTextureListenerC39086c.this.mGifInfoHandle);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public TextureViewSurfaceTextureListenerC39086c(GifTextureView gifTextureView) {
            super("GifRenderThread");
            this.isSurfaceValid = new C39091c();
            this.mGifInfoHandle = new GifInfoHandle();
            this.mGifTextureViewReference = new WeakReference<>(gifTextureView);
        }

        public void dispose(@NonNull GifTextureView gifTextureView, @Nullable InterfaceC39085b interfaceC39085b) {
            this.isSurfaceValid.m159120b();
            gifTextureView.setSuperSurfaceTextureListener(interfaceC39085b != null ? new TextureViewSurfaceTextureListenerC39104p(interfaceC39085b) : null);
            this.mGifInfoHandle.m159100z();
            interrupt();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
            GifTextureView gifTextureView = this.mGifTextureViewReference.get();
            if (gifTextureView != null) {
                gifTextureView.m159114j(this.mGifInfoHandle);
            }
            this.isSurfaceValid.m159121c();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            this.isSurfaceValid.m159120b();
            this.mGifInfoHandle.m159100z();
            interrupt();
            return true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                GifTextureView gifTextureView = this.mGifTextureViewReference.get();
                if (gifTextureView == null) {
                    return;
                }
                GifInfoHandle gifInfoHandleMo159226c = gifTextureView.f142152c.mo159226c();
                this.mGifInfoHandle = gifInfoHandleMo159226c;
                gifInfoHandleMo159226c.m159073K((char) 1, gifTextureView.isOpaque());
                if (gifTextureView.f142155f.f142195b >= 0) {
                    this.mGifInfoHandle.m159072J(gifTextureView.f142155f.f142195b);
                }
                GifTextureView gifTextureView2 = this.mGifTextureViewReference.get();
                if (gifTextureView2 == null) {
                    this.mGifInfoHandle.m159063A();
                    return;
                }
                gifTextureView2.setSuperSurfaceTextureListener(this);
                boolean zIsAvailable = gifTextureView2.isAvailable();
                this.isSurfaceValid.m159122d(zIsAvailable);
                if (zIsAvailable) {
                    gifTextureView2.post(new a(gifTextureView2));
                }
                this.mGifInfoHandle.m159074L(gifTextureView2.f142154e);
                while (!isInterrupted()) {
                    try {
                        this.isSurfaceValid.m159119a();
                        GifTextureView gifTextureView3 = this.mGifTextureViewReference.get();
                        if (gifTextureView3 == null) {
                            break;
                        }
                        SurfaceTexture surfaceTexture = gifTextureView3.getSurfaceTexture();
                        if (surfaceTexture != null) {
                            Surface surface = new Surface(surfaceTexture);
                            try {
                                this.mGifInfoHandle.m159078a(surface, this.mSavedState);
                            } finally {
                                surface.release();
                            }
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                this.mGifInfoHandle.m159063A();
                this.mGifInfoHandle = new GifInfoHandle();
            } catch (IOException e11) {
                this.mIOException = e11;
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
        }
    }

    public GifTextureView(Context context) {
        super(context);
        this.f142150a = ImageView.ScaleType.FIT_CENTER;
        this.f142151b = new Matrix();
        this.f142154e = 1.0f;
        m159112h(null, 0, 0);
    }

    @Override // android.view.TextureView
    public TextureView.SurfaceTextureListener getSurfaceTextureListener() {
        return null;
    }

    /* renamed from: h */
    public final void m159112h(AttributeSet attributeSet, int i11, int i12) {
        if (attributeSet != null) {
            int attributeIntValue = attributeSet.getAttributeIntValue(C39099k.f142190a, "scaleType", -1);
            if (attributeIntValue >= 0) {
                ImageView.ScaleType[] scaleTypeArr = f142149g;
                if (attributeIntValue < scaleTypeArr.length) {
                    this.f142150a = scaleTypeArr[attributeIntValue];
                }
            }
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C39088R.styleable.GifTextureView, i11, i12);
            this.f142152c = m159110g(typedArrayObtainStyledAttributes);
            super.setOpaque(typedArrayObtainStyledAttributes.getBoolean(C39088R.styleable.GifTextureView_isOpaque, false));
            typedArrayObtainStyledAttributes.recycle();
            this.f142155f = new C39099k.b(this, attributeSet, i11, i12);
        } else {
            super.setOpaque(false);
            this.f142155f = new C39099k.b();
        }
        if (isInEditMode()) {
            return;
        }
        TextureViewSurfaceTextureListenerC39086c textureViewSurfaceTextureListenerC39086c = new TextureViewSurfaceTextureListenerC39086c(this);
        this.f142153d = textureViewSurfaceTextureListenerC39086c;
        if (this.f142152c != null) {
            textureViewSurfaceTextureListenerC39086c.start();
        }
    }

    /* renamed from: i */
    public synchronized void m159113i(@Nullable AbstractC39100l abstractC39100l, @Nullable InterfaceC39085b interfaceC39085b) {
        this.f142153d.dispose(this, interfaceC39085b);
        try {
            this.f142153d.join();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        this.f142152c = abstractC39100l;
        TextureViewSurfaceTextureListenerC39086c textureViewSurfaceTextureListenerC39086c = new TextureViewSurfaceTextureListenerC39086c(this);
        this.f142153d = textureViewSurfaceTextureListenerC39086c;
        if (abstractC39100l != null) {
            textureViewSurfaceTextureListenerC39086c.start();
        } else {
            m159111f();
        }
    }

    public synchronized void setInputSource(@Nullable AbstractC39100l abstractC39100l) {
        m159113i(abstractC39100l, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.gif.GifTextureView$a */
    public static /* synthetic */ class C39084a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f142156a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f142156a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f142156a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f142156a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f142156a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f142156a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f142156a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f142156a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f142156a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: g */
    public static AbstractC39100l m159110g(TypedArray typedArray) throws Resources.NotFoundException {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(C39088R.styleable.GifTextureView_gifSource, typedValue)) {
            return null;
        }
        if (typedValue.resourceId != 0) {
            String resourceTypeName = typedArray.getResources().getResourceTypeName(typedValue.resourceId);
            if (C39099k.f142191b.contains(resourceTypeName)) {
                return new AbstractC39100l.i(typedArray.getResources(), typedValue.resourceId);
            }
            if (!TypedValues.Custom.S_STRING.equals(resourceTypeName)) {
                throw new IllegalArgumentException("Expected string, drawable, mipmap or raw resource type. '" + resourceTypeName + "' is not supported");
            }
        }
        return new AbstractC39100l.c(typedArray.getResources().getAssets(), typedValue.string.toString());
    }

    @Nullable
    public IOException getIOException() {
        return this.f142153d.mIOException != null ? this.f142153d.mIOException : GifIOException.fromCode(this.f142153d.mGifInfoHandle.m159089l());
    }

    public ImageView.ScaleType getScaleType() {
        return this.f142150a;
    }

    @Override // android.view.TextureView
    public Matrix getTransform(Matrix matrix) {
        if (matrix == null) {
            matrix = new Matrix();
        }
        matrix.set(this.f142151b);
        return matrix;
    }

    /* renamed from: j */
    public final void m159114j(GifInfoHandle gifInfoHandle) {
        Matrix matrix = new Matrix();
        float width = getWidth();
        float height = getHeight();
        float fM159093q = gifInfoHandle.m159093q() / width;
        float fM159086i = gifInfoHandle.m159086i() / height;
        RectF rectF = new RectF(0.0f, 0.0f, gifInfoHandle.m159093q(), gifInfoHandle.m159086i());
        RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
        switch (C39084a.f142156a[this.f142150a.ordinal()]) {
            case 1:
                matrix.setScale(fM159093q, fM159086i, width / 2.0f, height / 2.0f);
                break;
            case 2:
                float fMin = 1.0f / Math.min(fM159093q, fM159086i);
                matrix.setScale(fM159093q * fMin, fMin * fM159086i, width / 2.0f, height / 2.0f);
                break;
            case 3:
                float fMin2 = (((float) gifInfoHandle.m159093q()) > width || ((float) gifInfoHandle.m159086i()) > height) ? Math.min(1.0f / fM159093q, 1.0f / fM159086i) : 1.0f;
                matrix.setScale(fM159093q * fMin2, fMin2 * fM159086i, width / 2.0f, height / 2.0f);
                break;
            case 4:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                matrix.preScale(fM159093q, fM159086i);
                break;
            case 5:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                matrix.preScale(fM159093q, fM159086i);
                break;
            case 6:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                matrix.preScale(fM159093q, fM159086i);
                break;
            case 7:
                return;
            case 8:
                matrix.set(this.f142151b);
                matrix.preScale(fM159093q, fM159086i);
                break;
        }
        super.setTransform(matrix);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f142153d.dispose(this, null);
        super.onDetachedFromWindow();
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GifViewSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GifViewSavedState gifViewSavedState = (GifViewSavedState) parcelable;
        super.onRestoreInstanceState(gifViewSavedState.getSuperState());
        this.f142153d.mSavedState = gifViewSavedState.mStates[0];
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        TextureViewSurfaceTextureListenerC39086c textureViewSurfaceTextureListenerC39086c = this.f142153d;
        textureViewSurfaceTextureListenerC39086c.mSavedState = textureViewSurfaceTextureListenerC39086c.mGifInfoHandle.m159091o();
        return new GifViewSavedState(super.onSaveInstanceState(), this.f142155f.f142194a ? this.f142153d.mSavedState : null);
    }

    public void setFreezesAnimation(boolean z11) {
        this.f142155f.f142194a = z11;
    }

    public void setScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f142150a = scaleType;
        m159114j(this.f142153d.mGifInfoHandle);
    }

    public void setSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f11) {
        this.f142154e = f11;
        this.f142153d.mGifInfoHandle.m159074L(f11);
    }

    @Override // android.view.TextureView
    public void setSurfaceTexture(SurfaceTexture surfaceTexture) {
        throw new UnsupportedOperationException("Changing SurfaceTexture is not supported");
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        throw new UnsupportedOperationException("Changing SurfaceTextureListener is not supported");
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix matrix) {
        this.f142151b.set(matrix);
        m159114j(this.f142153d.mGifInfoHandle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSuperSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        super.setSurfaceTextureListener(surfaceTextureListener);
    }

    /* renamed from: f */
    public final void m159111f() {
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (surfaceTexture != null) {
            Surface surface = new Surface(surfaceTexture);
            try {
                surface.unlockCanvasAndPost(surface.lockCanvas(null));
            } finally {
                surface.release();
            }
        }
    }

    public void setImageMatrix(Matrix matrix) {
        setTransform(matrix);
    }

    @Override // android.view.TextureView
    public void setOpaque(boolean z11) {
        if (z11 != isOpaque()) {
            super.setOpaque(z11);
            setInputSource(this.f142152c);
        }
    }

    public GifTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f142150a = ImageView.ScaleType.FIT_CENTER;
        this.f142151b = new Matrix();
        this.f142154e = 1.0f;
        m159112h(attributeSet, 0, 0);
    }

    public GifTextureView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f142150a = ImageView.ScaleType.FIT_CENTER;
        this.f142151b = new Matrix();
        this.f142154e = 1.0f;
        m159112h(attributeSet, i11, 0);
    }

    @RequiresApi(21)
    public GifTextureView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f142150a = ImageView.ScaleType.FIT_CENTER;
        this.f142151b = new Matrix();
        this.f142154e = 1.0f;
        m159112h(attributeSet, i11, i12);
    }
}

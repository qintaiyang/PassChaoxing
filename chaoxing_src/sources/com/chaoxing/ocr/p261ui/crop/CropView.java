package com.chaoxing.ocr.p261ui.crop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.WindowManager;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import p582fq.C33130b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CropView extends View {

    /* renamed from: a */
    public float f86899a;

    /* renamed from: b */
    public float f86900b;

    /* renamed from: c */
    public float[] f86901c;

    /* renamed from: d */
    public Matrix f86902d;

    /* renamed from: e */
    public Bitmap f86903e;

    /* renamed from: f */
    public GestureDetector f86904f;

    /* renamed from: g */
    public ScaleGestureDetector f86905g;

    /* renamed from: h */
    public ScaleGestureDetector.OnScaleGestureListener f86906h;

    /* renamed from: i */
    public int f86907i;

    /* renamed from: j */
    public Rect f86908j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.crop.CropView$a */
    public class ScaleGestureDetectorOnScaleGestureListenerC23473a implements ScaleGestureDetector.OnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        public ScaleGestureDetectorOnScaleGestureListenerC23473a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            CropView.this.m94238h(scaleGestureDetector);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            CropView.this.f86902d.postScale(scaleFactor, scaleFactor);
            CropView.this.invalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.crop.CropView$b */
    public class GestureDetectorOnGestureListenerC23474b implements GestureDetector.OnGestureListener {
        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }

        public GestureDetectorOnGestureListenerC23474b() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            CropView.this.m94239i(f11, f12);
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }
    }

    public CropView(Context context) {
        super(context);
        this.f86899a = 0.2f;
        this.f86900b = 4.0f;
        this.f86901c = new float[9];
        this.f86902d = new Matrix();
        this.f86906h = new ScaleGestureDetectorOnScaleGestureListenerC23473a();
        this.f86907i = 0;
        m94236f();
    }

    private Rect getRestrictedBound() {
        return this.f86908j;
    }

    private float getScale() {
        this.f86902d.getValues(this.f86901c);
        float f11 = this.f86901c[0];
        if (Math.abs(f11) <= 0.1d) {
            f11 = this.f86901c[1];
        }
        return Math.abs(f11);
    }

    private void setBitmap(Bitmap bitmap) {
        this.f86903e = bitmap;
        this.f86902d.reset();
        m94234d(getWidth(), getHeight());
        this.f86907i = 0;
        invalidate();
    }

    /* renamed from: d */
    public final void m94234d(int i11, int i12) {
        Bitmap bitmap;
        if (i11 <= 0 || i12 <= 0 || (bitmap = this.f86903e) == null) {
            return;
        }
        float fMin = Math.min((i12 * 1.0f) / bitmap.getHeight(), (i11 * 1.0f) / this.f86903e.getWidth());
        float width = (i11 - this.f86903e.getWidth()) / 2;
        float height = (i12 - this.f86903e.getHeight()) / 2;
        this.f86902d.setTranslate(0.0f, 0.0f);
        this.f86902d.setScale(fMin, fMin, this.f86903e.getWidth() / 2, this.f86903e.getHeight() / 2);
        this.f86902d.postTranslate(width, height);
        invalidate();
    }

    /* renamed from: f */
    public final void m94236f() {
        this.f86905g = new ScaleGestureDetector(getContext(), this.f86906h);
        this.f86904f = new GestureDetector(getContext(), new GestureDetectorOnGestureListenerC23474b());
    }

    /* renamed from: g */
    public void m94237g(int i11) {
        if (this.f86903e == null) {
            return;
        }
        Matrix matrix = new Matrix();
        int width = this.f86903e.getWidth() / 2;
        int height = this.f86903e.getHeight() / 2;
        matrix.postTranslate(-width, -height);
        matrix.postRotate(i11);
        matrix.postTranslate(height, width);
        Bitmap bitmap = this.f86903e;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getHeight(), bitmap.getWidth(), Bitmap.Config.RGB_565);
        new Canvas(bitmapCreateBitmap).drawBitmap(this.f86903e, matrix, null);
        this.f86903e.recycle();
        this.f86903e = bitmapCreateBitmap;
        m94234d(getWidth(), getHeight());
        invalidate();
    }

    /* renamed from: i */
    public final void m94239i(float f11, float f12) {
        this.f86902d.getValues(this.f86901c);
        float[] fArr = this.f86901c;
        float f13 = fArr[2];
        float f14 = fArr[5];
        Rect restrictedBound = getRestrictedBound();
        if (restrictedBound != null) {
            float scale = getScale();
            float width = ((int) (this.f86903e.getWidth() / scale)) + f13;
            float height = ((int) (this.f86903e.getHeight() / scale)) + f14;
            float f15 = f13 - f11;
            int i11 = restrictedBound.left;
            if (f15 > i11) {
                f11 = f13 - i11;
            }
            float f16 = f14 - f12;
            int i12 = restrictedBound.top;
            if (f16 > i12) {
                f12 = f14 - i12;
            }
            if (f11 > 0.0f) {
                float f17 = width - f11;
                int i13 = restrictedBound.right;
                if (f17 < i13) {
                    f11 = width - i13;
                }
            }
            if (f12 > 0.0f) {
                float f18 = height - f12;
                int i14 = restrictedBound.bottom;
                if (f18 < i14) {
                    f12 = height - i14;
                }
            }
        }
        this.f86902d.postTranslate(-f11, -f12);
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f86904f.onTouchEvent(motionEvent) || this.f86905g.onTouchEvent(motionEvent) || super.onTouchEvent(motionEvent);
    }

    public void setFilePath(String str) {
        Bitmap bitmap = this.f86903e;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f86903e.recycle();
        }
        if (str == null) {
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(str, options);
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            Matrix matrix = new Matrix();
            int iM134517b = C33130b.m134517b(attributeInt);
            if (attributeInt != 0.0f) {
                matrix.preRotate(iM134517b);
            }
            int iMin = Math.min(Math.min(options.outWidth, options.outHeight), 2560);
            WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            int iMin2 = Math.min(iMin, (point.x * 2) / 3);
            int iM134516a = C33130b.m134516a(options, iMin2, iMin2);
            options.inSampleSize = iM134516a;
            options.inScaled = true;
            options.inDensity = options.outWidth;
            options.inTargetDensity = iMin2 * iM134516a;
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inJustDecodeBounds = false;
            this.f86903e = NBSBitmapFactoryInstrumentation.decodeFile(str, options);
        } catch (IOException e11) {
            e11.printStackTrace();
            this.f86903e = bitmapDecodeFile;
        } catch (NullPointerException e12) {
            e12.printStackTrace();
        }
        setBitmap(this.f86903e);
    }

    public void setMaximumScale(float f11) {
        this.f86900b = f11;
    }

    public void setMinimumScale(float f11) {
        this.f86899a = f11;
    }

    public void setRestrictBound(Rect rect) {
        this.f86908j = rect;
    }

    /* renamed from: e */
    public Bitmap m94235e(Rect rect) {
        float scale = getScale();
        float[] fArr = {0.0f, 0.0f};
        Matrix matrix = new Matrix();
        this.f86902d.invert(matrix);
        matrix.mapPoints(fArr, new float[]{rect.left, rect.top});
        Matrix matrix2 = new Matrix();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (rect.width() / scale), (int) (rect.height() / scale), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Bitmap bitmap = this.f86903e;
        matrix2.postTranslate(-fArr[0], -fArr[1]);
        canvas.drawBitmap(bitmap, matrix2, null);
        return bitmapCreateBitmap;
    }

    /* renamed from: h */
    public final void m94238h(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        float scale = getScale();
        float f11 = scale * scaleFactor;
        float f12 = this.f86899a;
        if (f11 < f12) {
            scaleFactor = f12 / scale;
        }
        float f13 = scale * scaleFactor;
        float f14 = this.f86900b;
        if (f13 > f14) {
            scaleFactor = f14 / scale;
        }
        this.f86902d.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.f86903e;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, this.f86902d, null);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        m94234d(i11, i12);
        invalidate();
    }

    public CropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86899a = 0.2f;
        this.f86900b = 4.0f;
        this.f86901c = new float[9];
        this.f86902d = new Matrix();
        this.f86906h = new ScaleGestureDetectorOnScaleGestureListenerC23473a();
        this.f86907i = 0;
        m94236f();
    }

    public CropView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f86899a = 0.2f;
        this.f86900b = 4.0f;
        this.f86901c = new float[9];
        this.f86902d = new Matrix();
        this.f86906h = new ScaleGestureDetectorOnScaleGestureListenerC23473a();
        this.f86907i = 0;
        m94236f();
    }
}

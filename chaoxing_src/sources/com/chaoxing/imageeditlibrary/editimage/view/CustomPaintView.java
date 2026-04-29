package com.chaoxing.imageeditlibrary.editimage.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.core.internal.view.SupportMenu;
import be.C2947a;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import mc.InterfaceC37727b;
import mc.InterfaceC37729d;
import p809oc.C38132f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CustomPaintView extends View implements InterfaceC37727b {

    /* renamed from: o */
    public static final int f24214o = 18;

    /* renamed from: a */
    public Paint f24215a;

    /* renamed from: b */
    public Bitmap f24216b;

    /* renamed from: c */
    public Canvas f24217c;

    /* renamed from: d */
    public Matrix f24218d;

    /* renamed from: e */
    public float f24219e;

    /* renamed from: f */
    public float f24220f;

    /* renamed from: g */
    public boolean f24221g;

    /* renamed from: h */
    public Path f24222h;

    /* renamed from: i */
    public InterfaceC37729d f24223i;

    /* renamed from: j */
    public float[] f24224j;

    /* renamed from: k */
    public CopyOnWriteArrayList<C38132f> f24225k;

    /* renamed from: l */
    public RectF f24226l;

    /* renamed from: m */
    public float f24227m;

    /* renamed from: n */
    public float f24228n;

    public CustomPaintView(Context context) {
        super(context);
        this.f24217c = null;
        this.f24221g = false;
        this.f24224j = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24225k = new CopyOnWriteArrayList<>();
        this.f24227m = 0.0f;
        this.f24228n = 0.0f;
        m28300f();
    }

    @Override // mc.InterfaceC37727b
    public Boolean getIsOperation() {
        return null;
    }

    /* renamed from: a */
    public final boolean m28295a(float f11, float f12) {
        RectF rectF = this.f24226l;
        if (rectF == null) {
            return true;
        }
        return rectF.contains(f11, f12);
    }

    /* renamed from: b */
    public final Paint m28296b() {
        Paint paint = new Paint();
        paint.setColor(this.f24215a.getColor());
        paint.setAntiAlias(this.f24215a.isAntiAlias());
        paint.setStrokeJoin(this.f24215a.getStrokeJoin());
        paint.setStrokeCap(this.f24215a.getStrokeCap());
        paint.setStyle(this.f24215a.getStyle());
        paint.setStrokeWidth(this.f24215a.getStrokeWidth());
        paint.setMaskFilter(this.f24215a.getMaskFilter());
        return paint;
    }

    /* renamed from: e */
    public boolean m28299e() {
        return this.f24225k.size() > 0;
    }

    /* renamed from: f */
    public final void m28300f() {
        Paint paint = new Paint();
        this.f24215a = paint;
        paint.setColor(SupportMenu.CATEGORY_MASK);
        this.f24215a.setAntiAlias(true);
        this.f24215a.setStrokeJoin(Paint.Join.ROUND);
        this.f24215a.setStrokeCap(Paint.Cap.ROUND);
        this.f24215a.setStyle(Paint.Style.STROKE);
        this.f24215a.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
    }

    public Bitmap getPaintBit() {
        return this.f24216b;
    }

    /* renamed from: h */
    public final void m28302h() {
        Bitmap bitmap = this.f24216b;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f24216b.recycle();
        }
        invalidate();
        m28298d();
    }

    /* renamed from: i */
    public void m28303i(Matrix matrix, RectF rectF) {
        this.f24218d = matrix;
        this.f24226l = rectF;
        matrix.getValues(this.f24224j);
        postInvalidate();
    }

    /* renamed from: j */
    public void m28304j() {
        if (this.f24225k.size() <= 0) {
            C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.FALSE);
            return;
        }
        C38132f c38132fRemove = this.f24225k.remove(r0.size() - 1);
        if (this.f24225k.isEmpty()) {
            C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.FALSE);
        }
        Log.i("wangyanjing", "撤销了一个mPath" + c38132fRemove.hashCode() + "====" + this.f24225k.size());
        m28302h();
        m28297c(this.f24217c, this.f24225k);
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z11 = this.f24221g;
        if (!z11) {
            return z11;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        float fAbs = Math.abs(this.f24224j[2]) + x11;
        float[] fArr = this.f24224j;
        float f11 = fAbs / fArr[0];
        float fAbs2 = (Math.abs(fArr[5]) + y11) / this.f24224j[4];
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!m28295a(f11, fAbs2)) {
                return false;
            }
            InterfaceC37729d interfaceC37729d = this.f24223i;
            if (interfaceC37729d != null) {
                interfaceC37729d.mo28140a();
            }
            this.f24227m = motionEvent.getX();
            this.f24228n = motionEvent.getY();
            Path path = new Path();
            this.f24222h = path;
            path.moveTo(f11, fAbs2);
            this.f24219e = x11;
            this.f24220f = y11;
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                if (!m28295a(f11, fAbs2)) {
                    InterfaceC37729d interfaceC37729d2 = this.f24223i;
                    if (interfaceC37729d2 != null) {
                        interfaceC37729d2.mo28141b();
                    }
                    return false;
                }
                if (Math.abs(motionEvent.getX() - this.f24227m) > 18.0f || Math.abs(motionEvent.getY() - this.f24228n) > 18.0f) {
                    InterfaceC37729d interfaceC37729d3 = this.f24223i;
                    if (interfaceC37729d3 != null) {
                        interfaceC37729d3.mo28142c();
                    }
                    Path path2 = this.f24222h;
                    if (path2 == null) {
                        Path path3 = new Path();
                        this.f24222h = path3;
                        path3.moveTo(f11, fAbs2);
                        this.f24219e = x11;
                        this.f24220f = y11;
                    } else {
                        path2.lineTo(f11, fAbs2);
                        this.f24217c.drawPath(this.f24222h, this.f24215a);
                    }
                }
                this.f24219e = x11;
                this.f24220f = y11;
                postInvalidate();
                return true;
            }
            if (action != 3) {
                return zOnTouchEvent;
            }
        }
        InterfaceC37729d interfaceC37729d4 = this.f24223i;
        if (interfaceC37729d4 != null) {
            interfaceC37729d4.mo28141b();
        }
        C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.TRUE);
        this.f24225k.add(new C38132f(this.f24222h, m28296b()));
        Log.i("wangyanjing", "数组里面加入了一个mPath" + this.f24222h.hashCode() + "====" + this.f24225k.size());
        this.f24217c.drawPath(this.f24222h, this.f24215a);
        postInvalidate();
        return false;
    }

    public void setColor(int i11) {
        this.f24215a.setColor(i11);
    }

    @Override // mc.InterfaceC37727b
    public void setIsOperation(boolean z11) {
        this.f24221g = z11;
    }

    public void setOnViewTouthListener(InterfaceC37729d interfaceC37729d) {
        this.f24223i = interfaceC37729d;
    }

    public void setWidth(float f11) {
        this.f24215a.setStrokeWidth(f11);
    }

    /* renamed from: c */
    public final void m28297c(Canvas canvas, CopyOnWriteArrayList<C38132f> copyOnWriteArrayList) {
        Iterator<C38132f> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C38132f next = it.next();
            canvas.drawPath(next.m156998b(), next.m156997a());
        }
    }

    /* renamed from: d */
    public final void m28298d() {
        this.f24216b = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        this.f24217c = new Canvas(this.f24216b);
    }

    /* renamed from: g */
    public void m28301g() {
        m28302h();
        this.f24225k.clear();
        C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.FALSE);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.f24216b;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f24216b.recycle();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f24216b != null) {
            setLayerType(2, null);
            canvas.concat(this.f24218d);
            setLayerType(0, null);
            canvas.drawBitmap(this.f24216b, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.f24216b == null) {
            m28298d();
        }
    }

    public CustomPaintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24217c = null;
        this.f24221g = false;
        this.f24224j = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24225k = new CopyOnWriteArrayList<>();
        this.f24227m = 0.0f;
        this.f24228n = 0.0f;
        m28300f();
    }

    public CustomPaintView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24217c = null;
        this.f24221g = false;
        this.f24224j = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24225k = new CopyOnWriteArrayList<>();
        this.f24227m = 0.0f;
        this.f24228n = 0.0f;
        m28300f();
    }

    @RequiresApi(api = 21)
    public CustomPaintView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f24217c = null;
        this.f24221g = false;
        this.f24224j = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24225k = new CopyOnWriteArrayList<>();
        this.f24227m = 0.0f;
        this.f24228n = 0.0f;
        m28300f();
    }
}

package com.chaoxing.imageeditlibrary.editimage.view.mosaic;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import be.C2947a;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.imageeditlibrary.editimage.view.mosaic.MosaicUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import mc.InterfaceC37727b;
import mc.InterfaceC37729d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MosaicView extends View implements InterfaceC37727b {

    /* renamed from: s */
    public static final String f24351s = "MosaicView";

    /* renamed from: t */
    public static final int f24352t = 0;

    /* renamed from: u */
    public static final int f24353u = 30;

    /* renamed from: v */
    public static final int f24354v = 10;

    /* renamed from: a */
    public int f24355a;

    /* renamed from: b */
    public int f24356b;

    /* renamed from: c */
    public Bitmap f24357c;

    /* renamed from: d */
    public int f24358d;

    /* renamed from: e */
    public Rect f24359e;

    /* renamed from: f */
    public int f24360f;

    /* renamed from: g */
    public List<C7574a> f24361g;

    /* renamed from: h */
    public Context f24362h;

    /* renamed from: i */
    public boolean f24363i;

    /* renamed from: j */
    public HashMap<MosaicUtil.Effect, Bitmap> f24364j;

    /* renamed from: k */
    public MosaicUtil.Effect f24365k;

    /* renamed from: l */
    public C7574a f24366l;

    /* renamed from: m */
    public Matrix f24367m;

    /* renamed from: n */
    public float[] f24368n;

    /* renamed from: o */
    public InterfaceC37729d f24369o;

    /* renamed from: p */
    public RectF f24370p;

    /* renamed from: q */
    public float f24371q;

    /* renamed from: r */
    public float f24372r;

    public MosaicView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public boolean m28398e() {
        this.f24355a = 0;
        this.f24356b = 0;
        Bitmap bitmap = this.f24357c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f24357c = null;
        }
        this.f24361g.clear();
        C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.FALSE);
        invalidate();
        return true;
    }

    @Override // mc.InterfaceC37727b
    public Boolean getIsOperation() {
        return null;
    }

    public MosaicView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m28395b(C7574a c7574a) {
        int i11 = this.f24355a;
        int i12 = this.f24356b;
        Bitmap.Config config = Bitmap.Config.ARGB_4444;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, config);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new CornerPathEffect(10.0f));
        paint.setStrokeWidth(this.f24358d);
        paint.setColor(-16776961);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Path path = c7574a.f24373a;
        paint.setStrokeWidth(c7574a.f24374b);
        canvas.drawPath(path, paint);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f24355a, this.f24356b, config);
        canvas.setBitmap(bitmapCreateBitmap2);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawBitmap(this.f24364j.get(c7574a.f24375c), 0.0f, 0.0f, (Paint) null);
        paint.reset();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        paint.setXfermode(null);
        canvas.save();
        canvas.setBitmap(this.f24357c);
        canvas.drawBitmap(bitmapCreateBitmap2, 0.0f, 0.0f, (Paint) null);
        bitmapCreateBitmap2.recycle();
        bitmapCreateBitmap.recycle();
    }

    /* renamed from: c */
    public boolean m28396c() {
        return this.f24361g.size() > 0;
    }

    /* renamed from: d */
    public final void m28397d() {
        this.f24361g = new ArrayList();
        this.f24360f = m28394a(0);
        this.f24358d = m28394a(30);
        this.f24359e = new Rect();
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InterfaceC37729d interfaceC37729d;
        boolean z11 = this.f24363i;
        if (!z11 || this.f24364j == null) {
            return z11;
        }
        super.dispatchTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        int x11 = (int) motionEvent.getX();
        int y11 = (int) motionEvent.getY();
        if (this.f24355a > 0 && this.f24356b > 0) {
            RectF rectF = this.f24370p;
            if (rectF != null && !rectF.contains(x11, y11)) {
                InterfaceC37729d interfaceC37729d2 = this.f24369o;
                if (interfaceC37729d2 != null) {
                    interfaceC37729d2.mo28141b();
                }
                return true;
            }
            Rect rect = this.f24359e;
            float f11 = (rect.right - rect.left) / this.f24355a;
            float fAbs = Math.abs(this.f24368n[2]) + x11;
            float[] fArr = this.f24368n;
            int i11 = (int) (fAbs / fArr[0]);
            int iAbs = (int) ((Math.abs(fArr[5]) + y11) / this.f24368n[4]);
            Rect rect2 = this.f24359e;
            int i12 = (int) ((i11 - rect2.left) / f11);
            int i13 = (int) ((iAbs - rect2.top) / f11);
            if (action == 0) {
                InterfaceC37729d interfaceC37729d3 = this.f24369o;
                if (interfaceC37729d3 != null) {
                    interfaceC37729d3.mo28140a();
                }
                this.f24371q = motionEvent.getX();
                this.f24372r = motionEvent.getY();
                C7574a c7574a = new C7574a();
                this.f24366l = c7574a;
                c7574a.f24373a = new Path();
                this.f24366l.f24373a.moveTo(i12, i13);
                C7574a c7574a2 = this.f24366l;
                c7574a2.f24375c = this.f24365k;
                c7574a2.f24374b = this.f24358d;
                this.f24361g.add(c7574a2);
            } else if (action == 1) {
                InterfaceC37729d interfaceC37729d4 = this.f24369o;
                if (interfaceC37729d4 != null) {
                    interfaceC37729d4.mo28141b();
                }
                C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.TRUE);
            } else if (action == 2) {
                if ((Math.abs(motionEvent.getX() - this.f24371q) > 10.0f || Math.abs(motionEvent.getY() - this.f24372r) > 10.0f) && (interfaceC37729d = this.f24369o) != null) {
                    interfaceC37729d.mo28142c();
                }
                C7574a c7574a3 = this.f24366l;
                if (c7574a3 == null) {
                    C7574a c7574a4 = new C7574a();
                    this.f24366l = c7574a4;
                    c7574a4.f24373a = new Path();
                    this.f24366l.f24373a.moveTo(i12, i13);
                    C7574a c7574a5 = this.f24366l;
                    c7574a5.f24375c = this.f24365k;
                    c7574a5.f24374b = this.f24358d;
                    this.f24361g.add(c7574a5);
                } else {
                    c7574a3.f24373a.lineTo(i12, i13);
                }
                m28401h();
                invalidate();
            }
        }
        return true;
    }

    /* renamed from: f */
    public void m28399f(Matrix matrix, RectF rectF) {
        this.f24370p = rectF;
        this.f24367m = matrix;
        matrix.getValues(this.f24368n);
        postInvalidate();
    }

    /* renamed from: g */
    public void m28400g() {
        if (this.f24361g.size() <= 0) {
            C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.FALSE);
            return;
        }
        C7574a c7574aRemove = this.f24361g.remove(r0.size() - 1);
        if (this.f24361g.isEmpty()) {
            C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.FALSE);
        }
        Log.i("wangyanjing", "撤销了一个mPath" + c7574aRemove.hashCode() + "====" + this.f24361g.size());
        m28401h();
        invalidate();
    }

    public Rect getImageRect() {
        return this.f24359e;
    }

    public Bitmap getMosaicBit() {
        return this.f24357c;
    }

    public Bitmap getMosaicBitmap() {
        if (this.f24357c == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f24355a, this.f24356b, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(this.f24357c, 0.0f, 0.0f, (Paint) null);
        canvas.save();
        return bitmapCreateBitmap;
    }

    public MosaicUtil.Effect getMosaicEffect() {
        return this.f24365k;
    }

    /* renamed from: h */
    public final void m28401h() {
        if (this.f24355a <= 0 || this.f24356b <= 0) {
            return;
        }
        Bitmap bitmap = this.f24357c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f24357c = null;
        }
        this.f24357c = Bitmap.createBitmap(this.f24355a, this.f24356b, Bitmap.Config.ARGB_4444);
        Iterator<C7574a> it = this.f24361g.iterator();
        while (it.hasNext()) {
            m28395b(it.next());
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int i15;
        int i16 = this.f24355a;
        if (i16 <= 0 || (i15 = this.f24356b) <= 0) {
            return;
        }
        int i17 = i13 - i11;
        int i18 = i14 - i12;
        int i19 = this.f24360f;
        float f11 = (i17 - (i19 * 2)) / i16;
        float f12 = (i18 - (i19 * 2)) / i15;
        if (f11 >= f12) {
            f11 = f12;
        }
        int i21 = (int) (i16 * f11);
        int i22 = (int) (i15 * f11);
        int i23 = (i17 - i21) / 2;
        int i24 = (i18 - i22) / 2;
        this.f24359e.set(i23, i24, i21 + i23, i22 + i24);
    }

    @Override // mc.InterfaceC37727b
    public void setIsOperation(boolean z11) {
        this.f24363i = z11;
    }

    public void setMosaicBackgroundResource(Bitmap bitmap) {
        if (bitmap == null) {
            Log.e("jarlen", "setMosaicBackgroundResource : bitmap == null");
            return;
        }
        int iM28392g = MosaicUtil.m28385h().m28392g(bitmap.getWidth(), bitmap.getHeight());
        this.f24355a = bitmap.getWidth() / iM28392g;
        this.f24356b = bitmap.getHeight() / iM28392g;
        requestLayout();
        invalidate();
    }

    public void setMosaicEffect(MosaicUtil.Effect effect) {
        this.f24365k = effect;
    }

    public void setMosaicResource(HashMap<MosaicUtil.Effect, Bitmap> map) {
        this.f24364j = map;
    }

    public void setOnViewTouthListener(InterfaceC37729d interfaceC37729d) {
        this.f24369o = interfaceC37729d;
    }

    public MosaicView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24363i = false;
        this.f24365k = MosaicUtil.Effect.MOSAIC;
        this.f24368n = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24371q = 0.0f;
        this.f24372r = 0.0f;
        this.f24362h = context;
        m28397d();
    }

    /* renamed from: a */
    public final int m28394a(int i11) {
        return Math.round(TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics()));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f24357c != null) {
            setLayerType(2, null);
            canvas.concat(this.f24367m);
            setLayerType(0, null);
            canvas.drawBitmap(this.f24357c, (Rect) null, this.f24359e, (Paint) null);
        }
    }

    public void setMosaicBrushWidth(int i11) {
        this.f24358d = m28394a(i11);
    }
}

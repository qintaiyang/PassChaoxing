package com.chaoxing.imageeditlibrary.editimage.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import be.C2947a;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import mc.InterfaceC37727b;
import mc.InterfaceC37729d;
import p809oc.C38133g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StickerView extends View implements InterfaceC37727b {

    /* renamed from: p */
    public static int f24280p = 0;

    /* renamed from: q */
    public static int f24281q = 1;

    /* renamed from: r */
    public static int f24282r = 2;

    /* renamed from: s */
    public static int f24283s = 3;

    /* renamed from: t */
    public static final int f24284t = 10;

    /* renamed from: a */
    public int f24285a;

    /* renamed from: b */
    public Context f24286b;

    /* renamed from: c */
    public int f24287c;

    /* renamed from: d */
    public C38133g f24288d;

    /* renamed from: e */
    public float f24289e;

    /* renamed from: f */
    public float f24290f;

    /* renamed from: g */
    public Paint f24291g;

    /* renamed from: h */
    public Matrix f24292h;

    /* renamed from: i */
    public float[] f24293i;

    /* renamed from: j */
    public InterfaceC37729d f24294j;

    /* renamed from: k */
    public RectF f24295k;

    /* renamed from: l */
    public LinkedHashMap<Integer, C38133g> f24296l;

    /* renamed from: m */
    public boolean f24297m;

    /* renamed from: n */
    public float f24298n;

    /* renamed from: o */
    public float f24299o;

    public StickerView(Context context) {
        super(context);
        this.f24291g = new Paint();
        this.f24293i = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24296l = new LinkedHashMap<>();
        this.f24297m = false;
        this.f24298n = 0.0f;
        this.f24299o = 0.0f;
        m28366d(context);
    }

    @Override // mc.InterfaceC37727b
    public Boolean getIsOperation() {
        return null;
    }

    /* renamed from: b */
    private boolean m28365b(float f11, float f12) {
        RectF rectF = this.f24295k;
        if (rectF == null) {
            return true;
        }
        return rectF.contains(f11, f12);
    }

    /* renamed from: d */
    private void m28366d(Context context) {
        this.f24286b = context;
        this.f24287c = f24280p;
        this.f24291g.setColor(SupportMenu.CATEGORY_MASK);
        this.f24291g.setAlpha(100);
    }

    /* renamed from: a */
    public void m28367a(Bitmap bitmap) {
        C38133g c38133g = new C38133g(getContext());
        c38133g.m157000b(bitmap, this);
        C38133g c38133g2 = this.f24288d;
        if (c38133g2 != null) {
            c38133g2.f140829j = false;
        }
        LinkedHashMap<Integer, C38133g> linkedHashMap = this.f24296l;
        int i11 = this.f24285a + 1;
        this.f24285a = i11;
        linkedHashMap.put(Integer.valueOf(i11), c38133g);
        C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.TRUE);
        invalidate();
    }

    /* renamed from: c */
    public void m28368c() {
        this.f24296l.clear();
        C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.FALSE);
        invalidate();
    }

    /* renamed from: e */
    public void m28369e(Matrix matrix, RectF rectF) {
        this.f24292h = matrix;
        this.f24295k = rectF;
        matrix.getValues(this.f24293i);
        postInvalidate();
    }

    public LinkedHashMap<Integer, C38133g> getBank() {
        return this.f24296l;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C38133g c38133g;
        InterfaceC37729d interfaceC37729d;
        boolean z11 = this.f24297m;
        if (!z11) {
            return z11;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        float fAbs = Math.abs(this.f24293i[2]) + x11;
        float[] fArr = this.f24293i;
        float f11 = (int) (fAbs / fArr[0]);
        float fAbs2 = (int) ((Math.abs(fArr[5]) + y11) / this.f24293i[4]);
        if (!m28365b(f11, fAbs2)) {
            InterfaceC37729d interfaceC37729d2 = this.f24294j;
            if (interfaceC37729d2 != null) {
                interfaceC37729d2.mo28141b();
            }
            return false;
        }
        int i11 = action & 255;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    int i12 = this.f24287c;
                    if (i12 != f24281q) {
                        if (i12 == f24283s) {
                            float f12 = this.f24289e;
                            float f13 = f11 - f12;
                            float f14 = this.f24290f;
                            float f15 = fAbs2 - f14;
                            C38133g c38133g2 = this.f24288d;
                            if (c38133g2 != null) {
                                c38133g2.m157003e(f12, f14, f13, f15);
                                invalidate();
                            }
                            this.f24289e = f11;
                            this.f24290f = fAbs2;
                        }
                        return true;
                    }
                    if ((Math.abs(motionEvent.getX() - this.f24298n) > 10.0f || Math.abs(motionEvent.getY() - this.f24299o) > 10.0f) && (interfaceC37729d = this.f24294j) != null) {
                        interfaceC37729d.mo28142c();
                    }
                    float f16 = f11 - this.f24289e;
                    float f17 = fAbs2 - this.f24290f;
                    C38133g c38133g3 = this.f24288d;
                    if (c38133g3 != null) {
                        c38133g3.m157002d(f16, f17);
                        invalidate();
                    }
                    this.f24289e = f11;
                    this.f24290f = fAbs2;
                    return true;
                }
                if (i11 != 3) {
                    return zOnTouchEvent;
                }
            }
            InterfaceC37729d interfaceC37729d3 = this.f24294j;
            if (interfaceC37729d3 != null) {
                interfaceC37729d3.mo28141b();
            }
            this.f24287c = f24280p;
            return false;
        }
        int iIntValue = -1;
        for (Integer num : this.f24296l.keySet()) {
            C38133g c38133g4 = this.f24296l.get(num);
            if (c38133g4.f140836q.contains(f11, fAbs2)) {
                iIntValue = num.intValue();
                this.f24287c = f24282r;
            } else {
                if (c38133g4.f140835p.contains(f11, fAbs2)) {
                    C38133g c38133g5 = this.f24288d;
                    if (c38133g5 != null) {
                        c38133g5.f140829j = false;
                    }
                    this.f24288d = c38133g4;
                    c38133g4.f140829j = true;
                    this.f24287c = f24283s;
                    this.f24289e = f11;
                    this.f24290f = fAbs2;
                } else if (c38133g4.f140822c.contains(f11, fAbs2)) {
                    InterfaceC37729d interfaceC37729d4 = this.f24294j;
                    if (interfaceC37729d4 != null) {
                        interfaceC37729d4.mo28140a();
                    }
                    this.f24298n = motionEvent.getX();
                    this.f24299o = motionEvent.getY();
                    C38133g c38133g6 = this.f24288d;
                    if (c38133g6 != null) {
                        c38133g6.f140829j = false;
                    }
                    this.f24288d = c38133g4;
                    c38133g4.f140829j = true;
                    this.f24287c = f24281q;
                    this.f24289e = f11;
                    this.f24290f = fAbs2;
                }
                zOnTouchEvent = true;
            }
        }
        if (!zOnTouchEvent && (c38133g = this.f24288d) != null && this.f24287c == f24280p) {
            c38133g.f140829j = false;
            this.f24288d = null;
            invalidate();
        }
        if (iIntValue > 0 && this.f24287c == f24282r) {
            this.f24296l.remove(Integer.valueOf(iIntValue));
            if (this.f24296l.isEmpty()) {
                C2947a.m4223g(EditImageActivity.f23954Y).postValue(Boolean.FALSE);
            }
            this.f24287c = f24280p;
            invalidate();
        }
        return zOnTouchEvent;
    }

    @Override // mc.InterfaceC37727b
    public void setIsOperation(boolean z11) {
        this.f24297m = z11;
    }

    public void setOnViewTouthListener(InterfaceC37729d interfaceC37729d) {
        this.f24294j = interfaceC37729d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setLayerType(2, null);
        canvas.concat(this.f24292h);
        setLayerType(0, null);
        Iterator<Integer> it = this.f24296l.keySet().iterator();
        while (it.hasNext()) {
            this.f24296l.get(it.next()).m156999a(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
    }

    public StickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24291g = new Paint();
        this.f24293i = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24296l = new LinkedHashMap<>();
        this.f24297m = false;
        this.f24298n = 0.0f;
        this.f24299o = 0.0f;
        m28366d(context);
    }

    public StickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24291g = new Paint();
        this.f24293i = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24296l = new LinkedHashMap<>();
        this.f24297m = false;
        this.f24298n = 0.0f;
        this.f24299o = 0.0f;
        m28366d(context);
    }
}

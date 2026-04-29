package com.chaoxing.reader.note;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.w3c.dom.Element;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteLayer extends View implements InterfaceC23763e {

    /* renamed from: A */
    public float f88512A;

    /* renamed from: B */
    public float f88513B;

    /* renamed from: C */
    public float f88514C;

    /* renamed from: D */
    public float[] f88515D;

    /* renamed from: E */
    public int f88516E;

    /* renamed from: F */
    public int f88517F;

    /* renamed from: G */
    public boolean f88518G;

    /* renamed from: H */
    public float f88519H;

    /* renamed from: I */
    public float f88520I;

    /* renamed from: J */
    public float f88521J;

    /* renamed from: K */
    public float f88522K;

    /* renamed from: L */
    public NoteView f88523L;

    /* renamed from: M */
    public int f88524M;

    /* renamed from: N */
    public C23764f f88525N;

    /* renamed from: O */
    public C23765g f88526O;

    /* renamed from: P */
    public Canvas f88527P;

    /* renamed from: Q */
    public boolean f88528Q;

    /* renamed from: R */
    public int f88529R;

    /* renamed from: S */
    public int f88530S;

    /* renamed from: T */
    public int f88531T;

    /* renamed from: U */
    public boolean f88532U;

    /* renamed from: a */
    public boolean f88533a;

    /* renamed from: b */
    public boolean f88534b;

    /* renamed from: c */
    public boolean f88535c;

    /* renamed from: d */
    public boolean f88536d;

    /* renamed from: e */
    public boolean f88537e;

    /* renamed from: f */
    public float f88538f;

    /* renamed from: g */
    public int f88539g;

    /* renamed from: h */
    public float f88540h;

    /* renamed from: i */
    public float f88541i;

    /* renamed from: j */
    public float f88542j;

    /* renamed from: k */
    public float f88543k;

    /* renamed from: l */
    public float f88544l;

    /* renamed from: m */
    public float f88545m;

    /* renamed from: n */
    public float f88546n;

    /* renamed from: o */
    public float f88547o;

    /* renamed from: p */
    public Paint f88548p;

    /* renamed from: q */
    public NoteContainer f88549q;

    /* renamed from: r */
    public NotePopViewContainer f88550r;

    /* renamed from: s */
    public Element f88551s;

    /* renamed from: t */
    public Element f88552t;

    /* renamed from: u */
    public Context f88553u;

    /* renamed from: v */
    public float f88554v;

    /* renamed from: w */
    public float f88555w;

    /* renamed from: x */
    public float f88556x;

    /* renamed from: y */
    public float f88557y;

    /* renamed from: z */
    public float f88558z;

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    public void setPenWidth(int penWidth) {
        float f11 = penWidth;
        this.f88522K = f11;
        Paint paint = this.f88548p;
        if (paint != null) {
            paint.setStrokeWidth(f11);
        }
        m95911i();
        invalidate();
    }

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    public void show() {
        setVisibility(0);
    }

    /* renamed from: a */
    public void m95903a(float sx2, float sy2, float ex2, float ey2, NoteView noter, Paint paint, NoteContainer container, NotePopViewContainer popContainer) {
        if (noter == null) {
            return;
        }
        this.f88523L = noter;
        this.f88549q = container;
        this.f88550r = popContainer;
        Paint paint2 = new Paint();
        this.f88548p = paint2;
        if (paint != null) {
            int color = paint.getColor();
            this.f88529R = color;
            this.f88548p.setColor(color);
            this.f88548p.setAntiAlias(true);
            this.f88548p.setDither(false);
            this.f88548p.setStyle(paint.getStyle());
            this.f88548p.setStrokeJoin(Paint.Join.ROUND);
            this.f88548p.setStrokeCap(paint.getStrokeCap());
            float strokeWidth = paint.getStrokeWidth();
            this.f88522K = strokeWidth;
            this.f88548p.setStrokeWidth(strokeWidth);
        } else {
            int i11 = this.f88523L.f88626a;
            this.f88529R = i11;
            paint2.setColor(i11);
            this.f88548p.setAntiAlias(true);
            this.f88548p.setDither(false);
            this.f88548p.setStyle(this.f88523L.f88629d.getStyle());
            this.f88548p.setStrokeJoin(Paint.Join.ROUND);
            this.f88548p.setStrokeCap(this.f88523L.f88629d.getStrokeCap());
            float strokeWidth2 = this.f88523L.f88629d.getStrokeWidth();
            this.f88522K = strokeWidth2;
            this.f88548p.setStrokeWidth(strokeWidth2);
        }
        this.f88519H = 0.0f;
        this.f88520I = 0.0f;
        this.f88528Q = false;
        if (sx2 > ex2 && sy2 == ey2) {
            this.f88540h = ex2;
            this.f88542j = sx2;
            this.f88541i = sy2;
            this.f88543k = ey2;
        } else if (sy2 > ey2 && sx2 == ex2) {
            this.f88540h = sx2;
            this.f88542j = ex2;
            this.f88541i = ey2;
            this.f88543k = sy2;
        } else if (sx2 > ex2 && sy2 < ey2) {
            this.f88540h = ex2;
            this.f88542j = sx2;
            this.f88541i = sy2;
            this.f88543k = ey2;
        } else if (sx2 < ex2 && sy2 > ey2) {
            this.f88540h = sx2;
            this.f88542j = ex2;
            this.f88541i = ey2;
            this.f88543k = sy2;
        } else if (sx2 <= ex2 || sy2 <= ey2) {
            this.f88540h = sx2;
            this.f88541i = sy2;
            this.f88542j = ex2;
            this.f88543k = ey2;
        } else {
            this.f88540h = ex2;
            this.f88542j = sx2;
            this.f88541i = ey2;
            this.f88543k = sy2;
        }
        this.f88544l = (this.f88540h - this.f88524M) + this.f88549q.getBookOffsetX();
        float f11 = this.f88541i;
        int i12 = this.f88524M;
        this.f88545m = f11 - i12;
        float bookOffsetX = this.f88542j + i12 + this.f88549q.getBookOffsetX();
        this.f88546n = bookOffsetX;
        float f12 = this.f88543k;
        float f13 = this.f88524M + f12;
        this.f88547o = f13;
        float f14 = this.f88544l;
        this.f88558z = f14;
        float f15 = this.f88545m;
        this.f88512A = f15;
        this.f88513B = bookOffsetX;
        this.f88514C = f13;
        this.f88554v = f14;
        this.f88555w = f15;
        this.f88556x = bookOffsetX;
        this.f88557y = f13;
        this.f88515D = new float[]{0.0f, 0.0f, this.f88542j - this.f88540h, f12 - this.f88541i};
        this.f88533a = true;
        this.f88518G = true;
        this.f88537e = false;
    }

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    /* renamed from: b */
    public void mo95904b() {
        if (this.f88537e) {
            return;
        }
        this.f88549q.f88501r.m97116A(this, null);
        this.f88549q.f88495l.remove(this);
        this.f88549q.f88493j.add(this);
        m95910h();
    }

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    /* renamed from: c */
    public void mo95905c() {
        Paint paint = this.f88548p;
        if (paint != null) {
            paint.setShadowLayer(5.0f, 3.0f, 3.0f, -1608573153);
        }
        invalidate();
    }

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    /* renamed from: d */
    public void mo95906d() {
        setBackgroundColor(16777216);
        Paint paint = this.f88548p;
        if (paint != null) {
            paint.clearShadowLayer();
        }
        invalidate();
    }

    /* renamed from: e */
    public final void m95907e() {
        if (this.f88537e) {
            return;
        }
        if (this.f88535c) {
            if (this.f88521J == 1.0f) {
                this.f88549q.scrollTo(0, 0);
                this.f88549q.f88500q = false;
                float f11 = this.f88554v;
                float f12 = this.f88519H;
                this.f88558z = f11 + f12;
                float f13 = this.f88555w;
                float f14 = this.f88520I;
                this.f88512A = f13 + f14;
                this.f88513B = this.f88556x + f12;
                this.f88514C = this.f88557y + f14;
                this.f88548p.setStrokeWidth(this.f88522K);
            } else {
                this.f88558z = (((((this.f88554v + this.f88524M) - this.f88549q.getBookOffsetX()) * this.f88521J) + this.f88519H) - this.f88524M) + this.f88549q.getBookOffsetX();
                float f15 = this.f88555w;
                int i11 = this.f88524M;
                this.f88512A = (((f15 + i11) * this.f88521J) + this.f88520I) - i11;
                this.f88513B = (((this.f88556x - i11) - this.f88549q.getBookOffsetX()) * this.f88521J) + this.f88519H + this.f88524M + this.f88549q.getBookOffsetX();
                float f16 = this.f88557y;
                int i12 = this.f88524M;
                float f17 = this.f88521J;
                this.f88514C = ((f16 - i12) * f17) + this.f88520I + i12;
                this.f88548p.setStrokeWidth(this.f88522K * f17);
            }
            this.f88535c = false;
        }
        layout((int) this.f88558z, (int) this.f88512A, (int) this.f88513B, (int) this.f88514C);
    }

    /* renamed from: f */
    public void m95908f(float zoomValue, float offsetX, float offsetY) {
        this.f88521J = zoomValue;
        this.f88519H = offsetX;
        this.f88520I = offsetY;
        this.f88535c = true;
        m95907e();
        invalidate();
    }

    /* renamed from: g */
    public void m95909g() {
        this.f88554v = this.f88558z;
        this.f88555w = this.f88512A;
        this.f88556x = this.f88513B;
        this.f88557y = this.f88514C;
    }

    public int getColor() {
        return this.f88529R;
    }

    public int getPenWidth() {
        return (int) this.f88522K;
    }

    public C23764f getmLiberalLine() {
        return this.f88525N;
    }

    public C23765g getmNoteLink() {
        return this.f88526O;
    }

    public NoteView getmNoteView() {
        return this.f88523L;
    }

    public float getmPaintCurWidth() {
        return this.f88522K;
    }

    public float getmZoomCurValue() {
        return this.f88521J;
    }

    /* renamed from: h */
    public void m95910h() {
        if (this.f88518G) {
            this.f88533a = false;
            this.f88518G = false;
            this.f88534b = false;
            this.f88536d = false;
            this.f88537e = true;
            this.f88528Q = false;
            this.f88538f = -1.0f;
            this.f88540h = -1.0f;
            this.f88542j = -1.0f;
            this.f88541i = -1.0f;
            this.f88543k = -1.0f;
            this.f88544l = -1.0f;
            this.f88545m = -1.0f;
            this.f88546n = -1.0f;
            this.f88547o = -1.0f;
            this.f88558z = -1.0f;
            this.f88512A = -1.0f;
            this.f88513B = -1.0f;
            this.f88514C = -1.0f;
            this.f88554v = -1.0f;
            this.f88555w = -1.0f;
            this.f88556x = -1.0f;
            this.f88557y = -1.0f;
            this.f88521J = 1.0f;
            layout(0, 0, 1, 1);
            setBackgroundColor(16777216);
            this.f88523L = null;
            this.f88539g = -1;
            this.f88549q = null;
            this.f88548p = null;
            this.f88515D = null;
            this.f88552t = null;
            this.f88551s = null;
        }
    }

    /* renamed from: i */
    public void m95911i() {
        if (this.f88537e) {
            return;
        }
        PointF pointF = new PointF(((this.f88558z + this.f88524M) - this.f88549q.getPageLTPoint().x) / this.f88521J, ((this.f88512A + this.f88524M) - this.f88549q.getPageLTPoint().y) / this.f88521J);
        float bookOffsetX = (pointF.x - this.f88524M) + this.f88549q.getBookOffsetX();
        this.f88554v = bookOffsetX;
        float f11 = pointF.y;
        int i11 = this.f88524M;
        float f12 = f11 - i11;
        this.f88555w = f12;
        float f13 = this.f88546n;
        float f14 = this.f88544l;
        this.f88556x = (f13 - f14) + bookOffsetX + i11;
        float f15 = this.f88547o;
        float f16 = this.f88545m;
        this.f88557y = (f15 - f16) + f12 + i11;
        float f17 = bookOffsetX - f14;
        float f18 = f12 - f16;
        if (this.f88539g == 5) {
            this.f88525N.m96146C(f17, f18);
        }
        this.f88549q.f88501r.m97128M(this, null, pointF);
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.f88528Q;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f88518G) {
            this.f88527P = canvas;
            m95907e();
            int i11 = this.f88539g;
            if (i11 == 1 || i11 == 3) {
                Canvas canvas2 = this.f88527P;
                float[] fArr = this.f88515D;
                float f11 = fArr[0];
                float f12 = this.f88521J;
                int i12 = this.f88524M;
                canvas2.drawLine((f11 * f12) + i12, (fArr[1] * f12) + i12, (fArr[2] * f12) + i12, i12 + (fArr[3] * f12), this.f88548p);
                return;
            }
            if (i11 == 4) {
                Canvas canvas3 = this.f88527P;
                float[] fArr2 = this.f88515D;
                float f13 = fArr2[0];
                float f14 = this.f88521J;
                int i13 = this.f88524M;
                canvas3.drawRect((f13 * f14) + i13, (fArr2[1] * f14) + i13, (fArr2[2] * f14) + i13, (fArr2[3] * f14) + i13, this.f88548p);
                return;
            }
            if (i11 == 5) {
                C23764f c23764f = this.f88525N;
                if (c23764f == null) {
                    return;
                }
                c23764f.m96149c(this.f88527P, this.f88548p, null, this.f88524M, this.f88521J);
                return;
            }
            if (i11 != 6) {
                return;
            }
            Canvas canvas4 = this.f88527P;
            Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C25727R.drawable.note_link_tag);
            float[] fArr3 = this.f88515D;
            float f15 = fArr3[2];
            float f16 = this.f88521J;
            int i14 = this.f88524M;
            canvas4.drawBitmap(bitmapDecodeResource, ((f15 * f16) + i14) - 16.0f, (fArr3[1] * f16) + i14, this.f88548p);
            this.f88548p.setStyle(Paint.Style.STROKE);
            this.f88548p.setStrokeWidth(2.0f);
            Canvas canvas5 = this.f88527P;
            float[] fArr4 = this.f88515D;
            float f17 = fArr4[0];
            float f18 = this.f88521J;
            int i15 = this.f88524M;
            canvas5.drawRect((f17 * f18) + i15, (fArr4[1] * f18) + i15, (fArr4[2] * f18) + i15, (fArr4[3] * f18) + i15, this.f88548p);
            this.f88548p.setStyle(Paint.Style.FILL);
            this.f88548p.setStrokeWidth(this.f88522K);
            this.f88548p.setColor(553647872);
            Canvas canvas6 = this.f88527P;
            float[] fArr5 = this.f88515D;
            float f19 = fArr5[0];
            float f21 = this.f88521J;
            int i16 = this.f88524M;
            canvas6.drawRect((f19 * f21) + i16, i16 + (fArr5[1] * f21), (fArr5[2] * f21) + i16, (fArr5[3] * f21) + i16, this.f88548p);
            this.f88548p.setColor(this.f88529R);
        }
    }

    @Override // android.view.View, com.chaoxing.reader.note.InterfaceC23763e
    public boolean onTouchEvent(MotionEvent event) {
        C23765g c23765g;
        NoteView noteView = this.f88523L;
        if (noteView == null || this.f88549q == null) {
            return false;
        }
        if (noteView.f88627b == 0 && this.f88539g != 6) {
            return false;
        }
        int rawX = (int) event.getRawX();
        int rawY = (int) event.getRawY();
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                }
            } else if (this.f88523L.f88627b != 0) {
                m95911i();
                this.f88550r.m95938j(rawX, rawY, true);
            } else if (!this.f88532U && this.f88539g == 6 && (c23765g = this.f88526O) != null) {
                c23765g.m96173a();
                return true;
            }
            return this.f88528Q;
        }
        this.f88550r.m95938j(0, 0, false);
        this.f88530S = rawX;
        this.f88531T = rawY;
        this.f88532U = false;
        if (this.f88523L.f88627b == 0 && this.f88539g == 6) {
            return true;
        }
        if (this.f88539g == 5 && this.f88525N == null) {
            return false;
        }
        this.f88516E = rawX - getLeft();
        this.f88517F = rawY - getTop();
        this.f88550r.f88606f.add(this);
        if (this.f88523L.f88627b == 0 && this.f88539g == 6) {
            if (Math.abs(rawX - this.f88530S) > 5 || Math.abs(rawY - this.f88531T) > 5) {
                this.f88532U = true;
            }
            return true;
        }
        float f11 = rawX - this.f88516E;
        this.f88558z = f11;
        this.f88512A = rawY - this.f88517F;
        if (f11 + this.f88524M < this.f88549q.getPageLTPoint().x) {
            this.f88558z = this.f88549q.getPageLTPoint().x - this.f88524M;
        }
        if (this.f88512A + this.f88524M < this.f88549q.getPageLTPoint().y - this.f88524M) {
            this.f88512A = this.f88549q.getPageLTPoint().y;
        }
        float width = this.f88558z + getWidth();
        this.f88513B = width;
        if (width - this.f88524M > this.f88549q.getPageLTPoint().x + this.f88549q.getCurBookWidth()) {
            float curBookWidth = this.f88549q.getPageLTPoint().x + this.f88549q.getCurBookWidth() + this.f88524M;
            this.f88513B = curBookWidth;
            this.f88558z = curBookWidth - getWidth();
        }
        float height = this.f88512A + getHeight();
        this.f88514C = height;
        if (height - this.f88524M > this.f88549q.getPageLTPoint().y + this.f88549q.getCurBookHeight()) {
            float curBookHeight = this.f88549q.getPageLTPoint().y + this.f88549q.getCurBookHeight() + this.f88524M;
            this.f88514C = curBookHeight;
            this.f88512A = curBookHeight - getHeight();
        }
        invalidate();
        return this.f88528Q;
    }

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    public void setColor(int color) {
        this.f88529R = color;
        Paint paint = this.f88548p;
        if (paint != null) {
            paint.setColor(color);
        }
        m95911i();
        invalidate();
    }

    @Override // android.view.View, com.chaoxing.reader.note.InterfaceC23763e
    public void setSelected(boolean isSelected) {
        this.f88528Q = isSelected;
    }

    public void setmLiberalLine(C23764f mLiberalLine) {
        this.f88525N = mLiberalLine;
    }

    public void setmNoteLink(C23765g mNoteLink) {
        this.f88526O = mNoteLink;
    }

    public void setmNoteView(NoteView mNoteView) {
        this.f88523L = mNoteView;
    }

    public void setmPaintCurWidth(float mPaintCurWidth) {
        this.f88522K = mPaintCurWidth;
        Paint paint = this.f88548p;
        if (paint != null) {
            paint.setStrokeWidth(mPaintCurWidth);
        }
    }

    public void setmZoomCurValue(float mZoomCurValue) {
        this.f88521J = mZoomCurValue;
    }

    public NoteLayer(Context context) {
        super(context);
        this.f88524M = 15;
        this.f88528Q = false;
        this.f88532U = false;
        this.f88553u = context;
        setBackgroundColor(16777216);
        this.f88533a = false;
        this.f88534b = false;
        this.f88535c = false;
        this.f88536d = false;
        this.f88521J = 1.0f;
        this.f88518G = false;
        this.f88539g = -1;
        this.f88519H = 0.0f;
        this.f88520I = 0.0f;
    }
}

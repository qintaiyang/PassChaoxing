package com.chaoxing.reader.note;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.fanzhou.C25727R;
import org.w3c.dom.Element;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TagLayer extends LinearLayout implements InterfaceC23763e {

    /* renamed from: A */
    public float f88808A;

    /* renamed from: B */
    public float f88809B;

    /* renamed from: C */
    public boolean f88810C;

    /* renamed from: D */
    public boolean f88811D;

    /* renamed from: E */
    public float f88812E;

    /* renamed from: F */
    public float f88813F;

    /* renamed from: G */
    public float f88814G;

    /* renamed from: H */
    public float f88815H;

    /* renamed from: I */
    public NoteContainer f88816I;

    /* renamed from: J */
    public NotePopViewContainer f88817J;

    /* renamed from: K */
    public NoteView f88818K;

    /* renamed from: L */
    public PointF f88819L;

    /* renamed from: M */
    public boolean f88820M;

    /* renamed from: a */
    public TextView f88821a;

    /* renamed from: b */
    public ImageView f88822b;

    /* renamed from: c */
    public String f88823c;

    /* renamed from: d */
    public float f88824d;

    /* renamed from: e */
    public float f88825e;

    /* renamed from: f */
    public float f88826f;

    /* renamed from: g */
    public float f88827g;

    /* renamed from: h */
    public float f88828h;

    /* renamed from: i */
    public float f88829i;

    /* renamed from: j */
    public float f88830j;

    /* renamed from: k */
    public float f88831k;

    /* renamed from: l */
    public float f88832l;

    /* renamed from: m */
    public float f88833m;

    /* renamed from: n */
    public float f88834n;

    /* renamed from: o */
    public boolean f88835o;

    /* renamed from: p */
    public Element f88836p;

    /* renamed from: q */
    public Element f88837q;

    /* renamed from: r */
    public float f88838r;

    /* renamed from: s */
    public boolean f88839s;

    /* renamed from: t */
    public int f88840t;

    /* renamed from: u */
    public float f88841u;

    /* renamed from: v */
    public float f88842v;

    /* renamed from: w */
    public float f88843w;

    /* renamed from: x */
    public float f88844x;

    /* renamed from: y */
    public float f88845y;

    /* renamed from: z */
    public float f88846z;

    /* renamed from: j */
    public void m96118j() {
        this.f88824d = 0.0f;
        this.f88825e = 0.0f;
        this.f88826f = 0.0f;
        this.f88827g = 0.0f;
        this.f88828h = 0.0f;
        this.f88829i = 0.0f;
        this.f88830j = 0.0f;
        this.f88838r = 0.0f;
        this.f88823c = "";
        layout(0, 0, 1, 1);
        setBackgroundColor(16777216);
        this.f88841u = 0.0f;
        this.f88842v = 0.0f;
        this.f88835o = false;
        this.f88839s = true;
        this.f88820M = false;
    }

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    public void show() {
        setVisibility(0);
    }

    /* renamed from: e */
    private void m96112e() {
        if (this.f88810C) {
            float f11 = this.f88843w;
            if (f11 > 1.0f) {
                float f12 = this.f88827g * f11;
                float f13 = this.f88812E;
                this.f88845y = f12 + f13;
                this.f88808A = (this.f88829i * f11) + f13;
                float f14 = this.f88828h * f11;
                float f15 = this.f88813F;
                this.f88846z = f14 + f15;
                this.f88809B = (this.f88830j * f11) + f15;
            } else {
                this.f88843w = 1.0f;
                this.f88845y = this.f88827g;
                this.f88846z = this.f88828h;
                this.f88808A = this.f88829i;
                this.f88809B = this.f88830j;
            }
            this.f88810C = false;
        }
        float f16 = this.f88845y;
        float f17 = this.f88814G;
        float f18 = this.f88846z;
        float f19 = this.f88815H;
        layout((int) (f16 + f17), (int) (f18 + f19), (int) (this.f88808A + f17), (int) (this.f88809B + f19));
    }

    /* renamed from: a */
    public void m96113a(float l11, float t11, float r11, float b11, float zoomValue, String ct2, NoteContainer noteContainer, NotePopViewContainer notePopViewContainer, NoteView noteView) {
        this.f88818K = noteView;
        this.f88816I = noteContainer;
        this.f88817J = notePopViewContainer;
        this.f88824d = l11;
        this.f88825e = t11;
        this.f88826f = noteContainer.getBookOffsetX() + l11;
        this.f88827g = l11 + this.f88816I.getBookOffsetX();
        this.f88828h = t11;
        float bookOffsetX = r11 + this.f88816I.getBookOffsetX();
        this.f88829i = bookOffsetX;
        this.f88830j = b11;
        this.f88831k = this.f88827g;
        this.f88833m = this.f88828h;
        this.f88832l = bookOffsetX;
        this.f88834n = b11;
        this.f88843w = zoomValue;
        this.f88823c = ct2;
        int i11 = this.f88818K.f88626a;
        this.f88840t = i11;
        this.f88821a.setTextColor(i11 | (-16777216));
        this.f88835o = true;
        this.f88839s = false;
        this.f88845y = this.f88827g;
        this.f88846z = this.f88828h;
        this.f88808A = this.f88829i;
        this.f88809B = this.f88830j;
        this.f88820M = false;
    }

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    /* renamed from: b */
    public void mo95904b() {
        if (this.f88839s) {
            return;
        }
        this.f88816I.f88501r.m97116A(null, this);
        this.f88816I.f88496m.remove(this);
        this.f88816I.f88494k.add(this);
        m96118j();
    }

    /* renamed from: f */
    public final void m96114f() {
        if (this.f88811D) {
            if (this.f88843w == 1.0f) {
                this.f88816I.scrollTo(0, 0);
                this.f88816I.f88500q = false;
                float f11 = this.f88831k;
                float f12 = this.f88814G;
                this.f88845y = f11 + f12;
                float f13 = this.f88833m;
                float f14 = this.f88815H;
                this.f88846z = f13 + f14;
                this.f88808A = this.f88832l + f12;
                this.f88809B = this.f88834n + f14;
            } else {
                float bookOffsetX = ((this.f88831k - this.f88816I.getBookOffsetX()) * this.f88843w) + this.f88814G + this.f88816I.getBookOffsetX();
                this.f88845y = bookOffsetX;
                float f15 = this.f88833m;
                float f16 = this.f88843w;
                float f17 = (f15 * f16) + this.f88815H;
                this.f88846z = f17;
                this.f88808A = bookOffsetX + ((this.f88829i - this.f88827g) * f16);
                this.f88809B = f17 + ((this.f88830j - this.f88828h) * f16);
            }
            this.f88811D = false;
        }
        layout((int) this.f88845y, (int) this.f88846z, (int) this.f88808A, (int) this.f88809B);
    }

    /* renamed from: g */
    public void m96115g(float zoomValue, float offsetX, float offsetY) {
        this.f88843w = zoomValue;
        this.f88814G = offsetX;
        this.f88815H = offsetY;
        this.f88811D = true;
        m96114f();
        invalidate();
    }

    /* renamed from: h */
    public void m96116h(float zoomValue, float foucsX, float foucsY) {
        this.f88843w = zoomValue;
        if (zoomValue != this.f88844x) {
            this.f88810C = true;
            this.f88812E = foucsX;
            this.f88813F = foucsY;
        }
        this.f88844x = zoomValue;
        m96112e();
        invalidate();
    }

    /* renamed from: i */
    public void m96117i(float layerOffsetX, float layerOffsetY) {
        this.f88814G = layerOffsetX;
        this.f88815H = layerOffsetY;
        m96112e();
        invalidate();
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.f88820M;
    }

    /* renamed from: k */
    public void m96119k() {
        PointF pointF = new PointF((this.f88845y - this.f88816I.getPageLTPoint().x) / this.f88843w, (this.f88846z - this.f88816I.getPageLTPoint().y) / this.f88843w);
        this.f88816I.f88501r.m97128M(null, this, pointF);
        float bookOffsetX = pointF.x + this.f88816I.getBookOffsetX();
        this.f88831k = bookOffsetX;
        float f11 = pointF.y;
        this.f88833m = f11;
        this.f88832l = bookOffsetX + (this.f88829i - this.f88827g);
        this.f88834n = f11 + (this.f88830j - this.f88828h);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f88835o) {
            m96114f();
            super.onDraw(canvas);
        }
    }

    @Override // android.view.View, com.chaoxing.reader.note.InterfaceC23763e
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f88818K == null) {
            return false;
        }
        float rawX = event.getRawX();
        float rawY = event.getRawY();
        int action = event.getAction();
        if (action == 0) {
            this.f88817J.m95938j(0, 0, false);
            this.f88819L.set(rawX, rawY);
            this.f88841u = rawX - getLeft();
            this.f88842v = rawY - getTop();
            this.f88817J.f88606f.add(this);
        } else if (action != 1) {
            if (action == 2 && this.f88818K.f88627b != 0 && !this.f88839s) {
                float f11 = (int) (rawX - this.f88841u);
                this.f88845y = f11;
                this.f88846z = (int) (rawY - this.f88842v);
                if (f11 < this.f88816I.getPageLTPoint().x) {
                    this.f88845y = this.f88816I.getPageLTPoint().x;
                }
                if (this.f88846z < this.f88816I.getPageLTPoint().y) {
                    this.f88846z = this.f88816I.getPageLTPoint().y;
                }
                float width = (int) (this.f88845y + getWidth());
                this.f88808A = width;
                if (width > this.f88816I.getPageLTPoint().x + this.f88816I.getCurBookWidth()) {
                    float curBookWidth = this.f88816I.getPageLTPoint().x + this.f88816I.getCurBookWidth();
                    this.f88808A = curBookWidth;
                    this.f88845y = curBookWidth - getWidth();
                }
                float height = (int) (this.f88846z + getHeight());
                this.f88809B = height;
                if (height > this.f88816I.getPageLTPoint().y + this.f88816I.getCurBookHeight()) {
                    float curBookHeight = this.f88816I.getPageLTPoint().y + this.f88816I.getCurBookHeight();
                    this.f88809B = curBookHeight;
                    this.f88846z = curBookHeight - getHeight();
                }
                this.f88838r = event.getRawY();
                invalidate();
            }
        } else if (!this.f88839s) {
            if (this.f88818K.f88627b != 0) {
                this.f88817J.m95938j((int) rawX, (int) rawY, true);
            }
            if (!this.f88819L.equals(rawX, rawY)) {
                this.f88826f = this.f88845y;
                m96119k();
            } else if (this.f88818K.f88627b == 0) {
                this.f88817J.setSelectedNote(this);
                this.f88817J.m95938j((int) rawX, (int) rawY, true);
            }
        }
        if (this.f88818K.f88627b == 0) {
            return true;
        }
        return this.f88820M;
    }

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    public void setColor(int color) {
        this.f88840t = color;
        this.f88821a.setTextColor(color | (-16777216));
        m96119k();
        invalidate();
    }

    @Override // android.view.View, com.chaoxing.reader.note.InterfaceC23763e
    public void setSelected(boolean isSelected) {
        this.f88820M = isSelected;
    }

    public TagLayer(Context context) {
        super(context);
        this.f88843w = 1.0f;
        this.f88820M = false;
        setWillNotDraw(false);
        setBackgroundColor(16777216);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C25727R.layout.taglyr_items, this);
        this.f88821a = (TextView) findViewById(C25727R.id.mTagStr);
        this.f88822b = (ImageView) findViewById(C25727R.id.mTagImg);
        this.f88823c = "";
        this.f88835o = false;
        this.f88839s = false;
        this.f88843w = 1.0f;
        this.f88844x = 0.0f;
        this.f88814G = 0.0f;
        this.f88815H = 0.0f;
        this.f88819L = new PointF();
    }

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    public void setPenWidth(int penWidth) {
    }

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    /* renamed from: c */
    public void mo95905c() {
    }

    @Override // com.chaoxing.reader.note.InterfaceC23763e
    /* renamed from: d */
    public void mo95906d() {
    }
}

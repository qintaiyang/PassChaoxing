package com.chaoxing.imageeditlibrary.editimage.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.imageeditlibrary.C7489R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mc.InterfaceC37727b;
import mc.InterfaceC37729d;
import tc.C40275f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TextStickerView extends View implements InterfaceC37727b {

    /* renamed from: M */
    public static final float f24300M = 50.0f;

    /* renamed from: N */
    public static final int f24301N = 32;

    /* renamed from: O */
    public static final int f24302O = 10;

    /* renamed from: P */
    public static final int f24303P = 60;

    /* renamed from: Q */
    public static final int f24304Q = 2;

    /* renamed from: R */
    public static final int f24305R = 3;

    /* renamed from: S */
    public static final int f24306S = 4;

    /* renamed from: T */
    public static final int f24307T = 5;

    /* renamed from: U */
    public static final int f24308U = 0;

    /* renamed from: V */
    public static final int f24309V = 10;

    /* renamed from: A */
    public boolean f24310A;

    /* renamed from: B */
    public List<String> f24311B;

    /* renamed from: C */
    public String f24312C;

    /* renamed from: D */
    public String f24313D;

    /* renamed from: E */
    public boolean f24314E;

    /* renamed from: F */
    public Matrix f24315F;

    /* renamed from: G */
    public float[] f24316G;

    /* renamed from: H */
    public InterfaceC37729d f24317H;

    /* renamed from: I */
    public RectF f24318I;

    /* renamed from: J */
    public float f24319J;

    /* renamed from: K */
    public float f24320K;

    /* renamed from: L */
    public InterfaceC7571a f24321L;

    /* renamed from: a */
    public TextPaint f24322a;

    /* renamed from: b */
    public Paint f24323b;

    /* renamed from: c */
    public Paint f24324c;

    /* renamed from: d */
    public Paint f24325d;

    /* renamed from: e */
    public Paint f24326e;

    /* renamed from: f */
    public Paint f24327f;

    /* renamed from: g */
    public Rect f24328g;

    /* renamed from: h */
    public RectF f24329h;

    /* renamed from: i */
    public Rect f24330i;

    /* renamed from: j */
    public Rect f24331j;

    /* renamed from: k */
    public RectF f24332k;

    /* renamed from: l */
    public RectF f24333l;

    /* renamed from: m */
    public RectF f24334m;

    /* renamed from: n */
    public RectF f24335n;

    /* renamed from: o */
    public Bitmap f24336o;

    /* renamed from: p */
    public Bitmap f24337p;

    /* renamed from: q */
    public int f24338q;

    /* renamed from: r */
    public EditText f24339r;

    /* renamed from: s */
    public int f24340s;

    /* renamed from: t */
    public int f24341t;

    /* renamed from: u */
    public float f24342u;

    /* renamed from: v */
    public float f24343v;

    /* renamed from: w */
    public float f24344w;

    /* renamed from: x */
    public float f24345x;

    /* renamed from: y */
    public boolean f24346y;

    /* renamed from: z */
    public boolean f24347z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.TextStickerView$a */
    public interface InterfaceC7571a {
        void onEditClick(View view);
    }

    public TextStickerView(Context context) {
        super(context);
        this.f24322a = new TextPaint();
        this.f24323b = new Paint();
        this.f24324c = new Paint();
        this.f24325d = new Paint();
        this.f24326e = new Paint();
        this.f24327f = new Paint();
        this.f24328g = new Rect();
        this.f24329h = new RectF();
        this.f24330i = new Rect();
        this.f24331j = new Rect();
        this.f24332k = new RectF();
        this.f24333l = new RectF();
        this.f24334m = new RectF();
        this.f24335n = new RectF();
        this.f24338q = 2;
        this.f24340s = 0;
        this.f24341t = 0;
        this.f24342u = 0.0f;
        this.f24343v = 0.0f;
        this.f24344w = 0.0f;
        this.f24345x = 1.0f;
        this.f24346y = true;
        this.f24347z = true;
        this.f24310A = false;
        this.f24311B = new ArrayList(2);
        this.f24314E = false;
        this.f24316G = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24319J = 0.0f;
        this.f24320K = 0.0f;
        m28378i(context);
    }

    @Override // mc.InterfaceC37727b
    public Boolean getIsOperation() {
        return null;
    }

    /* renamed from: a */
    private boolean m28370a(float f11, float f12) {
        RectF rectF = this.f24318I;
        if (rectF == null) {
            return true;
        }
        return rectF.contains(f11, f12);
    }

    /* renamed from: b */
    public void m28371b() {
        EditText editText = this.f24339r;
        if (editText != null) {
            editText.setText((CharSequence) null);
        }
        this.f24311B.clear();
        setText(null);
    }

    /* renamed from: c */
    public final RectF m28372c(Rect rect) {
        RectF rectF = new RectF(rect);
        rectF.left -= C6514d.m23592a(getContext(), 4.0f);
        rectF.top -= 0.0f;
        rectF.right += C6514d.m23592a(getContext(), 6.0f);
        rectF.bottom += C6514d.m23592a(getContext(), 5.0f);
        return rectF;
    }

    /* renamed from: e */
    public final void m28374e(Canvas canvas) {
        m28375f(canvas, this.f24340s, this.f24341t, this.f24345x, this.f24344w);
    }

    /* renamed from: f */
    public void m28375f(Canvas canvas, int i11, int i12, float f11, float f12) {
        List<String> list = this.f24311B;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f24328g.set(0, 0, 0, 0);
        Rect rect = new Rect();
        int iMax = 0;
        for (int i13 = 0; i13 < this.f24311B.size(); i13++) {
            String str = this.f24311B.get(i13);
            this.f24322a.getTextBounds(str, 0, str.length(), rect);
            iMax = Math.max(60, rect.height());
            if (rect.height() <= 0) {
                rect.set(0, 0, 0, iMax);
            }
            C40275f.m163539a(this.f24328g, rect, 10);
        }
        Rect rect2 = this.f24328g;
        rect2.offset(i11 - (rect2.width() >> 1), i12 - iMax);
        RectF rectF = this.f24329h;
        Rect rect3 = this.f24328g;
        rectF.set(rect3.left - 32, rect3.top - 32, rect3.right + 32, rect3.bottom + 32);
        C40275f.m163542d(this.f24329h, f11);
        canvas.save();
        canvas.scale(f11, f11, this.f24329h.centerX(), this.f24329h.centerY());
        canvas.rotate(f12, this.f24329h.centerX(), this.f24329h.centerY());
        m28376g(canvas);
        for (int i14 = 0; i14 < this.f24311B.size(); i14++) {
            canvas.drawText(this.f24311B.get(i14), i11 - (this.f24328g.width() >> 1), i12, this.f24322a);
            i12 += iMax + 10;
        }
        canvas.restore();
    }

    public float getRotateAngle() {
        return this.f24344w;
    }

    public float getScale() {
        return this.f24345x;
    }

    public String getText() {
        return this.f24313D;
    }

    public int getTextBgColor() {
        return this.f24327f.getColor();
    }

    public int getTextColor() {
        TextPaint textPaint = this.f24322a;
        return textPaint != null ? textPaint.getColor() : SupportMenu.CATEGORY_MASK;
    }

    /* renamed from: i */
    public final void m28378i(Context context) {
        this.f24323b.setColor(Color.parseColor("#66ff0000"));
        this.f24336o = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C7489R.drawable.image_edit_sticker_delete);
        this.f24337p = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C7489R.drawable.image_edit_sticker_rotate);
        this.f24330i.set(0, 0, this.f24336o.getWidth(), this.f24336o.getHeight());
        this.f24331j.set(0, 0, this.f24337p.getWidth(), this.f24337p.getWidth());
        this.f24334m = new RectF(0.0f, 0.0f, this.f24336o.getWidth(), this.f24336o.getHeight());
        this.f24335n = new RectF(0.0f, 0.0f, this.f24337p.getWidth(), this.f24337p.getWidth());
        this.f24332k = new RectF(0.0f, 0.0f, 12.0f, 12.0f);
        this.f24333l = new RectF(0.0f, 0.0f, 12.0f, 12.0f);
        this.f24322a.setColor(-1);
        this.f24322a.setTextAlign(Paint.Align.CENTER);
        this.f24322a.setTextSize(50.0f);
        this.f24322a.setAntiAlias(true);
        this.f24322a.setTextAlign(Paint.Align.LEFT);
        this.f24324c.setColor(-1);
        this.f24324c.setStyle(Paint.Style.STROKE);
        this.f24324c.setShadowLayer(6.0f, 1.0f, 1.0f, -7829368);
        this.f24324c.setAntiAlias(true);
        this.f24324c.setStrokeWidth(4.0f);
        this.f24325d.setColor(-1);
        Paint paint = this.f24325d;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f24325d.setShadowLayer(6.0f, 1.0f, 1.0f, -7829368);
        this.f24325d.setAntiAlias(true);
        this.f24326e.setAntiAlias(true);
        this.f24327f.setAntiAlias(true);
        this.f24327f.setStyle(style);
    }

    /* renamed from: j */
    public boolean m28379j() {
        return this.f24310A;
    }

    /* renamed from: k */
    public boolean m28380k() {
        return this.f24347z;
    }

    /* renamed from: l */
    public void m28381l() {
        if (TextUtils.isEmpty(this.f24312C)) {
            return;
        }
        this.f24311B.clear();
        Collections.addAll(this.f24311B, this.f24312C.split("\n"));
    }

    /* renamed from: n */
    public void m28383n(Matrix matrix, RectF rectF) {
        this.f24315F = matrix;
        this.f24318I = rectF;
        matrix.getValues(this.f24316G);
        postInvalidate();
    }

    /* renamed from: o */
    public void m28384o(float f11, float f12) {
        float fCenterX = this.f24329h.centerX();
        float fCenterY = this.f24329h.centerY();
        float fCenterX2 = this.f24335n.centerX();
        float fCenterY2 = this.f24335n.centerY();
        float f13 = f11 + fCenterX2;
        float f14 = f12 + fCenterY2;
        float f15 = fCenterX2 - fCenterX;
        float f16 = fCenterY2 - fCenterY;
        float f17 = f13 - fCenterX;
        float f18 = f14 - fCenterY;
        float fSqrt = (float) Math.sqrt((f15 * f15) + (f16 * f16));
        float fSqrt2 = (float) Math.sqrt((f17 * f17) + (f18 * f18));
        float f19 = fSqrt2 / fSqrt;
        this.f24345x *= f19;
        float fWidth = this.f24329h.width();
        float f21 = this.f24345x;
        if (fWidth * f21 < 70.0f) {
            this.f24345x = f21 / f19;
            return;
        }
        double d11 = ((f15 * f17) + (f16 * f18)) / (fSqrt * fSqrt2);
        if (d11 > 1.0d || d11 < -1.0d) {
            return;
        }
        this.f24344w += ((f15 * f18) - (f17 * f16) > 0.0f ? 1 : -1) * ((float) Math.toDegrees(Math.acos(d11)));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC37729d interfaceC37729d;
        boolean z11 = this.f24314E;
        if (!z11) {
            return z11;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        float fAbs = Math.abs(this.f24316G[2]) + x11;
        float[] fArr = this.f24316G;
        float f11 = (int) (fAbs / fArr[0]);
        float fAbs2 = (int) ((Math.abs(fArr[5]) + y11) / this.f24316G[4]);
        if (!m28370a(f11, fAbs2)) {
            InterfaceC37729d interfaceC37729d2 = this.f24317H;
            if (interfaceC37729d2 != null) {
                interfaceC37729d2.mo28141b();
            }
            return false;
        }
        if (action == 0) {
            if (this.f24334m.contains(f11, fAbs2)) {
                this.f24347z = true;
                this.f24338q = 5;
            } else {
                if (this.f24335n.contains(f11, fAbs2)) {
                    this.f24347z = true;
                    this.f24338q = 4;
                    this.f24342u = this.f24335n.centerX();
                    this.f24343v = this.f24335n.centerY();
                } else if (this.f24329h.contains(f11, fAbs2)) {
                    InterfaceC37729d interfaceC37729d3 = this.f24317H;
                    if (interfaceC37729d3 != null) {
                        interfaceC37729d3.mo28140a();
                    }
                    this.f24319J = motionEvent.getX();
                    this.f24320K = motionEvent.getY();
                    this.f24347z = true;
                    this.f24338q = 3;
                    this.f24342u = f11;
                    this.f24343v = fAbs2;
                } else {
                    this.f24347z = false;
                    invalidate();
                }
                zOnTouchEvent = true;
            }
            if (this.f24338q == 5) {
                this.f24338q = 2;
                m28371b();
                invalidate();
            }
            return zOnTouchEvent;
        }
        if (action != 1) {
            if (action == 2) {
                int i11 = this.f24338q;
                if (i11 != 3) {
                    if (i11 == 4) {
                        this.f24338q = 4;
                        m28384o(f11 - this.f24342u, fAbs2 - this.f24343v);
                        invalidate();
                        this.f24342u = f11;
                        this.f24343v = fAbs2;
                    }
                    return true;
                }
                if ((Math.abs(motionEvent.getX() - this.f24319J) > 10.0f || Math.abs(motionEvent.getY() - this.f24320K) > 10.0f) && (interfaceC37729d = this.f24317H) != null) {
                    interfaceC37729d.mo28142c();
                }
                this.f24338q = 3;
                float f12 = f11 - this.f24342u;
                float f13 = fAbs2 - this.f24343v;
                this.f24340s = (int) (this.f24340s + f12);
                this.f24341t = (int) (this.f24341t + f13);
                invalidate();
                this.f24342u = f11;
                this.f24343v = fAbs2;
                return true;
            }
            if (action != 3) {
                return zOnTouchEvent;
            }
        }
        InterfaceC37729d interfaceC37729d4 = this.f24317H;
        if (interfaceC37729d4 != null) {
            interfaceC37729d4.mo28141b();
        }
        if (this.f24347z && motionEvent.getX() - this.f24319J < 10.0f && Math.abs(motionEvent.getY() - this.f24320K) < 10.0f) {
            this.f24321L.onEditClick(this);
        }
        this.f24338q = 2;
        return false;
    }

    public void setAutoNewline(boolean z11) {
        if (this.f24310A != z11) {
            this.f24310A = z11;
            postInvalidate();
        }
    }

    public void setEditText(EditText editText) {
        this.f24339r = editText;
    }

    @Override // mc.InterfaceC37727b
    public void setIsOperation(boolean z11) {
        this.f24314E = z11;
    }

    public void setOnEditClickListener(InterfaceC7571a interfaceC7571a) {
        this.f24321L = interfaceC7571a;
    }

    public void setOnViewTouthListener(InterfaceC37729d interfaceC37729d) {
        this.f24317H = interfaceC37729d;
    }

    public void setShowHelpBox(boolean z11) {
        this.f24347z = z11;
    }

    public void setTextBgColor(int i11) {
        this.f24327f.setColor(i11);
        invalidate();
    }

    public void setTextColor(int i11) {
        this.f24322a.setColor(i11);
        invalidate();
    }

    /* renamed from: d */
    public final void m28373d(Canvas canvas) {
        m28374e(canvas);
        int iWidth = ((int) this.f24334m.width()) >> 1;
        RectF rectF = this.f24334m;
        RectF rectF2 = this.f24329h;
        float f11 = iWidth;
        rectF.offsetTo(rectF2.right - f11, rectF2.top - f11);
        RectF rectF3 = this.f24335n;
        RectF rectF4 = this.f24329h;
        rectF3.offsetTo(rectF4.right - f11, rectF4.bottom - f11);
        C40275f.m163541c(this.f24334m, this.f24329h.centerX(), this.f24329h.centerY(), this.f24344w);
        C40275f.m163541c(this.f24335n, this.f24329h.centerX(), this.f24329h.centerY(), this.f24344w);
        if (!this.f24347z) {
            return;
        }
        canvas.save();
        canvas.rotate(this.f24344w, this.f24329h.centerX(), this.f24329h.centerY());
        canvas.drawRect(this.f24329h, this.f24324c);
        RectF rectF5 = this.f24332k;
        RectF rectF6 = this.f24329h;
        float f12 = rectF6.left;
        float f13 = rectF6.top;
        rectF5.set(f12 - 6.0f, f13 - 6.0f, f12 + 6.0f, f13 + 6.0f);
        RectF rectF7 = this.f24333l;
        RectF rectF8 = this.f24329h;
        float f14 = rectF8.left;
        float f15 = rectF8.bottom;
        rectF7.set(f14 - 6.0f, f15 - 6.0f, f14 + 6.0f, f15 + 6.0f);
        canvas.drawRoundRect(this.f24332k, 2.0f, 2.0f, this.f24325d);
        canvas.drawRoundRect(this.f24333l, 2.0f, 2.0f, this.f24325d);
        canvas.restore();
        canvas.drawBitmap(this.f24336o, this.f24330i, this.f24334m, this.f24326e);
        canvas.drawBitmap(this.f24337p, this.f24331j, this.f24335n, this.f24326e);
    }

    /* renamed from: g */
    public final void m28376g(Canvas canvas) {
        float fM23592a = (int) C6514d.m23592a(getContext(), 4.0f);
        canvas.drawRoundRect(m28372c(this.f24328g), fM23592a, fM23592a, this.f24327f);
    }

    /* renamed from: h */
    public final String m28377h(String str) {
        int length;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iBreakText = this.f24322a.breakText(str.replace(" ", ""), true, getResources().getDisplayMetrics().widthPixels - 160, null);
        if (iBreakText <= 0 || iBreakText == str.length()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < str.length()) {
            int i12 = i11 + iBreakText;
            if (i12 > str.length()) {
                length = str.length();
            } else {
                length = i12;
            }
            sb2.append(str.substring(i11, length));
            sb2.append("\n");
            i11 = i12;
        }
        return sb2.toString();
    }

    /* renamed from: m */
    public void m28382m() {
        this.f24340s = getMeasuredWidth() / 2;
        this.f24341t = getMeasuredHeight() / 2;
        this.f24344w = 0.0f;
        this.f24345x = 1.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (TextUtils.isEmpty(this.f24312C)) {
            return;
        }
        m28381l();
        canvas.concat(this.f24315F);
        m28373d(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.f24346y) {
            this.f24346y = false;
            m28382m();
        }
    }

    public void setText(String str) {
        this.f24312C = m28377h(str);
        this.f24313D = str;
        invalidate();
    }

    public TextStickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24322a = new TextPaint();
        this.f24323b = new Paint();
        this.f24324c = new Paint();
        this.f24325d = new Paint();
        this.f24326e = new Paint();
        this.f24327f = new Paint();
        this.f24328g = new Rect();
        this.f24329h = new RectF();
        this.f24330i = new Rect();
        this.f24331j = new Rect();
        this.f24332k = new RectF();
        this.f24333l = new RectF();
        this.f24334m = new RectF();
        this.f24335n = new RectF();
        this.f24338q = 2;
        this.f24340s = 0;
        this.f24341t = 0;
        this.f24342u = 0.0f;
        this.f24343v = 0.0f;
        this.f24344w = 0.0f;
        this.f24345x = 1.0f;
        this.f24346y = true;
        this.f24347z = true;
        this.f24310A = false;
        this.f24311B = new ArrayList(2);
        this.f24314E = false;
        this.f24316G = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24319J = 0.0f;
        this.f24320K = 0.0f;
        m28378i(context);
    }

    public TextStickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24322a = new TextPaint();
        this.f24323b = new Paint();
        this.f24324c = new Paint();
        this.f24325d = new Paint();
        this.f24326e = new Paint();
        this.f24327f = new Paint();
        this.f24328g = new Rect();
        this.f24329h = new RectF();
        this.f24330i = new Rect();
        this.f24331j = new Rect();
        this.f24332k = new RectF();
        this.f24333l = new RectF();
        this.f24334m = new RectF();
        this.f24335n = new RectF();
        this.f24338q = 2;
        this.f24340s = 0;
        this.f24341t = 0;
        this.f24342u = 0.0f;
        this.f24343v = 0.0f;
        this.f24344w = 0.0f;
        this.f24345x = 1.0f;
        this.f24346y = true;
        this.f24347z = true;
        this.f24310A = false;
        this.f24311B = new ArrayList(2);
        this.f24314E = false;
        this.f24316G = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f24319J = 0.0f;
        this.f24320K = 0.0f;
        m28378i(context);
    }
}

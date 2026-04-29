package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import h80.C33605b;
import i80.InterfaceC33878b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ClipPagerTitleView extends View implements InterfaceC33878b {

    /* renamed from: a */
    public String f140166a;

    /* renamed from: b */
    public int f140167b;

    /* renamed from: c */
    public int f140168c;

    /* renamed from: d */
    public boolean f140169d;

    /* renamed from: e */
    public float f140170e;

    /* renamed from: f */
    public Paint f140171f;

    /* renamed from: g */
    public Rect f140172g;

    /* renamed from: e */
    private void m156269e(Context context) {
        int iM135900a = C33605b.m135900a(context, 16.0d);
        Paint paint = new Paint(1);
        this.f140171f = paint;
        paint.setTextSize(iM135900a);
        int iM135900a2 = C33605b.m135900a(context, 10.0d);
        setPadding(iM135900a2, 0, iM135900a2, 0);
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: a */
    public void mo27499a(int i11, int i12, float f11, boolean z11) {
        this.f140169d = z11;
        this.f140170e = f11;
        invalidate();
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: d */
    public void mo27500d(int i11, int i12, float f11, boolean z11) {
        this.f140169d = !z11;
        this.f140170e = 1.0f - f11;
        invalidate();
    }

    /* renamed from: g */
    public final void m156271g() {
        Paint paint = this.f140171f;
        String str = this.f140166a;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f140172g);
    }

    public int getClipColor() {
        return this.f140168c;
    }

    @Override // i80.InterfaceC33878b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f140171f.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // i80.InterfaceC33878b
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.f140172g.width() / 2);
    }

    @Override // i80.InterfaceC33878b
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.f140172g.width() / 2);
    }

    @Override // i80.InterfaceC33878b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f140171f.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.f140166a;
    }

    public int getTextColor() {
        return this.f140167b;
    }

    public float getTextSize() {
        return this.f140171f.getTextSize();
    }

    public void setClipColor(int i11) {
        this.f140168c = i11;
        invalidate();
    }

    public void setText(String str) {
        this.f140166a = str;
        requestLayout();
    }

    public void setTextColor(int i11) {
        this.f140167b = i11;
        invalidate();
    }

    public void setTextSize(float f11) {
        this.f140171f.setTextSize(f11);
        requestLayout();
    }

    public ClipPagerTitleView(Context context) {
        super(context);
        this.f140172g = new Rect();
        m156269e(context);
    }

    /* renamed from: f */
    public final int m156270f(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                return size;
            }
            return this.f140172g.height() + getPaddingTop() + getPaddingBottom();
        }
        return Math.min(this.f140172g.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    /* renamed from: h */
    public final int m156272h(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                return size;
            }
            return this.f140172g.width() + getPaddingLeft() + getPaddingRight();
        }
        return Math.min(this.f140172g.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width = (getWidth() - this.f140172g.width()) / 2;
        Paint.FontMetrics fontMetrics = this.f140171f.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f140171f.setColor(this.f140167b);
        float f11 = width;
        float f12 = height;
        canvas.drawText(this.f140166a, f11, f12, this.f140171f);
        canvas.save();
        if (this.f140169d) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.f140170e, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.f140170e), 0.0f, getWidth(), getHeight());
        }
        this.f140171f.setColor(this.f140168c);
        canvas.drawText(this.f140166a, f11, f12, this.f140171f);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        m156271g();
        setMeasuredDimension(m156272h(i11), m156270f(i12));
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: b */
    public void mo79948b(int i11, int i12) {
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: c */
    public void mo79949c(int i11, int i12) {
    }
}

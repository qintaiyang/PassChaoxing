package com.chaoxing.mobile.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SlipButton extends View {

    /* renamed from: A */
    public int f86446A;

    /* renamed from: B */
    public int f86447B;

    /* renamed from: a */
    public String f86448a;

    /* renamed from: b */
    public boolean f86449b;

    /* renamed from: c */
    public boolean f86450c;

    /* renamed from: d */
    public boolean f86451d;

    /* renamed from: e */
    public boolean f86452e;

    /* renamed from: f */
    public float f86453f;

    /* renamed from: g */
    public float f86454g;

    /* renamed from: h */
    public boolean f86455h;

    /* renamed from: i */
    public InterfaceC23398a f86456i;

    /* renamed from: j */
    public boolean f86457j;

    /* renamed from: k */
    public Bitmap f86458k;

    /* renamed from: l */
    public Rect f86459l;

    /* renamed from: m */
    public Rect f86460m;

    /* renamed from: n */
    public Rect f86461n;

    /* renamed from: o */
    public Rect f86462o;

    /* renamed from: p */
    public Rect f86463p;

    /* renamed from: q */
    public int f86464q;

    /* renamed from: r */
    public int f86465r;

    /* renamed from: s */
    public int f86466s;

    /* renamed from: t */
    public int f86467t;

    /* renamed from: u */
    public int f86468u;

    /* renamed from: v */
    public int f86469v;

    /* renamed from: w */
    public int f86470w;

    /* renamed from: x */
    public int f86471x;

    /* renamed from: y */
    public int f86472y;

    /* renamed from: z */
    public int f86473z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.SlipButton$a */
    public interface InterfaceC23398a {
        /* renamed from: a */
        void m93832a(String strName, boolean CheckState);
    }

    public SlipButton(Context context) {
        super(context);
        this.f86449b = true;
        this.f86450c = false;
        this.f86451d = false;
        this.f86452e = false;
        this.f86453f = 0.0f;
        this.f86454g = 0.0f;
        this.f86455h = false;
        this.f86457j = false;
        this.f86464q = 86;
        this.f86465r = 36;
        this.f86466s = 60;
        this.f86467t = 26;
        this.f86468u = 146;
        this.f86446A = 18;
        m93830b();
    }

    private void getBtnBg() {
        Canvas canvas = new Canvas(this.f86458k);
        Paint paint = new Paint();
        paint.setARGB(255, 0, 160, 222);
        canvas.drawRect(this.f86459l, paint);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(this.f86447B);
        textPaint.setAntiAlias(true);
        textPaint.setFakeBoldText(true);
        textPaint.measureText("H");
        textPaint.setShadowLayer(2.0f, 2.0f, 2.0f, 4210752);
        textPaint.setColor(-1);
        Rect rect = new Rect();
        int i11 = this.f86471x;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout("ON", textPaint, i11, alignment, 1.0f, 0.0f, false);
        staticLayout.getLineBounds(0, rect);
        canvas.save();
        canvas.translate(0.0f, (this.f86470w - rect.height()) / 2);
        staticLayout.draw(canvas);
        canvas.restore();
        paint.setARGB(255, 180, 180, 180);
        canvas.drawRect(this.f86460m, paint);
        StaticLayout staticLayout2 = new StaticLayout("OFF", textPaint, this.f86471x, alignment, 1.0f, 0.0f, false);
        staticLayout2.getLineBounds(0, rect);
        canvas.save();
        canvas.translate(this.f86469v, (this.f86470w - rect.height()) / 2);
        staticLayout2.draw(canvas);
        canvas.restore();
        paint.setARGB(255, 222, 222, 222);
        canvas.drawRect(this.f86461n, paint);
    }

    /* renamed from: a */
    public void m93829a(String name, InterfaceC23398a l11) {
        this.f86448a = name;
        this.f86455h = true;
        this.f86456i = l11;
    }

    /* renamed from: c */
    public boolean m93831c() {
        return this.f86451d;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        int iWidth;
        float fWidth;
        if (this.f86450c) {
            this.f86454g = (this.f86459l.width() / 2) + 2;
            this.f86450c = false;
        }
        if (!this.f86452e) {
            iWidth = this.f86451d ? this.f86460m.left : this.f86459l.left;
        } else {
            if (this.f86454g < this.f86459l.width()) {
                fWidth = this.f86454g - (this.f86461n.width() / 2);
                if (fWidth >= 0.0f) {
                    fWidth = 0.0f;
                } else if (fWidth > this.f86459l.width() - (this.f86461n.width() / 2)) {
                    fWidth = this.f86459l.width() - (this.f86461n.width() / 2);
                }
                Rect rect = this.f86463p;
                Rect rect2 = this.f86462o;
                int i11 = (int) fWidth;
                rect.set(rect2.left - i11, 0, rect2.right - i11, rect2.bottom);
                canvas.drawBitmap(this.f86458k, this.f86463p, this.f86459l, (Paint) null);
            }
            iWidth = this.f86459l.width() - (this.f86461n.width() / 2);
        }
        fWidth = iWidth;
        if (fWidth >= 0.0f) {
        }
        Rect rect3 = this.f86463p;
        Rect rect22 = this.f86462o;
        int i112 = (int) fWidth;
        rect3.set(rect22.left - i112, 0, rect22.right - i112, rect22.bottom);
        canvas.drawBitmap(this.f86458k, this.f86463p, this.f86459l, (Paint) null);
    }

    public void setChecked(boolean fl2) {
        if (fl2) {
            this.f86450c = true;
            this.f86451d = true;
            this.f86454g = (this.f86459l.width() / 2) + 2;
        } else {
            this.f86450c = false;
            this.f86451d = false;
            this.f86454g = 0.0f;
        }
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean b11) {
        if (b11) {
            this.f86449b = true;
        } else {
            this.f86449b = false;
        }
    }

    /* renamed from: b */
    public final void m93830b() {
        this.f86469v = (int) C6514d.m23592a(getContext(), this.f86464q);
        this.f86470w = (int) C6514d.m23592a(getContext(), this.f86465r);
        this.f86471x = (int) C6514d.m23592a(getContext(), this.f86466s);
        this.f86472y = (int) C6514d.m23592a(getContext(), this.f86467t);
        this.f86473z = (int) C6514d.m23592a(getContext(), this.f86468u);
        this.f86447B = (int) C6514d.m23595d(getContext(), this.f86446A);
        this.f86459l = new Rect(0, 0, this.f86473z / 2, this.f86470w);
        int i11 = this.f86471x;
        this.f86461n = new Rect(i11, 0, this.f86472y + i11, this.f86470w);
        int i12 = this.f86473z;
        this.f86460m = new Rect(i12 / 2, 0, i12, this.f86470w);
        this.f86462o = new Rect(this.f86471x, 0, this.f86473z, this.f86470w);
        this.f86458k = Bitmap.createBitmap(this.f86473z, this.f86470w, Bitmap.Config.ARGB_8888);
        getBtnBg();
        this.f86463p = new Rect();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean z11;
        super.onTouchEvent(event);
        if (!this.f86449b) {
            return false;
        }
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x11 = event.getX();
                    this.f86454g = x11;
                    if (Math.abs(x11 - this.f86453f) > 10.0f) {
                        this.f86457j = true;
                    }
                }
            } else {
                this.f86452e = false;
                boolean z12 = this.f86451d;
                if (!this.f86457j) {
                    this.f86451d = !z12;
                } else if (event.getX() >= this.f86459l.width() / 2) {
                    this.f86451d = true;
                } else {
                    this.f86451d = false;
                }
                if (this.f86455h && z12 != (z11 = this.f86451d)) {
                    this.f86456i.m93832a(this.f86448a, z11);
                }
            }
        } else {
            if (event.getX() > this.f86459l.width() || event.getY() > this.f86459l.height()) {
                return false;
            }
            this.f86452e = true;
            this.f86453f = 0.0f;
            this.f86454g = 0.0f;
            this.f86457j = false;
        }
        invalidate();
        return true;
    }

    public SlipButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86449b = true;
        this.f86450c = false;
        this.f86451d = false;
        this.f86452e = false;
        this.f86453f = 0.0f;
        this.f86454g = 0.0f;
        this.f86455h = false;
        this.f86457j = false;
        this.f86464q = 86;
        this.f86465r = 36;
        this.f86466s = 60;
        this.f86467t = 26;
        this.f86468u = 146;
        this.f86446A = 18;
        m93830b();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }
}

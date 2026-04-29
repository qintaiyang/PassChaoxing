package com.chaoxing.bookshelf.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.chaoxing.android.util.C6514d;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.noties.markwon.image.C34306j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewBookShelfProgressBar extends ProgressBar {

    /* renamed from: a */
    public Context f20755a;

    /* renamed from: b */
    public int f20756b;

    /* renamed from: c */
    public int f20757c;

    /* renamed from: d */
    public int f20758d;

    /* renamed from: e */
    public RectF f20759e;

    /* renamed from: f */
    public Bitmap f20760f;

    /* renamed from: g */
    public Paint f20761g;

    /* renamed from: h */
    public Paint f20762h;

    /* renamed from: i */
    public Paint f20763i;

    /* renamed from: j */
    public Rect f20764j;

    /* renamed from: k */
    public float f20765k;

    /* renamed from: l */
    public float f20766l;

    /* renamed from: m */
    public boolean f20767m;

    /* renamed from: n */
    public boolean f20768n;

    /* renamed from: o */
    public int f20769o;

    public ViewBookShelfProgressBar(Context context) {
        super(context);
        this.f20764j = new Rect();
        this.f20769o = 6;
        m24345a(context);
    }

    /* renamed from: a */
    public final void m24345a(Context context) {
        this.f20755a = context;
        setBackgroundColor(0);
        this.f20760f = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), C25727R.drawable.ic_book_shlef_progress_pause);
    }

    /* renamed from: b */
    public final void m24346b() {
        Paint paint = new Paint();
        this.f20761g = paint;
        paint.setAntiAlias(true);
        this.f20761g.setARGB(128, 0, 0, 0);
        this.f20761g.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f20762h = paint2;
        paint2.setAntiAlias(true);
        this.f20762h.setColor(-1);
        this.f20762h.setStyle(Paint.Style.STROKE);
        this.f20762h.setStrokeWidth(this.f20757c);
        Paint paint3 = new Paint();
        this.f20763i = paint3;
        paint3.setAntiAlias(true);
        this.f20763i.setColor(-1);
        Paint paint4 = this.f20763i;
        Context context = this.f20755a;
        paint4.setTextSize(C6514d.m23595d(context, C6514d.m23595d(context, this.f20769o)));
        this.f20763i.setTextAlign(Paint.Align.LEFT);
    }

    /* renamed from: c */
    public boolean m24347c() {
        return this.f20767m;
    }

    /* renamed from: d */
    public boolean m24348d() {
        return this.f20768n;
    }

    @Override // android.widget.ProgressBar
    public int getProgress() {
        return (int) this.f20765k;
    }

    public int getTextSize() {
        return this.f20769o;
    }

    public void setLoading(boolean loading) {
        this.f20767m = loading;
        invalidate();
    }

    public void setProgress(float progress) {
        this.f20765k = progress;
        if (this.f20768n) {
            this.f20766l = progress;
        } else {
            this.f20766l = (int) progress;
        }
        float f11 = this.f20766l;
        if (f11 < 0.0f) {
            this.f20766l = 0.0f;
        } else if (f11 > 100.0f) {
            this.f20766l = 100.0f;
        }
        invalidate();
    }

    public void setTextSize(int textSize) {
        this.f20769o = textSize;
        invalidate();
    }

    public void setUseDecimal(boolean useDecimal) {
        this.f20768n = useDecimal;
        invalidate();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        String str;
        super.onDraw(canvas);
        canvas.drawColor(0);
        int i11 = this.f20756b;
        canvas.drawCircle(i11 / 2, i11 / 2, this.f20758d, this.f20761g);
        canvas.drawArc(this.f20759e, -90.0f, this.f20766l * 3.6f, false, this.f20762h);
        if (!m24347c()) {
            canvas.drawBitmap(this.f20760f, (this.f20756b - r12.getWidth()) / 2, (this.f20756b - this.f20760f.getHeight()) / 2, (Paint) null);
            return;
        }
        if (this.f20768n) {
            str = this.f20766l + C34306j.f129810a;
        } else {
            str = ((int) this.f20766l) + C34306j.f129810a;
        }
        this.f20763i.getTextBounds(str, 0, str.length(), this.f20764j);
        canvas.drawText(str, (this.f20756b - this.f20764j.width()) / 2, (this.f20756b + this.f20764j.height()) / 2, this.f20763i);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        int iMin = Math.min(w11, h11);
        if (iMin <= 0) {
            this.f20756b = (int) C6514d.m23592a(this.f20755a, 40.0f);
        } else {
            this.f20756b = iMin;
        }
        int i11 = this.f20756b;
        if (i11 % 2 != 0) {
            this.f20756b = i11 - 1;
        }
        int iM23592a = (int) C6514d.m23592a(this.f20755a, 1.0f);
        this.f20757c = iM23592a;
        this.f20758d = (this.f20756b / 2) - iM23592a;
        int i12 = this.f20757c;
        int i13 = this.f20756b;
        this.f20759e = new RectF(i12, i12, i13 - i12, i13 - i12);
        m24346b();
    }

    public ViewBookShelfProgressBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f20764j = new Rect();
        this.f20769o = 6;
        m24345a(context);
    }
}

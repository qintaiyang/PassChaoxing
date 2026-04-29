package com.chaoxing.bookshelf.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class XCRoundRectImageView extends ImageView {

    /* renamed from: a */
    public final RectF f20770a;

    /* renamed from: b */
    public float f20771b;

    /* renamed from: c */
    public final Paint f20772c;

    /* renamed from: d */
    public final Paint f20773d;

    public XCRoundRectImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f20770a = new RectF();
        this.f20771b = 8.0f;
        this.f20772c = new Paint();
        this.f20773d = new Paint();
        m24349a();
    }

    /* renamed from: a */
    public final void m24349a() {
        this.f20772c.setAntiAlias(true);
        this.f20772c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f20773d.setAntiAlias(true);
        this.f20773d.setColor(-1);
        this.f20771b *= getResources().getDisplayMetrics().density;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.f20770a, this.f20773d, 31);
        RectF rectF = this.f20770a;
        float f11 = this.f20771b;
        canvas.drawRoundRect(rectF, f11, f11, this.f20773d);
        canvas.saveLayer(this.f20770a, this.f20772c, 31);
        super.draw(canvas);
        canvas.restore();
    }

    public void setRectAdius(float adius) {
        this.f20771b = adius;
        invalidate();
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        this.f20770a.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    public XCRoundRectImageView(Context context) {
        super(context);
        this.f20770a = new RectF();
        this.f20771b = 8.0f;
        this.f20772c = new Paint();
        this.f20773d = new Paint();
        m24349a();
    }
}

package com.chaoxing.ocr.p261ui.camera;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.chaoxing.ocr.p261ui.C23449R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OCRCameraLayout extends FrameLayout {

    /* renamed from: l */
    public static int f86806l = 0;

    /* renamed from: m */
    public static int f86807m = 1;

    /* renamed from: a */
    public int f86808a;

    /* renamed from: b */
    public View f86809b;

    /* renamed from: c */
    public View f86810c;

    /* renamed from: d */
    public View f86811d;

    /* renamed from: e */
    public View f86812e;

    /* renamed from: f */
    public int f86813f;

    /* renamed from: g */
    public int f86814g;

    /* renamed from: h */
    public int f86815h;

    /* renamed from: i */
    public int f86816i;

    /* renamed from: j */
    public Rect f86817j;

    /* renamed from: k */
    public Paint f86818k;

    public OCRCameraLayout(Context context) {
        super(context);
        this.f86808a = f86806l;
        setWillNotDraw(false);
        this.f86817j = new Rect();
        Paint paint = new Paint();
        this.f86818k = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f86818k.setColor(Color.argb(83, 0, 0, 0));
    }

    public void setOrientation(int i11) {
        if (this.f86808a == i11) {
            return;
        }
        this.f86808a = i11;
        requestLayout();
    }

    /* renamed from: a */
    public final void m94146a(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, C23449R.styleable.OCRCameraLayout, 0, 0);
        try {
            this.f86813f = typedArrayObtainStyledAttributes.getResourceId(C23449R.styleable.OCRCameraLayout_contentView, -1);
            this.f86814g = typedArrayObtainStyledAttributes.getResourceId(C23449R.styleable.OCRCameraLayout_centerView, -1);
            this.f86815h = typedArrayObtainStyledAttributes.getResourceId(C23449R.styleable.OCRCameraLayout_leftDownView, -1);
            this.f86816i = typedArrayObtainStyledAttributes.getResourceId(C23449R.styleable.OCRCameraLayout_rightUpView, -1);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f86809b = findViewById(this.f86813f);
        int i11 = this.f86814g;
        if (i11 != -1) {
            this.f86810c = findViewById(i11);
        }
        this.f86811d = findViewById(this.f86815h);
        this.f86812e = findViewById(this.f86816i);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawRect(this.f86817j, this.f86818k);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int width = getWidth();
        int height = getHeight();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f86811d.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f86812e.getLayoutParams();
        if (i13 < i14) {
            int i15 = (width * 4) / 3;
            int i16 = height - i15;
            this.f86809b.layout(i11, i12, i13, i15);
            Rect rect = this.f86817j;
            rect.left = 0;
            rect.top = i15;
            rect.right = width;
            rect.bottom = height;
            View view = this.f86810c;
            if (view != null) {
                int measuredWidth = (width - view.getMeasuredWidth()) / 2;
                int measuredHeight = ((i16 - this.f86810c.getMeasuredHeight()) / 2) + i15;
                View view2 = this.f86810c;
                view2.layout(measuredWidth, measuredHeight, view2.getMeasuredWidth() + measuredWidth, this.f86810c.getMeasuredHeight() + measuredHeight);
            }
            int i17 = marginLayoutParams.leftMargin;
            int measuredHeight2 = ((i16 - this.f86811d.getMeasuredHeight()) / 2) + i15;
            View view3 = this.f86811d;
            view3.layout(i17, measuredHeight2, view3.getMeasuredWidth() + i17, this.f86811d.getMeasuredHeight() + measuredHeight2);
            int measuredWidth2 = (width - this.f86812e.getMeasuredWidth()) - marginLayoutParams2.rightMargin;
            int measuredHeight3 = i15 + ((i16 - this.f86812e.getMeasuredHeight()) / 2);
            View view4 = this.f86812e;
            view4.layout(measuredWidth2, measuredHeight3, view4.getMeasuredWidth() + measuredWidth2, this.f86812e.getMeasuredHeight() + measuredHeight3);
            return;
        }
        int i18 = (height * 4) / 3;
        int i19 = width - i18;
        this.f86809b.layout(i11, i12, i18, height);
        Rect rect2 = this.f86817j;
        rect2.left = i18;
        rect2.top = 0;
        rect2.right = width;
        rect2.bottom = height;
        View view5 = this.f86810c;
        if (view5 != null) {
            int measuredWidth3 = ((i19 - view5.getMeasuredWidth()) / 2) + i18;
            int measuredHeight4 = (height - this.f86810c.getMeasuredHeight()) / 2;
            View view6 = this.f86810c;
            view6.layout(measuredWidth3, measuredHeight4, view6.getMeasuredWidth() + measuredWidth3, this.f86810c.getMeasuredHeight() + measuredHeight4);
        }
        int measuredWidth4 = ((i19 - this.f86811d.getMeasuredWidth()) / 2) + i18;
        int measuredHeight5 = (height - this.f86811d.getMeasuredHeight()) - marginLayoutParams.bottomMargin;
        View view7 = this.f86811d;
        view7.layout(measuredWidth4, measuredHeight5, view7.getMeasuredWidth() + measuredWidth4, this.f86811d.getMeasuredHeight() + measuredHeight5);
        int measuredWidth5 = i18 + ((i19 - this.f86812e.getMeasuredWidth()) / 2);
        int i21 = marginLayoutParams2.topMargin;
        View view8 = this.f86812e;
        view8.layout(measuredWidth5, i21, view8.getMeasuredWidth() + measuredWidth5, this.f86812e.getMeasuredHeight() + i21);
    }

    public OCRCameraLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86808a = f86806l;
        setWillNotDraw(false);
        this.f86817j = new Rect();
        Paint paint = new Paint();
        this.f86818k = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f86818k.setColor(Color.argb(83, 0, 0, 0));
        m94146a(attributeSet);
    }

    public OCRCameraLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f86808a = f86806l;
        setWillNotDraw(false);
        this.f86817j = new Rect();
        Paint paint = new Paint();
        this.f86818k = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f86818k.setColor(Color.argb(83, 0, 0, 0));
        m94146a(attributeSet);
    }
}

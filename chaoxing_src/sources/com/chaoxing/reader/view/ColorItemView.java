package com.chaoxing.reader.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.chaoxing.android.util.C6514d;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ColorItemView extends AppCompatRadioButton {

    /* renamed from: a */
    public int f89802a;

    /* renamed from: b */
    public String f89803b;

    /* renamed from: c */
    public int f89804c;

    /* renamed from: d */
    public Paint f89805d;

    /* renamed from: e */
    public Paint f89806e;

    /* renamed from: f */
    public int f89807f;

    public ColorItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f89802a = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.color_item_view);
        this.f89803b = typedArrayObtainStyledAttributes.getString(C25727R.styleable.color_item_view_text);
        m97358a();
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getColor() {
        return this.f89802a;
    }

    public void setColor(int color) {
        this.f89802a = color;
    }

    /* renamed from: a */
    private void m97358a() {
        this.f89807f = (int) C6514d.m23592a(getContext(), 3.0f);
        this.f89804c = Color.argb(128, 0, 0, 0);
        this.f89805d = new Paint();
        Paint paint = new Paint();
        this.f89806e = paint;
        paint.setFlags(1);
        this.f89805d.setAntiAlias(true);
        this.f89806e.setTextSize(C6514d.m23595d(getContext(), 14.0f));
        this.f89806e.setTextAlign(Paint.Align.CENTER);
        this.f89806e.setColor(Color.rgb(51, 51, 51));
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int iMin = Math.min(getWidth(), getHeight());
        int i11 = (iMin - this.f89807f) / 2;
        int i12 = iMin / 2;
        this.f89805d.setColor(this.f89802a);
        if (isChecked()) {
            this.f89805d.setStyle(Paint.Style.FILL_AND_STROKE);
            this.f89805d.setStrokeWidth(this.f89807f);
            float f11 = i12;
            float f12 = i11;
            canvas.drawCircle(f11, f11, f12, this.f89805d);
            this.f89805d.setStyle(Paint.Style.STROKE);
            this.f89805d.setColor(this.f89804c);
            canvas.drawCircle(f11, f11, f12, this.f89805d);
        } else {
            this.f89805d.setStyle(Paint.Style.FILL);
            float f13 = i12;
            canvas.drawCircle(f13, f13, i11, this.f89805d);
        }
        if (this.f89803b != null) {
            canvas.drawText(this.f89803b, i12, (int) (iMin + C6514d.m23592a(getContext(), 18.0f)), this.f89806e);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public ColorItemView(Context context) {
        super(context);
        this.f89802a = -1;
        m97358a();
    }

    public ColorItemView(Context context, int color) {
        super(context);
        this.f89802a = -1;
        setWidth((int) C6514d.m23592a(getContext(), 36.0f));
        setHeight((int) C6514d.m23592a(getContext(), 60.0f));
        this.f89802a = color;
        m97358a();
    }
}

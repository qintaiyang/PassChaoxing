package com.chaoxing.reader.pdz.booknote.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.reader.C23502R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteColorRadioButton extends AppCompatRadioButton {

    /* renamed from: a */
    public int f89159a;

    /* renamed from: b */
    public String f89160b;

    /* renamed from: c */
    public int f89161c;

    /* renamed from: d */
    public Paint f89162d;

    /* renamed from: e */
    public Paint f89163e;

    /* renamed from: f */
    public int f89164f;

    public NoteColorRadioButton(Context context) {
        this(context, null);
    }

    public NoteColorRadioButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C23502R.styleable.lib_reader_NoteColorButton);
            this.f89159a = typedArrayObtainStyledAttributes.getColor(C23502R.styleable.lib_reader_NoteColorButton_lib_reader_ncb_color, -1);
            this.f89160b = typedArrayObtainStyledAttributes.getString(C23502R.styleable.lib_reader_NoteColorButton_lib_reader_ncb_text);
            typedArrayObtainStyledAttributes.recycle();
        }
        m96489a();
    }

    public int getColor() {
        return this.f89159a;
    }

    public void setColor(int color) {
        this.f89159a = color;
    }

    /* renamed from: a */
    private void m96489a() {
        this.f89164f = (int) C6514d.m23592a(getContext(), 3.0f);
        this.f89161c = Color.argb(128, 0, 0, 0);
        this.f89162d = new Paint();
        Paint paint = new Paint();
        this.f89163e = paint;
        paint.setFlags(1);
        this.f89162d.setAntiAlias(true);
        this.f89163e.setTextSize(C6514d.m23595d(getContext(), 14.0f));
        this.f89163e.setTextAlign(Paint.Align.CENTER);
        this.f89163e.setColor(Color.rgb(51, 51, 51));
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int iMin = Math.min(getWidth(), getHeight());
        int i11 = (iMin - this.f89164f) / 2;
        int i12 = iMin / 2;
        this.f89162d.setColor(this.f89159a);
        if (isChecked()) {
            this.f89162d.setStyle(Paint.Style.FILL_AND_STROKE);
            this.f89162d.setStrokeWidth(this.f89164f);
            float f11 = i12;
            float f12 = i11;
            canvas.drawCircle(f11, f11, f12, this.f89162d);
            this.f89162d.setStyle(Paint.Style.STROKE);
            this.f89162d.setColor(this.f89161c);
            canvas.drawCircle(f11, f11, f12, this.f89162d);
        } else {
            this.f89162d.setStyle(Paint.Style.FILL);
            float f13 = i12;
            canvas.drawCircle(f13, f13, i11, this.f89162d);
        }
        if (this.f89160b != null) {
            canvas.drawText(this.f89160b, i12, (int) (iMin + C6514d.m23592a(getContext(), 18.0f)), this.f89163e);
        }
    }
}

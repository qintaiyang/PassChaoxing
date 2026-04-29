package com.chaoxing.aivoiceui.p176ui.chat.input;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5421R;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VoiceWaveView extends View {

    /* renamed from: j */
    public static final int f16386j = 60;

    /* renamed from: a */
    public int f16387a;

    /* renamed from: b */
    public int f16388b;

    /* renamed from: c */
    public int f16389c;

    /* renamed from: d */
    public int f16390d;

    /* renamed from: e */
    public int f16391e;

    /* renamed from: f */
    public int f16392f;

    /* renamed from: g */
    public float f16393g;

    /* renamed from: h */
    public final Paint f16394h;

    /* renamed from: i */
    public float[] f16395i;

    public VoiceWaveView(Context context) {
        this(context, null);
    }

    public VoiceWaveView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m17883a(Canvas canvas) {
        int i9 = this.f16391e / 2;
        for (int i10 = 0; i10 < this.f16388b; i10++) {
            float height = (getHeight() / 2.0f) - i9;
            int paddingLeft = getPaddingLeft();
            int i11 = this.f16389c;
            float f10 = paddingLeft + ((this.f16392f + i11) * i10);
            float f11 = this.f16393g;
            canvas.drawRoundRect(f10, height, f10 + i11, height + (i9 * 2), f11, f11, this.f16394h);
        }
    }

    /* renamed from: b */
    public final void m17884b() {
        this.f16395i = new float[this.f16388b];
        this.f16394h.setStyle(Paint.Style.FILL);
        this.f16394h.setColor(this.f16387a);
    }

    /* renamed from: c */
    public final void m17885c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5421R.styleable.cxai_VoiceWaveView);
        this.f16387a = typedArrayObtainStyledAttributes.getColor(C5421R.styleable.cxai_VoiceWaveView_wave_color, -16776961);
        this.f16388b = typedArrayObtainStyledAttributes.getInt(C5421R.styleable.cxai_VoiceWaveView_wave_lines, 15);
        this.f16389c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5421R.styleable.cxai_VoiceWaveView_wave_width, 9);
        this.f16390d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5421R.styleable.cxai_VoiceWaveView_wave_max_height, 48);
        this.f16391e = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5421R.styleable.cxai_VoiceWaveView_wave_min_height, 24);
        this.f16392f = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5421R.styleable.cxai_VoiceWaveView_wave_gap, 9);
        this.f16393g = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5421R.styleable.cxai_VoiceWaveView_wave_radius, 9);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        float[] fArr = this.f16395i;
        if (fArr == null || fArr.length == 0) {
            m17883a(canvas);
            return;
        }
        int length = (int) ((fArr.length * 1.0f) / this.f16388b);
        for (int i9 = 0; i9 < this.f16388b; i9++) {
            int length2 = i9 * length;
            float[] fArr2 = this.f16395i;
            if (length2 >= fArr2.length) {
                length2 = fArr2.length - 1;
            }
            float f10 = this.f16391e + (fArr2[length2] * (this.f16390d - r4));
            float height = (getHeight() / 2.0f) - (f10 / 2.0f);
            int paddingLeft = getPaddingLeft();
            int i10 = this.f16389c;
            float f11 = paddingLeft + ((this.f16392f + i10) * i9);
            float f12 = this.f16393g;
            canvas.drawRoundRect(f11, height, f11 + i10, height + f10, f12, f12, this.f16394h);
        }
    }

    public void setVoiceDb(int i9) {
        Random random = new Random();
        int iMin = Math.min(60, Math.max(5, i9 - 40));
        int i10 = 0;
        while (true) {
            float[] fArr = this.f16395i;
            if (i10 >= fArr.length) {
                postInvalidate();
                return;
            } else {
                fArr[i10] = (random.nextInt(iMin) * 1.0f) / 60.0f;
                i10++;
            }
        }
    }

    public VoiceWaveView(Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16394h = new Paint(1);
        m17885c(context, attributeSet);
        m17884b();
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        if (mode != 1073741824) {
            if (mode == Integer.MIN_VALUE) {
                int paddingLeft = getPaddingLeft() + getPaddingRight();
                int i11 = this.f16388b;
                size = Math.min(paddingLeft + (this.f16389c * i11) + ((i11 - 1) * this.f16392f), size);
            } else {
                size = 0;
            }
        }
        if (mode2 != 1073741824) {
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(getPaddingTop() + getPaddingBottom() + this.f16390d, size2);
            } else {
                size2 = 0;
            }
        }
        setMeasuredDimension(size, size2);
    }
}

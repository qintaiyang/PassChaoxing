package com.chaoxing.aivoiceui.p209ui.chat.input;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5947R;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VoiceWaveView extends View {

    /* renamed from: j */
    public static final int f18113j = 60;

    /* renamed from: a */
    public int f18114a;

    /* renamed from: b */
    public int f18115b;

    /* renamed from: c */
    public int f18116c;

    /* renamed from: d */
    public int f18117d;

    /* renamed from: e */
    public int f18118e;

    /* renamed from: f */
    public int f18119f;

    /* renamed from: g */
    public float f18120g;

    /* renamed from: h */
    public final Paint f18121h;

    /* renamed from: i */
    public float[] f18122i;

    public VoiceWaveView(Context context) {
        this(context, null);
    }

    public VoiceWaveView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m21134a(Canvas canvas) {
        int i11 = this.f18118e / 2;
        for (int i12 = 0; i12 < this.f18115b; i12++) {
            float height = (getHeight() / 2.0f) - i11;
            int paddingLeft = getPaddingLeft();
            int i13 = this.f18116c;
            float f11 = paddingLeft + ((this.f18119f + i13) * i12);
            float f12 = this.f18120g;
            canvas.drawRoundRect(f11, height, f11 + i13, height + (i11 * 2), f12, f12, this.f18121h);
        }
    }

    /* renamed from: b */
    public final void m21135b() {
        this.f18122i = new float[this.f18115b];
        this.f18121h.setStyle(Paint.Style.FILL);
        this.f18121h.setColor(this.f18114a);
    }

    /* renamed from: c */
    public final void m21136c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5947R.styleable.cxai_VoiceWaveView);
        this.f18114a = typedArrayObtainStyledAttributes.getColor(C5947R.styleable.cxai_VoiceWaveView_wave_color, -16776961);
        this.f18115b = typedArrayObtainStyledAttributes.getInt(C5947R.styleable.cxai_VoiceWaveView_wave_lines, 15);
        this.f18116c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5947R.styleable.cxai_VoiceWaveView_wave_width, 9);
        this.f18117d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5947R.styleable.cxai_VoiceWaveView_wave_max_height, 48);
        this.f18118e = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5947R.styleable.cxai_VoiceWaveView_wave_min_height, 24);
        this.f18119f = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5947R.styleable.cxai_VoiceWaveView_wave_gap, 9);
        this.f18120g = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5947R.styleable.cxai_VoiceWaveView_wave_radius, 9);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        float[] fArr = this.f18122i;
        if (fArr == null || fArr.length == 0) {
            m21134a(canvas);
            return;
        }
        int length = (int) ((fArr.length * 1.0f) / this.f18115b);
        for (int i11 = 0; i11 < this.f18115b; i11++) {
            int length2 = i11 * length;
            float[] fArr2 = this.f18122i;
            if (length2 >= fArr2.length) {
                length2 = fArr2.length - 1;
            }
            float f11 = this.f18118e + (fArr2[length2] * (this.f18117d - r4));
            float height = (getHeight() / 2.0f) - (f11 / 2.0f);
            int paddingLeft = getPaddingLeft();
            int i12 = this.f18116c;
            float f12 = paddingLeft + ((this.f18119f + i12) * i11);
            float f13 = this.f18120g;
            canvas.drawRoundRect(f12, height, f12 + i12, height + f11, f13, f13, this.f18121h);
        }
    }

    public void setVoiceDb(int i11) {
        Random random = new Random();
        int iMin = Math.min(60, Math.max(5, i11 - 40));
        int i12 = 0;
        while (true) {
            float[] fArr = this.f18122i;
            if (i12 >= fArr.length) {
                postInvalidate();
                return;
            } else {
                fArr[i12] = (random.nextInt(iMin) * 1.0f) / 60.0f;
                i12++;
            }
        }
    }

    public VoiceWaveView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18121h = new Paint(1);
        m21136c(context, attributeSet);
        m21135b();
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode != 1073741824) {
            if (mode == Integer.MIN_VALUE) {
                int paddingLeft = getPaddingLeft() + getPaddingRight();
                int i13 = this.f18115b;
                size = Math.min(paddingLeft + (this.f18116c * i13) + ((i13 - 1) * this.f18119f), size);
            } else {
                size = 0;
            }
        }
        if (mode2 != 1073741824) {
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(getPaddingTop() + getPaddingBottom() + this.f18117d, size2);
            } else {
                size2 = 0;
            }
        }
        setMeasuredDimension(size, size2);
    }
}

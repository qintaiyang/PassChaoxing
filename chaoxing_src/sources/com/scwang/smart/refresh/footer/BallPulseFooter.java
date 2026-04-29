package com.scwang.smart.refresh.footer;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32699c;
import e20.InterfaceC32703g;
import f20.C32953b;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class BallPulseFooter extends SimpleComponent implements InterfaceC32699c {

    /* renamed from: d */
    public boolean f113900d;

    /* renamed from: e */
    public boolean f113901e;

    /* renamed from: f */
    public Paint f113902f;

    /* renamed from: g */
    public int f113903g;

    /* renamed from: h */
    public int f113904h;

    /* renamed from: i */
    public float f113905i;

    /* renamed from: j */
    public long f113906j;

    /* renamed from: k */
    public boolean f113907k;

    /* renamed from: l */
    public TimeInterpolator f113908l;

    public BallPulseFooter(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        this.f113907k = false;
        this.f113906j = 0L;
        this.f113902f.setColor(this.f113903g);
        return 0;
    }

    public BallPulseFooter(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f113903g = -1118482;
        this.f113904h = -1615546;
        this.f113906j = 0L;
        this.f113907k = false;
        this.f113908l = new AccelerateDecelerateInterpolator();
        setMinimumHeight(InterpolatorC35245b.m140257c(60.0f));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.BallPulseFooter);
        Paint paint = new Paint();
        this.f113902f = paint;
        paint.setColor(-1);
        this.f113902f.setStyle(Paint.Style.FILL);
        this.f113902f.setAntiAlias(true);
        C32953b c32953b = C32953b.f126972d;
        this.f114531b = c32953b;
        this.f114531b = C32953b.f126977i[typedArrayObtainStyledAttributes.getInt(C30134R.styleable.BallPulseFooter_srlClassicsSpinnerStyle, c32953b.f126978a)];
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.BallPulseFooter_srlNormalColor)) {
            m121669l(typedArrayObtainStyledAttributes.getColor(C30134R.styleable.BallPulseFooter_srlNormalColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.BallPulseFooter_srlAnimatingColor)) {
            m121668b(typedArrayObtainStyledAttributes.getColor(C30134R.styleable.BallPulseFooter_srlAnimatingColor, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f113905i = InterpolatorC35245b.m140257c(4.0f);
    }

    /* renamed from: b */
    public BallPulseFooter m121668b(@ColorInt int i11) {
        this.f113904h = i11;
        this.f113901e = true;
        if (this.f113907k) {
            this.f113902f.setColor(i11);
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float fMin = Math.min(width, height);
        float f11 = this.f113905i;
        float f12 = (fMin - (f11 * 2.0f)) / 6.0f;
        float f13 = f12 * 2.0f;
        float f14 = (width / 2.0f) - (f11 + f13);
        float f15 = height / 2.0f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i11 = 0;
        while (i11 < 3) {
            int i12 = i11 + 1;
            float interpolation = this.f113908l.getInterpolation((jCurrentTimeMillis - this.f113906j) - (i12 * 120) > 0 ? (r10 % 750) / 750.0f : 0.0f);
            canvas.save();
            float f16 = i11;
            canvas.translate((f13 * f16) + f14 + (this.f113905i * f16), f15);
            if (interpolation < 0.5d) {
                float f17 = 1.0f - ((interpolation * 2.0f) * 0.7f);
                canvas.scale(f17, f17);
            } else {
                float f18 = ((interpolation * 2.0f) * 0.7f) - 0.4f;
                canvas.scale(f18, f18);
            }
            canvas.drawCircle(0.0f, 0.0f, f12, this.f113902f);
            canvas.restore();
            i11 = i12;
        }
        super.dispatchDraw(canvas);
        if (this.f113907k) {
            invalidate();
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: k */
    public void mo121652k(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        if (this.f113907k) {
            return;
        }
        invalidate();
        this.f113907k = true;
        this.f113906j = System.currentTimeMillis();
        this.f113902f.setColor(this.f113904h);
    }

    /* renamed from: l */
    public BallPulseFooter m121669l(@ColorInt int i11) {
        this.f113903g = i11;
        this.f113900d = true;
        if (!this.f113907k) {
            this.f113902f.setColor(i11);
        }
        return this;
    }

    /* renamed from: m */
    public BallPulseFooter m121670m(C32953b c32953b) {
        this.f114531b = c32953b;
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (!this.f113901e && iArr.length > 1) {
            m121668b(iArr[0]);
            this.f113901e = false;
        }
        if (this.f113900d) {
            return;
        }
        if (iArr.length > 1) {
            m121669l(iArr[1]);
        } else if (iArr.length > 0) {
            m121669l(ColorUtils.compositeColors(-1711276033, iArr[0]));
        }
        this.f113900d = false;
    }
}

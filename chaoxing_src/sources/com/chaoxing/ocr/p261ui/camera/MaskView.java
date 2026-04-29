package com.chaoxing.ocr.p261ui.camera;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.ResourcesCompat;
import com.chaoxing.ocr.p261ui.C23449R;
import com.chaoxing.ocr.p261ui.camera.CameraView;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MaskView extends View {

    /* renamed from: j */
    public static final int f86792j = 0;

    /* renamed from: k */
    public static final int f86793k = 1;

    /* renamed from: l */
    public static final int f86794l = 2;

    /* renamed from: m */
    public static final int f86795m = 11;

    /* renamed from: n */
    public static final int f86796n = 21;

    /* renamed from: a */
    public int f86797a;

    /* renamed from: b */
    public int f86798b;

    /* renamed from: c */
    public int f86799c;

    /* renamed from: d */
    public Paint f86800d;

    /* renamed from: e */
    public Paint f86801e;

    /* renamed from: f */
    public Rect f86802f;

    /* renamed from: g */
    public Rect f86803g;

    /* renamed from: h */
    public Drawable f86804h;

    /* renamed from: i */
    public Path f86805i;

    public MaskView(Context context) {
        super(context);
        this.f86797a = -1;
        this.f86798b = 1;
        this.f86799c = Color.argb(100, 0, 0, 0);
        this.f86800d = new Paint(1);
        this.f86801e = new Paint(1);
        this.f86802f = new Rect();
        this.f86803g = new Rect();
        this.f86805i = new Path();
        setLayerType(1, null);
        this.f86801e.setColor(-1);
        this.f86801e.setStyle(Paint.Style.STROKE);
        this.f86801e.setStrokeWidth(6.0f);
        this.f86800d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        m94145c();
    }

    /* renamed from: b */
    public final Path m94144b(float f11, float f12, float f13, float f14, float f15, float f16, boolean z11) {
        this.f86805i.reset();
        if (f15 < 0.0f) {
            f15 = 0.0f;
        }
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        float f17 = f13 - f11;
        float f18 = f14 - f12;
        float f19 = f17 / 2.0f;
        if (f15 > f19) {
            f15 = f19;
        }
        float f21 = f18 / 2.0f;
        if (f16 > f21) {
            f16 = f21;
        }
        float f22 = f17 - (f15 * 2.0f);
        float f23 = f18 - (2.0f * f16);
        this.f86805i.moveTo(f13, f12 + f16);
        float f24 = -f16;
        float f25 = -f15;
        this.f86805i.rQuadTo(0.0f, f24, f25, f24);
        this.f86805i.rLineTo(-f22, 0.0f);
        this.f86805i.rQuadTo(f25, 0.0f, f25, f16);
        this.f86805i.rLineTo(0.0f, f23);
        if (z11) {
            this.f86805i.rLineTo(0.0f, f16);
            this.f86805i.rLineTo(f17, 0.0f);
            this.f86805i.rLineTo(0.0f, f24);
        } else {
            this.f86805i.rQuadTo(0.0f, f16, f15, f16);
            this.f86805i.rLineTo(f22, 0.0f);
            this.f86805i.rQuadTo(f15, 0.0f, f15, f24);
        }
        this.f86805i.rLineTo(0.0f, -f23);
        this.f86805i.close();
        return this.f86805i;
    }

    public Rect getFrameRect() {
        int i11 = this.f86798b;
        return i11 == 0 ? new Rect(0, 0, getWidth(), getHeight()) : i11 == 21 ? new Rect(this.f86803g) : new Rect(this.f86802f);
    }

    public Rect getFrameRectExtend() {
        Rect rect = new Rect(this.f86802f);
        Rect rect2 = this.f86802f;
        int i11 = (int) ((rect2.right - rect2.left) * 0.02f);
        int i12 = (int) ((rect2.bottom - rect2.top) * 0.02f);
        rect.left -= i11;
        rect.right += i11;
        rect.top -= i12;
        rect.bottom += i12;
        return rect;
    }

    public int getMaskType() {
        return this.f86798b;
    }

    public void setLineColor(int i11) {
        this.f86797a = i11;
    }

    public void setMaskColor(int i11) {
        this.f86799c = i11;
    }

    public void setMaskType(@MaskType int i11) {
        this.f86798b = i11;
        if (i11 == 1) {
            this.f86804h = ResourcesCompat.getDrawable(getResources(), C23449R.drawable.bd_ocr_id_card_locator_front, null);
        } else if (i11 == 2) {
            this.f86804h = ResourcesCompat.getDrawable(getResources(), C23449R.drawable.bd_ocr_id_card_locator_back, null);
        } else if (i11 == 21) {
            this.f86804h = ResourcesCompat.getDrawable(getResources(), C23449R.drawable.bd_ocr_passport_locator, null);
        }
        invalidate();
    }

    /* renamed from: c */
    public final void m94145c() {
        this.f86804h = ResourcesCompat.getDrawable(getResources(), C23449R.drawable.bd_ocr_id_card_locator_front, null);
    }

    @Override // android.view.View
    @RequiresApi(api = 21)
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect rect = this.f86802f;
        if (this.f86798b == 21) {
            rect = this.f86803g;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i11 = rect.left;
        int i12 = rect.top;
        int i13 = rect.right;
        int i14 = rect.bottom;
        canvas.drawColor(this.f86799c);
        float f11 = i11;
        float f12 = i12;
        m94144b(f11, f12, i13, i14, 30.0f, 30.0f, false);
        canvas.drawPath(this.f86805i, this.f86801e);
        canvas.drawPath(this.f86805i, this.f86800d);
        int i15 = this.f86798b;
        if (i15 == 1) {
            float f13 = iWidth;
            float f14 = iHeight;
            this.f86804h.setBounds((int) ((0.5974155f * f13) + f11), (int) ((0.17405063f * f14) + f12), (int) (f11 + (f13 * 0.95725644f)), (int) (f12 + (f14 * 0.7531645f)));
        } else if (i15 == 2) {
            float f15 = iWidth;
            float f16 = iHeight;
            this.f86804h.setBounds((int) ((0.050695825f * f15) + f11), (int) ((0.07594936f * f16) + f12), (int) (f11 + (f15 * 0.24850895f)), (int) (f12 + (f16 * 0.41455695f)));
        } else if (i15 == 21) {
            float f17 = iWidth;
            float f18 = iHeight;
            this.f86804h.setBounds((int) ((0.029821074f * f17) + f11), (int) ((0.03164557f * f18) + f12), (int) (f11 + (f17 * 0.30119285f)), (int) (f12 + (f18 * 0.65822786f)));
        }
        Drawable drawable = this.f86804h;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 > 0 && i12 > 0) {
            float f11 = 0.9f;
            if (this.f86798b != 21) {
                if (i12 <= i11) {
                    f11 = 0.72f;
                }
                int i15 = (int) (i11 * f11);
                int i16 = (i15 * 400) / 620;
                int i17 = (i11 - i15) / 2;
                int i18 = (i12 - i16) / 2;
                Rect rect = this.f86802f;
                rect.left = i17;
                rect.top = i18;
                rect.right = i15 + i17;
                rect.bottom = i16 + i18;
                return;
            }
            int i19 = (int) (i11 * 0.9f);
            int i21 = (i19 * 330) / 470;
            int i22 = (i11 - i19) / 2;
            int i23 = (i12 - i21) / 2;
            Rect rect2 = this.f86803g;
            rect2.left = i22;
            rect2.top = i23;
            rect2.right = i19 + i22;
            rect2.bottom = i21 + i23;
        }
    }

    public MaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f86797a = -1;
        this.f86798b = 1;
        this.f86799c = Color.argb(100, 0, 0, 0);
        this.f86800d = new Paint(1);
        this.f86801e = new Paint(1);
        this.f86802f = new Rect();
        this.f86803g = new Rect();
        this.f86805i = new Path();
        setLayerType(1, null);
        this.f86801e.setColor(-1);
        this.f86801e.setStyle(Paint.Style.STROKE);
        this.f86801e.setStrokeWidth(6.0f);
        this.f86800d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        m94145c();
    }

    /* renamed from: a */
    public final void m94143a(File file) {
    }

    public void setOrientation(@CameraView.InterfaceC23467f int i11) {
    }

    public MaskView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f86797a = -1;
        this.f86798b = 1;
        this.f86799c = Color.argb(100, 0, 0, 0);
        this.f86800d = new Paint(1);
        this.f86801e = new Paint(1);
        this.f86802f = new Rect();
        this.f86803g = new Rect();
        this.f86805i = new Path();
        setLayerType(1, null);
        this.f86801e.setColor(-1);
        this.f86801e.setStyle(Paint.Style.STROKE);
        this.f86801e.setStrokeWidth(6.0f);
        this.f86800d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        m94145c();
    }
}

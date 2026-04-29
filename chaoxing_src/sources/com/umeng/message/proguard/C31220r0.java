package com.umeng.message.proguard;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31220r0 extends Drawable {

    /* renamed from: a */
    public final Bitmap f120187a;

    /* renamed from: c */
    public final BitmapShader f120189c;

    /* renamed from: h */
    public final int f120194h;

    /* renamed from: i */
    public final int f120195i;

    /* renamed from: j */
    public final int f120196j;

    /* renamed from: b */
    public final Paint f120188b = new Paint(3);

    /* renamed from: d */
    public final Matrix f120190d = new Matrix();

    /* renamed from: e */
    public final Rect f120191e = new Rect();

    /* renamed from: f */
    public final RectF f120192f = new RectF();

    /* renamed from: g */
    public boolean f120193g = true;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.f120187a;
        if (bitmap == null) {
            return;
        }
        canvas.getClipBounds(this.f120191e);
        if (this.f120193g) {
            this.f120192f.set(this.f120191e);
            if (this.f120189c != null) {
                Matrix matrix = this.f120190d;
                RectF rectF = this.f120192f;
                matrix.setTranslate(rectF.left, rectF.top);
                int width = this.f120187a.getWidth();
                int height = this.f120187a.getHeight();
                if (width != 0 && height != 0) {
                    this.f120190d.preScale((this.f120191e.width() * 1.0f) / width, (this.f120191e.height() * 1.0f) / height);
                    this.f120189c.setLocalMatrix(this.f120190d);
                    this.f120188b.setShader(this.f120189c);
                    this.f120193g = false;
                }
            } else {
                this.f120193g = false;
            }
        }
        if (this.f120188b.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f120191e, this.f120188b);
            return;
        }
        RectF rectF2 = this.f120192f;
        float f11 = this.f120196j;
        canvas.drawRoundRect(rectF2, f11, f11, this.f120188b);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f120188b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f120188b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f120195i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f120194h;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        if (i11 != this.f120188b.getAlpha()) {
            this.f120188b.setAlpha(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f120188b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z11) {
        this.f120188b.setDither(z11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z11) {
        this.f120188b.setFilterBitmap(z11);
        invalidateSelf();
    }

    public C31220r0(Bitmap bitmap, int i11) {
        this.f120187a = bitmap;
        this.f120196j = i11;
        this.f120194h = bitmap.getWidth();
        this.f120195i = bitmap.getHeight();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f120189c = new BitmapShader(bitmap, tileMode, tileMode);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f120193g = true;
    }
}

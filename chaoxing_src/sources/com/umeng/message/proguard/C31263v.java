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
/* renamed from: com.umeng.message.proguard.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31263v extends Drawable {

    /* renamed from: a */
    public final Bitmap f120277a;

    /* renamed from: c */
    public final BitmapShader f120279c;

    /* renamed from: h */
    public final int f120284h;

    /* renamed from: i */
    public final int f120285i;

    /* renamed from: j */
    public final int f120286j;

    /* renamed from: b */
    public final Paint f120278b = new Paint(3);

    /* renamed from: d */
    public final Matrix f120280d = new Matrix();

    /* renamed from: e */
    public final Rect f120281e = new Rect();

    /* renamed from: f */
    public final RectF f120282f = new RectF();

    /* renamed from: g */
    public boolean f120283g = true;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (canvas == null || (bitmap = this.f120277a) == null) {
            return;
        }
        canvas.getClipBounds(this.f120281e);
        if (this.f120283g) {
            this.f120282f.set(this.f120281e);
            if (this.f120279c != null) {
                Matrix matrix = this.f120280d;
                RectF rectF = this.f120282f;
                matrix.setTranslate(rectF.left, rectF.top);
                int width = this.f120277a.getWidth();
                int height = this.f120277a.getHeight();
                if (width != 0 && height != 0) {
                    this.f120280d.preScale((this.f120281e.width() * 1.0f) / width, (this.f120281e.height() * 1.0f) / height);
                    this.f120279c.setLocalMatrix(this.f120280d);
                    this.f120278b.setShader(this.f120279c);
                    this.f120283g = false;
                }
            } else {
                this.f120283g = false;
            }
        }
        if (this.f120278b.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f120281e, this.f120278b);
            return;
        }
        RectF rectF2 = this.f120282f;
        float f11 = this.f120286j;
        canvas.drawRoundRect(rectF2, f11, f11, this.f120278b);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f120278b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f120278b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f120285i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f120284h;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        if (i11 != this.f120278b.getAlpha()) {
            this.f120278b.setAlpha(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f120278b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z11) {
        this.f120278b.setDither(z11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z11) {
        this.f120278b.setFilterBitmap(z11);
        invalidateSelf();
    }

    public C31263v(Bitmap bitmap, int i11) {
        this.f120277a = bitmap;
        this.f120286j = i11;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f120279c = new BitmapShader(bitmap, tileMode, tileMode);
        this.f120284h = bitmap.getWidth();
        this.f120285i = bitmap.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f120283g = true;
    }
}

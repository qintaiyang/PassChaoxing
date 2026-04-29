package p1135yv;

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
import android.widget.ImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yv.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41782i implements InterfaceC41776c {

    /* renamed from: a */
    public final int f151560a;

    /* renamed from: b */
    public final int f151561b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yv.i$a */
    public static class a extends Drawable {

        /* renamed from: a */
        public final float f151562a;

        /* renamed from: b */
        public final int f151563b;

        /* renamed from: c */
        public final RectF f151564c = new RectF();

        /* renamed from: d */
        public final RectF f151565d;

        /* renamed from: e */
        public final BitmapShader f151566e;

        /* renamed from: f */
        public final Paint f151567f;

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            RectF rectF = this.f151564c;
            float f11 = this.f151562a;
            canvas.drawRoundRect(rectF, f11, f11, this.f151567f);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int alpha) {
            this.f151567f.setAlpha(alpha);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter cf2) {
            this.f151567f.setColorFilter(cf2);
        }

        public a(Bitmap bitmap, int cornerRadius, int margin) {
            this.f151562a = cornerRadius;
            this.f151563b = margin;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.f151566e = bitmapShader;
            float f11 = margin;
            this.f151565d = new RectF(f11, f11, bitmap.getWidth() - margin, bitmap.getHeight() - margin);
            Paint paint = new Paint();
            this.f151567f = paint;
            paint.setAntiAlias(true);
            paint.setShader(bitmapShader);
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(Rect bounds) {
            super.onBoundsChange(bounds);
            RectF rectF = this.f151564c;
            int i11 = this.f151563b;
            rectF.set(i11, i11, bounds.width() - this.f151563b, bounds.height() - this.f151563b);
            Matrix matrix = new Matrix();
            matrix.setRectToRect(this.f151565d, this.f151564c, Matrix.ScaleToFit.FILL);
            this.f151566e.setLocalMatrix(matrix);
        }
    }

    public C41782i(int cornerRadiusPixels) {
        this(cornerRadiusPixels, 0);
    }

    public C41782i(int cornerRadiusPixels, int marginPixels) {
        this.f151560a = cornerRadiusPixels;
        this.f151561b = marginPixels;
    }

    /* renamed from: a */
    public void m169037a(Bitmap bitmap, ImageView imageView) {
        imageView.setImageDrawable(new a(bitmap, this.f151560a, this.f151561b));
    }

    /* renamed from: b */
    public int m169038b() {
        return this.f151560a;
    }

    /* renamed from: c */
    public int m169039c() {
        return this.f151561b;
    }
}

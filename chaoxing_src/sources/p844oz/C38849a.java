package p844oz;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: oz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C38849a extends Drawable {

    /* renamed from: a */
    public Paint f141667a;

    /* renamed from: b */
    public String f141668b;

    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"WrongConstant"})
    public int getOpacity() {
        return 0;
    }

    /* renamed from: a */
    public final float m158641a(float f11) {
        Paint.FontMetrics fontMetrics = this.f141667a.getFontMetrics();
        float f12 = fontMetrics.bottom;
        float f13 = fontMetrics.top;
        return (f11 - ((f12 - f13) / 2.0f)) - f13;
    }

    /* renamed from: b */
    public void m158642b(String str) {
        this.f141668b = str;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f141667a.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f141667a.setColorFilter(colorFilter);
    }

    public C38849a(float f11) {
        Paint paint = new Paint();
        this.f141667a = paint;
        paint.setAntiAlias(true);
        this.f141667a.setTextSize(f11);
        this.f141667a.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        canvas.drawColor(-1);
        canvas.drawText(this.f141668b, bounds.centerX(), m158641a(bounds.centerY()), this.f141667a);
    }
}

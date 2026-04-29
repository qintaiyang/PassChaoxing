package p197e7;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e7.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5803a extends Drawable {

    /* renamed from: f */
    public static final int f18211f = 6;

    /* renamed from: g */
    public static final int f18212g = 20;

    /* renamed from: h */
    public static final int f18213h = 2;

    /* renamed from: a */
    public final Context f18214a;

    /* renamed from: b */
    public final Paint f18215b = new Paint();

    /* renamed from: c */
    public float f18216c;

    /* renamed from: d */
    public int f18217d;

    /* renamed from: e */
    public int f18218e;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    /* renamed from: a */
    public int m19544a(float f10) {
        return (int) ((f10 * this.f18214a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public final void m19545b(Canvas canvas, float f10, float f11) {
        Path path = new Path();
        path.moveTo(this.f18217d + f10, f11);
        path.lineTo(this.f18216c + f10, f11);
        float f12 = this.f18216c;
        path.arcTo(new RectF(f10, f11 - (f12 * 2.0f), (f12 * 2.0f) + f10, f11), 90.0f, 90.0f);
        path.moveTo(f10, f11 - this.f18216c);
        path.lineTo(f10, f11 - this.f18217d);
        canvas.drawPath(path, this.f18215b);
    }

    /* renamed from: c */
    public final void m19546c(Canvas canvas, float f10, float f11) {
        Path path = new Path();
        path.moveTo(f10, f11 - this.f18217d);
        path.lineTo(f10, f11 - this.f18216c);
        float f12 = this.f18216c;
        path.arcTo(new RectF(f10 - (f12 * 2.0f), f11 - (f12 * 2.0f), f10, f11), 0.0f, 90.0f);
        path.moveTo(f10 - this.f18216c, f11);
        path.lineTo(f10 - this.f18217d, f11);
        canvas.drawPath(path, this.f18215b);
    }

    /* renamed from: d */
    public final void m19547d(Canvas canvas, float f10, float f11) {
        Path path = new Path();
        path.moveTo(this.f18217d + f10, f11);
        path.lineTo(this.f18216c + f10, f11);
        float f12 = this.f18216c;
        path.arcTo(new RectF(f10, f11, (f12 * 2.0f) + f10, (f12 * 2.0f) + f11), -90.0f, -90.0f);
        path.moveTo(f10, this.f18216c + f11);
        path.lineTo(f10, f11 + this.f18217d);
        canvas.drawPath(path, this.f18215b);
    }

    /* renamed from: e */
    public final void m19548e(Canvas canvas, float f10, float f11) {
        Path path = new Path();
        path.moveTo(f10, this.f18217d + f11);
        path.lineTo(f10, this.f18216c + f11);
        float f12 = this.f18216c;
        path.arcTo(new RectF(f10 - (f12 * 2.0f), f11, f10, (f12 * 2.0f) + f11), 0.0f, -90.0f);
        path.moveTo(f10 - this.f18216c, f11);
        path.lineTo(f10 - this.f18217d, f11);
        canvas.drawPath(path, this.f18215b);
    }

    /* renamed from: f */
    public int m19549f() {
        return this.f18217d;
    }

    /* renamed from: g */
    public int m19550g() {
        return this.f18217d;
    }

    /* renamed from: h */
    public RectF m19551h(Rect rect) {
        RectF rectF = new RectF(rect);
        float f10 = rectF.left;
        int i9 = this.f18218e;
        rectF.left = f10 + i9;
        rectF.top += i9;
        rectF.right -= i9;
        rectF.bottom -= i9;
        return rectF;
    }

    /* renamed from: i */
    public final void m19552i() {
        this.f18216c = m19544a(6.0f);
        this.f18217d = m19544a(20.0f);
        this.f18218e = m19544a(2.0f);
        this.f18215b.setColor(-1);
        this.f18215b.setStrokeWidth(this.f18218e);
        this.f18215b.setStyle(Paint.Style.STROKE);
        this.f18215b.setAntiAlias(true);
        this.f18215b.setColor(-1);
    }

    /* renamed from: j */
    public void m19553j(int i9) {
        this.f18217d = i9;
    }

    /* renamed from: k */
    public void m19554k(float f10) {
        this.f18216c = f10;
    }

    public C5803a(Context context) {
        this.f18214a = context;
        m19552i();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int i9 = bounds.left;
        int i10 = this.f18218e;
        m19547d(canvas, i9 + i10, bounds.top + i10);
        int i11 = bounds.right;
        int i12 = this.f18218e;
        m19548e(canvas, i11 - i12, bounds.top + i12);
        int i13 = bounds.left;
        int i14 = this.f18218e;
        m19545b(canvas, i13 + i14, bounds.bottom - i14);
        int i15 = bounds.right;
        int i16 = this.f18218e;
        m19546c(canvas, i15 - i16, bounds.bottom - i16);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}

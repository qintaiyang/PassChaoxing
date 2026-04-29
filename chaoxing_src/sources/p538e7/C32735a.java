package p538e7;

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
public class C32735a extends Drawable {

    /* renamed from: f */
    public static final int f126314f = 6;

    /* renamed from: g */
    public static final int f126315g = 20;

    /* renamed from: h */
    public static final int f126316h = 2;

    /* renamed from: a */
    public final Context f126317a;

    /* renamed from: b */
    public final Paint f126318b = new Paint();

    /* renamed from: c */
    public float f126319c;

    /* renamed from: d */
    public int f126320d;

    /* renamed from: e */
    public int f126321e;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    /* renamed from: a */
    public int m133122a(float f11) {
        return (int) ((f11 * this.f126317a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public final void m133123b(Canvas canvas, float f11, float f12) {
        Path path = new Path();
        path.moveTo(this.f126320d + f11, f12);
        path.lineTo(this.f126319c + f11, f12);
        float f13 = this.f126319c;
        path.arcTo(new RectF(f11, f12 - (f13 * 2.0f), (f13 * 2.0f) + f11, f12), 90.0f, 90.0f);
        path.moveTo(f11, f12 - this.f126319c);
        path.lineTo(f11, f12 - this.f126320d);
        canvas.drawPath(path, this.f126318b);
    }

    /* renamed from: c */
    public final void m133124c(Canvas canvas, float f11, float f12) {
        Path path = new Path();
        path.moveTo(f11, f12 - this.f126320d);
        path.lineTo(f11, f12 - this.f126319c);
        float f13 = this.f126319c;
        path.arcTo(new RectF(f11 - (f13 * 2.0f), f12 - (f13 * 2.0f), f11, f12), 0.0f, 90.0f);
        path.moveTo(f11 - this.f126319c, f12);
        path.lineTo(f11 - this.f126320d, f12);
        canvas.drawPath(path, this.f126318b);
    }

    /* renamed from: d */
    public final void m133125d(Canvas canvas, float f11, float f12) {
        Path path = new Path();
        path.moveTo(this.f126320d + f11, f12);
        path.lineTo(this.f126319c + f11, f12);
        float f13 = this.f126319c;
        path.arcTo(new RectF(f11, f12, (f13 * 2.0f) + f11, (f13 * 2.0f) + f12), -90.0f, -90.0f);
        path.moveTo(f11, this.f126319c + f12);
        path.lineTo(f11, f12 + this.f126320d);
        canvas.drawPath(path, this.f126318b);
    }

    /* renamed from: e */
    public final void m133126e(Canvas canvas, float f11, float f12) {
        Path path = new Path();
        path.moveTo(f11, this.f126320d + f12);
        path.lineTo(f11, this.f126319c + f12);
        float f13 = this.f126319c;
        path.arcTo(new RectF(f11 - (f13 * 2.0f), f12, f11, (f13 * 2.0f) + f12), 0.0f, -90.0f);
        path.moveTo(f11 - this.f126319c, f12);
        path.lineTo(f11 - this.f126320d, f12);
        canvas.drawPath(path, this.f126318b);
    }

    /* renamed from: f */
    public int m133127f() {
        return this.f126320d;
    }

    /* renamed from: g */
    public int m133128g() {
        return this.f126320d;
    }

    /* renamed from: h */
    public RectF m133129h(Rect rect) {
        RectF rectF = new RectF(rect);
        float f11 = rectF.left;
        int i11 = this.f126321e;
        rectF.left = f11 + i11;
        rectF.top += i11;
        rectF.right -= i11;
        rectF.bottom -= i11;
        return rectF;
    }

    /* renamed from: i */
    public final void m133130i() {
        this.f126319c = m133122a(6.0f);
        this.f126320d = m133122a(20.0f);
        this.f126321e = m133122a(2.0f);
        this.f126318b.setColor(-1);
        this.f126318b.setStrokeWidth(this.f126321e);
        this.f126318b.setStyle(Paint.Style.STROKE);
        this.f126318b.setAntiAlias(true);
        this.f126318b.setColor(-1);
    }

    /* renamed from: j */
    public void m133131j(int i11) {
        this.f126320d = i11;
    }

    /* renamed from: k */
    public void m133132k(float f11) {
        this.f126319c = f11;
    }

    public C32735a(Context context) {
        this.f126317a = context;
        m133130i();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int i11 = bounds.left;
        int i12 = this.f126321e;
        m133125d(canvas, i11 + i12, bounds.top + i12);
        int i13 = bounds.right;
        int i14 = this.f126321e;
        m133126e(canvas, i13 - i14, bounds.top + i14);
        int i15 = bounds.left;
        int i16 = this.f126321e;
        m133123b(canvas, i15 + i16, bounds.bottom - i16);
        int i17 = bounds.right;
        int i18 = this.f126321e;
        m133124c(canvas, i17 - i18, bounds.bottom - i18);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}

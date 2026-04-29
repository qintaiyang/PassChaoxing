package master.flame.danmaku.controller;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.core.internal.view.SupportMenu;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: master.flame.danmaku.controller.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37707d {

    /* renamed from: a */
    public static Paint f138940a = null;

    /* renamed from: b */
    public static Paint f138941b = null;

    /* renamed from: c */
    public static RectF f138942c = null;

    /* renamed from: d */
    public static boolean f138943d = true;

    /* renamed from: e */
    public static boolean f138944e = true;

    /* renamed from: e */
    public static void m154984e(Canvas canvas) {
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
    }

    static {
        Paint paint = new Paint();
        f138940a = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        f138940a.setColor(0);
        f138942c = new RectF();
    }

    /* renamed from: a */
    public static void m154980a(Canvas canvas) {
        if (!f138943d) {
            f138942c.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            m154982c(canvas, f138942c);
        } else if (f138944e) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        } else {
            canvas.drawColor(0);
        }
    }

    /* renamed from: b */
    public static void m154981b(Canvas canvas, float f11, float f12, float f13, float f14) {
        f138942c.set(f11, f12, f13, f14);
        m154982c(canvas, f138942c);
    }

    /* renamed from: d */
    public static void m154983d(Canvas canvas, String str) {
        if (f138941b == null) {
            Paint paint = new Paint();
            f138941b = paint;
            paint.setColor(SupportMenu.CATEGORY_MASK);
            f138941b.setTextSize(30.0f);
        }
        int height = canvas.getHeight();
        m154981b(canvas, 10.0f, height - 100, (int) (f138941b.measureText(str) + 20.0f), canvas.getHeight());
        canvas.drawText(str, 10.0f, height - 50, f138941b);
    }

    /* renamed from: f */
    public static void m154985f(boolean z11, boolean z12) {
        f138943d = z11;
        f138944e = z12;
    }

    /* renamed from: c */
    public static void m154982c(Canvas canvas, RectF rectF) {
        if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
            canvas.drawRect(rectF, f138940a);
        }
    }
}

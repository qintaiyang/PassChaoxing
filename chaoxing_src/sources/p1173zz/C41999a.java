package p1173zz;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.LineBackgroundSpan;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41999a implements LineBackgroundSpan {

    /* renamed from: c */
    public static final float f152637c = 3.0f;

    /* renamed from: a */
    public final float f152638a;

    /* renamed from: b */
    public final int f152639b;

    public C41999a() {
        this.f152638a = 3.0f;
        this.f152639b = 0;
    }

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(Canvas canvas, Paint paint, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, int i17, int i18) {
        int color = paint.getColor();
        int i19 = this.f152639b;
        if (i19 != 0) {
            paint.setColor(i19);
        }
        float f11 = this.f152638a;
        canvas.drawCircle((i11 + i12) / 2, i15 + f11, f11, paint);
        paint.setColor(color);
    }

    public C41999a(int i11) {
        this.f152638a = 3.0f;
        this.f152639b = i11;
    }

    public C41999a(float f11) {
        this.f152638a = f11;
        this.f152639b = 0;
    }

    public C41999a(float f11, int i11) {
        this.f152638a = f11;
        this.f152639b = i11;
    }
}

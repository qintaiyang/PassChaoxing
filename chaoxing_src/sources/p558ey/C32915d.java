package p558ey;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ey.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32915d extends AbstractC32912a {

    /* renamed from: b */
    public final Paint f126819b = new Paint();

    /* renamed from: c */
    public int f126820c;

    /* renamed from: d */
    public int f126821d;

    @Override // p558ey.AbstractC32912a
    /* renamed from: b */
    public void mo133850b(@NonNull Canvas canvas, @NonNull Paint paint, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15) {
        this.f126819b.set(paint);
        this.f126819b.setAntiAlias(true);
        this.f126819b.setDither(true);
        this.f126819b.setTextSize(paint.getTextSize());
        this.f126819b.setStrokeWidth(this.f126821d);
        this.f126819b.setStyle(Paint.Style.STROKE);
        this.f126819b.setColor(this.f126820c);
        canvas.drawText(charSequence, i11, i12, f11, i14, this.f126819b);
    }

    /* renamed from: d */
    public C32915d m133856d(int i11) {
        this.f126820c = i11;
        return this;
    }

    /* renamed from: e */
    public C32915d m133857e(int i11) {
        this.f126821d = i11;
        return this;
    }
}

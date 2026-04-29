package y30;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y30.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41527d extends ReplacementSpan {

    /* renamed from: a */
    public final Paint f150885a;

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i11, int i12, float f11, int i13, int i14, int i15, @NonNull Paint paint) {
        canvas.drawRect(new RectF(f11, i13 + 5, paint.measureText(charSequence, i11, i12) + f11, i15 - 5), this.f150885a);
        canvas.drawText(charSequence, i11, i12, f11, i14, paint);
    }

    public C41527d(@NonNull C41116a c41116a) {
        Paint paint = new Paint(1);
        this.f150885a = paint;
        paint.setColor(c41116a.m166233q(paint));
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i11, int i12, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        return Math.round(paint.measureText(charSequence, i11, i12));
    }
}

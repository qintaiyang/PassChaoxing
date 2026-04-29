package y30;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y30.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41528e extends MetricAffectingSpan {

    /* renamed from: a */
    public final Typeface f150886a;

    /* renamed from: b */
    public final boolean f150887b;

    @Deprecated
    public C41528e(@NonNull Typeface typeface) {
        this(typeface, false);
    }

    @NonNull
    /* renamed from: a */
    public static C41528e m168014a(@NonNull Typeface typeface) {
        return m168015b(typeface, false);
    }

    public C41528e(@NonNull Typeface typeface, boolean z11) {
        this.f150886a = typeface;
        this.f150887b = z11;
    }

    @NonNull
    /* renamed from: b */
    public static C41528e m168015b(@NonNull Typeface typeface, boolean z11) {
        return new C41528e(typeface, z11);
    }

    /* renamed from: c */
    public final void m168016c(@NonNull TextPaint textPaint) {
        Typeface typeface = textPaint.getTypeface();
        if (this.f150887b && typeface != null && typeface.getStyle() != 0) {
            textPaint.setTypeface(Typeface.create(this.f150886a, typeface.getStyle() | this.f150886a.getStyle()));
        } else {
            textPaint.setTypeface(this.f150886a);
        }
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@NonNull TextPaint textPaint) {
        m168016c(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(@NonNull TextPaint textPaint) {
        m168016c(textPaint);
    }
}

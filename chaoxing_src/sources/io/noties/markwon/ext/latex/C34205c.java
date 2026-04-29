package io.noties.markwon.ext.latex;

import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.image.C34297a;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.ext.latex.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34205c extends C34203a {

    /* renamed from: k */
    public final C34297a f129632k;

    @Override // io.noties.markwon.image.C34301e, android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, @IntRange(from = 0) int i11, @IntRange(from = 0) int i12, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        if (!this.f129632k.m137727i()) {
            return (int) (paint.measureText(charSequence, i11, i12) + 0.5f);
        }
        Rect bounds = this.f129632k.getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int iHeight = bounds.height();
            int i13 = fontMetricsInt2.descent;
            int i14 = i13 + ((iHeight - (i13 - fontMetricsInt2.ascent)) / 2);
            fontMetricsInt.descent = i14;
            int iHeight2 = i14 - bounds.height();
            fontMetricsInt.ascent = iHeight2;
            fontMetricsInt.top = iHeight2;
            fontMetricsInt.bottom = fontMetricsInt.descent;
        }
        return bounds.right;
    }

    public C34205c(@NonNull C41116a c41116a, @NonNull C34214l c34214l, @ColorInt int i11) {
        super(c41116a, c34214l, i11);
        this.f129632k = c34214l;
    }
}

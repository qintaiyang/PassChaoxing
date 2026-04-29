package com.cmic.gen.sdk.p279e;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.LineHeightSpan;
import android.widget.TextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.e.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25246e {
    /* renamed from: a */
    public static void m103192a(final TextView textView, CharSequence charSequence) {
        if (textView == null || charSequence == null) {
            return;
        }
        textView.setPadding(textView.getPaddingLeft(), 0, textView.getPaddingRight(), 0);
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new LineHeightSpan() { // from class: com.cmic.gen.sdk.e.e.1
            @Override // android.text.style.LineHeightSpan
            public void chooseHeight(CharSequence charSequence2, int i11, int i12, int i13, int i14, Paint.FontMetricsInt fontMetricsInt) {
                Rect rect = new Rect();
                if (Build.VERSION.SDK_INT >= 29) {
                    textView.getPaint().getTextBounds(charSequence2, 0, charSequence2.length(), rect);
                } else {
                    textView.getPaint().getTextBounds(charSequence2.toString(), 0, charSequence2.length(), rect);
                }
                if (rect.bottom - rect.top < textView.getTextSize()) {
                    float textSize = textView.getTextSize();
                    int i15 = rect.bottom;
                    float f11 = (textSize - (i15 - r2)) / 2.0f;
                    fontMetricsInt.top = (int) (rect.top - f11);
                    fontMetricsInt.bottom = (int) (i15 + f11);
                } else {
                    fontMetricsInt.top = rect.top;
                    fontMetricsInt.bottom = rect.bottom;
                }
                fontMetricsInt.ascent = fontMetricsInt.top;
                fontMetricsInt.descent = fontMetricsInt.bottom;
            }
        }, 0, charSequence.length(), 33);
        textView.setText(spannableString);
    }
}

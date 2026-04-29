package com.toofifi.mobile.component.view;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import p054c0.C3046g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AutoSplitTextView extends TextView {

    /* renamed from: a */
    public boolean f116641a;

    public AutoSplitTextView(Context context) {
        super(context);
        this.f116641a = true;
    }

    public AutoSplitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f116641a = true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0 && this.f116641a) {
            String string = getText().toString();
            TextPaint paint = getPaint();
            float measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            String[] strArrSplit = string.replaceAll(C3046g.f3414d, "").split("\n");
            StringBuilder sb2 = new StringBuilder();
            for (String str : strArrSplit) {
                if (paint.measureText(str) <= measuredWidth) {
                    sb2.append(str);
                } else {
                    int i13 = 0;
                    float f11 = 0.0f;
                    while (i13 != str.length()) {
                        char cCharAt = str.charAt(i13);
                        float fMeasureText = paint.measureText(String.valueOf(cCharAt));
                        f11 += fMeasureText;
                        if (f11 <= measuredWidth - fMeasureText) {
                            sb2.append(cCharAt);
                        } else {
                            sb2.append("\n");
                            i13--;
                            f11 = 0.0f;
                        }
                        i13++;
                    }
                }
                sb2.append("\n");
            }
            if (!string.endsWith("\n")) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            String string2 = sb2.toString();
            if (!TextUtils.isEmpty(string2)) {
                setGravity(17);
                setText(string2);
            }
        }
        super.onMeasure(i11, i12);
    }

    public void setAutoSplitEnabled(boolean z11) {
        this.f116641a = z11;
    }

    public AutoSplitTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f116641a = true;
    }
}

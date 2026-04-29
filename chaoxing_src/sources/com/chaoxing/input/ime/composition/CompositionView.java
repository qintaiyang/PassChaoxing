package com.chaoxing.input.ime.composition;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CompositionView extends AppCompatTextView {
    public CompositionView(Context context) {
        this(context, null);
    }

    public CompositionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CompositionView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setHorizontallyScrolling(true);
        setMovementMethod(ScrollingMovementMethod.getInstance());
    }

    public void setPinyin(String str) {
        setText(str);
        if (TextUtils.isEmpty(str)) {
            scrollTo(0, 0);
            return;
        }
        int maxWidth = (getMaxWidth() - getPaddingLeft()) - getPaddingRight();
        float fMeasureText = getPaint().measureText(str);
        float f11 = maxWidth;
        if (fMeasureText > f11) {
            scrollTo((int) (fMeasureText - f11), 0);
        } else {
            scrollTo(0, 0);
        }
    }
}

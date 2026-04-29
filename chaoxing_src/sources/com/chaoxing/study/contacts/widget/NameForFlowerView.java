package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NameForFlowerView extends AppCompatTextView {

    /* renamed from: a */
    public int f93277a;

    /* renamed from: b */
    public int f93278b;

    public NameForFlowerView(Context context) {
        super(context);
    }

    public NameForFlowerView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i11 = this.f93277a;
        if (i11 <= 0) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(i11, this.f93278b);
            this.f93277a = 0;
        }
    }

    public void setMaxNameWidth(int maxNameWidth) {
        this.f93277a = maxNameWidth;
    }

    public void setNameHeight(int nameHeight) {
        this.f93278b = nameHeight;
    }

    public NameForFlowerView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}

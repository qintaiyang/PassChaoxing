package com.chaoxing.aivoiceui.p176ui.learning.source;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5133d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningDashLineContainer extends LinearLayout {

    /* renamed from: a */
    public final int f16898a;

    /* renamed from: b */
    public final int f16899b;

    public LearningDashLineContainer(Context context) {
        this(context, null);
    }

    public LearningDashLineContainer(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final View m18546a(int i9, boolean z9) {
        LearningDashLineView learningDashLineView = new LearningDashLineView(getContext());
        learningDashLineView.setOrientation(1);
        learningDashLineView.setHalf(z9);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int i10 = this.f16898a;
        layoutParams.width = i10;
        layoutParams.leftMargin = i9 == 0 ? 0 : (int) (this.f16899b - (i10 / 2.0f));
        learningDashLineView.setLayoutParams(layoutParams);
        return learningDashLineView;
    }

    /* renamed from: b */
    public void m18547b(int i9, boolean z9) {
        if (i9 == 0) {
            setVisibility(8);
            return;
        }
        removeAllViews();
        int i10 = 0;
        while (i10 < i9) {
            addView(m18546a(i10, i10 == i9 + (-1) && z9));
            i10++;
        }
        setVisibility(0);
    }

    public LearningDashLineContainer(Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        setOrientation(0);
        this.f16898a = (int) C5133d.m15540a(context, 12.0f);
        this.f16899b = (int) C5133d.m15540a(context, 15.0f);
    }
}

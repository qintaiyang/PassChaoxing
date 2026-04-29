package com.chaoxing.aivoiceui.p209ui.learning.source;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5659d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningDashLineContainer extends LinearLayout {

    /* renamed from: a */
    public final int f18625a;

    /* renamed from: b */
    public final int f18626b;

    public LearningDashLineContainer(Context context) {
        this(context, null);
    }

    public LearningDashLineContainer(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final View m21792a(int i11, boolean z11) {
        LearningDashLineView learningDashLineView = new LearningDashLineView(getContext());
        learningDashLineView.setOrientation(1);
        learningDashLineView.setHalf(z11);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int i12 = this.f18625a;
        layoutParams.width = i12;
        layoutParams.leftMargin = i11 == 0 ? 0 : (int) (this.f18626b - (i12 / 2.0f));
        learningDashLineView.setLayoutParams(layoutParams);
        return learningDashLineView;
    }

    /* renamed from: b */
    public void m21793b(int i11, boolean z11) {
        if (i11 == 0) {
            setVisibility(8);
            return;
        }
        removeAllViews();
        int i12 = 0;
        while (i12 < i11) {
            addView(m21792a(i12, i12 == i11 + (-1) && z11));
            i12++;
        }
        setVisibility(0);
    }

    public LearningDashLineContainer(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setOrientation(0);
        this.f18625a = (int) C5659d.m18810a(context, 12.0f);
        this.f18626b = (int) C5659d.m18810a(context, 15.0f);
    }
}

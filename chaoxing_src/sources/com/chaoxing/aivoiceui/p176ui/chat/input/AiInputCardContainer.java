package com.chaoxing.aivoiceui.p176ui.chat.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aivoiceui.C5421R;
import com.google.android.material.card.MaterialCardView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiInputCardContainer extends MaterialCardView {
    public AiInputCardContainer(Context context) {
        super(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m17843a() {
        setElevation(0.0f);
        setCardBackgroundColor(getResources().getColor(C5421R.color.cxai_dialog_content_bg));
        setRadius(0.0f);
        setUseCompatPadding(false);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            setLayoutParams(marginLayoutParams);
        }
    }

    public AiInputCardContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AiInputCardContainer(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public void m17844b() {
        setElevation(C5133d.m15540a(getContext(), 2.0f));
        setCardBackgroundColor(-1);
        setRadius(C5133d.m15540a(getContext(), 10.0f));
        setUseCompatPadding(true);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int iM15540a = (int) C5133d.m15540a(getContext(), 11.5f);
            marginLayoutParams.leftMargin = iM15540a;
            marginLayoutParams.rightMargin = iM15540a;
            marginLayoutParams.bottomMargin = iM15540a;
            setLayoutParams(marginLayoutParams);
        }
    }
}

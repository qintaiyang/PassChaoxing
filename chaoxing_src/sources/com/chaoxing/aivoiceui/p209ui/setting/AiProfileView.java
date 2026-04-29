package com.chaoxing.aivoiceui.p209ui.setting;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiProfileView extends RelativeLayout {

    /* renamed from: a */
    public TextView f18704a;

    /* renamed from: b */
    public TextView f18705b;

    /* renamed from: c */
    public ImageView f18706c;

    /* renamed from: d */
    public LinearLayout f18707d;

    public AiProfileView(Context context) {
        this(context, null);
    }

    public AiProfileView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final GradientDrawable m21900a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C5659d.m18810a(getContext(), 14.0f));
        gradientDrawable.setStroke((int) C5659d.m18810a(getContext(), 2.0f), -16737793);
        return gradientDrawable;
    }

    /* renamed from: c */
    public void m21902c(@DrawableRes int i11, String str, boolean z11) {
        this.f18706c.setImageResource(i11);
        this.f18704a.setText(str);
        this.f18705b.setVisibility(z11 ? 0 : 8);
    }

    public AiProfileView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21901b();
    }

    /* renamed from: b */
    public final void m21901b() {
        View.inflate(getContext(), C5947R.layout.cxai_view_setting_profile, this);
        this.f18707d = (LinearLayout) findViewById(C5947R.id.ll_container);
        this.f18706c = (ImageView) findViewById(C5947R.id.iv_profile);
        this.f18704a = (TextView) findViewById(C5947R.id.tv_profile_name);
        this.f18705b = (TextView) findViewById(C5947R.id.tv_profile_default);
    }

    public void setSelectedProfile(boolean z11) {
        GradientDrawable gradientDrawableM21900a;
        setSelected(z11);
        LinearLayout linearLayout = this.f18707d;
        if (z11) {
            gradientDrawableM21900a = m21900a();
        } else {
            gradientDrawableM21900a = null;
        }
        linearLayout.setBackground(gradientDrawableM21900a);
    }
}

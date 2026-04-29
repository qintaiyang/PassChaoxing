package com.chaoxing.aivoiceui.p176ui.setting;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiProfileView extends RelativeLayout {

    /* renamed from: a */
    public TextView f16977a;

    /* renamed from: b */
    public TextView f16978b;

    /* renamed from: c */
    public ImageView f16979c;

    /* renamed from: d */
    public LinearLayout f16980d;

    public AiProfileView(Context context) {
        this(context, null);
    }

    public AiProfileView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final GradientDrawable m18658a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C5133d.m15540a(getContext(), 14.0f));
        gradientDrawable.setStroke((int) C5133d.m15540a(getContext(), 2.0f), -16737793);
        return gradientDrawable;
    }

    /* renamed from: c */
    public void m18660c(@DrawableRes int i9, String str, boolean z9) {
        this.f16979c.setImageResource(i9);
        this.f16977a.setText(str);
        this.f16978b.setVisibility(z9 ? 0 : 8);
    }

    public AiProfileView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18659b();
    }

    /* renamed from: b */
    public final void m18659b() {
        View.inflate(getContext(), C5421R.layout.cxai_view_setting_profile, this);
        this.f16980d = (LinearLayout) findViewById(C5421R.id.ll_container);
        this.f16979c = (ImageView) findViewById(C5421R.id.iv_profile);
        this.f16977a = (TextView) findViewById(C5421R.id.tv_profile_name);
        this.f16978b = (TextView) findViewById(C5421R.id.tv_profile_default);
    }

    public void setSelectedProfile(boolean z9) {
        GradientDrawable gradientDrawableM18658a;
        setSelected(z9);
        LinearLayout linearLayout = this.f16980d;
        if (z9) {
            gradientDrawableM18658a = m18658a();
        } else {
            gradientDrawableM18658a = null;
        }
        linearLayout.setBackground(gradientDrawableM18658a);
    }
}

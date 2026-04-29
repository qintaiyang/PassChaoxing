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
public class AiTimbreView extends LinearLayout {

    /* renamed from: a */
    public RelativeLayout f18738a;

    /* renamed from: b */
    public ImageView f18739b;

    /* renamed from: c */
    public TextView f18740c;

    public AiTimbreView(Context context) {
        this(context, null);
    }

    public AiTimbreView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final GradientDrawable m21943a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke((int) C5659d.m18810a(getContext(), 2.0f), -16737793);
        return gradientDrawable;
    }

    public void setTimbreImage(@DrawableRes int i11) {
        this.f18739b.setImageResource(i11);
    }

    public void setTimbreName(String str) {
        this.f18740c.setText(str);
    }

    public AiTimbreView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setOrientation(1);
        m21944b();
    }

    /* renamed from: b */
    public final void m21944b() {
        View.inflate(getContext(), C5947R.layout.cxai_view_setting_timbre, this);
        this.f18738a = (RelativeLayout) findViewById(C5947R.id.rl_timbre);
        this.f18739b = (ImageView) findViewById(C5947R.id.iv_timbre);
        this.f18740c = (TextView) findViewById(C5947R.id.tv_timbre_name);
    }

    public void setSelectedTimbre(boolean z11) {
        GradientDrawable gradientDrawableM21943a;
        setSelected(z11);
        RelativeLayout relativeLayout = this.f18738a;
        if (z11) {
            gradientDrawableM21943a = m21943a();
        } else {
            gradientDrawableM21943a = null;
        }
        relativeLayout.setBackground(gradientDrawableM21943a);
    }
}

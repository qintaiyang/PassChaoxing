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
public class AiTimbreView extends LinearLayout {

    /* renamed from: a */
    public RelativeLayout f17011a;

    /* renamed from: b */
    public ImageView f17012b;

    /* renamed from: c */
    public TextView f17013c;

    public AiTimbreView(Context context) {
        this(context, null);
    }

    public AiTimbreView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final GradientDrawable m18701a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke((int) C5133d.m15540a(getContext(), 2.0f), -16737793);
        return gradientDrawable;
    }

    public void setTimbreImage(@DrawableRes int i9) {
        this.f17012b.setImageResource(i9);
    }

    public void setTimbreName(String str) {
        this.f17013c.setText(str);
    }

    public AiTimbreView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        setOrientation(1);
        m18702b();
    }

    /* renamed from: b */
    public final void m18702b() {
        View.inflate(getContext(), C5421R.layout.cxai_view_setting_timbre, this);
        this.f17011a = (RelativeLayout) findViewById(C5421R.id.rl_timbre);
        this.f17012b = (ImageView) findViewById(C5421R.id.iv_timbre);
        this.f17013c = (TextView) findViewById(C5421R.id.tv_timbre_name);
    }

    public void setSelectedTimbre(boolean z9) {
        GradientDrawable gradientDrawableM18701a;
        setSelected(z9);
        RelativeLayout relativeLayout = this.f17011a;
        if (z9) {
            gradientDrawableM18701a = m18701a();
        } else {
            gradientDrawableM18701a = null;
        }
        relativeLayout.setBackground(gradientDrawableM18701a);
    }
}

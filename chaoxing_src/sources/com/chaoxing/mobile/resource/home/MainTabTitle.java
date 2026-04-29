package com.chaoxing.mobile.resource.home;

import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MainTabTitle extends RelativeLayout {

    /* renamed from: a */
    public TextView f77856a;

    /* renamed from: b */
    public ImageView f77857b;

    /* renamed from: c */
    public String f77858c;

    /* renamed from: d */
    public boolean f77859d;

    /* renamed from: e */
    public TextPaint f77860e;

    public MainTabTitle(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public final void m83672d() {
        this.f77857b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.f77857b.getMeasuredWidth();
        int iM23592a = ((int) C6514d.m23592a(getContext(), 5.0f)) + measuredWidth;
        this.f77856a.setPadding(iM23592a, 0, iM23592a, 0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f77857b.getLayoutParams();
        layoutParams.leftMargin = -measuredWidth;
        layoutParams.addRule(1, C8207R.id.tv_main_tab_title);
        this.f77857b.setLayoutParams(layoutParams);
    }

    public MainTabTitle(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public static StaticLayout m83669a(int width, String content, TextPaint paint) {
        if (Build.VERSION.SDK_INT < 23) {
            return new StaticLayout(content, paint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(content, 0, content.length(), paint, width);
        builderObtain.setAlignment(Layout.Alignment.ALIGN_NORMAL);
        builderObtain.setIncludePad(true);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        return builderObtain.build();
    }

    /* renamed from: b */
    public void m83670b() {
        this.f77857b.setVisibility(8);
    }

    /* renamed from: e */
    public void m83673e(boolean isUp) {
        this.f77857b.setRotation(isUp ? 180.0f : 0.0f);
        this.f77857b.setVisibility(0);
    }

    public ImageView getArrow() {
        return this.f77857b;
    }

    public String getInviteTitle() {
        return this.f77858c;
    }

    public void setArrow(@DrawableRes int resId) {
        this.f77857b.setImageResource(resId);
        if (!this.f77859d) {
            m83672d();
            this.f77859d = true;
        }
        this.f77857b.setVisibility(0);
    }

    public void setEducationTitle(String educationTitle) {
        this.f77856a.setText(educationTitle);
    }

    public void setInviteTitle(String inviteTitle) {
        this.f77858c = inviteTitle;
    }

    public void setTitle(String title) {
        this.f77856a.setText(title);
    }

    public void setTitleColor(@ColorInt int color) {
        this.f77856a.setTextColor(color);
    }

    public MainTabTitle(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f77860e = new TextPaint(1);
        m83671c();
    }

    /* renamed from: c */
    public final void m83671c() {
        View.inflate(getContext(), C8207R.layout.view_main_tab_title, this);
        this.f77856a = (TextView) findViewById(C8207R.id.tv_main_tab_title);
        this.f77857b = (ImageView) findViewById(C8207R.id.iv_main_tab_arrow);
        this.f77860e.setTextSize(this.f77856a.getTextSize());
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        float f11;
        super.onLayout(changed, l11, t11, r11, b11);
        String string = this.f77856a.getText().toString();
        if (C33960f.m137137m(string)) {
            int measuredWidth = (int) ((getMeasuredWidth() - (this.f77857b.getMeasuredWidth() * 2)) - C6514d.m23592a(getContext(), 10.0f));
            if (measuredWidth > 0) {
                int lineCount = m83669a(measuredWidth, string, this.f77860e).getLineCount();
                float textSize = this.f77856a.getTextSize();
                TextView textView = this.f77856a;
                if (lineCount > 1) {
                    f11 = 14.0f;
                } else {
                    f11 = 18.0f;
                }
                textView.setTextSize(1, f11);
                if (textSize != this.f77856a.getTextSize()) {
                    this.f77856a.requestLayout();
                }
            }
        }
    }
}

package com.chaoxing.mobile.study.home.education;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EducationHeader extends LinearLayout {

    /* renamed from: a */
    public TextView f81595a;

    public EducationHeader(Context context) {
        this(context, null);
    }

    public EducationHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m88121a() {
        View view = new View(getContext());
        view.setBackgroundColor(Color.parseColor("#F5F6F8"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.height = (int) C6514d.m23592a(getContext(), 8.0f);
        view.setLayoutParams(layoutParams);
        addView(view);
    }

    public void setEducation(String education) {
        this.f81595a.setText(education);
    }

    public EducationHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(1);
        setBackgroundColor(Color.parseColor("#FFFFFF"));
        m88122b();
    }

    /* renamed from: b */
    public final void m88122b() {
        View.inflate(getContext(), C8207R.layout.item_pw_invite_code_select_education_stage, this);
        this.f81595a = (TextView) findViewById(C8207R.id.tv_education);
        m88121a();
    }
}

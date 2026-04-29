package com.chaoxing.mobile.resource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NewEndCourseListFooter extends RelativeLayout {

    /* renamed from: a */
    public Context f76498a;

    /* renamed from: b */
    public View f76499b;

    /* renamed from: c */
    public TextView f76500c;

    public NewEndCourseListFooter(Context context) {
        this(context, null);
    }

    public NewEndCourseListFooter(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m82340a() {
        this.f76499b.setVisibility(8);
    }

    /* renamed from: b */
    public final void m82341b() {
        this.f76499b = LayoutInflater.from(this.f76498a).inflate(C8207R.layout.new_course_list_footer, (ViewGroup) null);
        addView(this.f76499b, new RelativeLayout.LayoutParams(-1, -2));
        this.f76500c = (TextView) this.f76499b.findViewById(C8207R.id.tv_label);
    }

    /* renamed from: c */
    public void m82342c() {
        this.f76499b.setVisibility(0);
    }

    public void setLabel(String label) {
        this.f76500c.setText(label);
    }

    public void setLabelTextColor(int color) {
        this.f76500c.setTextColor(color);
    }

    public NewEndCourseListFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f76498a = context;
        m82341b();
    }
}

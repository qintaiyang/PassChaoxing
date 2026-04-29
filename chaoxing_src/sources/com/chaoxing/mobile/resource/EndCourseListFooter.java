package com.chaoxing.mobile.resource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.makeramen.roundedimageview.RoundedImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class EndCourseListFooter extends RelativeLayout {

    /* renamed from: a */
    public Context f76441a;

    /* renamed from: b */
    public View f76442b;

    /* renamed from: c */
    public View f76443c;

    /* renamed from: d */
    public RoundedImageView f76444d;

    /* renamed from: e */
    public TextView f76445e;

    public EndCourseListFooter(Context context) {
        this(context, null);
    }

    public EndCourseListFooter(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m82295a() {
        this.f76442b.setVisibility(8);
    }

    /* renamed from: b */
    public void m82296b() {
        this.f76442b.findViewById(C8207R.id.view_d8).setVisibility(8);
        this.f76442b.findViewById(C8207R.id.view_d1).setVisibility(0);
    }

    /* renamed from: c */
    public void m82297c() {
        this.f76443c.setVisibility(8);
    }

    /* renamed from: d */
    public final void m82298d() {
        this.f76442b = LayoutInflater.from(this.f76441a).inflate(C8207R.layout.course_list_footer, (ViewGroup) null);
        addView(this.f76442b, new RelativeLayout.LayoutParams(-1, -2));
        this.f76443c = this.f76442b.findViewById(C8207R.id.rl_icon);
        this.f76444d = (RoundedImageView) this.f76442b.findViewById(C8207R.id.iv_icon);
        this.f76445e = (TextView) this.f76442b.findViewById(C8207R.id.tv_label);
    }

    /* renamed from: e */
    public void m82299e() {
        this.f76442b.setVisibility(0);
    }

    /* renamed from: f */
    public void m82300f() {
        this.f76442b.findViewById(C8207R.id.view_d8).setVisibility(0);
        this.f76442b.findViewById(C8207R.id.view_d1).setVisibility(8);
    }

    public void setIcon(int icon) {
        this.f76444d.setImageResource(icon);
    }

    public void setLabel(String label) {
        this.f76445e.setText(label);
    }

    public void setLabelTextColor(int color) {
        this.f76445e.setTextColor(color);
    }

    public EndCourseListFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f76441a = context;
        m82298d();
    }
}

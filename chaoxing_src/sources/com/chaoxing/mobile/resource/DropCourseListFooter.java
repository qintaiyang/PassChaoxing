package com.chaoxing.mobile.resource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DropCourseListFooter extends RelativeLayout {

    /* renamed from: a */
    public Context f76416a;

    /* renamed from: b */
    public View f76417b;

    /* renamed from: c */
    public TextView f76418c;

    /* renamed from: d */
    public ImageView f76419d;

    public DropCourseListFooter(Context context) {
        this(context, null);
    }

    public DropCourseListFooter(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m82273a() {
        this.f76417b.setVisibility(8);
    }

    /* renamed from: b */
    public final void m82274b() {
        this.f76417b = LayoutInflater.from(this.f76416a).inflate(C8207R.layout.drop_course_list_footer, (ViewGroup) null);
        addView(this.f76417b, new RelativeLayout.LayoutParams(-1, -2));
        this.f76418c = (TextView) this.f76417b.findViewById(C8207R.id.tv_label);
    }

    /* renamed from: c */
    public void m82275c() {
        this.f76417b.setVisibility(0);
    }

    public void setLabel(String label) {
        this.f76418c.setText(label);
    }

    public void setLabelTextColor(int color) {
        this.f76418c.setTextColor(color);
    }

    public DropCourseListFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f76416a = context;
        m82274b();
    }
}

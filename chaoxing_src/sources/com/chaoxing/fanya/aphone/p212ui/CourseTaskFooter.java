package com.chaoxing.fanya.aphone.p212ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseTaskFooter extends RelativeLayout {

    /* renamed from: a */
    public View f21864a;

    /* renamed from: b */
    public TextView f21865b;

    public CourseTaskFooter(Context context) {
        this(context, null);
    }

    public CourseTaskFooter(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m25697a() {
        this.f21864a.setVisibility(8);
        this.f21865b.setVisibility(8);
    }

    /* renamed from: b */
    public void m25698b() {
        this.f21864a.setVisibility(0);
        this.f21865b.setVisibility(0);
    }

    public void setFooterText(String text) {
        this.f21865b.setText(text);
    }

    public CourseTaskFooter(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(getContext(), C8207R.layout.course_task_footer, this);
        this.f21864a = findViewById(C8207R.id.content_view);
        this.f21865b = (TextView) findViewById(C8207R.id.tv_un_fold_mission);
    }
}

package com.chaoxing.fanya.aphone.p212ui;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.fanya.aphone.view.CircleProgressBar;
import com.chaoxing.mobile.C8207R;
import io.noties.markwon.image.C34306j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseKnowledgeHeader extends RelativeLayout {

    /* renamed from: a */
    public View f21853a;

    /* renamed from: b */
    public TextView f21854b;

    /* renamed from: c */
    public TextView f21855c;

    /* renamed from: d */
    public TextView f21856d;

    /* renamed from: e */
    public CircleProgressBar f21857e;

    public CourseKnowledgeHeader(Context context) {
        this(context, null);
    }

    public CourseKnowledgeHeader(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m25686a() {
        if (this.f21853a.getVisibility() != 8) {
            this.f21853a.setVisibility(8);
        }
    }

    /* renamed from: b */
    public void m25687b(int finishJobCount, int totalJobCount) {
        if (totalJobCount < 0) {
            m25686a();
            return;
        }
        this.f21853a.setContentDescription("已完成任务点数" + finishJobCount + "总任务点数" + totalJobCount);
        TextView textView = this.f21854b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(finishJobCount);
        sb2.append("");
        textView.setText(sb2.toString());
        this.f21855c.setText(" / " + totalJobCount);
        TextView textView2 = this.f21856d;
        StringBuilder sb3 = new StringBuilder();
        int i11 = (finishJobCount * 100) / totalJobCount;
        sb3.append(i11);
        sb3.append(C34306j.f129810a);
        textView2.setText(sb3.toString());
        this.f21857e.setMaxProgress(100);
        this.f21857e.setProgress(i11 <= 100 ? i11 < 0 ? 0 : i11 : 100);
        this.f21857e.setBgColor(Color.parseColor("#DDE6EC"));
        this.f21857e.setProgressColor(Color.parseColor("#00E183"));
    }

    /* renamed from: c */
    public void m25688c() {
        if (this.f21853a.getVisibility() != 0) {
            this.f21853a.setVisibility(0);
        }
    }

    public CourseKnowledgeHeader(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(getContext(), C8207R.layout.course_knowledge_header, this);
        this.f21853a = findViewById(C8207R.id.content_view);
        this.f21854b = (TextView) findViewById(C8207R.id.tv_job_unfinish_count);
        this.f21855c = (TextView) findViewById(C8207R.id.tv_job_total_count);
        this.f21857e = (CircleProgressBar) findViewById(C8207R.id.progress_bar);
        this.f21856d = (TextView) findViewById(C8207R.id.tv_job_percent);
    }
}

package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseExamWorkLabel extends LinearLayout {

    /* renamed from: a */
    public View f22188a;

    /* renamed from: b */
    public View f22189b;

    /* renamed from: c */
    public TextView f22190c;

    /* renamed from: d */
    public TextView f22191d;

    /* renamed from: e */
    public InterfaceC7021b f22192e;

    /* renamed from: f */
    public RoundedImageView f22193f;

    /* renamed from: g */
    public View f22194g;

    /* renamed from: h */
    public TextView f22195h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseExamWorkLabel$a */
    public class ViewOnClickListenerC7020a implements View.OnClickListener {
        public ViewOnClickListenerC7020a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseExamWorkLabel.this.f22192e != null) {
                CourseExamWorkLabel.this.f22192e.mo26032a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseExamWorkLabel$b */
    public interface InterfaceC7021b {
        /* renamed from: a */
        void mo26032a();
    }

    public CourseExamWorkLabel(Context context) {
        this(context, null);
    }

    public CourseExamWorkLabel(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m26028b() {
        View view = this.f22189b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: c */
    public void m26029c() {
        TextView textView = this.f22195h;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: e */
    public void m26031e() {
        TextView textView = this.f22195h;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    public void setCourseAuthority(CourseAuthority courseAuthority) {
        if (courseAuthority == null) {
            return;
        }
        if (courseAuthority.getExamine() == 0 && courseAuthority.getHomework() == 0) {
            this.f22189b.setVisibility(8);
            return;
        }
        if (courseAuthority.getExamine() == 1 && courseAuthority.getHomework() == 1) {
            this.f22189b.setVisibility(0);
            setTvLabel(getResources().getString(C8207R.string.course_exam_test));
        } else if (courseAuthority.getExamine() == 1) {
            this.f22189b.setVisibility(0);
            setTvLabel(getResources().getString(C8207R.string.course_exam));
        } else {
            this.f22189b.setVisibility(0);
            setTvLabel(getResources().getString(C8207R.string.course_homework));
        }
    }

    public void setLogo(int resId) {
        this.f22193f.setImageResource(resId);
    }

    public void setOnClickListener(InterfaceC7021b onClickListener) {
        this.f22192e = onClickListener;
    }

    public void setShowDivider(boolean mShowDivider) {
        if (mShowDivider) {
            this.f22194g.setVisibility(0);
        } else {
            this.f22194g.setVisibility(8);
        }
    }

    public void setStudentCourseAuthority(CourseAuthority courseAuthority) {
        if (courseAuthority == null) {
            return;
        }
        if (courseAuthority.getPhoneExam() == 0 && courseAuthority.getPhoneWork() == 0) {
            this.f22189b.setVisibility(8);
            return;
        }
        if (courseAuthority.getPhoneExam() == 1 && courseAuthority.getPhoneWork() == 1) {
            this.f22189b.setVisibility(0);
            setTvLabel(getResources().getString(C8207R.string.course_exam_test));
        } else if (courseAuthority.getPhoneExam() == 1) {
            this.f22189b.setVisibility(0);
            setTvLabel(getResources().getString(C8207R.string.course_exam));
        } else {
            this.f22189b.setVisibility(0);
            setTvLabel(getResources().getString(C8207R.string.course_homework));
        }
    }

    public void setTvLabel(String label) {
        this.f22190c.setText(label);
    }

    public CourseExamWorkLabel(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m26030d();
    }

    /* renamed from: d */
    public final void m26030d() {
        this.f22188a = View.inflate(getContext(), C8207R.layout.course_exam_work_label, this);
        this.f22189b = findViewById(C8207R.id.rootView);
        this.f22190c = (TextView) findViewById(C8207R.id.tv_label);
        this.f22191d = (TextView) findViewById(C8207R.id.tv_count);
        this.f22194g = findViewById(C8207R.id.divider);
        this.f22188a.setOnClickListener(new ViewOnClickListenerC7020a());
        this.f22193f = (RoundedImageView) findViewById(C8207R.id.iv_left);
        TextView textView = (TextView) findViewById(C8207R.id.tv_tip);
        this.f22195h = textView;
        textView.setVisibility(8);
    }
}

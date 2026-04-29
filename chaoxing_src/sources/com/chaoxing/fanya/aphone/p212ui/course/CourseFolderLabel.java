package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseFolderLabel extends LinearLayout {

    /* renamed from: a */
    public View f22197a;

    /* renamed from: b */
    public TextView f22198b;

    /* renamed from: c */
    public TextView f22199c;

    /* renamed from: d */
    public TextView f22200d;

    /* renamed from: e */
    public InterfaceC7023b f22201e;

    /* renamed from: f */
    public RoundedImageView f22202f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseFolderLabel$a */
    public class ViewOnClickListenerC7022a implements View.OnClickListener {
        public ViewOnClickListenerC7022a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseFolderLabel.this.f22201e != null) {
                CourseFolderLabel.this.f22201e.m26037a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseFolderLabel$b */
    public interface InterfaceC7023b {
        /* renamed from: a */
        void m26037a();
    }

    public CourseFolderLabel(Context context) {
        this(context, null);
    }

    public CourseFolderLabel(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m26034b() {
        this.f22197a.setVisibility(8);
    }

    /* renamed from: d */
    public void m26036d() {
        this.f22197a.setVisibility(0);
    }

    public void setLogo(int resId) {
        this.f22202f.setImageResource(resId);
    }

    public void setOnClickListener(InterfaceC7023b onClickListener) {
        this.f22201e = onClickListener;
    }

    public void setTvLabel(String label) {
        this.f22198b.setText(label);
    }

    public CourseFolderLabel(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m26035c();
    }

    /* renamed from: c */
    public final void m26035c() {
        this.f22197a = View.inflate(getContext(), C8207R.layout.course_folder_label, this).findViewById(C8207R.id.content_view);
        TextView textView = (TextView) findViewById(C8207R.id.tv_label);
        this.f22198b = textView;
        textView.setText(getResources().getString(C8207R.string.on_class_ppt));
        this.f22198b.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_content);
        this.f22199c = textView2;
        textView2.setText(getResources().getString(C8207R.string.share_to_teacher));
        this.f22200d = (TextView) findViewById(C8207R.id.tv_count);
        this.f22197a.setOnClickListener(new ViewOnClickListenerC7022a());
        this.f22202f = (RoundedImageView) findViewById(C8207R.id.iv_left);
    }
}

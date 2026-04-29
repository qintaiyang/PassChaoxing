package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttCourseCloneInfo;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewCourseClone extends AttachmentView {

    /* renamed from: m */
    public RelativeLayout f27215m;

    /* renamed from: n */
    public RoundedImageView f27216n;

    /* renamed from: o */
    public TextView f27217o;

    /* renamed from: p */
    public TextView f27218p;

    /* renamed from: q */
    public ImageView f27219q;

    /* renamed from: r */
    public LinearLayout f27220r;

    /* renamed from: s */
    public TextView f27221s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourseClone$a */
    public class ViewOnClickListenerC8371a implements View.OnClickListener {
        public ViewOnClickListenerC8371a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCourseClone.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourseClone$b */
    public class ViewOnClickListenerC8372b implements View.OnClickListener {
        public ViewOnClickListenerC8372b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCourseClone attachmentViewCourseClone = AttachmentViewCourseClone.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewCourseClone.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewCourseClone.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewCourseClone(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewCourseClone(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: k */
    private void m31925k() {
        setOnClickListener(new ViewOnClickListenerC8372b());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27217o;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttCourseCloneInfo() == null || this.f27118g.getAttachmentType() != 40) {
            mo31894f();
            return;
        }
        AttCourseCloneInfo attCourseCloneInfo = this.f27118g.getAttCourseCloneInfo();
        String strM31926i = m31926i(attCourseCloneInfo);
        if (C33960f.m137127c(strM31926i)) {
            this.f27216n.setImageDrawable(getContext().getResources().getDrawable(C8279R.drawable.lib_attachment_icon_default_image));
        } else {
            C33962h.m137153b(getContext(), strM31926i, this.f27216n, C8279R.drawable.lib_attachment_icon_default_image);
        }
        this.f27216n.setVisibility(0);
        if (TextUtils.isEmpty(attCourseCloneInfo.getCourseTeacher())) {
            this.f27218p.setVisibility(8);
        } else {
            this.f27218p.setText(attCourseCloneInfo.getCourseTeacher());
            this.f27218p.setVisibility(0);
        }
        String courseName = attCourseCloneInfo.getCourseName();
        if (TextUtils.isEmpty(courseName)) {
            this.f27217o.setVisibility(8);
        } else {
            this.f27217o.setVisibility(0);
            this.f27217o.setText(courseName);
        }
        if (this.f27116e == 1) {
            this.f27219q.setVisibility(0);
            this.f27219q.setOnClickListener(new ViewOnClickListenerC8371a());
        } else {
            this.f27219q.setVisibility(8);
            this.f27219q.setOnClickListener(null);
        }
        m31895g(this.f27219q, this.f27215m);
        m31925k();
    }

    public AttachmentViewCourseClone(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m31924j();
    }

    /* renamed from: j */
    private void m31924j() {
        LayoutInflater.from(getContext()).inflate(C8279R.layout.lib_attachment_view_course_common, (ViewGroup) this, true);
        this.f27215m = (RelativeLayout) findViewById(C8279R.id.course);
        this.f27216n = (RoundedImageView) findViewById(C8279R.id.iv_course_icon);
        this.f27217o = (TextView) findViewById(C8279R.id.tv_course_content);
        this.f27218p = (TextView) findViewById(C8279R.id.tv_course_unit);
        this.f27219q = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27220r = (LinearLayout) findViewById(C8279R.id.llmid);
        this.f27221s = (TextView) findViewById(C8279R.id.tvCourseTag);
    }

    /* renamed from: i */
    public final String m31926i(AttCourseCloneInfo attCourseCloneInfo) {
        String courseLogo = attCourseCloneInfo.getCourseLogo();
        if (!C33960f.m137127c(courseLogo)) {
            return ImageUrlBuilder.m98169l(courseLogo).m98180k(120).m98171b();
        }
        return courseLogo;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

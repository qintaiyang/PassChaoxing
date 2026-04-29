package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.bean.AttCourseDiscuss;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewCourseDiscuss extends AttachmentView {

    /* renamed from: m */
    public ViewGroup f27224m;

    /* renamed from: n */
    public ImageView f27225n;

    /* renamed from: o */
    public TextView f27226o;

    /* renamed from: p */
    public ImageView f27227p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourseDiscuss$a */
    public class ViewOnClickListenerC8373a implements View.OnClickListener {
        public ViewOnClickListenerC8373a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCourseDiscuss.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourseDiscuss$b */
    public class ViewOnClickListenerC8374b implements View.OnClickListener {
        public ViewOnClickListenerC8374b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCourseDiscuss attachmentViewCourseDiscuss = AttachmentViewCourseDiscuss.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewCourseDiscuss.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewCourseDiscuss.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewCourseDiscuss(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewCourseDiscuss(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: i */
    private void m31927i() {
        setOnClickListener(new ViewOnClickListenerC8374b());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27226o;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_course_discuss() == null) {
            mo31894f();
            return;
        }
        AttCourseDiscuss att_course_discuss = this.f27118g.getAtt_course_discuss();
        String logo = att_course_discuss.getLogo();
        if (C33960f.m137127c(logo)) {
            this.f27225n.setImageResource(C8279R.drawable.lib_attachment_ic_course_topic);
        } else {
            Context context = getContext();
            ImageView imageView = this.f27225n;
            int i11 = C8279R.drawable.lib_attachment_ic_course_topic;
            C33962h.m137154c(context, logo, imageView, i11, i11);
            this.f27225n.setBackgroundColor(Color.parseColor("#dddee0"));
            this.f27225n.setVisibility(0);
        }
        if (C33960f.m137127c(att_course_discuss.getTitle())) {
            this.f27226o.setText("讨论");
        } else {
            this.f27226o.setText(att_course_discuss.getTitle());
            this.f27226o.setVisibility(0);
        }
        if (this.f27116e == 1) {
            this.f27227p.setVisibility(0);
            this.f27227p.setOnClickListener(new ViewOnClickListenerC8373a());
        } else {
            this.f27227p.setVisibility(8);
            this.f27227p.setOnClickListener(null);
        }
        m31895g(this.f27227p, this.f27224m);
        m31927i();
    }

    public AttachmentViewCourseDiscuss(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_course_discuss, (ViewGroup) this, true);
        this.f27224m = (ViewGroup) findViewById(C8279R.id.group);
        this.f27225n = (ImageView) findViewById(C8279R.id.iv_group_icon);
        this.f27226o = (TextView) findViewById(C8279R.id.tv_name);
        this.f27227p = (ImageView) findViewById(C8279R.id.iv_remove);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

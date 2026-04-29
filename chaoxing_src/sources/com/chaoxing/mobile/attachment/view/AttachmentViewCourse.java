package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;
import ne.C37916l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewCourse extends AttachmentView {

    /* renamed from: m */
    public InterfaceC8370e f27205m;

    /* renamed from: n */
    public LinearLayout f27206n;

    /* renamed from: o */
    public RoundedImageView f27207o;

    /* renamed from: p */
    public TextView f27208p;

    /* renamed from: q */
    public TextView f27209q;

    /* renamed from: r */
    public ImageView f27210r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourse$a */
    public class C8366a implements InterfaceC8370e {
        public C8366a() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentView.InterfaceC8346d
        /* renamed from: b */
        public void mo31896b(Attachment attachment) {
            AttachmentViewCourse.this.f27112a.mo31896b(attachment);
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewCourse.InterfaceC8370e
        /* renamed from: c */
        public void mo31923c(Attachment attachment) {
            C37916l.m156016d().mo156046l(AttachmentViewCourse.this.getContext(), attachment);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourse$b */
    public class ViewOnClickListenerC8367b implements View.OnClickListener {
        public ViewOnClickListenerC8367b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCourse.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourse$c */
    public class ViewOnClickListenerC8368c implements View.OnClickListener {
        public ViewOnClickListenerC8368c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCourse attachmentViewCourse = AttachmentViewCourse.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewCourse.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewCourse.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourse$d */
    public class ViewOnClickListenerC8369d implements View.OnClickListener {
        public ViewOnClickListenerC8369d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCourse attachmentViewCourse = AttachmentViewCourse.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewCourse.f27113b;
            if (interfaceC8346d instanceof InterfaceC8370e) {
                ((InterfaceC8370e) interfaceC8346d).mo31923c(attachmentViewCourse.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourse$e */
    public interface InterfaceC8370e extends AttachmentView.InterfaceC8346d {
        /* renamed from: c */
        void mo31923c(Attachment attachment);
    }

    public AttachmentViewCourse(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewCourse(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    private void m31921j() {
        setOnClickListener(new ViewOnClickListenerC8368c());
        this.f27209q.setOnClickListener(new ViewOnClickListenerC8369d());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27208p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_course() == null) {
            mo31894f();
            return;
        }
        AttCourse att_course = this.f27118g.getAtt_course();
        String strM31922i = m31922i(att_course);
        if (C33960f.m137127c(strM31922i)) {
            this.f27207o.setImageDrawable(getContext().getResources().getDrawable(C8279R.drawable.lib_attachment_icon_default_image));
            this.f27207o.setVisibility(0);
        } else {
            C33962h.m137153b(getContext(), strM31922i, this.f27207o, C8279R.drawable.lib_attachment_icon_default_image);
            this.f27207o.setVisibility(0);
        }
        if (C33960f.m137129e(att_course.getKnowledgeLabel())) {
            this.f27208p.setVisibility(8);
        } else {
            this.f27208p.setVisibility(0);
            this.f27208p.setText(att_course.getKnowledgeLabel());
        }
        if (C33960f.m137129e(att_course.getCourseName())) {
            this.f27209q.setVisibility(8);
        } else {
            this.f27209q.setVisibility(0);
            this.f27209q.setText(att_course.getCourseName());
        }
        if (this.f27116e == 1) {
            this.f27210r.setVisibility(0);
            this.f27210r.setOnClickListener(new ViewOnClickListenerC8367b());
        } else {
            this.f27210r.setVisibility(8);
            this.f27210r.setOnClickListener(null);
        }
        m31895g(this.f27210r, this.f27206n);
        m31921j();
    }

    public AttachmentViewCourse(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f27205m = new C8366a();
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_course, (ViewGroup) this, true);
        this.f27113b = this.f27205m;
        this.f27206n = (LinearLayout) findViewById(C8279R.id.course);
        this.f27207o = (RoundedImageView) findViewById(C8279R.id.iv_course_icon);
        this.f27208p = (TextView) findViewById(C8279R.id.tv_course_content);
        this.f27209q = (TextView) findViewById(C8279R.id.tv_course_unit);
        this.f27210r = (ImageView) findViewById(C8279R.id.iv_remove);
    }

    /* renamed from: i */
    public final String m31922i(AttCourse attCourse) {
        String knowledgeLogo = attCourse.getKnowledgeLogo();
        if (!C33960f.m137127c(knowledgeLogo)) {
            return ImageUrlBuilder.m98169l(knowledgeLogo).m98180k(120).m98171b();
        }
        return knowledgeLogo;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

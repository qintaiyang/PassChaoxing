package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.bean.AttCourseInfo;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.widget.AttBadgeView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;
import ne.C37916l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewChatCourse extends AttachmentView {

    /* renamed from: m */
    public Context f27152m;

    /* renamed from: n */
    public LayoutInflater f27153n;

    /* renamed from: o */
    public ImageView f27154o;

    /* renamed from: p */
    public TextView f27155p;

    /* renamed from: q */
    public TextView f27156q;

    /* renamed from: r */
    public AttBadgeView f27157r;

    /* renamed from: s */
    public AttChatCourse f27158s;

    /* renamed from: t */
    public ImageView f27159t;

    /* renamed from: u */
    public ViewGroup f27160u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewChatCourse$a */
    public class ViewOnClickListenerC8354a implements View.OnClickListener {
        public ViewOnClickListenerC8354a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewChatCourse.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewChatCourse(Context context) {
        super(context);
        m31904l(context);
    }

    /* renamed from: l */
    private void m31904l(Context context) {
        this.f27152m = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27153n = layoutInflaterFrom;
        layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_chat_course, (ViewGroup) this, true);
        m31907m();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27155p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 15 || this.f27118g.getAtt_chat_course() == null) {
            setVisibility(8);
            setOnClickListener(null);
            setOnLongClickListener(null);
            return;
        }
        if (this.f27157r == null) {
            AttBadgeView attBadgeView = new AttBadgeView(getContext());
            this.f27157r = attBadgeView;
            attBadgeView.setTargetView(this);
        }
        AttChatCourse att_chat_course = this.f27118g.getAtt_chat_course();
        this.f27158s = att_chat_course;
        String strM31906k = !TextUtils.isEmpty(att_chat_course.getLogo()) ? m31906k(this.f27158s.getLogo()) : null;
        if (C33960f.m137127c(strM31906k)) {
            this.f27154o.setVisibility(8);
        } else {
            C33962h.m137153b(this.f27152m, strM31906k, this.f27154o, C8279R.drawable.lib_attachment_icon_default_image);
            this.f27154o.setVisibility(0);
        }
        if (C33960f.m137127c(this.f27158s.getSubTitle())) {
            this.f27156q.setVisibility(8);
        } else {
            this.f27156q.setText(this.f27158s.getSubTitle());
            this.f27156q.setVisibility(0);
        }
        if (C33960f.m137127c(this.f27158s.getTitle())) {
            this.f27155p.setVisibility(8);
        } else {
            this.f27155p.setText(this.f27158s.getTitle());
            this.f27155p.setVisibility(0);
        }
        if (this.f27158s.getStatus() == 0 && C37916l.m156016d().mo156040f(this.f27152m)) {
            this.f27157r.setVisibility(0);
        } else {
            this.f27157r.setVisibility(8);
        }
        m31905j(this.f27158s, this.f27158s.getCourseInfo());
        if (this.f27116e == 1) {
            this.f27159t.setVisibility(0);
            this.f27159t.setOnClickListener(new ViewOnClickListenerC8354a());
        } else {
            this.f27159t.setVisibility(8);
            this.f27159t.setOnClickListener(null);
        }
        m31895g(this.f27159t, this.f27160u);
    }

    /* renamed from: j */
    public final void m31905j(AttChatCourse attChatCourse, AttCourseInfo attCourseInfo) {
        setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.attachment.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttachmentViewChatCourse.m31903i(this.f27633a, view);
            }
        });
    }

    /* renamed from: m */
    public final void m31907m() {
        this.f27154o = (ImageView) findViewById(C8279R.id.ivImage);
        this.f27155p = (TextView) findViewById(C8279R.id.tvTitle);
        this.f27156q = (TextView) findViewById(C8279R.id.tvContent);
        this.f27159t = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27160u = (ViewGroup) findViewById(C8279R.id.rlContainer);
    }

    public AttachmentViewChatCourse(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m31904l(context);
    }

    /* renamed from: i */
    public static /* synthetic */ void m31903i(AttachmentViewChatCourse attachmentViewChatCourse, View view) {
        attachmentViewChatCourse.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewChatCourse.f27113b;
        if (interfaceC8346d != null) {
            interfaceC8346d.mo31896b(attachmentViewChatCourse.f27118g);
            attachmentViewChatCourse.f27157r.setVisibility(8);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k */
    public final String m31906k(String str) {
        if (!C33960f.m137127c(str)) {
            return ImageUrlBuilder.m98169l(str).m98180k(120).m98171b();
        }
        return str;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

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
import com.chaoxing.mobile.attachment.model.Att_CourseInfo;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewCourseInfo extends AttachmentView {

    /* renamed from: m */
    public LinearLayout f27230m;

    /* renamed from: n */
    public RoundedImageView f27231n;

    /* renamed from: o */
    public TextView f27232o;

    /* renamed from: p */
    public TextView f27233p;

    /* renamed from: q */
    public TextView f27234q;

    /* renamed from: r */
    public ImageView f27235r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourseInfo$a */
    public class ViewOnClickListenerC8375a implements View.OnClickListener {
        public ViewOnClickListenerC8375a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCourseInfo.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourseInfo$b */
    public class ViewOnClickListenerC8376b implements View.OnClickListener {
        public ViewOnClickListenerC8376b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCourseInfo attachmentViewCourseInfo = AttachmentViewCourseInfo.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewCourseInfo.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewCourseInfo.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewCourseInfo(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewCourseInfo(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: i */
    private void m31928i() {
        setOnClickListener(new ViewOnClickListenerC8376b());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27232o;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_lesson() == null) {
            mo31894f();
            return;
        }
        Att_CourseInfo att_lesson = this.f27118g.getAtt_lesson();
        String name = att_lesson.getName();
        String imageurl = att_lesson.getImageurl();
        String uname = att_lesson.getUname();
        this.f27231n.setVisibility(0);
        C33962h.m137153b(getContext(), imageurl, this.f27231n, C8279R.drawable.lib_attachment_icon_default_image);
        if (C33960f.m137127c(name)) {
            this.f27232o.setVisibility(8);
        } else {
            this.f27232o.setText(name);
            this.f27232o.setVisibility(8);
        }
        if (C33960f.m137127c(uname)) {
            this.f27234q.setVisibility(8);
        } else {
            this.f27234q.setText(uname);
            this.f27234q.setVisibility(0);
        }
        if (this.f27116e == 1) {
            this.f27235r.setVisibility(0);
            this.f27235r.setOnClickListener(new ViewOnClickListenerC8375a());
        } else {
            this.f27235r.setVisibility(8);
            this.f27235r.setOnClickListener(null);
        }
        m31895g(this.f27235r, this.f27230m);
        m31928i();
    }

    public AttachmentViewCourseInfo(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_course_info, (ViewGroup) this, true);
        this.f27230m = (LinearLayout) findViewById(C8279R.id.course_info);
        this.f27231n = (RoundedImageView) findViewById(C8279R.id.iv_course_icon);
        this.f27232o = (TextView) findViewById(C8279R.id.tvClassName);
        this.f27233p = (TextView) findViewById(C8279R.id.tv_tag);
        this.f27234q = (TextView) findViewById(C8279R.id.tv_course_creator);
        this.f27235r = (ImageView) findViewById(C8279R.id.iv_remove);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

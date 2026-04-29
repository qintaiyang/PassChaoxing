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
import com.chaoxing.mobile.attachment.bean.AttCourseVideo;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.google.android.material.imageview.ShapeableImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewCourseVideo extends AttachmentView {

    /* renamed from: m */
    public AttachmentView.InterfaceC8346d f27238m;

    /* renamed from: n */
    public LinearLayout f27239n;

    /* renamed from: o */
    public ShapeableImageView f27240o;

    /* renamed from: p */
    public TextView f27241p;

    /* renamed from: q */
    public TextView f27242q;

    /* renamed from: r */
    public ImageView f27243r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourseVideo$a */
    public class C8377a implements AttachmentView.InterfaceC8346d {
        public C8377a() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentView.InterfaceC8346d
        /* renamed from: b */
        public void mo31896b(Attachment attachment) {
            AttachmentView.InterfaceC8346d interfaceC8346d = AttachmentViewCourseVideo.this.f27112a;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachment);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourseVideo$b */
    public class ViewOnClickListenerC8378b implements View.OnClickListener {
        public ViewOnClickListenerC8378b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCourseVideo.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCourseVideo$c */
    public class ViewOnClickListenerC8379c implements View.OnClickListener {
        public ViewOnClickListenerC8379c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCourseVideo attachmentViewCourseVideo = AttachmentViewCourseVideo.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewCourseVideo.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewCourseVideo.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewCourseVideo(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewCourseVideo(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    private void m31929j() {
        setOnClickListener(new ViewOnClickListenerC8379c());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27241p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_course_video() == null) {
            mo31894f();
            return;
        }
        AttCourseVideo att_course_video = this.f27118g.getAtt_course_video();
        String strM31930i = m31930i(att_course_video);
        if (C33960f.m137127c(strM31930i)) {
            this.f27240o.setImageDrawable(getContext().getResources().getDrawable(C8279R.drawable.lib_attachment_icon_default_image));
            this.f27240o.setVisibility(0);
        } else {
            C33962h.m137153b(getContext(), strM31930i, this.f27240o, C8279R.drawable.lib_attachment_icon_default_image);
            this.f27240o.setVisibility(0);
        }
        if (C33960f.m137129e(att_course_video.getTitle())) {
            this.f27241p.setVisibility(8);
        } else {
            this.f27241p.setVisibility(0);
            this.f27241p.setText(att_course_video.getTitle());
        }
        this.f27242q.setText(C33960f.m137127c(att_course_video.getSubTitle()) ? "" : att_course_video.getSubTitle());
        this.f27242q.setVisibility(0);
        if (this.f27116e == 1) {
            this.f27243r.setVisibility(0);
            this.f27243r.setOnClickListener(new ViewOnClickListenerC8378b());
        } else {
            this.f27243r.setVisibility(8);
            this.f27243r.setOnClickListener(null);
        }
        m31895g(this.f27243r, this.f27239n);
        m31929j();
    }

    public AttachmentViewCourseVideo(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f27238m = new C8377a();
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_course_video, (ViewGroup) this, true);
        this.f27113b = this.f27238m;
        this.f27239n = (LinearLayout) findViewById(C8279R.id.course);
        this.f27240o = (ShapeableImageView) findViewById(C8279R.id.iv_course_icon);
        this.f27241p = (TextView) findViewById(C8279R.id.tv_course_title);
        this.f27242q = (TextView) findViewById(C8279R.id.tv_course_subtitle);
        this.f27243r = (ImageView) findViewById(C8279R.id.iv_remove);
    }

    /* renamed from: i */
    public final String m31930i(AttCourseVideo attCourseVideo) {
        String logo = attCourseVideo.getLogo();
        if (!C33960f.m137127c(logo)) {
            return ImageUrlBuilder.m98169l(logo).m98180k(120).m98171b();
        }
        return logo;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

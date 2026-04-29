package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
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
import com.chaoxing.mobile.attachment.model.AttClassQRCodeInfo;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewClassQrcode extends AttachmentView {

    /* renamed from: m */
    public RelativeLayout f27180m;

    /* renamed from: n */
    public RoundedImageView f27181n;

    /* renamed from: o */
    public TextView f27182o;

    /* renamed from: p */
    public TextView f27183p;

    /* renamed from: q */
    public ImageView f27184q;

    /* renamed from: r */
    public LinearLayout f27185r;

    /* renamed from: s */
    public TextView f27186s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewClassQrcode$a */
    public class ViewOnClickListenerC8359a implements View.OnClickListener {
        public ViewOnClickListenerC8359a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewClassQrcode.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewClassQrcode$b */
    public class ViewOnClickListenerC8360b implements View.OnClickListener {
        public ViewOnClickListenerC8360b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewClassQrcode attachmentViewClassQrcode = AttachmentViewClassQrcode.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewClassQrcode.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewClassQrcode.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewClassQrcode(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewClassQrcode(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: k */
    private void m31914k() {
        setOnClickListener(new ViewOnClickListenerC8360b());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27182o;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_class_qrcode_info() == null || this.f27118g.getAttachmentType() != 44) {
            mo31894f();
            return;
        }
        AttClassQRCodeInfo att_class_qrcode_info = this.f27118g.getAtt_class_qrcode_info();
        String strM31915i = m31915i(att_class_qrcode_info);
        if (C33960f.m137127c(strM31915i)) {
            this.f27181n.setImageDrawable(getContext().getResources().getDrawable(C8279R.drawable.lib_attachment_icon_default_image));
        } else {
            C33962h.m137153b(getContext(), strM31915i, this.f27181n, C8279R.drawable.lib_attachment_icon_default_image);
        }
        this.f27181n.setVisibility(0);
        if (C33960f.m137129e(att_class_qrcode_info.getCourseTeacher())) {
            this.f27183p.setVisibility(8);
        } else {
            this.f27183p.setText(att_class_qrcode_info.getCourseTeacher());
            this.f27183p.setVisibility(0);
        }
        String courseName = att_class_qrcode_info.getCourseName();
        if (C33960f.m137129e(courseName)) {
            this.f27182o.setVisibility(8);
        } else {
            this.f27182o.setVisibility(0);
            this.f27182o.setText(courseName);
        }
        if (this.f27116e == 1) {
            this.f27184q.setVisibility(0);
            this.f27184q.setOnClickListener(new ViewOnClickListenerC8359a());
        } else {
            this.f27184q.setVisibility(8);
            this.f27184q.setOnClickListener(null);
        }
        m31895g(this.f27184q, this.f27180m);
        m31914k();
    }

    public AttachmentViewClassQrcode(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m31913j();
    }

    /* renamed from: j */
    private void m31913j() {
        LayoutInflater.from(getContext()).inflate(C8279R.layout.lib_attachment_view_course_common, (ViewGroup) this, true);
        this.f27180m = (RelativeLayout) findViewById(C8279R.id.course);
        this.f27181n = (RoundedImageView) findViewById(C8279R.id.iv_course_icon);
        this.f27182o = (TextView) findViewById(C8279R.id.tv_course_content);
        this.f27183p = (TextView) findViewById(C8279R.id.tv_course_unit);
        this.f27184q = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27185r = (LinearLayout) findViewById(C8279R.id.llmid);
        this.f27186s = (TextView) findViewById(C8279R.id.tvCourseTag);
    }

    /* renamed from: i */
    public final String m31915i(AttClassQRCodeInfo attClassQRCodeInfo) {
        String courseLogo = attClassQRCodeInfo.getCourseLogo();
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

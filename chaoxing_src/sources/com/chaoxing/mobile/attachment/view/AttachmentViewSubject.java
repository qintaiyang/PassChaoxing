package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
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
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;
import ne.C37916l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewSubject extends AttachmentView {

    /* renamed from: m */
    public InterfaceC8429e f27436m;

    /* renamed from: n */
    public LinearLayout f27437n;

    /* renamed from: o */
    public RoundedImageView f27438o;

    /* renamed from: p */
    public TextView f27439p;

    /* renamed from: q */
    public TextView f27440q;

    /* renamed from: r */
    public LinearLayout f27441r;

    /* renamed from: s */
    public RoundedImageView f27442s;

    /* renamed from: t */
    public TextView f27443t;

    /* renamed from: u */
    public TextView f27444u;

    /* renamed from: v */
    public ImageView f27445v;

    /* renamed from: w */
    public ImageView f27446w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewSubject$a */
    public class C8425a implements InterfaceC8429e {
        public C8425a() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentView.InterfaceC8346d
        /* renamed from: b */
        public void mo31896b(Attachment attachment) {
            AttachmentViewSubject.this.f27112a.mo31896b(attachment);
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewSubject.InterfaceC8429e
        /* renamed from: a */
        public void mo32000a(Attachment attachment) {
            C37916l.m156016d().mo156043i(AttachmentViewSubject.this.getContext(), attachment);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewSubject$b */
    public class ViewOnClickListenerC8426b implements View.OnClickListener {
        public ViewOnClickListenerC8426b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewSubject attachmentViewSubject = AttachmentViewSubject.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewSubject.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewSubject.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewSubject$c */
    public class ViewOnClickListenerC8427c implements View.OnClickListener {
        public ViewOnClickListenerC8427c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (AttachmentViewSubject.this.isClickable()) {
                AttachmentViewSubject attachmentViewSubject = AttachmentViewSubject.this;
                AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewSubject.f27113b;
                if (interfaceC8346d instanceof InterfaceC8429e) {
                    ((InterfaceC8429e) interfaceC8346d).mo32000a(attachmentViewSubject.f27118g);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewSubject$d */
    public class ViewOnClickListenerC8428d implements View.OnClickListener {
        public ViewOnClickListenerC8428d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewSubject.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewSubject$e */
    public interface InterfaceC8429e extends AttachmentView.InterfaceC8346d {
        /* renamed from: a */
        void mo32000a(Attachment attachment);
    }

    public AttachmentViewSubject(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewSubject(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: k */
    private void m31999k() {
        setOnClickListener(new ViewOnClickListenerC8426b());
        this.f27444u.setOnClickListener(new ViewOnClickListenerC8427c());
        this.f27446w.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.attachment.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttachmentViewSubject.m31997i(this.f27636a, view);
            }
        });
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        Attachment attachment = this.f27118g;
        if (attachment != null) {
            return attachment.getAtt_subject().getCategory() == 0 ? this.f27439p : this.f27443t;
        }
        return null;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        String str;
        int attachmentType;
        Attachment attachment = this.f27118g;
        boolean z11 = attachment != null && ((attachmentType = attachment.getAttachmentType()) == 3 || attachmentType == 4 || attachmentType == 5 || attachmentType == 6);
        Attachment attachment2 = this.f27118g;
        if (attachment2 == null || attachment2.getAtt_subject() == null || !z11) {
            mo31894f();
            return;
        }
        AttSubject att_subject = this.f27118g.getAtt_subject();
        if (att_subject.getCategory() == 0) {
            this.f27437n.setVisibility(0);
            this.f27441r.setVisibility(8);
            if (C33960f.m137127c(att_subject.getSubjectLogo())) {
                this.f27438o.setVisibility(8);
            } else {
                C33962h.m137153b(getContext(), m31998j(att_subject.getSubjectLogo()), this.f27438o, C8279R.drawable.lib_attachment_icon_default_image);
                this.f27438o.setVisibility(0);
            }
            this.f27439p.setText(att_subject.getSubjectTitle());
            this.f27440q.setText(att_subject.getSubjectDescription());
        } else {
            this.f27437n.setVisibility(8);
            this.f27441r.setVisibility(0);
            this.f27443t.setText(att_subject.getChapterTitle());
            if (C33960f.m137127c(att_subject.getChapterLogo())) {
                this.f27442s.setVisibility(8);
            } else {
                C33962h.m137153b(getContext(), m31998j(att_subject.getChapterLogo()), this.f27442s, C8279R.drawable.lib_attachment_icon_default_image);
                this.f27442s.setVisibility(0);
            }
            if (C33960f.m137127c(att_subject.getSubjectTitle())) {
                str = this.f27118g.getAttachmentType() == 3 ? "[专题]" : this.f27118g.getAttachmentType() == 6 ? "[期刊]" : this.f27118g.getAttachmentType() == 4 ? "[报纸]" : this.f27118g.getAttachmentType() == 5 ? "[网络阅读]" : "";
            } else {
                str = "《" + att_subject.getSubjectTitle() + "》";
            }
            String str2 = "来自-" + str;
            SpannableString spannableString = new SpannableString(str2);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 3, str2.length(), 33);
            this.f27444u.setText(spannableString);
        }
        if (this.f27116e == 1) {
            this.f27445v.setVisibility(0);
            this.f27445v.setOnClickListener(new ViewOnClickListenerC8428d());
            if (this.f27437n.getVisibility() == 0) {
                m31895g(this.f27445v, this.f27437n);
            }
            if (this.f27441r.getVisibility() == 0) {
                m31895g(this.f27445v, this.f27441r);
            }
        } else {
            this.f27445v.setVisibility(8);
            this.f27445v.setOnClickListener(null);
        }
        m31999k();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setCommonUseButtonVisible(boolean z11) {
        ImageView imageView = this.f27446w;
        if (imageView != null) {
            imageView.setVisibility(z11 ? 0 : 8);
        }
    }

    public AttachmentViewSubject(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f27436m = new C8425a();
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_subject, (ViewGroup) this, true);
        this.f27113b = this.f27436m;
        this.f27437n = (LinearLayout) findViewById(C8279R.id.subject);
        this.f27438o = (RoundedImageView) findViewById(C8279R.id.iv_subject_icon);
        this.f27439p = (TextView) findViewById(C8279R.id.tv_subject_title);
        this.f27440q = (TextView) findViewById(C8279R.id.tv_subject_author);
        this.f27441r = (LinearLayout) findViewById(C8279R.id.chapter);
        this.f27442s = (RoundedImageView) findViewById(C8279R.id.iv_chapter_icon);
        this.f27443t = (TextView) findViewById(C8279R.id.tv_chapter_title);
        this.f27444u = (TextView) findViewById(C8279R.id.tv_chapter_source);
        this.f27445v = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27446w = (ImageView) findViewById(C8279R.id.iv_add_common_use);
    }

    /* renamed from: i */
    public static /* synthetic */ void m31997i(AttachmentViewSubject attachmentViewSubject, View view) {
        attachmentViewSubject.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        AttachmentView.InterfaceC8344b interfaceC8344b = attachmentViewSubject.f27115d;
        if (interfaceC8344b != null) {
            interfaceC8344b.mo31897a(attachmentViewSubject.f27118g);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: j */
    private String m31998j(String str) {
        if (!C33960f.m137127c(str)) {
            return ImageUrlBuilder.m98169l(str).m98180k(120).m98171b();
        }
        return str;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setOperationCallback(AttachmentView.InterfaceC8346d interfaceC8346d) {
        super.setOperationCallback(interfaceC8346d);
    }
}

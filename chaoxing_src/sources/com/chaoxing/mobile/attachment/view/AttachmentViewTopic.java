package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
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
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;
import ne.C37916l;
import p006a5.C0096f;
import p964te.C40278a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewTopic extends AttachmentView {

    /* renamed from: m */
    public TextView f27451m;

    /* renamed from: n */
    public ImageView f27452n;

    /* renamed from: o */
    public LinearLayout f27453o;

    /* renamed from: p */
    public TextView f27454p;

    /* renamed from: q */
    public TextView f27455q;

    /* renamed from: r */
    public TextView f27456r;

    /* renamed from: s */
    public TextView f27457s;

    /* renamed from: t */
    public View f27458t;

    /* renamed from: u */
    public ViewGroup f27459u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewTopic$a */
    public class ViewOnClickListenerC8430a implements View.OnClickListener {
        public ViewOnClickListenerC8430a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewTopic attachmentViewTopic = AttachmentViewTopic.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewTopic.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewTopic.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewTopic$b */
    public class ViewOnClickListenerC8431b implements View.OnClickListener {
        public ViewOnClickListenerC8431b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewTopic attachmentViewTopic = AttachmentViewTopic.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewTopic.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewTopic.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewTopic$c */
    public class C8432c extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ AttTopic f27462a;

        public C8432c(AttTopic attTopic) {
            this.f27462a = attTopic;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewTopic.this.m32005l(this.f27462a.getCreatorPId());
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
            textPaint.setColor(Color.parseColor(WheelView.f45509w));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewTopic$d */
    public class ViewOnClickListenerC8433d implements View.OnClickListener {
        public ViewOnClickListenerC8433d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewTopic.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewTopic(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewTopic(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: m */
    private void m32003m() {
        if (this.f27116e == 1) {
            this.f27458t.setVisibility(0);
            this.f27458t.setOnClickListener(new ViewOnClickListenerC8433d());
        } else {
            this.f27458t.setVisibility(8);
            this.f27458t.setOnClickListener(null);
        }
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27455q;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 1 || this.f27118g.getAtt_topic() == null) {
            mo31894f();
            return;
        }
        AttTopic att_topic = this.f27118g.getAtt_topic();
        String strM32004j = m32004j(att_topic);
        setTitleAndContentText(att_topic);
        if (this.f27455q.getVisibility() == 0 && this.f27456r.getVisibility() == 0) {
            this.f27455q.setMaxLines(1);
            if (C33960f.m137127c(strM32004j)) {
                this.f27452n.setVisibility(8);
            } else {
                C33962h.m137153b(getContext(), strM32004j, this.f27452n, C8279R.drawable.lib_attachment_bg_img_default_att_header);
                this.f27452n.setVisibility(0);
            }
        } else {
            if (C33960f.m137127c(strM32004j)) {
                this.f27452n.setVisibility(8);
            } else {
                C33962h.m137153b(getContext(), strM32004j, this.f27452n, C8279R.drawable.lib_attachment_bg_img_default_att_header);
                this.f27452n.setVisibility(0);
            }
            if (this.f27455q.getVisibility() == 8 && this.f27456r.getVisibility() == 0) {
                this.f27456r.setTextSize(15.0f);
                this.f27456r.setTextColor(Color.parseColor("#333333"));
            } else {
                this.f27456r.setTextSize(12.0f);
                this.f27456r.setTextColor(Color.parseColor("#999999"));
            }
        }
        setReplyTitle(att_topic);
        m32003m();
        m31895g(this.f27458t, this.f27459u);
        this.f27453o.setOnClickListener(new ViewOnClickListenerC8430a());
        setOnClickListener(new ViewOnClickListenerC8431b());
    }

    public AttachmentViewTopic(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m32002k();
    }

    /* renamed from: k */
    private void m32002k() {
        LayoutInflater.from(getContext()).inflate(C8279R.layout.lib_attachment_view_topic, (ViewGroup) this, true);
        this.f27451m = (TextView) findViewById(C8279R.id.tv_tag);
        this.f27452n = (ImageView) findViewById(C8279R.id.ivImage);
        this.f27453o = (LinearLayout) findViewById(C8279R.id.ll_reply);
        this.f27454p = (TextView) findViewById(C8279R.id.tvReplyName);
        this.f27455q = (TextView) findViewById(C8279R.id.tvTitle);
        this.f27456r = (TextView) findViewById(C8279R.id.tvContent);
        this.f27457s = (TextView) findViewById(C8279R.id.tvGroup);
        this.f27458t = findViewById(C8279R.id.iv_remove);
        this.f27459u = (ViewGroup) findViewById(C8279R.id.rlContentContainer);
    }

    private void setReplyTitle(AttTopic attTopic) {
        if (attTopic.getReplySign() == 1) {
            this.f27453o.setVisibility(0);
            this.f27455q.setVisibility(8);
            this.f27456r.setVisibility(8);
            String str = attTopic.getCreatorName() + "：";
            String content = attTopic.getContent();
            SpannableString spannableString = new SpannableString(str);
            if (!TextUtils.isEmpty(str)) {
                spannableString.setSpan(new C8432c(attTopic), 0, str.length(), 33);
            }
            this.f27454p.setMovementMethod(C40278a.m163547a());
            this.f27454p.setText(spannableString);
            this.f27454p.append(content);
            return;
        }
        this.f27453o.setVisibility(8);
        if (C33960f.m137127c(attTopic.getTitle())) {
            this.f27455q.setVisibility(8);
        } else {
            this.f27455q.setVisibility(0);
        }
        if (C33960f.m137127c(attTopic.getContent())) {
            this.f27456r.setVisibility(8);
        } else {
            this.f27456r.setVisibility(0);
        }
    }

    private void setTitleAndContentText(AttTopic attTopic) {
        if (C33960f.m137127c(attTopic.getTitle())) {
            this.f27455q.setVisibility(8);
        } else {
            this.f27455q.setText(attTopic.getTitle());
            this.f27455q.setVisibility(0);
        }
        if (C33960f.m137127c(attTopic.getContent())) {
            this.f27456r.setVisibility(8);
        } else {
            this.f27456r.setText(attTopic.getContent());
            this.f27456r.setVisibility(0);
        }
        if (attTopic.getImages() != null && !attTopic.getImages().isEmpty() && C33960f.m137127c(attTopic.getTitle()) && C33960f.m137127c(attTopic.getContent())) {
            this.f27455q.setText(C0096f.f297g);
            this.f27455q.setVisibility(0);
        }
        String str = "来自-" + attTopic.getAtt_group().getName();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 3, str.length(), 33);
        this.f27457s.setText(spannableString);
        if (this.f27455q.getVisibility() == 8 && this.f27456r.getVisibility() == 8 && this.f27452n.getVisibility() == 8) {
            this.f27455q.setText("话题");
            this.f27455q.setVisibility(0);
        } else {
            this.f27451m.setVisibility(8);
        }
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: f */
    public void mo31894f() {
        super.mo31894f();
        this.f27457s.setOnClickListener(null);
        this.f27457s.setOnLongClickListener(null);
    }

    /* renamed from: j */
    public final String m32004j(AttTopic attTopic) {
        if (attTopic.getImages() != null && !attTopic.getImages().isEmpty()) {
            String str = attTopic.getImages().get(0);
            if (!C33960f.m137127c(str)) {
                return ImageUrlBuilder.m98169l(str).m98180k(120).m98171b();
            }
            return str;
        }
        return null;
    }

    /* renamed from: l */
    public final void m32005l(String str) {
        C37916l.m156016d().mo156049o(getContext(), "", str);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttNotice;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import p006a5.C0096f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewNotice extends AttachmentView {

    /* renamed from: m */
    public Context f27367m;

    /* renamed from: n */
    public LayoutInflater f27368n;

    /* renamed from: o */
    public ImageView f27369o;

    /* renamed from: p */
    public TextView f27370p;

    /* renamed from: q */
    public TextView f27371q;

    /* renamed from: r */
    public TextView f27372r;

    /* renamed from: s */
    public TextView f27373s;

    /* renamed from: t */
    public RelativeLayout f27374t;

    /* renamed from: u */
    public ImageView f27375u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewNotice$a */
    public class ViewOnClickListenerC8409a implements View.OnClickListener {
        public ViewOnClickListenerC8409a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewNotice attachmentViewNotice = AttachmentViewNotice.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewNotice.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewNotice.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewNotice$b */
    public class ViewOnClickListenerC8410b implements View.OnClickListener {
        public ViewOnClickListenerC8410b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewNotice.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewNotice(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewNotice(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: l */
    private void m31975l() {
        setOnClickListener(new ViewOnClickListenerC8409a());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27370p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 8 || this.f27118g.getAtt_notice() == null) {
            mo31894f();
        } else {
            setData(this.f27118g.getAtt_notice());
            m31975l();
        }
    }

    /* renamed from: i */
    public String m31976i(AttNotice attNotice) {
        return "topicDiscuss".equals(attNotice.getTag()) ? getContext().getString(C8279R.string.lib_attachment_topiclist_createTopic) : "homework".equals(attNotice.getTag()) ? "作业" : "通知";
    }

    /* renamed from: j */
    public void m31977j(Context context) {
        this.f27367m = context;
        this.f27368n = LayoutInflater.from(context);
        View.inflate(getContext(), C8279R.layout.lib_attachment_view_notice, this);
        setMinimumHeight((int) C6514d.m23592a(this.f27367m, 70.0f));
        m31978k(this);
    }

    /* renamed from: k */
    public void m31978k(View view) {
        this.f27369o = (ImageView) view.findViewById(C8279R.id.ivImage);
        this.f27370p = (TextView) view.findViewById(C8279R.id.tvTitle);
        this.f27371q = (TextView) view.findViewById(C8279R.id.tvContent);
        this.f27372r = (TextView) view.findViewById(C8279R.id.tvGroup);
        this.f27373s = (TextView) findViewById(C8279R.id.tv_tag);
        this.f27374t = (RelativeLayout) findViewById(C8279R.id.rl_notice);
        this.f27375u = (ImageView) findViewById(C8279R.id.iv_remove);
    }

    public void setData(AttNotice attNotice) {
        this.f27369o.setVisibility(0);
        if ("topicDiscuss".equals(attNotice.getTag())) {
            this.f27369o.setImageResource(C8279R.drawable.lib_attachment_icon_topic_discuss);
        } else if ("homework".equals(attNotice.getTag())) {
            this.f27369o.setImageResource(C8279R.drawable.lib_attachment_icon_homework);
        } else if (attNotice.getSourceType() == 1000) {
            if (attNotice.getSend_sign() == 0) {
                this.f27369o.setImageResource(C8279R.drawable.lib_attachment_icon_letter);
            } else {
                this.f27369o.setImageResource(C8279R.drawable.lib_attachment_icon_letter);
            }
        } else if (attNotice.getSourceType() == 4000 || attNotice.getSourceType() == 4001 || attNotice.getSourceType() == 4002) {
            this.f27369o.setImageResource(C8279R.drawable.lib_attachment_icon_approval);
        } else if (attNotice.getSend_sign() == 0) {
            this.f27369o.setImageResource(C8279R.drawable.lib_attachment_icon_notice);
        } else {
            this.f27369o.setImageResource(C8279R.drawable.lib_attachment_icon_notice);
        }
        if (C33960f.m137127c(attNotice.getTitle())) {
            this.f27370p.setVisibility(8);
        } else {
            this.f27370p.setText(attNotice.getTitle().trim());
            this.f27370p.setVisibility(0);
        }
        if (C33960f.m137127c(attNotice.getContent())) {
            this.f27371q.setVisibility(8);
        } else {
            this.f27371q.setText(attNotice.getContent().trim());
            this.f27371q.setVisibility(0);
        }
        if (attNotice.getImgs() != null && !attNotice.getImgs().isEmpty() && C33960f.m137127c(attNotice.getTitle()) && C33960f.m137127c(attNotice.getContent())) {
            this.f27370p.setText(C0096f.f297g);
            this.f27370p.setVisibility(0);
        }
        this.f27372r.setVisibility(0);
        String str = "发件人: " + attNotice.getCreaterName();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 5, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 5, str.length(), 33);
        this.f27372r.setText(spannableString);
        if (this.f27369o.getVisibility() == 8 && this.f27370p.getVisibility() == 8 && this.f27371q.getVisibility() == 8) {
            this.f27370p.setText(m31976i(attNotice));
            this.f27370p.setVisibility(0);
        } else {
            this.f27373s.setVisibility(8);
        }
        if (this.f27370p.getVisibility() == 0 && this.f27371q.getVisibility() == 0) {
            this.f27370p.setMaxLines(1);
            this.f27371q.setTextSize(12.0f);
            this.f27371q.setTextColor(Color.parseColor("#999999"));
        } else if (this.f27370p.getVisibility() == 8 && this.f27371q.getVisibility() == 0) {
            this.f27371q.setTextSize(15.0f);
            this.f27371q.setTextColor(Color.parseColor("#333333"));
        } else {
            this.f27371q.setTextSize(12.0f);
            this.f27371q.setTextColor(Color.parseColor("#999999"));
        }
        if (this.f27116e == 1) {
            this.f27375u.setVisibility(0);
            this.f27375u.setOnClickListener(new ViewOnClickListenerC8410b());
        } else {
            this.f27375u.setVisibility(8);
            this.f27375u.setOnClickListener(null);
        }
        m31895g(this.f27375u, this.f27374t);
    }

    public AttachmentViewNotice(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m31977j(context);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: f */
    public void mo31894f() {
        super.mo31894f();
        TextView textView = this.f27372r;
        if (textView != null) {
            textView.setOnClickListener(null);
            this.f27372r.setOnLongClickListener(null);
        }
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

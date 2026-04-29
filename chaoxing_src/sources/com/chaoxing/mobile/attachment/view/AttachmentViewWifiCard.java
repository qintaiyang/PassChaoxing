package com.chaoxing.mobile.attachment.view;

import android.content.Context;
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
import com.chaoxing.mobile.attachment.model.AttWifiCard;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewWifiCard extends AttachmentView {

    /* renamed from: m */
    public ViewGroup f27506m;

    /* renamed from: n */
    public View f27507n;

    /* renamed from: o */
    public RoundedImageView f27508o;

    /* renamed from: p */
    public TextView f27509p;

    /* renamed from: q */
    public TextView f27510q;

    /* renamed from: r */
    public ImageView f27511r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewWifiCard$a */
    public class RunnableC8442a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8442a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AttachmentViewWifiCard.this.f27509p.getLineCount() == 1) {
                AttachmentViewWifiCard.this.f27509p.setTextSize(16.0f);
            } else {
                AttachmentViewWifiCard.this.f27509p.setTextSize(14.0f);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewWifiCard$b */
    public class ViewOnClickListenerC8443b implements View.OnClickListener {
        public ViewOnClickListenerC8443b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewWifiCard.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewWifiCard$c */
    public class ViewOnClickListenerC8444c implements View.OnClickListener {
        public ViewOnClickListenerC8444c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewWifiCard attachmentViewWifiCard = AttachmentViewWifiCard.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewWifiCard.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewWifiCard.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewWifiCard(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewWifiCard(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    private void m32015j() {
        setOnClickListener(new ViewOnClickListenerC8444c());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27509p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_ClockIn() == null) {
            mo31894f();
            return;
        }
        AttWifiCard att_ClockIn = this.f27118g.getAtt_ClockIn();
        this.f27508o.setImageResource(C8279R.drawable.lib_attachment_icon_wifi_card);
        this.f27509p.setText(att_ClockIn.getTitle());
        if (C33960f.m137129e(att_ClockIn.getSubjectContent())) {
            this.f27510q.setVisibility(8);
        } else {
            this.f27510q.setText(att_ClockIn.getSubjectContent());
            this.f27510q.setVisibility(0);
        }
        this.f27509p.setVisibility(0);
        this.f27507n.post(new RunnableC8442a());
        if (this.f27116e == 1) {
            this.f27511r.setVisibility(0);
            this.f27511r.setOnClickListener(new ViewOnClickListenerC8443b());
        } else {
            this.f27511r.setVisibility(8);
            this.f27511r.setOnClickListener(null);
        }
        m31895g(this.f27511r, this.f27506m);
        m32015j();
    }

    public AttachmentViewWifiCard(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_wifi_card, (ViewGroup) this, true);
        this.f27507n = findViewById(C8279R.id.wifi_card);
        this.f27508o = (RoundedImageView) findViewById(C8279R.id.iv_logo);
        this.f27509p = (TextView) findViewById(C8279R.id.tv_title);
        this.f27510q = (TextView) findViewById(C8279R.id.tv_subtitle);
        this.f27511r = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27506m = (ViewGroup) findViewById(C8279R.id.llContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

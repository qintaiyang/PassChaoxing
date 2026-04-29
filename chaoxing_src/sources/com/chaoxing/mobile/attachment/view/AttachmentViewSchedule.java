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
import com.chaoxing.mobile.attachment.model.AttScheduleInfo;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewSchedule extends AttachmentView {

    /* renamed from: m */
    public ViewGroup f27412m;

    /* renamed from: n */
    public RoundedImageView f27413n;

    /* renamed from: o */
    public TextView f27414o;

    /* renamed from: p */
    public TextView f27415p;

    /* renamed from: q */
    public ImageView f27416q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewSchedule$a */
    public class ViewOnClickListenerC8419a implements View.OnClickListener {
        public ViewOnClickListenerC8419a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewSchedule.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewSchedule$b */
    public class ViewOnClickListenerC8420b implements View.OnClickListener {
        public ViewOnClickListenerC8420b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewSchedule attachmentViewSchedule = AttachmentViewSchedule.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewSchedule.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewSchedule.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewSchedule(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewSchedule(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: i */
    private void m31991i() {
        setOnClickListener(new ViewOnClickListenerC8420b());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27414o;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_schedule() == null) {
            mo31894f();
            return;
        }
        AttScheduleInfo att_schedule = this.f27118g.getAtt_schedule();
        this.f27413n.setImageResource(C8279R.drawable.lib_attachment_icon_schedule_share);
        this.f27414o.setText(att_schedule.getTitle());
        if (C33960f.m137129e(att_schedule.getContent())) {
            this.f27415p.setVisibility(8);
        } else {
            this.f27415p.setText(att_schedule.getContent());
            this.f27415p.setVisibility(0);
        }
        this.f27414o.setVisibility(0);
        if (this.f27116e == 1) {
            this.f27416q.setVisibility(0);
            this.f27416q.setOnClickListener(new ViewOnClickListenerC8419a());
        } else {
            this.f27416q.setVisibility(8);
            this.f27416q.setOnClickListener(null);
        }
        m31895g(this.f27416q, this.f27412m);
        m31991i();
    }

    public AttachmentViewSchedule(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_schedule_card, (ViewGroup) this, true);
        this.f27413n = (RoundedImageView) findViewById(C8279R.id.iv_logo);
        this.f27414o = (TextView) findViewById(C8279R.id.tv_title);
        this.f27415p = (TextView) findViewById(C8279R.id.tv_subtitle);
        this.f27416q = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27412m = (ViewGroup) findViewById(C8279R.id.llContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

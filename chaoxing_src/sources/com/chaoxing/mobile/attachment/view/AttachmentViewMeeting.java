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
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewMeeting extends AttachmentView {

    /* renamed from: m */
    public Context f27330m;

    /* renamed from: n */
    public TextView f27331n;

    /* renamed from: o */
    public TextView f27332o;

    /* renamed from: p */
    public ImageView f27333p;

    /* renamed from: q */
    public ViewGroup f27334q;

    /* renamed from: r */
    public View f27335r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewMeeting$a */
    public class ViewOnClickListenerC8401a implements View.OnClickListener {
        public ViewOnClickListenerC8401a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewMeeting.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewMeeting$b */
    public class ViewOnClickListenerC8402b implements View.OnClickListener {
        public ViewOnClickListenerC8402b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewMeeting attachmentViewMeeting = AttachmentViewMeeting.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewMeeting.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewMeeting.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewMeeting(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewMeeting(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27331n;
    }

    public View getRlcontainer() {
        return this.f27335r;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 36 || this.f27118g.getAtt_meeting() == null) {
            mo31894f();
            return;
        }
        if (this.f27116e == 1) {
            this.f27333p.setVisibility(0);
            this.f27333p.setOnClickListener(new ViewOnClickListenerC8401a());
        } else {
            this.f27333p.setVisibility(8);
            this.f27333p.setOnClickListener(null);
        }
        m31895g(this.f27333p, this.f27334q);
        setOnClickListener(new ViewOnClickListenerC8402b());
    }

    public AttachmentViewMeeting(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_meeting, (ViewGroup) this, true);
        this.f27330m = context;
        this.f27331n = (TextView) findViewById(C8279R.id.tvTitle);
        this.f27332o = (TextView) findViewById(C8279R.id.tvContent);
        this.f27335r = findViewById(C8279R.id.rlcontainer);
        this.f27333p = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27334q = (ViewGroup) findViewById(C8279R.id.note);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: f */
    public void mo31894f() {
        super.mo31894f();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

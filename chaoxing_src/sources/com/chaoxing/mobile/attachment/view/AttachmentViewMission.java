package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewMission extends AttachmentView {

    /* renamed from: m */
    public TextView f27338m;

    /* renamed from: n */
    public ImageView f27339n;

    /* renamed from: o */
    public RelativeLayout f27340o;

    /* renamed from: p */
    public TextView f27341p;

    /* renamed from: q */
    public ImageView f27342q;

    /* renamed from: r */
    public ViewGroup f27343r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewMission$a */
    public class ViewOnClickListenerC8403a implements View.OnClickListener {
        public ViewOnClickListenerC8403a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewMission attachmentViewMission = AttachmentViewMission.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewMission.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewMission.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewMission$b */
    public class ViewOnClickListenerC8404b implements View.OnClickListener {
        public ViewOnClickListenerC8404b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewMission.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewMission(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewMission(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    private void m31969j() {
        if (this.f27116e == 1) {
            this.f27342q.setVisibility(0);
            this.f27342q.setOnClickListener(new ViewOnClickListenerC8404b());
        } else {
            this.f27342q.setVisibility(8);
            this.f27342q.setOnClickListener(null);
        }
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27338m;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_mission() == null || this.f27118g.getAttachmentType() != 30) {
            mo31894f();
            return;
        }
        AttMission att_mission = this.f27118g.getAtt_mission();
        setHeaderImage(att_mission);
        setTitleAndContentTextAndLines(att_mission);
        m31969j();
        m31895g(this.f27342q, this.f27343r);
        setClickable(true);
        if (isClickable()) {
            setOnClickListener(new ViewOnClickListenerC8403a());
        }
    }

    public AttachmentViewMission(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m31970i();
    }

    private void setHeaderImage(AttMission attMission) {
        String alogo = attMission.getAlogo();
        this.f27339n.setVisibility(0);
        if (attMission.getAtype() == 34) {
            this.f27339n.setImageResource(C8279R.drawable.lib_attachment_icon_notice);
        } else if (C33960f.m137129e(alogo)) {
            this.f27339n.setImageResource(C8279R.drawable.lib_attachment_icon_default_pic);
        } else {
            C33962h.m137153b(getContext(), alogo, this.f27339n, C8279R.drawable.lib_attachment_icon_default_pic);
        }
    }

    private void setTitleAndContentTextAndLines(AttMission attMission) {
        String title = attMission.getTitle();
        String content = attMission.getContent();
        this.f27341p.setVisibility(8);
        if (!C33960f.m137129e(title)) {
            this.f27338m.setText(title);
            this.f27338m.setMaxLines(1);
            this.f27338m.setVisibility(0);
        } else {
            this.f27338m.setVisibility(8);
        }
        if (attMission.getAtype() == 34) {
            if (C33960f.m137129e(content)) {
                this.f27341p.setVisibility(8);
            } else {
                this.f27341p.setVisibility(0);
                this.f27341p.setText(content);
            }
            if (this.f27338m.getVisibility() == 0 && this.f27341p.getVisibility() == 0) {
                this.f27338m.setMaxLines(1);
                this.f27341p.setMaxLines(1);
            } else if (this.f27338m.getVisibility() == 8 && this.f27341p.getVisibility() == 0) {
                this.f27341p.setTextSize(14.0f);
                this.f27341p.setTextColor(Color.parseColor("#333333"));
                this.f27341p.setMaxLines(2);
            } else if (this.f27341p.getVisibility() == 8 && this.f27338m.getVisibility() == 0) {
                this.f27338m.setMaxLines(2);
            }
        }
    }

    /* renamed from: i */
    public final void m31970i() {
        LayoutInflater.from(getContext()).inflate(C8279R.layout.lib_attachment_view_mission, (ViewGroup) this, true);
        this.f27338m = (TextView) findViewById(C8279R.id.tvMissionTitle);
        this.f27339n = (ImageView) findViewById(C8279R.id.ivMissionHeader);
        this.f27340o = (RelativeLayout) findViewById(C8279R.id.rlContainer);
        this.f27341p = (TextView) findViewById(C8279R.id.tvMissionContent);
        this.f27342q = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27343r = (ViewGroup) findViewById(C8279R.id.rlContentContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.group.ViewAttachment;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1122yh.C41638e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewAttachmentMission extends ViewAttachment {

    /* renamed from: h */
    public Context f57093h;

    /* renamed from: i */
    public TextView f57094i;

    /* renamed from: j */
    public ImageView f57095j;

    /* renamed from: k */
    public RelativeLayout f57096k;

    /* renamed from: l */
    public TextView f57097l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.ViewAttachmentMission$a */
    public class ViewOnClickListenerC16000a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f57098a;

        public ViewOnClickListenerC16000a(final Attachment val$attachment) {
            this.f57098a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C41638e.m168611b().m168614d(ViewAttachmentMission.this.f57093h, this.f57098a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.widget.ViewAttachmentMission$b */
    public class ViewOnLongClickListenerC16001b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC16001b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ViewAttachmentMission.this.f46800b != null) {
                ViewAttachmentMission.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentMission(Context context) {
        super(context);
        m61899j(context);
    }

    /* renamed from: j */
    private void m61899j(Context context) {
        this.f57093h = context;
        this.f46801c = LayoutInflater.from(context).inflate(C8207R.layout.view_attachment_mission, (ViewGroup) null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        m61900k(this.f46801c);
        addView(this.f46801c, layoutParams);
    }

    /* renamed from: k */
    private void m61900k(View view) {
        this.f57094i = (TextView) view.findViewById(C8207R.id.tvMissionTitle);
        this.f57095j = (ImageView) view.findViewById(C8207R.id.ivMissionHeader);
        this.f57096k = (RelativeLayout) view.findViewById(C8207R.id.rlContainer);
        this.f57097l = (TextView) view.findViewById(C8207R.id.tvMissionContent);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment == null || attachment.getAtt_mission() == null || attachment.getAttachmentType() != 30) {
            this.f57096k.setOnClickListener(null);
            return;
        }
        AttMission att_mission = attachment.getAtt_mission();
        String title = att_mission.getTitle();
        String content = att_mission.getContent();
        this.f57097l.setVisibility(8);
        if (C26117w.m106867s(title)) {
            this.f57094i.setVisibility(8);
        } else {
            this.f57094i.setText(title);
            this.f57094i.setMaxLines(1);
            this.f57094i.setVisibility(0);
        }
        String alogo = att_mission.getAlogo();
        this.f57095j.setVisibility(0);
        if (att_mission.getAtype() == 34) {
            this.f57095j.setImageResource(C8207R.drawable.icon_att_notice);
        } else if (C26117w.m106867s(alogo)) {
            this.f57095j.setImageResource(C8207R.drawable.icon_att_default_pic);
        } else {
            C26119y.m106942q(this.f57093h, alogo, this.f57095j, C8207R.drawable.icon_att_default_pic);
        }
        if (clickable) {
            this.f57096k.setOnClickListener(new ViewOnClickListenerC16000a(attachment));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC16001b());
        }
        if (att_mission.getAtype() == 34) {
            if (C26117w.m106867s(content)) {
                this.f57097l.setVisibility(8);
            } else {
                this.f57097l.setVisibility(0);
                this.f57097l.setText(content);
            }
            if (this.f57094i.getVisibility() == 0 && this.f57097l.getVisibility() == 0) {
                this.f57094i.setMaxLines(1);
                this.f57097l.setMaxLines(1);
            } else if (this.f57094i.getVisibility() == 8 && this.f57097l.getVisibility() == 0) {
                this.f57097l.setTextSize(14.0f);
                this.f57097l.setTextColor(Color.parseColor("#333333"));
                this.f57097l.setMaxLines(2);
            } else if (this.f57097l.getVisibility() == 8 && this.f57094i.getVisibility() == 0) {
                this.f57094i.setMaxLines(2);
            }
        }
    }

    public View getRlcontainer() {
        return this.f57096k;
    }

    public ViewAttachmentMission(Context context, AttributeSet attrs) {
        super(context, attrs);
        m61899j(context);
    }
}

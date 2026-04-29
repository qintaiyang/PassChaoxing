package com.chaoxing.mobile.main.branch;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.UserForwordInfo;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewAttachmentUserInfo extends ViewAttachment {

    /* renamed from: h */
    public Context f60227h;

    /* renamed from: i */
    public RoundedImageView f60228i;

    /* renamed from: j */
    public TextView f60229j;

    /* renamed from: k */
    public ImageView f60230k;

    /* renamed from: l */
    public View f60231l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.ViewAttachmentUserInfo$a */
    public class ViewOnClickListenerC16933a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UserForwordInfo f60232a;

        public ViewOnClickListenerC16933a(final UserForwordInfo val$userForwordInfo) {
            this.f60232a = val$userForwordInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C26117w.m106865q(this.f60232a.getUid()) && C26117w.m106865q(this.f60232a.getPuid())) {
                C6518a.m23606k(ViewAttachmentUserInfo.this.f60227h, "用户ID不存在").m23623s();
            } else {
                C37762k.m155293c(ViewAttachmentUserInfo.this.f60227h, this.f60232a.getUid(), this.f60232a.getPuid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.ViewAttachmentUserInfo$b */
    public class ViewOnLongClickListenerC16934b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC16934b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ViewAttachmentUserInfo.this.f46800b != null) {
                ViewAttachmentUserInfo.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentUserInfo(Context context) {
        super(context);
        this.f60227h = context;
        m65560b();
    }

    /* renamed from: b */
    public void m65560b() {
        this.f46801c = LayoutInflater.from(this.f60227h).inflate(C8207R.layout.view_attachment_userinfo, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        this.f60228i = (RoundedImageView) this.f46801c.findViewById(C8207R.id.ivImage);
        this.f60229j = (TextView) this.f46801c.findViewById(C8207R.id.tvTitle);
        this.f60230k = (ImageView) this.f46801c.findViewById(C8207R.id.ivTag);
        this.f60231l = this.f46801c.findViewById(C8207R.id.rlcontainer);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(Attachment attachment, boolean clickable) {
        if (attachment == null || attachment.getAtt_user() == null || attachment.getAttachmentType() != 20) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        UserForwordInfo att_user = attachment.getAtt_user();
        String pic = att_user.getPic();
        String name = att_user.getName();
        if (pic == null) {
            this.f60228i.setImageResource(C25727R.drawable.ic_group_head_item);
        } else {
            C26119y.m106942q(getContext(), pic, this.f60228i, C25727R.drawable.ic_group_head_item);
            this.f60228i.setVisibility(0);
        }
        if (name == null) {
            this.f60229j.setVisibility(8);
        } else {
            this.f60229j.setText(name);
            this.f60229j.setVisibility(0);
        }
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC16933a(att_user));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC16934b());
        }
    }

    public View getRlcontainer() {
        return this.f60231l;
    }

    /* renamed from: j */
    public void m65561j() {
        this.f60231l.setBackgroundResource(C16970h.m65785g(this.f60227h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f60229j.setTextColor(C16970h.m65782d(this.f60227h, C8207R.color.textcolor_black));
    }

    public ViewAttachmentUserInfo(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f60227h = context;
        m65560b();
    }
}

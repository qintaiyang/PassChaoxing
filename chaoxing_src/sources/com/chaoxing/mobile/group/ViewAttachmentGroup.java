package com.chaoxing.mobile.group;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttGroupInfo;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewAttachmentGroup extends ViewAttachment {

    /* renamed from: h */
    public Context f46811h;

    /* renamed from: i */
    public LayoutInflater f46812i;

    /* renamed from: j */
    public GroupAvatar f46813j;

    /* renamed from: k */
    public TextView f46814k;

    /* renamed from: l */
    public TextView f46815l;

    /* renamed from: m */
    public View f46816m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentGroup$a */
    public class ViewOnClickListenerC13656a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttGroupInfo f46817a;

        public ViewOnClickListenerC13656a(final AttGroupInfo val$attGroupInfo) {
            this.f46817a = val$attGroupInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            String strM86750K4;
            NBSActionInstrumentation.onClickEventEnter(v11);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(1);
            if (!C26117w.m106865q(this.f46817a.getShareUrl())) {
                strM86750K4 = this.f46817a.getShareUrl();
            } else {
                strM86750K4 = C21883s.m86750K4(this.f46817a.getInviteCode(), "{circleId:" + this.f46817a.getGroupId() + C37850f.f139769d);
            }
            webViewerParams.setUrl(strM86750K4);
            Intent intent = new Intent(ViewAttachmentGroup.this.f46811h, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            ViewAttachmentGroup.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentGroup$b */
    public class ViewOnLongClickListenerC13657b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC13657b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            ViewAttachment.InterfaceC13654a interfaceC13654a = ViewAttachmentGroup.this.f46800b;
            if (interfaceC13654a != null) {
                interfaceC13654a.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentGroup(Context context) {
        super(context);
        m52518i(context);
    }

    /* renamed from: i */
    private void m52518i(Context context) {
        this.f46811h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f46812i = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_group, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m52519j(this.f46801c);
    }

    /* renamed from: j */
    private void m52519j(View mContainer) {
        this.f46813j = (GroupAvatar) mContainer.findViewById(C8207R.id.ivImage);
        this.f46814k = (TextView) mContainer.findViewById(C8207R.id.tvGroup);
        this.f46815l = (TextView) mContainer.findViewById(C8207R.id.tvTitle);
        this.f46816m = mContainer.findViewById(C8207R.id.rlcontainer);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment == null || attachment.getAttachmentType() != 7 || attachment.getAtt_group() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        AttGroupInfo att_group = attachment.getAtt_group();
        List<String> groupLogo = att_group.getGroupLogo();
        if (groupLogo == null) {
            this.f46813j.setImageResource(C25727R.drawable.ic_group_head_item);
        } else {
            this.f46813j.setImage(groupLogo);
            if (this.f46804f != C10883e.f36879s) {
                this.f46813j.mo38551e(4);
            }
            this.f46813j.setVisibility(0);
        }
        if (C26117w.m106865q(att_group.getGroupName())) {
            this.f46815l.setVisibility(8);
        } else {
            this.f46815l.setText(att_group.getGroupName());
            this.f46815l.setVisibility(0);
        }
        this.f46814k.setText("小组");
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC13656a(att_group));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC13657b());
        }
    }

    public View getRlcontainer() {
        return this.f46816m;
    }

    /* renamed from: h */
    public void m52520h() {
        this.f46816m.setBackgroundResource(C16970h.m65785g(this.f46811h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f46815l.setTextColor(C16970h.m65782d(this.f46811h, C8207R.color.textcolor_black));
    }

    public ViewAttachmentGroup(Context context, AttributeSet attrs) {
        super(context, attrs);
        m52518i(context);
    }
}

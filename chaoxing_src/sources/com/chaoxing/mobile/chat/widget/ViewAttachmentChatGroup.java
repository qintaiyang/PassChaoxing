package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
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
import java.util.ArrayList;
import p1122yh.C41638e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentChatGroup extends ViewAttachment {

    /* renamed from: h */
    public Context f34335h;

    /* renamed from: i */
    public LayoutInflater f34336i;

    /* renamed from: j */
    public GroupAvatar f34337j;

    /* renamed from: k */
    public TextView f34338k;

    /* renamed from: l */
    public View f34339l;

    /* renamed from: m */
    public ImageView f34340m;

    /* renamed from: n */
    public TextView f34341n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentChatGroup$a */
    public class ViewOnClickListenerC10183a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f34342a;

        /* renamed from: b */
        public final /* synthetic */ AttChatGroup f34343b;

        public ViewOnClickListenerC10183a(final Attachment val$attachment, final AttChatGroup val$attGroupInfo) {
            this.f34342a = val$attachment;
            this.f34343b = val$attGroupInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f34342a.getAttachmentType() == 30) {
                C41638e.m168611b().m168614d(ViewAttachmentChatGroup.this.getContext(), this.f34342a);
            } else {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUseClientTool(1);
                webViewerParams.setUrl(C21883s.m87318x2(this.f34343b.getGroupId(), this.f34343b.getGroupName(), this.f34343b.getListPic()));
                Intent intent = new Intent(ViewAttachmentChatGroup.this.f34335h, (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                ViewAttachmentChatGroup.this.getContext().startActivity(intent);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentChatGroup$b */
    public class ViewOnLongClickListenerC10184b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10184b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ViewAttachmentChatGroup.this.f46800b != null) {
                ViewAttachmentChatGroup.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentChatGroup(Context context) {
        super(context);
        m38893k(context);
    }

    /* renamed from: k */
    private void m38893k(Context context) {
        this.f34335h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f34336i = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_group, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m38894l(this.f46801c);
    }

    /* renamed from: l */
    private void m38894l(View mContainer) {
        this.f34337j = (GroupAvatar) mContainer.findViewById(C8207R.id.ivImage);
        this.f34340m = (ImageView) mContainer.findViewById(C8207R.id.ivGroupTag);
        this.f34338k = (TextView) mContainer.findViewById(C8207R.id.tvTitle);
        this.f34339l = mContainer.findViewById(C8207R.id.rlcontainer);
        this.f34341n = (TextView) mContainer.findViewById(C8207R.id.tvGroup);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment == null || (!(attachment.getAttachmentType() == 23 || attachment.getAttachmentType() == 30) || attachment.getAtt_chat_group() == null)) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        AttChatGroup att_chat_group = attachment.getAtt_chat_group();
        ArrayList<String> listPic = att_chat_group.getListPic();
        if (listPic == null) {
            this.f34337j.setImageResource(C25727R.drawable.ic_group_head_item);
        } else {
            this.f34337j.setImage(listPic);
            if (this.f46804f != C10883e.f36879s) {
                this.f34337j.mo38551e(4);
            }
            this.f34337j.setVisibility(0);
        }
        if (C26117w.m106865q(att_chat_group.getGroupName())) {
            this.f34338k.setVisibility(8);
        } else {
            this.f34338k.setText(att_chat_group.getGroupName());
            this.f34338k.setVisibility(0);
        }
        this.f34341n.setText("群聊");
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC10183a(attachment, att_chat_group));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC10184b());
        }
    }

    public View getRlcontainer() {
        return this.f34339l;
    }

    /* renamed from: j */
    public void m38895j() {
        this.f34339l.setBackgroundResource(C16970h.m65785g(this.f34335h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f34338k.setTextColor(C16970h.m65782d(this.f34335h, C8207R.color.textcolor_black));
    }

    public ViewAttachmentChatGroup(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38893k(context);
    }
}

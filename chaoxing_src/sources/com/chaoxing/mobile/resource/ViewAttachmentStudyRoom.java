package com.chaoxing.mobile.resource;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttStudyRoom;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.group.p230ui.ContainerFragmentActivity;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.resource.p246ui.HisSubscripeDataFragment;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewAttachmentStudyRoom extends ViewAttachment {

    /* renamed from: h */
    public Context f77324h;

    /* renamed from: i */
    public LayoutInflater f77325i;

    /* renamed from: j */
    public ImageView f77326j;

    /* renamed from: k */
    public TextView f77327k;

    /* renamed from: l */
    public View f77328l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ViewAttachmentStudyRoom$a */
    public class ViewOnClickListenerC21076a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttStudyRoom f77329a;

        public ViewOnClickListenerC21076a(final AttStudyRoom val$attStudyRoom) {
            this.f77329a = val$attStudyRoom;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), this.f77329a.getUid()) && !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f77329a.getpUid())) {
                Intent intent = new Intent(ViewAttachmentStudyRoom.this.f77324h, (Class<?>) ContainerFragmentActivity.class);
                intent.putExtra("class", HisSubscripeDataFragment.class.getName());
                Bundle bundle = new Bundle();
                bundle.putString("name", this.f77329a.getUserName());
                bundle.putString("puid", this.f77329a.getpUid());
                bundle.putString("uid", this.f77329a.getUid());
                intent.putExtra("data", bundle);
                ViewAttachmentStudyRoom.this.getContext().startActivity(intent);
            } else {
                Intent intent2 = new Intent(ViewAttachmentStudyRoom.this.f77324h, (Class<?>) ResourceActivity.class);
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("isShowBackBtn", true);
                intent2.putExtra("args", bundle2);
                ViewAttachmentStudyRoom.this.getContext().startActivity(intent2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ViewAttachmentStudyRoom$b */
    public class ViewOnLongClickListenerC21077b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC21077b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ViewAttachmentStudyRoom.this.f46800b != null) {
                ViewAttachmentStudyRoom.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentStudyRoom(Context context) {
        super(context);
        m83122k(context);
    }

    /* renamed from: k */
    private void m83122k(Context context) {
        this.f77324h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f77325i = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_study_room, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m83123l(this.f46801c);
    }

    /* renamed from: l */
    private void m83123l(View container) {
        this.f77326j = (ImageView) container.findViewById(C8207R.id.ivImage);
        this.f77327k = (TextView) container.findViewById(C8207R.id.tvTitle);
        this.f77328l = container.findViewById(C8207R.id.rlcontainer);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, final boolean clickable) {
        if (attachment == null || attachment.getAttachmentType() != 22 || attachment.getAtt_bookroom() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
        }
        AttStudyRoom att_bookroom = attachment.getAtt_bookroom();
        this.f77327k.setText(att_bookroom.getUserName() + "的收藏");
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC21076a(att_bookroom));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC21077b());
        }
    }

    public View getRlcontainer() {
        return this.f77328l;
    }

    /* renamed from: j */
    public void m83124j() {
        this.f77328l.setBackgroundResource(C16970h.m65785g(this.f77324h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f77327k.setTextColor(C16970h.m65782d(this.f77324h, C8207R.color.textcolor_black));
    }

    public ViewAttachmentStudyRoom(Context context, AttributeSet attrs) {
        super(context, attrs);
        m83122k(context);
    }
}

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
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttLinker;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentLinker extends ViewAttachment {

    /* renamed from: h */
    public Context f34346h;

    /* renamed from: i */
    public LayoutInflater f34347i;

    /* renamed from: j */
    public LinearLayout f34348j;

    /* renamed from: k */
    public ImageView f34349k;

    /* renamed from: l */
    public TextView f34350l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentLinker$a */
    public class ViewOnClickListenerC10185a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttLinker f34351a;

        public ViewOnClickListenerC10185a(final AttLinker val$att_linker) {
            this.f34351a = val$att_linker;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intent = new Intent(ViewAttachmentLinker.this.f34346h, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("url", this.f34351a.getUrl());
            intent.putExtra("title", this.f34351a.getTitle() + "");
            intent.putExtra("useClientTool", 1);
            ViewAttachmentLinker.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentLinker$b */
    public class ViewOnLongClickListenerC10186b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10186b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentLinker.this.f46800b != null) {
                ViewAttachmentLinker.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentLinker(Context context) {
        super(context);
        m38899j(context);
    }

    /* renamed from: j */
    private void m38899j(Context context) {
        this.f34346h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f34347i = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_linker, (ViewGroup) null);
        this.f46801c = viewInflate;
        viewInflate.setMinimumHeight((int) C6514d.m23592a(this.f34346h, 70.0f));
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m38900k(this.f46801c);
    }

    /* renamed from: k */
    private void m38900k(View view) {
        this.f34348j = (LinearLayout) view.findViewById(C8207R.id.rlcontainer);
        this.f34349k = (ImageView) view.findViewById(C8207R.id.iv_linker_image);
        this.f34350l = (TextView) view.findViewById(C8207R.id.tv_linkers_contexts);
    }

    public View getRlcontainer() {
        return this.f34348j;
    }

    public ViewAttachmentLinker(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38899j(context);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        AttLinker att_linker = attachment.getAtt_linker();
        if (att_linker != null) {
            if (!C26117w.m106867s(att_linker.getImgUrl())) {
                C26119y.m106942q(this.f34346h, att_linker.getImgUrl(), this.f34349k, C8207R.drawable.icon_att_weburl);
            } else {
                this.f34349k.setImageResource(C8207R.drawable.icon_att_weburl);
            }
            this.f34350l.setText(att_linker.getTitle() + "");
            this.f34348j.setOnClickListener(new ViewOnClickListenerC10185a(att_linker));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC10186b());
        }
    }
}

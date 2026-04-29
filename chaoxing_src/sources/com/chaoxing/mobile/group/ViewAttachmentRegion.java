package com.chaoxing.mobile.group;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewAttachmentRegion extends ViewAttachment {

    /* renamed from: h */
    public C25836a f46820h;

    /* renamed from: i */
    public Context f46821i;

    /* renamed from: j */
    public LayoutInflater f46822j;

    /* renamed from: k */
    public CircleImageView f46823k;

    /* renamed from: l */
    public TextView f46824l;

    /* renamed from: m */
    public TextView f46825m;

    /* renamed from: n */
    public View f46826n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentRegion$a */
    public class ViewOnClickListenerC13658a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Region f46827a;

        public ViewOnClickListenerC13658a(final Region val$region) {
            this.f46827a = val$region;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewAttachmentRegion.this.m52524i(this.f46827a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentRegion$b */
    public class ViewOnLongClickListenerC13659b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC13659b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            ViewAttachment.InterfaceC13654a interfaceC13654a = ViewAttachmentRegion.this.f46800b;
            if (interfaceC13654a != null) {
                interfaceC13654a.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentRegion(Context context) {
        super(context);
        this.f46820h = C25836a.m105597h();
        m52525j(context);
    }

    /* renamed from: k */
    private void m52522k(View view) {
        this.f46823k = (CircleImageView) view.findViewById(C8207R.id.ivIcon);
        this.f46824l = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f46825m = (TextView) view.findViewById(C8207R.id.tvAuthor);
        this.f46826n = view.findViewById(C8207R.id.rlcontainer);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(Attachment attachment, final boolean clickable) {
        if (attachment == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        Region att_region = attachment.getAtt_region();
        this.f46824l.setText(att_region.getName());
        this.f46825m.setText(att_region.getCreatorName());
        C26119y.m106942q(this.f46821i, att_region.getAppLogo(), this.f46823k, C8207R.drawable.ic_default_image);
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC13658a(att_region));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC13659b());
        }
    }

    public View getRlcontainer() {
        return this.f46826n;
    }

    /* renamed from: h */
    public void m52523h() {
        this.f46826n.setBackgroundResource(C16970h.m65785g(this.f46821i, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f46824l.setTextColor(C16970h.m65782d(this.f46821i, C8207R.color.textcolor_black));
        this.f46825m.setTextColor(C16970h.m65782d(this.f46821i, C8207R.color.CommentTextColor2));
    }

    /* renamed from: j */
    public void m52525j(Context context) {
        this.f46821i = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f46822j = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_region, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m52522k(this.f46801c);
    }

    /* renamed from: i */
    public final void m52524i(Region region) {
        if (CommonUtils.isFastClick()) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(region.getAppUrl());
        webViewerParams.setTitle(region.getName());
        webViewerParams.setUseClientTool(region.getToolbarType());
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(this.f46821i, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        getContext().startActivity(intent);
    }

    public ViewAttachmentRegion(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f46820h = C25836a.m105597h();
        m52525j(context);
    }
}

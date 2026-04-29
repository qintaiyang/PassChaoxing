package com.chaoxing.mobile.settings;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AppDownLoadObj;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewAttachmentAppDownload extends ViewAttachment {

    /* renamed from: h */
    public Context f81154h;

    /* renamed from: i */
    public LayoutInflater f81155i;

    /* renamed from: j */
    public CircleImageView f81156j;

    /* renamed from: k */
    public TextView f81157k;

    /* renamed from: l */
    public View f81158l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.ViewAttachmentAppDownload$a */
    public class ViewOnClickListenerC21962a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AppDownLoadObj f81159a;

        public ViewOnClickListenerC21962a(final AppDownLoadObj val$appDownLoadObj) {
            this.f81159a = val$appDownLoadObj;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(1);
            webViewerParams.setUrl(this.f81159a.getDownloadUrl());
            Intent intent = new Intent(ViewAttachmentAppDownload.this.f81154h, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            v11.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.ViewAttachmentAppDownload$b */
    public class ViewOnLongClickListenerC21963b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC21963b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ViewAttachmentAppDownload.this.f46800b != null) {
                ViewAttachmentAppDownload.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentAppDownload(Context context) {
        super(context);
        m87672k(context);
    }

    /* renamed from: k */
    private void m87672k(Context context) {
        this.f81154h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f81155i = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_app_download, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m87673l(this.f46801c);
    }

    /* renamed from: l */
    private void m87673l(View mContainer) {
        this.f81156j = (CircleImageView) mContainer.findViewById(C8207R.id.ivImage);
        this.f81157k = (TextView) mContainer.findViewById(C8207R.id.tvTitle);
        this.f81158l = mContainer.findViewById(C8207R.id.rlcontainer);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment == null || attachment.getAttachmentType() != 24 || attachment.getAtt_appdownload() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        AppDownLoadObj att_appdownload = attachment.getAtt_appdownload();
        if (C26117w.m106865q(att_appdownload.getAppTitle())) {
            this.f81157k.setVisibility(8);
        } else {
            this.f81157k.setText(att_appdownload.getAppTitle());
            this.f81157k.setVisibility(0);
        }
        this.f81156j.setImageResource(C8207R.drawable.icon_att_app_tag);
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC21962a(att_appdownload));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC21963b());
        }
    }

    public View getRlcontainer() {
        return this.f81158l;
    }

    /* renamed from: j */
    public void m87674j() {
        this.f81158l.setBackgroundResource(C16970h.m65785g(this.f81154h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f81157k.setTextColor(C16970h.m65782d(this.f81154h, C8207R.color.textcolor_black));
    }

    public ViewAttachmentAppDownload(Context context, AttributeSet attrs) {
        super(context, attrs);
        m87672k(context);
    }
}

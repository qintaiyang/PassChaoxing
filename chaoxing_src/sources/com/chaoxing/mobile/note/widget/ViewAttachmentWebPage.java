package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1100xv.C41488a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewAttachmentWebPage extends ViewAttachment {

    /* renamed from: h */
    public Context f69320h;

    /* renamed from: i */
    public LayoutInflater f69321i;

    /* renamed from: j */
    public RelativeLayout f69322j;

    /* renamed from: k */
    public CircleImageView f69323k;

    /* renamed from: l */
    public TextView f69324l;

    /* renamed from: m */
    public TextView f69325m;

    /* renamed from: n */
    public View f69326n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentWebPage$a */
    public class ViewOnClickListenerC18947a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttWebPage f69327a;

        public ViewOnClickListenerC18947a(final AttWebPage val$attWebPage) {
            this.f69327a = val$attWebPage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewAttachmentWebPage.this.m74601n(this.f69327a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentWebPage$b */
    public class ViewOnLongClickListenerC18948b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18948b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentWebPage.this.f46800b != null) {
                ViewAttachmentWebPage.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentWebPage(Context context) {
        super(context);
        m74600l(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m74597k(String imageUrl) throws NumberFormatException {
        int i11;
        if (C26117w.m106865q(imageUrl)) {
            return imageUrl;
        }
        int iM23592a = (int) C6514d.m23592a(this.f69320h, 68.0f);
        int i12 = 0;
        try {
            String strM167905e = C41488a.m167905e(imageUrl, "rw", "");
            i11 = !C26117w.m106865q(strM167905e) ? Integer.parseInt(strM167905e) : 0;
            try {
                String strM167905e2 = C41488a.m167905e(imageUrl, "rh", "");
                if (!C26117w.m106865q(strM167905e2)) {
                    i12 = Integer.parseInt(strM167905e2);
                }
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                return ImageUrlBuilder.m98169l(imageUrl).m98180k(iM23592a).m98174e((i11 != 0 || i12 == 0) ? iM23592a : Math.round((i12 * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
            }
        } catch (Exception e12) {
            e = e12;
            i11 = 0;
        }
        return ImageUrlBuilder.m98169l(imageUrl).m98180k(iM23592a).m98174e((i11 != 0 || i12 == 0) ? iM23592a : Math.round((i12 * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
    }

    /* renamed from: m */
    private void m74598m(View view) {
        this.f69322j = (RelativeLayout) view.findViewById(C8207R.id.rlSubject);
        this.f69323k = (CircleImageView) view.findViewById(C8207R.id.ivSubjectIcon);
        this.f69324l = (TextView) view.findViewById(C8207R.id.tvSubjectTitle);
        this.f69325m = (TextView) view.findViewById(C8207R.id.tvSubjectAuthor);
        this.f69326n = view.findViewById(C8207R.id.rlcontainer);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(Attachment attachment, final boolean clickable) {
        if (attachment == null || attachment.getAttachmentType() != 25 || attachment.getAtt_web() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        AttWebPage att_web = attachment.getAtt_web();
        this.f69322j.setVisibility(0);
        this.f69323k.setVisibility(0);
        C26119y.m106942q(this.f69320h, m74597k(att_web.getLogo()), this.f69323k, C8207R.drawable.icon_att_weburl);
        this.f69324l.setText(att_web.getTitle());
        String content = att_web.getContent();
        if (C26117w.m106865q(content)) {
            this.f69325m.setVisibility(8);
        } else {
            this.f69325m.setText(content);
        }
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC18947a(att_web));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC18948b());
        }
    }

    public View getRlcontainer() {
        return this.f69326n;
    }

    /* renamed from: j */
    public void m74599j() {
        this.f69326n.setBackgroundResource(C16970h.m65785g(this.f69320h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f69324l.setTextColor(C16970h.m65782d(this.f69320h, C8207R.color.textcolor_black));
        this.f69325m.setTextColor(C16970h.m65782d(this.f69320h, C8207R.color.CommentTextColor2));
    }

    /* renamed from: l */
    public void m74600l(Context context) {
        this.f69320h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f69321i = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_web_page, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m74598m(this.f46801c);
    }

    public ViewAttachmentWebPage(Context context, AttributeSet attrs) {
        super(context, attrs);
        m74600l(context);
    }

    /* renamed from: n */
    public final void m74601n(AttWebPage attWebPage) {
        if (CommonUtils.isFastClick() || attWebPage == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(attWebPage.getUrl());
        webViewerParams.setTitle(attWebPage.getTitle());
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(this.f69320h, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        getContext().startActivity(intent);
    }
}

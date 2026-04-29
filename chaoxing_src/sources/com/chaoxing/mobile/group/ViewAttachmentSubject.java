package com.chaoxing.mobile.group;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1100xv.C41488a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewAttachmentSubject extends ViewAttachment {

    /* renamed from: h */
    public C21234p f46830h;

    /* renamed from: i */
    public RelativeLayout f46831i;

    /* renamed from: j */
    public TextView f46832j;

    /* renamed from: k */
    public CircleImageView f46833k;

    /* renamed from: l */
    public TextView f46834l;

    /* renamed from: m */
    public TextView f46835m;

    /* renamed from: n */
    public RelativeLayout f46836n;

    /* renamed from: o */
    public TextView f46837o;

    /* renamed from: p */
    public CircleImageView f46838p;

    /* renamed from: q */
    public TextView f46839q;

    /* renamed from: r */
    public TextView f46840r;

    /* renamed from: s */
    public View f46841s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentSubject$a */
    public class ViewOnClickListenerC13660a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f46842a;

        public ViewOnClickListenerC13660a(final Attachment val$attachment) {
            this.f46842a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewAttachmentSubject.this.m52534m(this.f46842a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentSubject$b */
    public class ViewOnLongClickListenerC13661b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC13661b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            ViewAttachment.InterfaceC13654a interfaceC13654a = ViewAttachmentSubject.this.f46800b;
            if (interfaceC13654a != null) {
                interfaceC13654a.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentSubject$c */
    public class ViewOnClickListenerC13662c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f46845a;

        public ViewOnClickListenerC13662c(final Attachment val$attachment) {
            this.f46845a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewAttachmentSubject.this.m52533l(this.f46845a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentSubject$d */
    public class ViewOnLongClickListenerC13663d implements View.OnLongClickListener {
        public ViewOnLongClickListenerC13663d() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            ViewAttachment.InterfaceC13654a interfaceC13654a = ViewAttachmentSubject.this.f46800b;
            if (interfaceC13654a != null) {
                interfaceC13654a.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentSubject$e */
    public class ViewOnClickListenerC13664e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f46848a;

        public ViewOnClickListenerC13664e(final Attachment val$attachment) {
            this.f46848a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewAttachmentSubject.this.m52534m(this.f46848a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentSubject$f */
    public class ViewOnLongClickListenerC13665f implements View.OnLongClickListener {
        public ViewOnLongClickListenerC13665f() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            ViewAttachment.InterfaceC13654a interfaceC13654a = ViewAttachmentSubject.this.f46800b;
            if (interfaceC13654a != null) {
                interfaceC13654a.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentSubject(Context context) {
        super(context);
        this.f46830h = new C21234p();
        m52530b();
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, final boolean clickable) {
        String str;
        int attachmentType;
        boolean z11 = attachment != null && ((attachmentType = attachment.getAttachmentType()) == 3 || attachmentType == 4 || attachmentType == 5 || attachmentType == 6);
        if (attachment == null || !z11 || attachment.getAtt_subject() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            this.f46840r.setOnClickListener(null);
            this.f46840r.setOnLongClickListener(null);
            return;
        }
        AttSubject att_subject = attachment.getAtt_subject();
        if (att_subject.getCategory() == 0) {
            this.f46831i.setVisibility(0);
            this.f46836n.setVisibility(8);
            this.f46832j.setText(att_subject.getCategoryName());
            if (C26117w.m106865q(att_subject.getSubjectLogo())) {
                this.f46833k.setVisibility(8);
            } else {
                C26119y.m106942q(getContext(), m52528j(att_subject.getSubjectLogo()), this.f46833k, C8207R.drawable.ic_default_image);
                this.f46833k.setVisibility(0);
            }
            this.f46834l.setText(att_subject.getSubjectTitle());
            this.f46835m.setText(att_subject.getSubjectDescription());
            if (clickable) {
                this.f46801c.setOnClickListener(new ViewOnClickListenerC13660a(attachment));
                this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC13661b());
                return;
            }
            return;
        }
        this.f46831i.setVisibility(8);
        this.f46836n.setVisibility(0);
        this.f46837o.setText(att_subject.getChapterTitle());
        if (C26117w.m106865q(att_subject.getChapterLogo())) {
            this.f46838p.setVisibility(8);
        } else {
            C26119y.m106942q(getContext(), m52528j(att_subject.getChapterLogo()), this.f46838p, C8207R.drawable.ic_default_image);
            this.f46838p.setVisibility(0);
        }
        this.f46839q.setText(att_subject.getChapterDescription());
        if (C26117w.m106865q(att_subject.getSubjectTitle())) {
            str = attachment.getAttachmentType() == 3 ? "[专题]" : attachment.getAttachmentType() == 6 ? "[期刊]" : attachment.getAttachmentType() == 4 ? "[报纸]" : attachment.getAttachmentType() == 5 ? "[网络阅读]" : "";
        } else {
            str = "《" + att_subject.getSubjectTitle() + "》";
        }
        String str2 = "来自-" + str;
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 3, str2.length(), 33);
        this.f46840r.setVisibility(0);
        this.f46840r.setText(spannableString);
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC13662c(attachment));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC13663d());
            this.f46840r.setOnClickListener(new ViewOnClickListenerC13664e(attachment));
            this.f46840r.setOnLongClickListener(new ViewOnLongClickListenerC13665f());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m52528j(String imageUrl) throws NumberFormatException {
        int i11;
        if (C26117w.m106865q(imageUrl)) {
            return imageUrl;
        }
        int iM23592a = (int) C6514d.m23592a(getContext(), 68.0f);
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

    /* renamed from: n */
    private void m52529n(View view) {
        this.f46831i = (RelativeLayout) view.findViewById(C8207R.id.rlSubject);
        this.f46832j = (TextView) view.findViewById(C8207R.id.tvCardTitle);
        this.f46833k = (CircleImageView) view.findViewById(C8207R.id.ivSubjectIcon);
        this.f46834l = (TextView) view.findViewById(C8207R.id.tvSubjectTitle);
        this.f46835m = (TextView) view.findViewById(C8207R.id.tvSubjectAuthor);
        this.f46836n = (RelativeLayout) view.findViewById(C8207R.id.rlChapter);
        this.f46837o = (TextView) view.findViewById(C8207R.id.tvChapterTitle);
        this.f46838p = (CircleImageView) view.findViewById(C8207R.id.ivChapterIcon);
        this.f46839q = (TextView) view.findViewById(C8207R.id.tvChapterDescription);
        this.f46840r = (TextView) view.findViewById(C8207R.id.tvChapterSource);
        this.f46841s = view.findViewById(C8207R.id.rlcontainer);
    }

    public View getRlcontainer() {
        return this.f46841s;
    }

    /* renamed from: i */
    public void m52531i() {
        this.f46841s.setBackgroundResource(C16970h.m65785g(getContext(), C8207R.drawable.bg_circle_border_ff0099ff));
        this.f46832j.setTextColor(C16970h.m65782d(getContext(), C8207R.color.CommentTextColor));
        this.f46835m.setTextColor(C16970h.m65782d(getContext(), C8207R.color.CommentTextColor2));
        this.f46837o.setTextColor(C16970h.m65782d(getContext(), C8207R.color.textcolor_black));
        this.f46834l.setTextColor(C16970h.m65782d(getContext(), C8207R.color.textcolor_black));
        this.f46839q.setTextColor(C16970h.m65782d(getContext(), C8207R.color.CommentTextColor2));
    }

    /* renamed from: b */
    public void m52530b() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_attachment_subject, (ViewGroup) this, true);
        this.f46801c = viewInflate;
        m52529n(viewInflate);
    }

    /* renamed from: k */
    public final Resource m52532k(Attachment attachment) {
        AttSubject att_subject;
        int attachmentType = attachment.getAttachmentType();
        if ((attachmentType == 3 || attachmentType == 4 || attachmentType == 5 || attachmentType == 6) && (att_subject = attachment.getAtt_subject()) != null) {
            try {
                Resource resource = new Resource();
                if (attachment.getAttachmentType() == 6) {
                    resource.setCataid("100000006");
                    resource.setCataName("期刊");
                } else if (attachment.getAttachmentType() == 4) {
                    resource.setCataid("100000005");
                    resource.setCataName("报纸");
                } else if (attachment.getAttachmentType() == 5) {
                    resource.setCataid("100000008");
                    resource.setCataName("网络阅读");
                } else {
                    resource.setCataid("100000001");
                    resource.setCataName("专题");
                }
                resource.setKey(att_subject.getSettings().getAid());
                JSONObject jSONObject = new JSONObject(C41243d.m166798a().m107913D(att_subject.getSettings()));
                String otherConfig = att_subject.getSettings().getOtherConfig();
                if (C26117w.m106865q(otherConfig)) {
                    jSONObject.remove("otherConfig");
                } else {
                    jSONObject.put("otherConfig", new JSONObject(otherConfig));
                }
                resource.setContent(jSONObject.toString());
                return resource;
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: l */
    public final void m52533l(Attachment attachment) {
        AttSubject att_subject;
        if (!CommonUtils.isFastClick() && (att_subject = attachment.getAtt_subject()) != null && att_subject.getSettings() != null) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(att_subject.getChapterLink());
            webViewerParams.setTitle(att_subject.getChapterTitle());
            webViewerParams.setUseClientTool(att_subject.getSettings().getUseClientTool());
            webViewerParams.setShowCloseBtnOnForwardPage(1);
            Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
            intent.putExtra("webViewerParams", webViewerParams);
            getContext().startActivity(intent);
        }
    }

    /* renamed from: m */
    public final void m52534m(Attachment attachment) {
        AttSubject att_subject;
        if (!CommonUtils.isFastClick() && (att_subject = attachment.getAtt_subject()) != null && att_subject.getSettings() != null) {
            if (attachment.getAttachmentType() != 4 && !C26117w.m106865q(att_subject.getSettings().getAid()) && !C26117w.m106865q(att_subject.getSettings().getAppurl()) && (getContext() instanceof Activity)) {
                this.f46830h.m83857i(getContext(), null, m52532k(attachment));
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(att_subject.getSubjectLink());
            webViewerParams.setTitle(att_subject.getSubjectTitle());
            int useClientTool = att_subject.getSettings().getUseClientTool();
            if (useClientTool == 0) {
                useClientTool = 2;
            }
            webViewerParams.setUseClientTool(useClientTool);
            webViewerParams.setShowCloseBtnOnForwardPage(1);
            Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
            intent.putExtra("webViewerParams", webViewerParams);
            getContext().startActivity(intent);
        }
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    public void setFrom(int from) {
        super.setFrom(from);
        if (from == C10883e.f36879s) {
            this.f46841s.setBackgroundColor(-1);
        }
    }

    public ViewAttachmentSubject(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f46830h = new C21234p();
        m52530b();
    }
}

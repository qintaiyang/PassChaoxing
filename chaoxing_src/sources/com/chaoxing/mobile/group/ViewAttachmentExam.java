package com.chaoxing.mobile.group;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttCourseCeyan;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewAttachmentExam extends ViewAttachment {

    /* renamed from: h */
    public Context f46806h;

    /* renamed from: i */
    public CircleImageView f46807i;

    /* renamed from: j */
    public TextView f46808j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentExam$a */
    public class ViewOnClickListenerC13655a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttCourseCeyan f46809a;

        public ViewOnClickListenerC13655a(final AttCourseCeyan val$att_course_ceyan) {
            this.f46809a = val$att_course_ceyan;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewAttachmentExam.this.m52516i(this.f46809a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public ViewAttachmentExam(Context context) {
        super(context);
        this.f46806h = context;
        m52515b();
    }

    /* renamed from: h */
    private void m52514h(View rootView) {
        this.f46807i = (CircleImageView) rootView.findViewById(C8207R.id.ivExamHeader);
        this.f46808j = (TextView) rootView.findViewById(C8207R.id.tvExamTitle);
    }

    /* renamed from: b */
    public void m52515b() {
        View viewInflate = LayoutInflater.from(this.f46806h).inflate(C8207R.layout.view_attachment_exam, (ViewGroup) null);
        this.f46801c = viewInflate;
        m52514h(viewInflate);
        addView(viewInflate);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(Attachment attachment, boolean clickable) {
        if (attachment == null || attachment.getAttachmentType() != 34 || attachment.getAtt_course_ceyan() == null) {
            return;
        }
        AttCourseCeyan att_course_ceyan = attachment.getAtt_course_ceyan();
        String title = att_course_ceyan.getTitle();
        String logo = att_course_ceyan.getLogo();
        if (TextUtils.isEmpty(logo)) {
            this.f46807i.setVisibility(8);
        } else {
            C26119y.m106940p(this.f46806h, logo, this.f46807i);
        }
        this.f46808j.setText(title);
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC13655a(att_course_ceyan));
        }
    }

    /* renamed from: i */
    public final void m52516i(AttCourseCeyan att_course_ceyan) {
        String url = att_course_ceyan.getUrl();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setToolbarType(att_course_ceyan.getToolbarType());
        Intent intent = new Intent(this.f46806h, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        getContext().startActivity(intent);
    }

    public ViewAttachmentExam(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f46806h = context;
        m52515b();
    }

    public View getRlcontainer() {
        return this;
    }
}

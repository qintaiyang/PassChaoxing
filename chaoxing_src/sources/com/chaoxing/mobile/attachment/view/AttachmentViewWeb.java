package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewWeb extends AttachmentView {

    /* renamed from: A */
    public ImageView f27481A;

    /* renamed from: m */
    public RelativeLayout f27482m;

    /* renamed from: n */
    public RelativeLayout f27483n;

    /* renamed from: o */
    public RoundedImageView f27484o;

    /* renamed from: p */
    public TextView f27485p;

    /* renamed from: q */
    public TextView f27486q;

    /* renamed from: r */
    public ImageView f27487r;

    /* renamed from: s */
    public ViewGroup f27488s;

    /* renamed from: t */
    public RelativeLayout f27489t;

    /* renamed from: u */
    public TextView f27490u;

    /* renamed from: v */
    public TextView f27491v;

    /* renamed from: w */
    public RoundedImageView f27492w;

    /* renamed from: x */
    public TextView f27493x;

    /* renamed from: y */
    public TextView f27494y;

    /* renamed from: z */
    public RelativeLayout f27495z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewWeb$a */
    public class ViewOnClickListenerC8438a implements View.OnClickListener {
        public ViewOnClickListenerC8438a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewWeb.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewWeb$b */
    public class ViewOnClickListenerC8439b implements View.OnClickListener {
        public ViewOnClickListenerC8439b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewWeb attachmentViewWeb = AttachmentViewWeb.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewWeb.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewWeb.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewWeb$c */
    public class ViewOnClickListenerC8440c implements View.OnClickListener {
        public ViewOnClickListenerC8440c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewWeb attachmentViewWeb = AttachmentViewWeb.this;
            attachmentViewWeb.f27113b.mo31896b(attachmentViewWeb.f27118g);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewWeb(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewWeb(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: k */
    private void m32011k() {
        this.f27482m = (RelativeLayout) findViewById(C8279R.id.rl_web_container);
        this.f27483n = (RelativeLayout) findViewById(C8279R.id.oldStyleParent);
        this.f27484o = (RoundedImageView) findViewById(C8279R.id.iv_icon);
        this.f27485p = (TextView) findViewById(C8279R.id.tv_title);
        this.f27486q = (TextView) findViewById(C8279R.id.tv_content);
        this.f27487r = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27488s = (ViewGroup) findViewById(C8279R.id.rlContainer);
        this.f27489t = (RelativeLayout) findViewById(C8279R.id.newStyleParent);
        this.f27490u = (TextView) findViewById(C8279R.id.tv_extract_title);
        this.f27491v = (TextView) findViewById(C8279R.id.tv_extract_content);
        this.f27495z = (RelativeLayout) findViewById(C8279R.id.attachmentLayout);
        this.f27492w = (RoundedImageView) findViewById(C8279R.id.iv_web_icon);
        this.f27493x = (TextView) findViewById(C8279R.id.tv_web_title);
        this.f27494y = (TextView) findViewById(C8279R.id.tv_web_content);
        this.f27481A = (ImageView) findViewById(C8279R.id.iv_add_common_use);
        this.f27483n.setBackgroundResource(C8279R.drawable.lib_attachment_bg_circle_border_f4f5f6);
    }

    private void setupBySubjectExtract(AttWebPage attWebPage) {
        if (attWebPage == null) {
            return;
        }
        if (this.f27482m.getBackground() == null) {
            this.f27489t.setBackgroundResource(C8279R.drawable.lib_attachment_bg_epub_border_lightgray);
            this.f27495z.setBackgroundResource(C8279R.drawable.lib_attachment_bg_epub_border_fill_f4f5f6);
        } else {
            this.f27489t.setBackgroundResource(0);
            Drawable background = this.f27495z.getBackground();
            if (background instanceof GradientDrawable) {
                float fM23592a = (int) C6514d.m23592a(getContext(), 4.0f);
                ((GradientDrawable) background).setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fM23592a, fM23592a, fM23592a, fM23592a});
            }
        }
        int iM23592a = this.f27482m.getBackground() == null ? (int) C6514d.m23592a(getContext(), 1.0f) : 0;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f27495z.getLayoutParams();
        layoutParams.setMargins(iM23592a, 0, iM23592a, iM23592a);
        this.f27495z.setLayoutParams(layoutParams);
        String title = C33960f.m137127c(attWebPage.getTitle()) ? "" : attWebPage.getTitle();
        String chapter = C33960f.m137127c(attWebPage.getChapter()) ? "" : attWebPage.getChapter();
        TextView textView = this.f27490u;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getContext().getResources().getString(C8279R.string.lib_attachment__epub_extracted_from));
        sb2.append(" 《");
        sb2.append(title);
        sb2.append("》 ");
        sb2.append('#');
        sb2.append(chapter);
        sb2.append('#');
        textView.setText(sb2);
        this.f27491v.setText(attWebPage.getExtract());
        C33962h.m137153b(getContext(), m32010j(attWebPage.getLogo()), this.f27492w, C8279R.drawable.lib_attachment_icon_att_weburl2);
        this.f27493x.setText(attWebPage.getTitle());
        String content = attWebPage.getContent();
        if (attWebPage.getShowContent() == 0 || C33960f.m137129e(content)) {
            this.f27494y.setVisibility(8);
        } else {
            this.f27494y.setText(content);
            this.f27494y.setVisibility(0);
        }
        setOnClickListener(new ViewOnClickListenerC8440c());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27485p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 25) {
            mo31894f();
            return;
        }
        AttWebPage att_web = this.f27118g.getAtt_web();
        if (att_web == null) {
            mo31894f();
            return;
        }
        if (!C33960f.m137127c(att_web.getExtract())) {
            this.f27483n.setVisibility(8);
            this.f27489t.setVisibility(0);
            setupBySubjectExtract(att_web);
            return;
        }
        this.f27483n.setVisibility(0);
        this.f27489t.setVisibility(8);
        C33962h.m137153b(getContext(), m32010j(att_web.getLogo()), this.f27484o, C8279R.drawable.lib_attachment_icon_att_weburl2);
        this.f27485p.setText(att_web.getTitle());
        if (C33960f.m137137m(att_web.getContent()) && att_web.getShowContent() == 1) {
            this.f27485p.setMaxLines(1);
            this.f27486q.setMaxLines(2);
        } else {
            this.f27485p.setMaxLines(2);
        }
        TextView textView = this.f27485p;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.f27486q.setEllipsize(truncateAt);
        String content = att_web.getContent();
        if (att_web.getShowContent() == 0 || C33960f.m137129e(content)) {
            this.f27486q.setVisibility(8);
        } else {
            this.f27486q.setText(content);
            this.f27486q.setVisibility(0);
        }
        if (this.f27116e == 1) {
            this.f27487r.setOnClickListener(new ViewOnClickListenerC8438a());
            this.f27487r.setVisibility(0);
        } else {
            this.f27487r.setVisibility(8);
        }
        m31895g(this.f27487r, this.f27488s);
        setOnClickListener(new ViewOnClickListenerC8439b());
        this.f27481A.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.attachment.view.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttachmentViewWeb.m32009i(this.f27637a, view);
            }
        });
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        RelativeLayout relativeLayout = this.f27483n;
        if (relativeLayout != null) {
            relativeLayout.setBackground(drawable);
        }
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setCommonUseButtonVisible(boolean z11) {
        ImageView imageView = this.f27481A;
        if (imageView != null) {
            imageView.setVisibility(z11 ? 0 : 8);
        }
    }

    public AttachmentViewWeb(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        View.inflate(getContext(), C8279R.layout.lib_attachment_view_web, this);
        m32011k();
    }

    /* renamed from: i */
    public static /* synthetic */ void m32009i(AttachmentViewWeb attachmentViewWeb, View view) {
        attachmentViewWeb.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        AttachmentView.InterfaceC8344b interfaceC8344b = attachmentViewWeb.f27115d;
        if (interfaceC8344b != null) {
            interfaceC8344b.mo31897a(attachmentViewWeb.f27118g);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: j */
    private String m32010j(String str) {
        if (!C33960f.m137127c(str)) {
            return ImageUrlBuilder.m98169l(str).m98180k(120).m98171b();
        }
        return str;
    }
}

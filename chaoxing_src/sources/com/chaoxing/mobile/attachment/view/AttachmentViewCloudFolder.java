package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFolder;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewCloudFolder extends AttachmentView {

    /* renamed from: m */
    public ViewGroup f27198m;

    /* renamed from: n */
    public View f27199n;

    /* renamed from: o */
    public RoundedImageView f27200o;

    /* renamed from: p */
    public TextView f27201p;

    /* renamed from: q */
    public ImageView f27202q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCloudFolder$a */
    public class RunnableC8363a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8363a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AttachmentViewCloudFolder.this.f27201p.getLineCount() == 1) {
                AttachmentViewCloudFolder.this.f27201p.setTextSize(16.0f);
            } else {
                AttachmentViewCloudFolder.this.f27201p.setTextSize(14.0f);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCloudFolder$b */
    public class ViewOnClickListenerC8364b implements View.OnClickListener {
        public ViewOnClickListenerC8364b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCloudFolder.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewCloudFolder$c */
    public class ViewOnClickListenerC8365c implements View.OnClickListener {
        public ViewOnClickListenerC8365c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewCloudFolder attachmentViewCloudFolder = AttachmentViewCloudFolder.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewCloudFolder.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewCloudFolder.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewCloudFolder(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewCloudFolder(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    private void m31920j() {
        setOnClickListener(new ViewOnClickListenerC8365c());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27201p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_cloudFolder() == null) {
            mo31894f();
            return;
        }
        AttCloudDiskFolder att_cloudFolder = this.f27118g.getAtt_cloudFolder();
        if (C33960f.m137127c(att_cloudFolder.getName())) {
            this.f27201p.setVisibility(8);
        } else {
            this.f27201p.setText(att_cloudFolder.getName());
            this.f27201p.setVisibility(0);
            this.f27199n.post(new RunnableC8363a());
        }
        if (this.f27116e == 1) {
            this.f27202q.setVisibility(0);
            this.f27202q.setOnClickListener(new ViewOnClickListenerC8364b());
        } else {
            this.f27202q.setVisibility(8);
            this.f27202q.setOnClickListener(null);
        }
        m31895g(this.f27202q, this.f27198m);
        m31920j();
    }

    public AttachmentViewCloudFolder(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_cloud_folder, (ViewGroup) this, true);
        this.f27199n = findViewById(C8279R.id.cloud_file);
        this.f27200o = (RoundedImageView) findViewById(C8279R.id.iv_cloud_icon);
        this.f27201p = (TextView) findViewById(C8279R.id.tv_cloud_title);
        this.f27202q = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27198m = (ViewGroup) findViewById(C8279R.id.llContentContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

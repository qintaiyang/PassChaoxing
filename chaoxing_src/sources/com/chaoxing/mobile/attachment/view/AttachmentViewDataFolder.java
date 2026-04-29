package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewDataFolder extends AttachmentView {

    /* renamed from: m */
    public Context f27247m;

    /* renamed from: n */
    public RoundedImageView f27248n;

    /* renamed from: o */
    public TextView f27249o;

    /* renamed from: p */
    public View f27250p;

    /* renamed from: q */
    public ViewGroup f27251q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewDataFolder$a */
    public class ViewOnClickListenerC8380a implements View.OnClickListener {
        public ViewOnClickListenerC8380a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewDataFolder attachmentViewDataFolder = AttachmentViewDataFolder.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewDataFolder.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewDataFolder.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewDataFolder$b */
    public class ViewOnClickListenerC8381b implements View.OnClickListener {
        public ViewOnClickListenerC8381b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewDataFolder.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewDataFolder(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewDataFolder(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: i */
    private void m31931i() {
        LayoutInflater.from(this.f27247m).inflate(C8279R.layout.lib_attachment_view_data_folder, this);
        this.f27248n = (RoundedImageView) findViewById(C8279R.id.ivIcon);
        this.f27249o = (TextView) findViewById(C8279R.id.tvName);
        this.f27250p = findViewById(C8279R.id.iv_remove);
        this.f27251q = (ViewGroup) findViewById(C8279R.id.llContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27249o;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 48 || this.f27118g.getAtt_datafolder() == null) {
            return;
        }
        this.f27249o.setText(this.f27118g.getAtt_datafolder().getFolderName());
        setOnClickListener(new ViewOnClickListenerC8380a());
        if (this.f27116e == 1) {
            this.f27250p.setVisibility(0);
            this.f27250p.setOnClickListener(new ViewOnClickListenerC8381b());
        } else {
            this.f27250p.setVisibility(8);
            this.f27250p.setOnClickListener(null);
        }
        m31895g(this.f27250p, this.f27251q);
    }

    public AttachmentViewDataFolder(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f27247m = context;
        m31931i();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

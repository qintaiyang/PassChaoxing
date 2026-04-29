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
import com.chaoxing.mobile.attachment.model.UserForwordInfo;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewUserInfo extends AttachmentView {

    /* renamed from: m */
    public RoundedImageView f27474m;

    /* renamed from: n */
    public TextView f27475n;

    /* renamed from: o */
    public ImageView f27476o;

    /* renamed from: p */
    public View f27477p;

    /* renamed from: q */
    public ViewGroup f27478q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewUserInfo$a */
    public class ViewOnClickListenerC8436a implements View.OnClickListener {
        public ViewOnClickListenerC8436a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewUserInfo attachmentViewUserInfo = AttachmentViewUserInfo.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewUserInfo.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewUserInfo.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewUserInfo$b */
    public class ViewOnClickListenerC8437b implements View.OnClickListener {
        public ViewOnClickListenerC8437b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewUserInfo.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewUserInfo(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewUserInfo(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    private void m32008j() {
        if (this.f27116e == 1) {
            this.f27477p.setVisibility(0);
            this.f27477p.setOnClickListener(new ViewOnClickListenerC8437b());
        } else {
            this.f27477p.setVisibility(8);
            this.f27477p.setOnClickListener(null);
        }
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27475n;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_user() == null || this.f27118g.getAttachmentType() != 20) {
            mo31894f();
            return;
        }
        UserForwordInfo att_user = this.f27118g.getAtt_user();
        String pic = att_user.getPic();
        String name = att_user.getName();
        if (pic == null) {
            this.f27474m.setImageResource(C8279R.drawable.lib_attachment_icon_group_head_item);
        } else {
            C33962h.m137153b(getContext(), pic, this.f27474m, C8279R.drawable.lib_attachment_icon_group_head_item);
            this.f27474m.setVisibility(0);
        }
        if (name == null) {
            this.f27475n.setVisibility(8);
        } else {
            this.f27475n.setText(name);
            this.f27475n.setVisibility(0);
        }
        m32008j();
        m31895g(this.f27477p, this.f27478q);
        setOnClickListener(new ViewOnClickListenerC8436a());
    }

    public AttachmentViewUserInfo(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m32007i();
    }

    /* renamed from: i */
    private void m32007i() {
        LayoutInflater.from(getContext()).inflate(C8279R.layout.lib_attachment_view_userinfo, (ViewGroup) this, true);
        this.f27474m = (RoundedImageView) findViewById(C8279R.id.ivImage);
        this.f27475n = (TextView) findViewById(C8279R.id.tvTitle);
        this.f27476o = (ImageView) findViewById(C8279R.id.ivTag);
        this.f27477p = findViewById(C8279R.id.iv_remove);
        this.f27478q = (ViewGroup) findViewById(C8279R.id.rlContentContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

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
import com.chaoxing.mobile.attachment.model.AttStudyRoom;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewStudyRoom extends AttachmentView {

    /* renamed from: m */
    public ViewGroup f27429m;

    /* renamed from: n */
    public View f27430n;

    /* renamed from: o */
    public RoundedImageView f27431o;

    /* renamed from: p */
    public TextView f27432p;

    /* renamed from: q */
    public ImageView f27433q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewStudyRoom$a */
    public class ViewOnClickListenerC8423a implements View.OnClickListener {
        public ViewOnClickListenerC8423a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewStudyRoom.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewStudyRoom$b */
    public class ViewOnClickListenerC8424b implements View.OnClickListener {
        public ViewOnClickListenerC8424b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewStudyRoom attachmentViewStudyRoom = AttachmentViewStudyRoom.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewStudyRoom.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewStudyRoom.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewStudyRoom(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewStudyRoom(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: i */
    private void m31996i() {
        setOnClickListener(new ViewOnClickListenerC8424b());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27432p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_bookroom() == null) {
            mo31894f();
            return;
        }
        AttStudyRoom att_bookroom = this.f27118g.getAtt_bookroom();
        this.f27432p.setText(att_bookroom.getUserName() + "的收藏");
        if (this.f27116e == 1) {
            this.f27433q.setVisibility(0);
            this.f27433q.setOnClickListener(new ViewOnClickListenerC8423a());
        } else {
            this.f27433q.setVisibility(8);
            this.f27433q.setOnClickListener(null);
        }
        m31895g(this.f27433q, this.f27429m);
        m31996i();
    }

    public AttachmentViewStudyRoom(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_study_room, (ViewGroup) this, true);
        this.f27430n = findViewById(C8279R.id.study_room);
        this.f27431o = (RoundedImageView) findViewById(C8279R.id.iv_icon);
        this.f27432p = (TextView) findViewById(C8279R.id.tv_name);
        this.f27433q = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27429m = (ViewGroup) findViewById(C8279R.id.rlConatainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

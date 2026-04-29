package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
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
import com.chaoxing.mobile.attachment.model.AttGroupInfo;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.widget.MergeAvatar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewGroup extends AttachmentView {

    /* renamed from: m */
    public TextView f27260m;

    /* renamed from: n */
    public ViewGroup f27261n;

    /* renamed from: o */
    public MergeAvatar f27262o;

    /* renamed from: p */
    public TextView f27263p;

    /* renamed from: q */
    public TextView f27264q;

    /* renamed from: r */
    public ImageView f27265r;

    /* renamed from: s */
    public ImageView f27266s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewGroup$a */
    public class ViewOnClickListenerC8384a implements View.OnClickListener {
        public ViewOnClickListenerC8384a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewGroup.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewGroup$b */
    public class ViewOnClickListenerC8385b implements View.OnClickListener {
        public ViewOnClickListenerC8385b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewGroup attachmentViewGroup = AttachmentViewGroup.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewGroup.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewGroup.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewGroup(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    private void m31934j() {
        setOnClickListener(new ViewOnClickListenerC8385b());
        this.f27266s.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.attachment.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AttachmentViewGroup.m31933i(this.f27635a, view);
            }
        });
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27264q;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAtt_group() == null) {
            mo31894f();
            return;
        }
        AttGroupInfo att_group = this.f27118g.getAtt_group();
        List<String> groupLogo = att_group.getGroupLogo();
        if (groupLogo == null) {
            this.f27262o.setImageResource(C8279R.drawable.lib_attachment_icon_group_head_item);
        } else {
            this.f27262o.setImage(groupLogo);
            this.f27262o.setCoverResource(C8279R.drawable.lib_attachment_fg_gray_group_head);
            this.f27262o.setBackgroundColor(Color.parseColor("#dddee0"));
            this.f27262o.setVisibility(0);
        }
        int i11 = this.f27117f;
        if (i11 == 1 || i11 == 101) {
            this.f27262o.setCoverResource(C8279R.drawable.lib_attachment_fg_group_head);
            this.f27262o.setBackgroundResource(C8279R.drawable.lib_attachment_bg_group_head_circle);
        }
        if (C33960f.m137127c(att_group.getGroupName())) {
            this.f27264q.setVisibility(8);
        } else {
            this.f27264q.setText(att_group.getGroupName());
            this.f27264q.setVisibility(0);
        }
        if (TextUtils.isEmpty(att_group.getCreatorName())) {
            this.f27260m.setVisibility(8);
        } else {
            this.f27260m.setVisibility(0);
            this.f27260m.setText(att_group.getCreatorName());
        }
        this.f27263p.setText("小组");
        if (this.f27116e == 1) {
            this.f27265r.setVisibility(0);
            this.f27265r.setOnClickListener(new ViewOnClickListenerC8384a());
        } else {
            this.f27265r.setVisibility(8);
            this.f27265r.setOnClickListener(null);
        }
        m31895g(this.f27265r, this.f27261n);
        m31934j();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setCommonUseButtonVisible(boolean z11) {
        ImageView imageView = this.f27266s;
        if (imageView != null) {
            imageView.setVisibility(z11 ? 0 : 8);
        }
    }

    public AttachmentViewGroup(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_group, (ViewGroup) this, true);
        this.f27261n = (ViewGroup) findViewById(C8279R.id.group);
        this.f27262o = (MergeAvatar) findViewById(C8279R.id.iv_group_icon);
        this.f27263p = (TextView) findViewById(C8279R.id.tv_group);
        this.f27264q = (TextView) findViewById(C8279R.id.tv_name);
        this.f27265r = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27260m = (TextView) findViewById(C8279R.id.tvAuthor);
        this.f27266s = (ImageView) findViewById(C8279R.id.iv_add_common_use);
    }

    /* renamed from: i */
    public static /* synthetic */ void m31933i(AttachmentViewGroup attachmentViewGroup, View view) {
        attachmentViewGroup.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        AttachmentView.InterfaceC8344b interfaceC8344b = attachmentViewGroup.f27115d;
        if (interfaceC8344b != null) {
            interfaceC8344b.mo31897a(attachmentViewGroup.f27118g);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

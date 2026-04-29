package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.text.SimpleDateFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewWebGroupPublic extends AttachmentView {

    /* renamed from: m */
    public ImageView f27499m;

    /* renamed from: n */
    public TextView f27500n;

    /* renamed from: o */
    public TextView f27501o;

    /* renamed from: p */
    public TextView f27502p;

    /* renamed from: q */
    public TextView f27503q;

    /* renamed from: r */
    public TextView f27504r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewWebGroupPublic$a */
    public class ViewOnClickListenerC8441a implements View.OnClickListener {
        public ViewOnClickListenerC8441a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewWebGroupPublic attachmentViewWebGroupPublic = AttachmentViewWebGroupPublic.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewWebGroupPublic.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewWebGroupPublic.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewWebGroupPublic(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewWebGroupPublic(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    private void m32012j() {
        this.f27500n = (TextView) findViewById(C8279R.id.tv_title);
        this.f27501o = (TextView) findViewById(C8279R.id.tv_delete);
        this.f27502p = (TextView) findViewById(C8279R.id.tv_time);
        this.f27504r = (TextView) findViewById(C8279R.id.tv_content);
        this.f27503q = (TextView) findViewById(C8279R.id.tv_realtitle);
        this.f27499m = (ImageView) findViewById(C8279R.id.iv_remove);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27500n;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() throws NumberFormatException {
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
        if (!TextUtils.isEmpty(att_web.getRealTitle())) {
            this.f27503q.setText(att_web.getRealTitle());
            this.f27503q.setVisibility(0);
        }
        if (!TextUtils.isEmpty(att_web.getTitle())) {
            this.f27504r.setText(att_web.getTitle());
            this.f27504r.setVisibility(0);
        }
        try {
            Long lValueOf = Long.valueOf(att_web.getTime());
            lValueOf.longValue();
            this.f27502p.setText(new SimpleDateFormat("MM-dd HH:mm").format(lValueOf));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (att_web.isDelete()) {
            this.f27501o.setVisibility(0);
        } else {
            this.f27501o.setVisibility(8);
        }
        setOnClickListener(new ViewOnClickListenerC8441a());
    }

    /* renamed from: i */
    public final String m32013i(String str) {
        return str == null ? "" : str;
    }

    public AttachmentViewWebGroupPublic(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        View.inflate(getContext(), C8279R.layout.lib_attachment_view_web_group_public, this);
        m32012j();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

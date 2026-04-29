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
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.bean.AttOnlineFileBean;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewOnlineFile extends AttachmentView {

    /* renamed from: m */
    public ImageView f27385m;

    /* renamed from: n */
    public TextView f27386n;

    /* renamed from: o */
    public TextView f27387o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewOnlineFile$a */
    public class ViewOnClickListenerC8413a implements View.OnClickListener {
        public ViewOnClickListenerC8413a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewOnlineFile attachmentViewOnlineFile = AttachmentViewOnlineFile.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewOnlineFile.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewOnlineFile.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewOnlineFile(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewOnlineFile(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    private void m31980j() {
        this.f27385m = (ImageView) findViewById(C8279R.id.iv_icon);
        this.f27386n = (TextView) findViewById(C8279R.id.tv_title);
        this.f27387o = (TextView) findViewById(C8279R.id.tv_size);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27386n;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 101) {
            mo31894f();
            return;
        }
        AttOnlineFileBean attOnlineFileBean = this.f27118g.getAttOnlineFileBean();
        if (attOnlineFileBean == null) {
            mo31894f();
            return;
        }
        String name = attOnlineFileBean.getName();
        long size = attOnlineFileBean.getSize();
        int icon = attOnlineFileBean.getIcon();
        if (!TextUtils.isEmpty(name)) {
            this.f27386n.setText(name);
        }
        if (size > 0) {
            this.f27387o.setText(m31981i(size));
        }
        if (icon > 0) {
            this.f27385m.setImageResource(icon);
        }
        setOnClickListener(new ViewOnClickListenerC8413a());
    }

    /* renamed from: i */
    public String m31981i(long j11) {
        long j12 = j11 / 1024;
        if (j12 <= 0) {
            return "" + j11 + NBSSpanMetricUnit.Byte;
        }
        long j13 = j11 / 1048576;
        if (j13 > 0) {
            return "" + j13 + C3734b.f7400h + (((j11 % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j12 + C3734b.f7400h + (((j11 % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    public AttachmentViewOnlineFile(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        View.inflate(getContext(), C8279R.layout.lib_attachment_view_online_file, this);
        m31980j();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

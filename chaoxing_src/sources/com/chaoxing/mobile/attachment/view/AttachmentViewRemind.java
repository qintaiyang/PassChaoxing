package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttRemind;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewRemind extends AttachmentView {

    /* renamed from: m */
    public Context f27400m;

    /* renamed from: n */
    public LayoutInflater f27401n;

    /* renamed from: o */
    public ImageView f27402o;

    /* renamed from: p */
    public TextView f27403p;

    /* renamed from: q */
    public TextView f27404q;

    /* renamed from: r */
    public View f27405r;

    /* renamed from: s */
    public View f27406s;

    /* renamed from: t */
    public TextView f27407t;

    /* renamed from: u */
    public View f27408u;

    /* renamed from: v */
    public ImageView f27409v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewRemind$a */
    public class ViewOnClickListenerC8417a implements View.OnClickListener {
        public ViewOnClickListenerC8417a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewRemind.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewRemind$b */
    public class ViewOnClickListenerC8418b implements View.OnClickListener {
        public ViewOnClickListenerC8418b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewRemind attachmentViewRemind = AttachmentViewRemind.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewRemind.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewRemind.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewRemind(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewRemind(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    private void m31987j(Context context) {
        this.f27400m = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27401n = layoutInflaterFrom;
        this.f27408u = layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_remind, (ViewGroup) null);
        addView(this.f27408u, new LinearLayout.LayoutParams(-1, -2));
        m31988k(this.f27408u);
        this.f27406s.setMinimumHeight((int) C6514d.m23592a(this.f27400m, 70.0f));
    }

    /* renamed from: k */
    private void m31988k(View view) {
        this.f27406s = view.findViewById(C8279R.id.vMainContent);
        this.f27402o = (ImageView) view.findViewById(C8279R.id.ivImage);
        this.f27403p = (TextView) view.findViewById(C8279R.id.tvTitle);
        this.f27404q = (TextView) view.findViewById(C8279R.id.tvTime);
        this.f27405r = view.findViewById(C8279R.id.rlcontainer);
        this.f27407t = (TextView) view.findViewById(C8279R.id.tvShowTimeTag);
        this.f27409v = (ImageView) findViewById(C8279R.id.iv_remove);
    }

    /* renamed from: l */
    private void m31989l() {
        setOnClickListener(new ViewOnClickListenerC8418b());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27403p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 27 || this.f27118g.getAtt_remind() == null) {
            this.f27408u.setVisibility(8);
            this.f27408u.setOnLongClickListener(null);
            return;
        }
        AttRemind att_remind = this.f27118g.getAtt_remind();
        m31990i(att_remind);
        this.f27404q.setText(m31990i(att_remind));
        this.f27403p.setText(att_remind.getRemindContent());
        if (this.f27116e == 1) {
            this.f27409v.setVisibility(0);
            this.f27409v.setOnClickListener(new ViewOnClickListenerC8417a());
        } else {
            this.f27409v.setVisibility(8);
            this.f27409v.setOnClickListener(null);
        }
        m31989l();
    }

    public AttachmentViewRemind(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m31987j(context);
    }

    /* renamed from: i */
    public final String m31990i(AttRemind attRemind) {
        return new SimpleDateFormat("yyyy年MM月dd HH:mm").format(new Date(attRemind.getHappenTime()));
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

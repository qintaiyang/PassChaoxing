package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttLinker;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;
import ne.C37916l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentNewLinker extends AttachmentView {

    /* renamed from: m */
    public Context f27526m;

    /* renamed from: n */
    public View f27527n;

    /* renamed from: o */
    public LayoutInflater f27528o;

    /* renamed from: p */
    public RelativeLayout f27529p;

    /* renamed from: q */
    public ImageView f27530q;

    /* renamed from: r */
    public ImageView f27531r;

    /* renamed from: s */
    public TextView f27532s;

    /* renamed from: t */
    public ViewGroup f27533t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewLinker$a */
    public class ViewOnClickListenerC8447a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttLinker f27534a;

        public ViewOnClickListenerC8447a(AttLinker attLinker) {
            this.f27534a = attLinker;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37916l.m156016d().mo156047m(ViewAttachmentNewLinker.this.f27526m, this.f27534a.getUrl(), this.f27534a.getTitle() + "", 1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewLinker$b */
    public class ViewOnClickListenerC8448b implements View.OnClickListener {
        public ViewOnClickListenerC8448b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewAttachmentNewLinker.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public ViewAttachmentNewLinker(Context context) {
        super(context);
        m32019j(context);
    }

    /* renamed from: j */
    private void m32019j(Context context) {
        this.f27526m = context;
        this.f27528o = LayoutInflater.from(context);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_newlinker, (ViewGroup) this, true);
        m32020k(this);
    }

    /* renamed from: k */
    private void m32020k(View view) {
        this.f27529p = (RelativeLayout) view.findViewById(C8279R.id.rlcontainer);
        this.f27530q = (ImageView) view.findViewById(C8279R.id.iv_linker_image);
        this.f27532s = (TextView) view.findViewById(C8279R.id.tv_linkers_contexts);
        this.f27531r = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27533t = (ViewGroup) findViewById(C8279R.id.rlContentContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27532s;
    }

    public View getRlcontainer() {
        return this.f27529p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        AttLinker att_linker = this.f27118g.getAtt_linker();
        if (att_linker != null) {
            if (C33960f.m137129e(att_linker.getImgUrl())) {
                this.f27530q.setImageResource(C8279R.drawable.lib_attachment_icon_att_weburl2);
            } else {
                C33962h.m137153b(this.f27526m, att_linker.getImgUrl(), this.f27530q, C8279R.drawable.lib_attachment_icon_att_weburl2);
            }
            this.f27532s.setText(att_linker.getTitle() + "");
            setOnClickListener(new ViewOnClickListenerC8447a(att_linker));
            if (this.f27116e == 1) {
                this.f27531r.setVisibility(0);
                this.f27531r.setOnClickListener(new ViewOnClickListenerC8448b());
            } else {
                this.f27531r.setVisibility(8);
                this.f27531r.setOnClickListener(null);
            }
            m31895g(this.f27531r, this.f27533t);
        }
    }

    public ViewAttachmentNewLinker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m32019j(context);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

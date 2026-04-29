package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;
import ne.C37916l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewNote extends AttachmentView {

    /* renamed from: m */
    public Context f27346m;

    /* renamed from: n */
    public ImageView f27347n;

    /* renamed from: o */
    public TextView f27348o;

    /* renamed from: p */
    public TextView f27349p;

    /* renamed from: q */
    public TextView f27350q;

    /* renamed from: r */
    public ImageView f27351r;

    /* renamed from: s */
    public ViewGroup f27352s;

    /* renamed from: t */
    public TextView f27353t;

    /* renamed from: u */
    public View f27354u;

    /* renamed from: v */
    public boolean f27355v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewNote$a */
    public class ViewOnClickListenerC8405a implements View.OnClickListener {
        public ViewOnClickListenerC8405a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewNote.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewNote$b */
    public class ViewOnClickListenerC8406b implements View.OnClickListener {
        public ViewOnClickListenerC8406b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewNote attachmentViewNote = AttachmentViewNote.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewNote.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewNote.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewNote(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewNote(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27348o;
    }

    public View getRlcontainer() {
        return this.f27354u;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 2 || this.f27118g.getAtt_note() == null) {
            mo31894f();
            return;
        }
        C37916l.m156016d().mo156041g(this.f27118g);
        AttNote att_note = this.f27118g.getAtt_note();
        this.f27347n.setVisibility(8);
        if (C33960f.m137127c(att_note.getTitle())) {
            this.f27348o.setVisibility(8);
        } else {
            this.f27348o.setText(att_note.getTitle());
            this.f27348o.setVisibility(0);
        }
        if (C33960f.m137127c(att_note.getContentTxt())) {
            this.f27349p.setVisibility(8);
        } else {
            this.f27349p.setText(att_note.getContentTxt());
            this.f27349p.setVisibility(0);
        }
        if (att_note.getImages() != null && !att_note.getImages().isEmpty() && C33960f.m137127c(att_note.getTitle()) && C33960f.m137127c(att_note.getContentTxt())) {
            this.f27348o.setText(this.f27346m.getString(C8279R.string.lib_attachment_picture));
            this.f27348o.setVisibility(0);
        }
        this.f27350q.setText(att_note.getCreatorName());
        this.f27350q.setVisibility(0);
        if (this.f27347n.getVisibility() == 8 && this.f27348o.getVisibility() == 8 && this.f27349p.getVisibility() == 8) {
            this.f27348o.setText(this.f27346m.getString(C8279R.string.lib_attachment_tab_note));
            this.f27348o.setVisibility(0);
        }
        if (this.f27355v) {
            this.f27350q.setTextColor(Color.parseColor("#FF0099ff"));
        } else {
            this.f27350q.setTextColor(Color.parseColor("#FF999999"));
        }
        String strM31971i = m31971i(att_note);
        if (this.f27348o.getVisibility() == 0 && this.f27349p.getVisibility() == 0) {
            this.f27348o.setMaxLines(1);
            this.f27349p.setTextSize(12.0f);
            this.f27349p.setTextColor(Color.parseColor("#999999"));
            if (C33960f.m137127c(strM31971i)) {
                this.f27347n.setVisibility(8);
            } else {
                C33962h.m137153b(this.f27346m, strM31971i, this.f27347n, C8279R.drawable.lib_attachment_bg_img_default_att_header);
                this.f27347n.setVisibility(0);
            }
        } else {
            if (C33960f.m137127c(strM31971i)) {
                this.f27347n.setVisibility(8);
            } else {
                C33962h.m137153b(this.f27346m, strM31971i, this.f27347n, C8279R.drawable.lib_attachment_bg_img_default_att_header);
                this.f27347n.setVisibility(0);
            }
            if (this.f27348o.getVisibility() == 8 && this.f27349p.getVisibility() == 0) {
                this.f27349p.setTextSize(15.0f);
                this.f27349p.setTextColor(Color.parseColor("#333333"));
            } else {
                this.f27349p.setTextSize(12.0f);
                this.f27349p.setTextColor(Color.parseColor("#999999"));
            }
        }
        if (this.f27116e == 1) {
            this.f27351r.setVisibility(0);
            this.f27351r.setOnClickListener(new ViewOnClickListenerC8405a());
        } else {
            this.f27351r.setVisibility(8);
            this.f27351r.setOnClickListener(null);
        }
        m31895g(this.f27351r, this.f27352s);
        setOnClickListener(new ViewOnClickListenerC8406b());
    }

    /* renamed from: j */
    public void m31972j(boolean z11, boolean z12) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f27352s.getLayoutParams();
        if (!z11) {
            layoutParams.addRule(15);
            this.f27353t.setVisibility(8);
            return;
        }
        if (z12) {
            this.f27353t.setText("对方可编辑该笔记");
        } else {
            this.f27353t.setText("你可编辑该笔记");
        }
        layoutParams.removeRule(15);
        this.f27353t.setVisibility(0);
    }

    public AttachmentViewNote(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f27355v = true;
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_note, (ViewGroup) this, true);
        this.f27346m = context;
        this.f27347n = (ImageView) findViewById(C8279R.id.ivImage);
        this.f27348o = (TextView) findViewById(C8279R.id.tvTitle);
        this.f27349p = (TextView) findViewById(C8279R.id.tvContent);
        this.f27350q = (TextView) findViewById(C8279R.id.tvGroup);
        this.f27354u = findViewById(C8279R.id.rlcontainer);
        this.f27351r = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27352s = (ViewGroup) findViewById(C8279R.id.note);
        this.f27353t = (TextView) findViewById(C8279R.id.tv_edit_tip);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: f */
    public void mo31894f() {
        super.mo31894f();
        this.f27350q.setOnClickListener(null);
        this.f27350q.setOnLongClickListener(null);
    }

    /* renamed from: i */
    public final String m31971i(AttNote attNote) {
        if (attNote.getImages() != null && !attNote.getImages().isEmpty()) {
            String str = attNote.getImages().get(0);
            if (!C33960f.m137127c(str)) {
                return ImageUrlBuilder.m98169l(str).m98180k(120).m98171b();
            }
            return str;
        }
        return null;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}

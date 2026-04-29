package com.chaoxing.aivoiceui.p176ui.chat.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5279k;
import com.chaoxing.aicore.persistent.message.C5284o;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerIframeView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerImageGallerySubView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerPPTView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerWaitView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.AiMessageSourceView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.AiMessageView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.AiPraiseView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.MessageBottomBar;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiRelationQuestionView;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiSessionTipView;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.RelativeCornerSize;
import com.hjq.shape.layout.ShapeLinearLayout;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import p279m7.C6248h;
import p279m7.InterfaceC6246f;
import p299o7.InterfaceC6340a;
import p363u5.AbstractC7384m;
import p363u5.C7379h;
import p363u5.C7381j;
import p363u5.C7387p;
import p363u5.C7393v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerViewHolder extends AiBaseViewHolder {

    /* renamed from: c */
    public final View f16116c;

    /* renamed from: d */
    public final ImageView f16117d;

    /* renamed from: e */
    public final ShapeableImageView f16118e;

    /* renamed from: f */
    public final TextView f16119f;

    /* renamed from: g */
    public final AiSessionTipView f16120g;

    /* renamed from: h */
    public final AiSessionTipView f16121h;

    /* renamed from: i */
    public final ShapeLinearLayout f16122i;

    /* renamed from: j */
    public final AiMessageView f16123j;

    /* renamed from: k */
    public final AiMessageSourceView f16124k;

    /* renamed from: l */
    public final AiPraiseView f16125l;

    /* renamed from: m */
    public final MessageBottomBar f16126m;

    /* renamed from: n */
    public final AiRelationQuestionView f16127n;

    /* renamed from: o */
    public final AiAnswerPPTView f16128o;

    /* renamed from: p */
    public final AiAnswerImageGallerySubView f16129p;

    /* renamed from: q */
    public final TextView f16130q;

    /* renamed from: r */
    @DrawableRes
    public int f16131r;

    /* renamed from: s */
    public final int f16132s;

    /* renamed from: t */
    public final int f16133t;

    /* renamed from: u */
    public final int f16134u;

    /* renamed from: v */
    public AbstractC7384m f16135v;

    /* renamed from: w */
    public boolean f16136w;

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: o */
    public void mo17621o(AbstractC7384m abstractC7384m, @NonNull List<Object> list) {
        Object obj = list.get(0);
        if ((obj instanceof C6248h) && TextUtils.equals(((C6248h) obj).m20742a(), C6248h.f19201b)) {
            m17607H();
        }
    }

    /* renamed from: B */
    private void m17596B() {
        this.f16117d.setVisibility(8);
        this.f16119f.setVisibility(8);
        this.f16120g.setVisibility(8);
        this.f16121h.setVisibility(8);
        this.f16124k.setVisibility(8);
        this.f16125l.setVisibility(8);
        this.f16127n.setVisibility(8);
        this.f16128o.setVisibility(8);
        this.f16129p.setVisibility(8);
        this.f16130q.setVisibility(8);
        View view = this.itemView;
        view.setPadding(view.getPaddingLeft(), this.itemView.getPaddingTop(), this.itemView.getPaddingRight(), 0);
        ShapeLinearLayout shapeLinearLayout = this.f16122i;
        int i9 = this.f16133t;
        int i10 = this.f16134u;
        shapeLinearLayout.setPadding(i9, i10, i9, i10);
        this.f16122i.getShapeDrawableBuilder().m0(-1).R();
    }

    /* renamed from: A */
    public final void m17601A(AiRelationQuestion aiRelationQuestion) {
        InterfaceC6246f interfaceC6246f = this.f16140a;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17490I5(this.f16135v, aiRelationQuestion);
        }
    }

    /* renamed from: C */
    public final void m17602C() {
        this.f16118e.setShapeAppearanceModel(this.f16118e.getShapeAppearanceModel().toBuilder().setAllCornerSizes(new RelativeCornerSize(0.5f)).build());
    }

    /* renamed from: E */
    public void m17604E(AbstractC7384m abstractC7384m) {
        this.f16124k.setData(abstractC7384m);
    }

    /* renamed from: F */
    public final void m17605F(C7379h c7379h) {
        this.f16119f.setText(C5421R.string.cxai_new_message);
        this.f16119f.setVisibility(c7379h.m24631C0() ? 0 : 8);
        if (c7379h.m24632D0()) {
            int iM15540a = (int) ((this.f16132s / 5.0f) - C5133d.m15540a(this.itemView.getContext(), 20.0f));
            View view = this.itemView;
            view.setPadding(view.getPaddingLeft(), this.itemView.getPaddingTop(), this.itemView.getPaddingRight(), iM15540a);
        }
    }

    /* renamed from: G */
    public final void m17606G(ImageGalleryMessage imageGalleryMessage) {
        this.f16129p.mo17661c(imageGalleryMessage, null);
        this.f16122i.getShapeDrawableBuilder().m0(0).R();
        this.f16122i.setPadding(0, 0, 0, 0);
    }

    /* renamed from: H */
    public final void m17607H() {
        if (this.f16135v.mo24610H()) {
            this.f16117d.setImageResource(this.f16135v.m24665G() ? C5421R.drawable.cxai_ic_message_checked : C5421R.drawable.cxai_ic_message_uncheck);
        } else {
            this.f16117d.setImageResource(C5421R.drawable.cxai_ic_message_check_disable);
        }
        this.f16117d.setVisibility(this.f16141b ? 0 : 8);
    }

    /* renamed from: K */
    public final void m17610K(C7387p c7387p) throws NoSuchAlgorithmException {
        this.f16128o.mo17661c(c7387p, null);
        this.f16128o.setVisibility(0);
        if (c7387p.m24702k() == 3) {
            this.f16130q.setText("已停止回答");
            this.f16130q.setVisibility(0);
        }
    }

    /* renamed from: P */
    public final void m17615P(AbstractC7384m abstractC7384m) throws NoSuchAlgorithmException {
        if (abstractC7384m instanceof C7387p) {
            m17610K((C7387p) abstractC7384m);
            return;
        }
        if (abstractC7384m instanceof C7379h) {
            m17605F((C7379h) abstractC7384m);
            return;
        }
        if (abstractC7384m instanceof ImageGalleryMessage) {
            m17606G((ImageGalleryMessage) abstractC7384m);
            return;
        }
        if ((abstractC7384m instanceof C7381j) || (abstractC7384m instanceof C7393v)) {
            m17608I(abstractC7384m);
            return;
        }
        if (abstractC7384m instanceof AiErrorMessage) {
            m17603D((AiErrorMessage) abstractC7384m);
            return;
        }
        InterfaceC6340a visibleChild = this.f16123j.getVisibleChild();
        if ((visibleChild instanceof AiAnswerWaitView) || (visibleChild instanceof AiAnswerIframeView)) {
            this.f16122i.setPadding(0, 0, 0, 0);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: j */
    public void mo17616j(AbstractC7384m abstractC7384m) throws NoSuchAlgorithmException {
        this.f16135v = abstractC7384m;
        m17596B();
        m17607H();
        m17614O(abstractC7384m);
        m17613N(abstractC7384m);
        m17611L(abstractC7384m);
        m17609J(abstractC7384m);
        m17604E(abstractC7384m);
        this.f16123j.m17825b(abstractC7384m, this.f16140a);
        m17615P(abstractC7384m);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: k */
    public int mo17617k() {
        return this.itemView.getTop() + this.f16116c.getTop();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: l */
    public boolean mo17618l() {
        AbstractC7384m abstractC7384m = this.f16135v;
        return abstractC7384m != null && abstractC7384m.mo24610H();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: m */
    public boolean mo17619m() {
        AbstractC7384m abstractC7384m = this.f16135v;
        return abstractC7384m != null && abstractC7384m.m24665G();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: n */
    public void mo17620n() {
        if (this.f16123j.getVisibility() == 0) {
            this.f16123j.m17827f();
        }
        this.f16128o.mo17662f();
        this.f16129p.mo17662f();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: r */
    public void mo17622r(int i9, boolean z9) {
        this.f16131r = i9;
        if (z9 && !this.f16136w) {
            m17602C();
        }
        this.f16136w = z9;
        this.f16118e.setImageResource(i9);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: s */
    public void mo17623s(String str, boolean z9) {
        if (z9 && !this.f16136w) {
            m17602C();
        }
        this.f16136w = z9;
        ComponentCallbacks2C4877c.m14084E(this.itemView.getContext()).load(str).m15066x0(this.f16131r).m15067y(this.f16131r).m14277m1(this.f16118e);
    }

    /* renamed from: x */
    public final void m17624x(View view) {
        if (view == this.f16126m.getCopyView()) {
            this.f16123j.mo17670a();
        }
        InterfaceC6246f interfaceC6246f = this.f16140a;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17428r6(this.f16126m, view, this.f16135v);
        }
    }

    /* renamed from: y */
    public final boolean m17625y(View view) {
        if (!this.f16123j.m17826d()) {
            return false;
        }
        InterfaceC6246f interfaceC6246f = this.f16140a;
        if (interfaceC6246f == null) {
            return true;
        }
        interfaceC6246f.mo17420m(this.f16123j, getAdapterPosition());
        return true;
    }

    /* renamed from: z */
    public final void m17626z(int i9, boolean z9) {
        InterfaceC6246f interfaceC6246f = this.f16140a;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17431s5(this.f16135v, i9, z9);
        }
    }

    public AiAnswerViewHolder(@NonNull View view, int i9) {
        super(view);
        this.f16131r = C5421R.drawable.cxai_ic_chat_robot_avatar;
        this.f16136w = false;
        this.f16133t = (int) C5133d.m15540a(view.getContext(), 12.0f);
        this.f16134u = (int) C5133d.m15540a(view.getContext(), 10.0f);
        this.f16132s = i9;
        this.f16116c = view.findViewById(C5421R.id.csl_content);
        this.f16117d = (ImageView) view.findViewById(C5421R.id.iv_check);
        this.f16118e = view.findViewById(C5421R.id.iv_logo);
        this.f16119f = (TextView) view.findViewById(C5421R.id.tv_divider);
        this.f16120g = (AiSessionTipView) view.findViewById(C5421R.id.view_session_start);
        this.f16121h = (AiSessionTipView) view.findViewById(C5421R.id.view_session_end);
        this.f16122i = view.findViewById(C5421R.id.ll_content_container);
        AiMessageView aiMessageView = (AiMessageView) view.findViewById(C5421R.id.view_message);
        this.f16123j = aiMessageView;
        this.f16124k = (AiMessageSourceView) view.findViewById(C5421R.id.view_message_source);
        AiPraiseView aiPraiseView = (AiPraiseView) view.findViewById(C5421R.id.view_praise);
        this.f16125l = aiPraiseView;
        MessageBottomBar messageBottomBar = (MessageBottomBar) view.findViewById(C5421R.id.view_message_bottom_bar);
        this.f16126m = messageBottomBar;
        AiRelationQuestionView aiRelationQuestionView = (AiRelationQuestionView) view.findViewById(C5421R.id.view_relation_question);
        this.f16127n = aiRelationQuestionView;
        this.f16128o = (AiAnswerPPTView) view.findViewById(C5421R.id.view_ppt);
        this.f16129p = (AiAnswerImageGallerySubView) view.findViewById(C5421R.id.view_image_gallery_sub);
        this.f16130q = (TextView) view.findViewById(C5421R.id.tv_msg_state);
        aiMessageView.setViewHolder(this);
        aiPraiseView.setCallback(new AiPraiseView.InterfaceC5514a() { // from class: m7.a
            @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.AiPraiseView.InterfaceC5514a
            /* renamed from: a */
            public final void mo17830a(int i10, boolean z9) {
                this.f19196a.m17626z(i10, z9);
            }
        });
        aiRelationQuestionView.setCallback(new AiRelationQuestionView.InterfaceC5571a() { // from class: m7.b
            @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.AiRelationQuestionView.InterfaceC5571a
            /* renamed from: a */
            public final void mo18368a(AiRelationQuestion aiRelationQuestion) {
                this.f19197a.m17601A(aiRelationQuestion);
            }
        });
        messageBottomBar.setCallback(new MessageBottomBar.InterfaceC5515a() { // from class: m7.c
            @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.MessageBottomBar.InterfaceC5515a
            /* renamed from: a */
            public final void mo17837a(View view2) {
                this.f19198a.m17624x(view2);
            }
        });
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: m7.d
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return this.f19199a.m17625y(view2);
            }
        });
    }

    /* renamed from: D */
    public final void m17603D(AiErrorMessage aiErrorMessage) {
        if (TextUtils.isEmpty(aiErrorMessage.m16175w0())) {
            this.f16122i.getShapeDrawableBuilder().m0(0).R();
            int iM15540a = (int) C5133d.m15540a(this.f16122i.getContext(), 4.0f);
            ShapeLinearLayout shapeLinearLayout = this.f16122i;
            shapeLinearLayout.setPadding(iM15540a, shapeLinearLayout.getPaddingTop(), 0, this.f16122i.getPaddingBottom());
        }
    }

    /* renamed from: I */
    public final void m17608I(AbstractC7384m abstractC7384m) {
        if (abstractC7384m.m24702k() == 3) {
            this.f16130q.setText("已停止回答");
            this.f16130q.setVisibility(0);
        }
    }

    /* renamed from: J */
    public void m17609J(AbstractC7384m abstractC7384m) {
        if (C5284o.m16193a(abstractC7384m)) {
            this.f16126m.setMessage(abstractC7384m);
        } else {
            this.f16126m.setVisibility(8);
        }
    }

    /* renamed from: L */
    public void m17611L(AbstractC7384m abstractC7384m) {
        MessageExtra messageExtraM24698i;
        boolean z9;
        if (abstractC7384m.m24710o() == AiPlatform.learning && (messageExtraM24698i = abstractC7384m.m24698i()) != null && messageExtraM24698i.getPraiseCount() >= 0) {
            AiPraiseView aiPraiseView = this.f16125l;
            boolean z10 = true;
            if (messageExtraM24698i.getPraiseCount() > 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            aiPraiseView.setPraise(z9);
            AiPraiseView aiPraiseView2 = this.f16125l;
            if (messageExtraM24698i.getDislikeCount() <= 0 || messageExtraM24698i.getPraiseCount() > 0) {
                z10 = false;
            }
            aiPraiseView2.setDislike(z10);
            this.f16125l.setVisibility(0);
        }
    }

    /* renamed from: M */
    public void m17612M(AbstractC7384m abstractC7384m) {
        if (abstractC7384m.m24667J() && abstractC7384m.m24702k() != 3) {
            if (abstractC7384m.m24664F()) {
                this.f16127n.m18367e();
                return;
            } else {
                this.f16127n.setData(C5279k.m16116e(abstractC7384m));
                return;
            }
        }
        this.f16127n.m18365c();
    }

    /* renamed from: N */
    public final void m17613N(AbstractC7384m abstractC7384m) {
        MessageExtra messageExtraM24698i = abstractC7384m.m24698i();
        if (messageExtraM24698i != null && messageExtraM24698i.getSessionEndStatus() == 2) {
            this.f16121h.setTipContent(messageExtraM24698i.getSessionName() + " 已结束");
            this.f16121h.setVisibility(0);
            return;
        }
        this.f16121h.setVisibility(8);
    }

    /* renamed from: O */
    public final void m17614O(AbstractC7384m abstractC7384m) {
        MessageExtra messageExtraM24698i = abstractC7384m.m24698i();
        if (messageExtraM24698i != null && messageExtraM24698i.getSessionStatus() == 1) {
            this.f16120g.setTipContent(messageExtraM24698i.getSessionName());
            this.f16120g.setVisibility(0);
        } else {
            this.f16120g.setVisibility(8);
        }
    }
}

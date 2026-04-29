package com.chaoxing.aivoiceui.p209ui.chat.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5805k;
import com.chaoxing.aicore.persistent.message.C5810o;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerIframeView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerImageGallerySubView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerPPTView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerWaitView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.AiMessageSourceView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.AiMessageView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.AiPraiseView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.MessageBottomBar;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiRelationQuestionView;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiSessionTipView;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.RelativeCornerSize;
import com.hjq.shape.layout.ShapeLinearLayout;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import p762m7.C37687h;
import p762m7.InterfaceC37685f;
import p804o7.InterfaceC38109a;
import p978u5.AbstractC40454m;
import p978u5.C40449h;
import p978u5.C40451j;
import p978u5.C40457p;
import p978u5.C40463v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerViewHolder extends AiBaseViewHolder {

    /* renamed from: c */
    public final View f17843c;

    /* renamed from: d */
    public final ImageView f17844d;

    /* renamed from: e */
    public final ShapeableImageView f17845e;

    /* renamed from: f */
    public final TextView f17846f;

    /* renamed from: g */
    public final AiSessionTipView f17847g;

    /* renamed from: h */
    public final AiSessionTipView f17848h;

    /* renamed from: i */
    public final ShapeLinearLayout f17849i;

    /* renamed from: j */
    public final AiMessageView f17850j;

    /* renamed from: k */
    public final AiMessageSourceView f17851k;

    /* renamed from: l */
    public final AiPraiseView f17852l;

    /* renamed from: m */
    public final MessageBottomBar f17853m;

    /* renamed from: n */
    public final AiRelationQuestionView f17854n;

    /* renamed from: o */
    public final AiAnswerPPTView f17855o;

    /* renamed from: p */
    public final AiAnswerImageGallerySubView f17856p;

    /* renamed from: q */
    public final TextView f17857q;

    /* renamed from: r */
    @DrawableRes
    public int f17858r;

    /* renamed from: s */
    public final int f17859s;

    /* renamed from: t */
    public final int f17860t;

    /* renamed from: u */
    public final int f17861u;

    /* renamed from: v */
    public AbstractC40454m f17862v;

    /* renamed from: w */
    public boolean f17863w;

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: o */
    public void mo20880o(AbstractC40454m abstractC40454m, @NonNull List<Object> list) {
        Object obj = list.get(0);
        if ((obj instanceof C37687h) && TextUtils.equals(((C37687h) obj).m154788a(), C37687h.f138776b)) {
            m20866H();
        }
    }

    /* renamed from: B */
    private void m20855B() {
        this.f17844d.setVisibility(8);
        this.f17846f.setVisibility(8);
        this.f17847g.setVisibility(8);
        this.f17848h.setVisibility(8);
        this.f17851k.setVisibility(8);
        this.f17852l.setVisibility(8);
        this.f17854n.setVisibility(8);
        this.f17855o.setVisibility(8);
        this.f17856p.setVisibility(8);
        this.f17857q.setVisibility(8);
        View view = this.itemView;
        view.setPadding(view.getPaddingLeft(), this.itemView.getPaddingTop(), this.itemView.getPaddingRight(), 0);
        ShapeLinearLayout shapeLinearLayout = this.f17849i;
        int i11 = this.f17860t;
        int i12 = this.f17861u;
        shapeLinearLayout.setPadding(i11, i12, i11, i12);
        this.f17849i.getShapeDrawableBuilder().m170142m0(-1).m170108R();
    }

    /* renamed from: A */
    public final void m20860A(AiRelationQuestion aiRelationQuestion) {
        InterfaceC37685f interfaceC37685f = this.f17867a;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20749I5(this.f17862v, aiRelationQuestion);
        }
    }

    /* renamed from: C */
    public final void m20861C() {
        this.f17845e.setShapeAppearanceModel(this.f17845e.getShapeAppearanceModel().toBuilder().setAllCornerSizes(new RelativeCornerSize(0.5f)).build());
    }

    /* renamed from: E */
    public void m20863E(AbstractC40454m abstractC40454m) {
        this.f17851k.setData(abstractC40454m);
    }

    /* renamed from: F */
    public final void m20864F(C40449h c40449h) {
        this.f17846f.setText(C5947R.string.cxai_new_message);
        this.f17846f.setVisibility(c40449h.m164409C0() ? 0 : 8);
        if (c40449h.m164410D0()) {
            int iM18810a = (int) ((this.f17859s / 5.0f) - C5659d.m18810a(this.itemView.getContext(), 20.0f));
            View view = this.itemView;
            view.setPadding(view.getPaddingLeft(), this.itemView.getPaddingTop(), this.itemView.getPaddingRight(), iM18810a);
        }
    }

    /* renamed from: G */
    public final void m20865G(ImageGalleryMessage imageGalleryMessage) {
        this.f17856p.mo20920c(imageGalleryMessage, null);
        this.f17849i.getShapeDrawableBuilder().m170142m0(0).m170108R();
        this.f17849i.setPadding(0, 0, 0, 0);
    }

    /* renamed from: H */
    public final void m20866H() {
        if (this.f17862v.mo164388H()) {
            this.f17844d.setImageResource(this.f17862v.m164443G() ? C5947R.drawable.cxai_ic_message_checked : C5947R.drawable.cxai_ic_message_uncheck);
        } else {
            this.f17844d.setImageResource(C5947R.drawable.cxai_ic_message_check_disable);
        }
        this.f17844d.setVisibility(this.f17868b ? 0 : 8);
    }

    /* renamed from: K */
    public final void m20869K(C40457p c40457p) throws NoSuchAlgorithmException {
        this.f17855o.mo20920c(c40457p, null);
        this.f17855o.setVisibility(0);
        if (c40457p.m164480k() == 3) {
            this.f17857q.setText("已停止回答");
            this.f17857q.setVisibility(0);
        }
    }

    /* renamed from: P */
    public final void m20874P(AbstractC40454m abstractC40454m) throws NoSuchAlgorithmException {
        if (abstractC40454m instanceof C40457p) {
            m20869K((C40457p) abstractC40454m);
            return;
        }
        if (abstractC40454m instanceof C40449h) {
            m20864F((C40449h) abstractC40454m);
            return;
        }
        if (abstractC40454m instanceof ImageGalleryMessage) {
            m20865G((ImageGalleryMessage) abstractC40454m);
            return;
        }
        if ((abstractC40454m instanceof C40451j) || (abstractC40454m instanceof C40463v)) {
            m20867I(abstractC40454m);
            return;
        }
        if (abstractC40454m instanceof AiErrorMessage) {
            m20862D((AiErrorMessage) abstractC40454m);
            return;
        }
        InterfaceC38109a visibleChild = this.f17850j.getVisibleChild();
        if ((visibleChild instanceof AiAnswerWaitView) || (visibleChild instanceof AiAnswerIframeView)) {
            this.f17849i.setPadding(0, 0, 0, 0);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: j */
    public void mo20875j(AbstractC40454m abstractC40454m) throws NoSuchAlgorithmException {
        this.f17862v = abstractC40454m;
        m20855B();
        m20866H();
        m20873O(abstractC40454m);
        m20872N(abstractC40454m);
        m20870L(abstractC40454m);
        m20868J(abstractC40454m);
        m20863E(abstractC40454m);
        this.f17850j.m21076b(abstractC40454m, this.f17867a);
        m20874P(abstractC40454m);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: k */
    public int mo20876k() {
        return this.itemView.getTop() + this.f17843c.getTop();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: l */
    public boolean mo20877l() {
        AbstractC40454m abstractC40454m = this.f17862v;
        return abstractC40454m != null && abstractC40454m.mo164388H();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: m */
    public boolean mo20878m() {
        AbstractC40454m abstractC40454m = this.f17862v;
        return abstractC40454m != null && abstractC40454m.m164443G();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: n */
    public void mo20879n() {
        if (this.f17850j.getVisibility() == 0) {
            this.f17850j.m21078f();
        }
        this.f17855o.mo20921f();
        this.f17856p.mo20921f();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: r */
    public void mo20881r(int i11, boolean z11) {
        this.f17858r = i11;
        if (z11 && !this.f17863w) {
            m20861C();
        }
        this.f17863w = z11;
        this.f17845e.setImageResource(i11);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: s */
    public void mo20882s(String str, boolean z11) {
        if (z11 && !this.f17863w) {
            m20861C();
        }
        this.f17863w = z11;
        ComponentCallbacks2C5403c.m17354E(this.itemView.getContext()).load(str).mo18336x0(this.f17858r).mo18337y(this.f17858r).m17547m1(this.f17845e);
    }

    /* renamed from: x */
    public final void m20883x(View view) {
        if (view == this.f17853m.getCopyView()) {
            this.f17850j.mo20929a();
        }
        InterfaceC37685f interfaceC37685f = this.f17867a;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20687r6(this.f17853m, view, this.f17862v);
        }
    }

    /* renamed from: y */
    public final boolean m20884y(View view) {
        if (!this.f17850j.m21077d()) {
            return false;
        }
        InterfaceC37685f interfaceC37685f = this.f17867a;
        if (interfaceC37685f == null) {
            return true;
        }
        interfaceC37685f.mo20679m(this.f17850j, getAdapterPosition());
        return true;
    }

    /* renamed from: z */
    public final void m20885z(int i11, boolean z11) {
        InterfaceC37685f interfaceC37685f = this.f17867a;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20690s5(this.f17862v, i11, z11);
        }
    }

    public AiAnswerViewHolder(@NonNull View view, int i11) {
        super(view);
        this.f17858r = C5947R.drawable.cxai_ic_chat_robot_avatar;
        this.f17863w = false;
        this.f17860t = (int) C5659d.m18810a(view.getContext(), 12.0f);
        this.f17861u = (int) C5659d.m18810a(view.getContext(), 10.0f);
        this.f17859s = i11;
        this.f17843c = view.findViewById(C5947R.id.csl_content);
        this.f17844d = (ImageView) view.findViewById(C5947R.id.iv_check);
        this.f17845e = (ShapeableImageView) view.findViewById(C5947R.id.iv_logo);
        this.f17846f = (TextView) view.findViewById(C5947R.id.tv_divider);
        this.f17847g = (AiSessionTipView) view.findViewById(C5947R.id.view_session_start);
        this.f17848h = (AiSessionTipView) view.findViewById(C5947R.id.view_session_end);
        this.f17849i = (ShapeLinearLayout) view.findViewById(C5947R.id.ll_content_container);
        AiMessageView aiMessageView = (AiMessageView) view.findViewById(C5947R.id.view_message);
        this.f17850j = aiMessageView;
        this.f17851k = (AiMessageSourceView) view.findViewById(C5947R.id.view_message_source);
        AiPraiseView aiPraiseView = (AiPraiseView) view.findViewById(C5947R.id.view_praise);
        this.f17852l = aiPraiseView;
        MessageBottomBar messageBottomBar = (MessageBottomBar) view.findViewById(C5947R.id.view_message_bottom_bar);
        this.f17853m = messageBottomBar;
        AiRelationQuestionView aiRelationQuestionView = (AiRelationQuestionView) view.findViewById(C5947R.id.view_relation_question);
        this.f17854n = aiRelationQuestionView;
        this.f17855o = (AiAnswerPPTView) view.findViewById(C5947R.id.view_ppt);
        this.f17856p = (AiAnswerImageGallerySubView) view.findViewById(C5947R.id.view_image_gallery_sub);
        this.f17857q = (TextView) view.findViewById(C5947R.id.tv_msg_state);
        aiMessageView.setViewHolder(this);
        aiPraiseView.setCallback(new AiPraiseView.InterfaceC6040a() { // from class: m7.a
            @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.AiPraiseView.InterfaceC6040a
            /* renamed from: a */
            public final void mo21081a(int i12, boolean z11) {
                this.f138771a.m20885z(i12, z11);
            }
        });
        aiRelationQuestionView.setCallback(new AiRelationQuestionView.InterfaceC6097a() { // from class: m7.b
            @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.AiRelationQuestionView.InterfaceC6097a
            /* renamed from: a */
            public final void mo21617a(AiRelationQuestion aiRelationQuestion) {
                this.f138772a.m20860A(aiRelationQuestion);
            }
        });
        messageBottomBar.setCallback(new MessageBottomBar.InterfaceC6041a() { // from class: m7.c
            @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.MessageBottomBar.InterfaceC6041a
            /* renamed from: a */
            public final void mo21088a(View view2) {
                this.f138773a.m20883x(view2);
            }
        });
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: m7.d
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return this.f138774a.m20884y(view2);
            }
        });
    }

    /* renamed from: D */
    public final void m20862D(AiErrorMessage aiErrorMessage) {
        if (TextUtils.isEmpty(aiErrorMessage.m19435w0())) {
            this.f17849i.getShapeDrawableBuilder().m170142m0(0).m170108R();
            int iM18810a = (int) C5659d.m18810a(this.f17849i.getContext(), 4.0f);
            ShapeLinearLayout shapeLinearLayout = this.f17849i;
            shapeLinearLayout.setPadding(iM18810a, shapeLinearLayout.getPaddingTop(), 0, this.f17849i.getPaddingBottom());
        }
    }

    /* renamed from: I */
    public final void m20867I(AbstractC40454m abstractC40454m) {
        if (abstractC40454m.m164480k() == 3) {
            this.f17857q.setText("已停止回答");
            this.f17857q.setVisibility(0);
        }
    }

    /* renamed from: J */
    public void m20868J(AbstractC40454m abstractC40454m) {
        if (C5810o.m19453a(abstractC40454m)) {
            this.f17853m.setMessage(abstractC40454m);
        } else {
            this.f17853m.setVisibility(8);
        }
    }

    /* renamed from: L */
    public void m20870L(AbstractC40454m abstractC40454m) {
        MessageExtra messageExtraM164476i;
        boolean z11;
        if (abstractC40454m.m164488o() == AiPlatform.learning && (messageExtraM164476i = abstractC40454m.m164476i()) != null && messageExtraM164476i.getPraiseCount() >= 0) {
            AiPraiseView aiPraiseView = this.f17852l;
            boolean z12 = true;
            if (messageExtraM164476i.getPraiseCount() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            aiPraiseView.setPraise(z11);
            AiPraiseView aiPraiseView2 = this.f17852l;
            if (messageExtraM164476i.getDislikeCount() <= 0 || messageExtraM164476i.getPraiseCount() > 0) {
                z12 = false;
            }
            aiPraiseView2.setDislike(z12);
            this.f17852l.setVisibility(0);
        }
    }

    /* renamed from: M */
    public void m20871M(AbstractC40454m abstractC40454m) {
        if (abstractC40454m.m164445J() && abstractC40454m.m164480k() != 3) {
            if (abstractC40454m.m164442F()) {
                this.f17854n.m21616e();
                return;
            } else {
                this.f17854n.setData(C5805k.m19376e(abstractC40454m));
                return;
            }
        }
        this.f17854n.m21614c();
    }

    /* renamed from: N */
    public final void m20872N(AbstractC40454m abstractC40454m) {
        MessageExtra messageExtraM164476i = abstractC40454m.m164476i();
        if (messageExtraM164476i != null && messageExtraM164476i.getSessionEndStatus() == 2) {
            this.f17848h.setTipContent(messageExtraM164476i.getSessionName() + " 已结束");
            this.f17848h.setVisibility(0);
            return;
        }
        this.f17848h.setVisibility(8);
    }

    /* renamed from: O */
    public final void m20873O(AbstractC40454m abstractC40454m) {
        MessageExtra messageExtraM164476i = abstractC40454m.m164476i();
        if (messageExtraM164476i != null && messageExtraM164476i.getSessionStatus() == 1) {
            this.f17847g.setTipContent(messageExtraM164476i.getSessionName());
            this.f17847g.setVisibility(0);
        } else {
            this.f17847g.setVisibility(8);
        }
    }
}

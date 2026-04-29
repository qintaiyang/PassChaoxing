package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5810o;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.stream.C5829c;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.markdown.view.AiMarkdownView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.AiAnswerViewHolder;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.AiMessageView;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6086o;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q;
import com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiThoughtChainView;
import com.chaoxing.aivoiceui.p209ui.chat.widget.HeightChangeConstraintLayout;
import io.noties.markwon.image.C34308l;
import je.C35139a;
import p599g7.C33272k;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40454m;
import p978u5.C40463v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerCozeView extends RelativeLayout implements InterfaceC6036p, InterfaceC6038r, C5829c.a, HeightChangeConstraintLayout.InterfaceC6104a {

    /* renamed from: a */
    public AiThoughtChainView f17886a;

    /* renamed from: b */
    public AiMarkdownView f17887b;

    /* renamed from: c */
    public final C34308l f17888c;

    /* renamed from: d */
    public final C35139a f17889d;

    /* renamed from: e */
    public final C6086o f17890e;

    /* renamed from: f */
    public C40463v f17891f;

    /* renamed from: g */
    public boolean f17892g;

    /* renamed from: h */
    public InterfaceC37685f f17893h;

    public AiAnswerCozeView(Context context) {
        this(context, null);
    }

    /* renamed from: q */
    private void m20928q() {
        this.f17892g = false;
        this.f17886a.setVisibility(8);
        this.f17887b.setVisibility(8);
    }

    private void setLLMStream(C40463v c40463v) {
        this.f17892g = true;
        this.f17886a.setExpandState(c40463v.m164532A0().isThoughtExpand());
        this.f17886a.setVisibility(c40463v.m164538x0() ? 0 : 8);
        this.f17887b.setVisibility(0);
        c40463v.m164495s().m19490l(c40463v);
        c40463v.m164495s().m19481c(this);
        if (c40463v.m164539y0() && c40463v.m164495s().m19485g()) {
            AiAnswerViewHolder aiAnswerViewHolderM20925l = m20925l(getParent());
            if (aiAnswerViewHolderM20925l != null) {
                aiAnswerViewHolderM20925l.m20871M(c40463v);
            }
            InterfaceC37685f interfaceC37685f = this.f17893h;
            if (interfaceC37685f != null) {
                interfaceC37685f.mo20684p6(this.f17891f);
            }
        }
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        this.f17891f = (C40463v) abstractC40454m;
        this.f17893h = interfaceC37685f;
        m20928q();
        setContentProps(this.f17891f);
        if (m20927n(abstractC40454m)) {
            setLLMContent(this.f17891f);
        } else {
            setLLMStream(this.f17891f);
        }
    }

    public AiAnswerCozeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: l */
    public static AiAnswerViewHolder m20925l(ViewParent viewParent) {
        if (!(viewParent instanceof AiMessageView)) {
            return null;
        }
        RecyclerView.ViewHolder viewHolder = ((AiMessageView) viewParent).getViewHolder();
        if (viewHolder instanceof AiAnswerViewHolder) {
            return (AiAnswerViewHolder) viewHolder;
        }
        return null;
    }

    private void setContentProps(C40463v c40463v) {
        this.f17889d.mo137818a();
        this.f17889d.mo137820c(C33272k.f127734c, c40463v.m164478j());
        MessageExtra messageExtra = c40463v.m164476i() == null ? new MessageExtra() : c40463v.m164476i();
        if (messageExtra.getImageInfos() != null) {
            this.f17889d.mo137820c(C33272k.f127733b, messageExtra.getImageInfos());
        }
        this.f17890e.m21545g(C5810o.m19457e(c40463v));
        this.f17890e.m21547i(C5810o.m19458f(c40463v));
        this.f17890e.m21546h(c40463v.m164488o() == AiPlatform.coze);
        this.f17890e.m21544f(messageExtra.getPraiseCount() > 0 ? 1 : 0);
        this.f17889d.mo137820c(C33272k.f127735d, this.f17890e);
        this.f17888c.m137753h(c40463v.m164478j());
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.InterfaceC6038r
    /* renamed from: a */
    public void mo20929a() {
        C6037q.m21064a(getContext(), this.f17887b.m20533d());
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: b */
    public void mo19498b(String str) {
        C40463v c40463v = this.f17891f;
        if (c40463v == null) {
            return;
        }
        if (!c40463v.m164538x0()) {
            this.f17887b.m20537h(str, this.f17889d);
            return;
        }
        String reasoning_content = this.f17891f.m164532A0().getReasoning_content();
        if (str.length() <= reasoning_content.length()) {
            this.f17886a.m21627d(str, false, this.f17889d);
            return;
        }
        this.f17887b.m20537h(str.substring(reasoning_content.length()), this.f17889d);
        if (this.f17891f.m164540z0()) {
            return;
        }
        this.f17891f.m164535D0(true);
        this.f17886a.m21627d(reasoning_content, true, this.f17889d);
        this.f17886a.post(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.c
            @Override // java.lang.Runnable
            public final void run() {
                AiAnswerCozeView aiAnswerCozeView = this.f17989a;
                aiAnswerCozeView.f17886a.setProcessEnd(aiAnswerCozeView.f17891f.m164532A0().getThoughtTime());
            }
        });
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: d */
    public void mo19499d() {
        this.f17888c.m137754i();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: e */
    public void mo19500e(String str) {
        C40463v c40463v = this.f17891f;
        if (c40463v == null) {
            return;
        }
        if (!c40463v.m164538x0()) {
            this.f17887b.m20535f(str, this.f17889d);
            return;
        }
        String reasoning_content = this.f17891f.m164532A0().getReasoning_content();
        boolean z11 = str.length() > reasoning_content.length();
        this.f17891f.m164535D0(z11);
        if (z11) {
            this.f17886a.setProcessEnd(this.f17891f.m164532A0().getThoughtTime());
            this.f17886a.m21625b(reasoning_content, this.f17889d);
            this.f17886a.setVisibility(0);
            this.f17887b.m20535f(str.substring(reasoning_content.length()), this.f17889d);
            return;
        }
        this.f17886a.m21626c();
        this.f17886a.m21625b(str, this.f17889d);
        this.f17886a.setVisibility(0);
        this.f17887b.m20535f("", this.f17889d);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
        C40463v c40463v = this.f17891f;
        if (c40463v != null && c40463v.m164495s() != null) {
            this.f17891f.m164495s().m19496r();
        }
        this.f17888c.m137748a();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.HeightChangeConstraintLayout.InterfaceC6104a
    /* renamed from: g */
    public void mo20930g(int i11) {
        InterfaceC37685f interfaceC37685f = this.f17893h;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20651R2(i11);
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: h */
    public void mo19501h() {
        if (this.f17891f == null) {
            return;
        }
        AiAnswerViewHolder aiAnswerViewHolderM20925l = m20925l(getParent());
        if (aiAnswerViewHolderM20925l != null) {
            aiAnswerViewHolderM20925l.m20863E(this.f17891f);
            aiAnswerViewHolderM20925l.m20871M(this.f17891f);
            aiAnswerViewHolderM20925l.m20868J(this.f17891f);
        }
        InterfaceC37685f interfaceC37685f = this.f17893h;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20684p6(this.f17891f);
        }
    }

    /* renamed from: o */
    public final void m20931o() {
        C40463v c40463v = this.f17891f;
        if (c40463v == null) {
            return;
        }
        boolean z11 = !c40463v.m164532A0().isThoughtExpand();
        this.f17891f.m164532A0().setThoughtExpand(z11);
        this.f17886a.setExpandState(z11);
        if (MessageCenter.m19312D().m19503b(this.f17891f.m164478j())) {
            return;
        }
        MessageCenter.m19324q().m19329E(this.f17891f, new MessageSetting(false));
    }

    /* renamed from: p */
    public final void m20932p(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
        InterfaceC37685f interfaceC37685f = this.f17893h;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20646N6(viewOnClickListenerC6075d, view, this.f17891f);
        }
    }

    public AiAnswerCozeView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17888c = new C34308l();
        this.f17889d = new C35139a();
        this.f17890e = new C6086o(1);
        m20926m();
    }

    /* renamed from: m */
    private void m20926m() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_coze_text, this);
        this.f17886a = (AiThoughtChainView) viewInflate.findViewById(C5947R.id.view_thought_chain);
        this.f17887b = (AiMarkdownView) viewInflate.findViewById(C5947R.id.view_markdown);
        this.f17886a.setDrawableScheduler(this.f17888c);
        this.f17886a.setCallback(new AiThoughtChainView.InterfaceC6099a() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.a
            @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.AiThoughtChainView.InterfaceC6099a
            /* renamed from: a */
            public final void mo21027a() {
                this.f17987a.m20931o();
            }
        });
        this.f17886a.setSelectorCallback(new C6088q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.b
            @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q.c
            /* renamed from: a */
            public final void mo21028a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
                this.f17988a.m20932p(viewOnClickListenerC6075d, view);
            }
        });
        this.f17887b.setDrawableScheduler(this.f17888c);
        this.f17887b.setSelectorCallback(new C6088q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.b
            @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q.c
            /* renamed from: a */
            public final void mo21028a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
                this.f17988a.m20932p(viewOnClickListenerC6075d, view);
            }
        });
    }

    /* renamed from: n */
    public static boolean m20927n(AbstractC40454m abstractC40454m) {
        C5829c c5829cM164495s = abstractC40454m.m164495s();
        if (c5829cM164495s != null && !c5829cM164495s.m19484f() && !abstractC40454m.m164497t().isStreamFinish()) {
            return false;
        }
        return true;
    }

    private void setLLMContent(C40463v c40463v) {
        if (c40463v.m164495s() != null) {
            c40463v.m164495s().m19496r();
        }
        if (!TextUtils.isEmpty(c40463v.m164532A0().getReasoning_content())) {
            this.f17886a.setExpandState(c40463v.m164532A0().isThoughtExpand());
            this.f17886a.setProcessEnd(c40463v.m164532A0().getThoughtTime());
            this.f17886a.m21625b(c40463v.m164532A0().getReasoning_content(), this.f17889d);
            this.f17886a.setVisibility(0);
        }
        this.f17887b.m20535f(c40463v.m164532A0().getContent(), this.f17889d);
        this.f17887b.setVisibility(0);
        AiAnswerViewHolder aiAnswerViewHolderM20925l = m20925l(getParent());
        if (aiAnswerViewHolderM20925l != null) {
            aiAnswerViewHolderM20925l.m20863E(c40463v);
            aiAnswerViewHolderM20925l.m20871M(c40463v);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        InterfaceC37685f interfaceC37685f = this.f17893h;
        if (interfaceC37685f != null && this.f17892g && i12 > 0) {
            interfaceC37685f.mo20651R2(i12 - i14);
        }
    }
}

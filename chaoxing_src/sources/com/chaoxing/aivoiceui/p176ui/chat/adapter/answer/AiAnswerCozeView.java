package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5284o;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.stream.C5303c;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.markdown.view.AiMarkdownView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.AiAnswerViewHolder;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.AiMessageView;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5560o;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q;
import com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiThoughtChainView;
import com.chaoxing.aivoiceui.p176ui.chat.widget.HeightChangeConstraintLayout;
import io.noties.markwon.image.l;
import je.a;
import p219g7.C5922k;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7384m;
import p363u5.C7393v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerCozeView extends RelativeLayout implements InterfaceC5510p, InterfaceC5512r, C5303c.a, HeightChangeConstraintLayout.InterfaceC5578a {

    /* renamed from: a */
    public AiThoughtChainView f16159a;

    /* renamed from: b */
    public AiMarkdownView f16160b;

    /* renamed from: c */
    public final l f16161c;

    /* renamed from: d */
    public final a f16162d;

    /* renamed from: e */
    public final C5560o f16163e;

    /* renamed from: f */
    public C7393v f16164f;

    /* renamed from: g */
    public boolean f16165g;

    /* renamed from: h */
    public InterfaceC6246f f16166h;

    public AiAnswerCozeView(Context context) {
        this(context, null);
    }

    /* renamed from: q */
    private void m17669q() {
        this.f16165g = false;
        this.f16159a.setVisibility(8);
        this.f16160b.setVisibility(8);
    }

    private void setLLMStream(C7393v c7393v) {
        this.f16165g = true;
        this.f16159a.setExpandState(c7393v.m24754A0().isThoughtExpand());
        this.f16159a.setVisibility(c7393v.m24760x0() ? 0 : 8);
        this.f16160b.setVisibility(0);
        c7393v.m24717s().m16230l(c7393v);
        c7393v.m24717s().m16221c(this);
        if (c7393v.m24761y0() && c7393v.m24717s().m16225g()) {
            AiAnswerViewHolder aiAnswerViewHolderM17666l = m17666l(getParent());
            if (aiAnswerViewHolderM17666l != null) {
                aiAnswerViewHolderM17666l.m17612M(c7393v);
            }
            InterfaceC6246f interfaceC6246f = this.f16166h;
            if (interfaceC6246f != null) {
                interfaceC6246f.mo17425p6(this.f16164f);
            }
        }
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        this.f16164f = (C7393v) abstractC7384m;
        this.f16166h = interfaceC6246f;
        m17669q();
        setContentProps(this.f16164f);
        if (m17668n(abstractC7384m)) {
            setLLMContent(this.f16164f);
        } else {
            setLLMStream(this.f16164f);
        }
    }

    public AiAnswerCozeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: l */
    public static AiAnswerViewHolder m17666l(ViewParent viewParent) {
        if (!(viewParent instanceof AiMessageView)) {
            return null;
        }
        RecyclerView.ViewHolder viewHolder = ((AiMessageView) viewParent).getViewHolder();
        if (viewHolder instanceof AiAnswerViewHolder) {
            return (AiAnswerViewHolder) viewHolder;
        }
        return null;
    }

    private void setContentProps(C7393v c7393v) {
        this.f16162d.a();
        this.f16162d.c(C5922k.f18557c, c7393v.m24700j());
        MessageExtra messageExtra = c7393v.m24698i() == null ? new MessageExtra() : c7393v.m24698i();
        if (messageExtra.getImageInfos() != null) {
            this.f16162d.c(C5922k.f18556b, messageExtra.getImageInfos());
        }
        this.f16163e.m18296g(C5284o.m16197e(c7393v));
        this.f16163e.m18298i(C5284o.m16198f(c7393v));
        this.f16163e.m18297h(c7393v.m24710o() == AiPlatform.coze);
        this.f16163e.m18295f(messageExtra.getPraiseCount() > 0 ? 1 : 0);
        this.f16162d.c(C5922k.f18558d, this.f16163e);
        this.f16161c.h(c7393v.m24700j());
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.InterfaceC5512r
    /* renamed from: a */
    public void mo17670a() {
        C5511q.m17813a(getContext(), this.f16160b.m17274d());
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: b */
    public void mo16238b(String str) {
        C7393v c7393v = this.f16164f;
        if (c7393v == null) {
            return;
        }
        if (!c7393v.m24760x0()) {
            this.f16160b.m17278h(str, this.f16162d);
            return;
        }
        String reasoning_content = this.f16164f.m24754A0().getReasoning_content();
        if (str.length() <= reasoning_content.length()) {
            this.f16159a.m18378d(str, false, this.f16162d);
            return;
        }
        this.f16160b.m17278h(str.substring(reasoning_content.length()), this.f16162d);
        if (this.f16164f.m24762z0()) {
            return;
        }
        this.f16164f.m24757D0(true);
        this.f16159a.m18378d(reasoning_content, true, this.f16162d);
        this.f16159a.post(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.c
            @Override // java.lang.Runnable
            public final void run() {
                AiAnswerCozeView aiAnswerCozeView = this.f16262a;
                aiAnswerCozeView.f16159a.setProcessEnd(aiAnswerCozeView.f16164f.m24754A0().getThoughtTime());
            }
        });
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: d */
    public void mo16239d() {
        this.f16161c.i();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: e */
    public void mo16240e(String str) {
        C7393v c7393v = this.f16164f;
        if (c7393v == null) {
            return;
        }
        if (!c7393v.m24760x0()) {
            this.f16160b.m17276f(str, this.f16162d);
            return;
        }
        String reasoning_content = this.f16164f.m24754A0().getReasoning_content();
        boolean z9 = str.length() > reasoning_content.length();
        this.f16164f.m24757D0(z9);
        if (z9) {
            this.f16159a.setProcessEnd(this.f16164f.m24754A0().getThoughtTime());
            this.f16159a.m18376b(reasoning_content, this.f16162d);
            this.f16159a.setVisibility(0);
            this.f16160b.m17276f(str.substring(reasoning_content.length()), this.f16162d);
            return;
        }
        this.f16159a.m18377c();
        this.f16159a.m18376b(str, this.f16162d);
        this.f16159a.setVisibility(0);
        this.f16160b.m17276f("", this.f16162d);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
        C7393v c7393v = this.f16164f;
        if (c7393v != null && c7393v.m24717s() != null) {
            this.f16164f.m24717s().m16236r();
        }
        this.f16161c.a();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.HeightChangeConstraintLayout.InterfaceC5578a
    /* renamed from: g */
    public void mo17671g(int i9) {
        InterfaceC6246f interfaceC6246f = this.f16166h;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17392R2(i9);
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: h */
    public void mo16241h() {
        if (this.f16164f == null) {
            return;
        }
        AiAnswerViewHolder aiAnswerViewHolderM17666l = m17666l(getParent());
        if (aiAnswerViewHolderM17666l != null) {
            aiAnswerViewHolderM17666l.m17604E(this.f16164f);
            aiAnswerViewHolderM17666l.m17612M(this.f16164f);
            aiAnswerViewHolderM17666l.m17609J(this.f16164f);
        }
        InterfaceC6246f interfaceC6246f = this.f16166h;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17425p6(this.f16164f);
        }
    }

    /* renamed from: o */
    public final void m17672o() {
        C7393v c7393v = this.f16164f;
        if (c7393v == null) {
            return;
        }
        boolean z9 = !c7393v.m24754A0().isThoughtExpand();
        this.f16164f.m24754A0().setThoughtExpand(z9);
        this.f16159a.setExpandState(z9);
        if (MessageCenter.m16052D().m16243b(this.f16164f.m24700j())) {
            return;
        }
        MessageCenter.m16064q().m16069E(this.f16164f, new MessageSetting(false));
    }

    /* renamed from: p */
    public final void m17673p(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
        InterfaceC6246f interfaceC6246f = this.f16166h;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17387N6(viewOnClickListenerC5549d, view, this.f16164f);
        }
    }

    public AiAnswerCozeView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16161c = new l();
        this.f16162d = new a();
        this.f16163e = new C5560o(1);
        m17667m();
    }

    /* renamed from: m */
    private void m17667m() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_coze_text, this);
        this.f16159a = (AiThoughtChainView) viewInflate.findViewById(C5421R.id.view_thought_chain);
        this.f16160b = (AiMarkdownView) viewInflate.findViewById(C5421R.id.view_markdown);
        this.f16159a.setDrawableScheduler(this.f16161c);
        this.f16159a.setCallback(new AiThoughtChainView.InterfaceC5573a() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.a
            @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.AiThoughtChainView.InterfaceC5573a
            /* renamed from: a */
            public final void mo17775a() {
                this.f16260a.m17672o();
            }
        });
        this.f16159a.setSelectorCallback(new C5562q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.b
            @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q.c
            /* renamed from: a */
            public final void mo17776a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
                this.f16261a.m17673p(viewOnClickListenerC5549d, view);
            }
        });
        this.f16160b.setDrawableScheduler(this.f16161c);
        this.f16160b.setSelectorCallback(new C5562q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.b
            @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q.c
            /* renamed from: a */
            public final void mo17776a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
                this.f16261a.m17673p(viewOnClickListenerC5549d, view);
            }
        });
    }

    /* renamed from: n */
    public static boolean m17668n(AbstractC7384m abstractC7384m) {
        C5303c c5303cM24717s = abstractC7384m.m24717s();
        if (c5303cM24717s != null && !c5303cM24717s.m16224f() && !abstractC7384m.m24719t().isStreamFinish()) {
            return false;
        }
        return true;
    }

    private void setLLMContent(C7393v c7393v) {
        if (c7393v.m24717s() != null) {
            c7393v.m24717s().m16236r();
        }
        if (!TextUtils.isEmpty(c7393v.m24754A0().getReasoning_content())) {
            this.f16159a.setExpandState(c7393v.m24754A0().isThoughtExpand());
            this.f16159a.setProcessEnd(c7393v.m24754A0().getThoughtTime());
            this.f16159a.m18376b(c7393v.m24754A0().getReasoning_content(), this.f16162d);
            this.f16159a.setVisibility(0);
        }
        this.f16160b.m17276f(c7393v.m24754A0().getContent(), this.f16162d);
        this.f16160b.setVisibility(0);
        AiAnswerViewHolder aiAnswerViewHolderM17666l = m17666l(getParent());
        if (aiAnswerViewHolderM17666l != null) {
            aiAnswerViewHolderM17666l.m17604E(c7393v);
            aiAnswerViewHolderM17666l.m17612M(c7393v);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        InterfaceC6246f interfaceC6246f = this.f16166h;
        if (interfaceC6246f != null && this.f16165g && i10 > 0) {
            interfaceC6246f.mo17392R2(i10 - i12);
        }
    }
}

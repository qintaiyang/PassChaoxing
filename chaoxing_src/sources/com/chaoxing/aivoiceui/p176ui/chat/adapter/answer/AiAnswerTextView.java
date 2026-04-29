package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.persistent.message.C5284o;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.stream.C5303c;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.markdown.view.AiMarkdownView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.AiAnswerViewHolder;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.AiMessageView;
import com.chaoxing.aivoiceui.p176ui.chat.refsource.RefSourceView;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5560o;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q;
import com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiSearchTextLoading;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiThoughtChainView;
import io.noties.markwon.image.l;
import java.util.List;
import je.a;
import p219g7.C5922k;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7384m;
import p363u5.C7378g;
import p363u5.C7381j;
import p363u5.C7391t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerTextView extends RelativeLayout implements InterfaceC5510p, InterfaceC5512r, C5303c.a {

    /* renamed from: a */
    public AiSearchTextLoading f16245a;

    /* renamed from: b */
    public TextView f16246b;

    /* renamed from: c */
    public AiThoughtChainView f16247c;

    /* renamed from: d */
    public AiMarkdownView f16248d;

    /* renamed from: e */
    public RefSourceView f16249e;

    /* renamed from: f */
    public final l f16250f;

    /* renamed from: g */
    public final a f16251g;

    /* renamed from: h */
    public final C5560o f16252h;

    /* renamed from: i */
    public C7391t f16253i;

    /* renamed from: j */
    public boolean f16254j;

    /* renamed from: k */
    public InterfaceC6246f f16255k;

    /* renamed from: l */
    public final RefSourceView.InterfaceC5545a f16256l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerTextView$a */
    public class C5492a implements RefSourceView.InterfaceC5545a {
        public C5492a() {
        }

        @Override // com.chaoxing.aivoiceui.p176ui.chat.refsource.RefSourceView.InterfaceC5545a
        /* renamed from: a */
        public void mo17772a() {
            if (AiAnswerTextView.this.f16253i == null) {
                return;
            }
            boolean z9 = !AiAnswerTextView.this.f16253i.m24753w0().isRefExpand();
            AiAnswerTextView.this.f16253i.m24753w0().setRefExpand(z9);
            AiAnswerTextView.this.f16249e.setExpandState(z9);
            if (MessageCenter.m16052D().m16243b(AiAnswerTextView.this.f16253i.m24700j())) {
                return;
            }
            AiAnswerTextView.this.f16253i.m24705l0(MessageStreamState.close);
            MessageCenter.m16064q().m16069E(AiAnswerTextView.this.f16253i, new MessageSetting(false));
        }

        @Override // com.chaoxing.aivoiceui.p176ui.chat.refsource.RefSourceView.InterfaceC5545a
        /* renamed from: b */
        public void mo17773b(AiSearchTextResult aiSearchTextResult, int i9) {
            if (AiAnswerTextView.this.f16255k != null) {
                AiAnswerTextView.this.f16255k.mo17417k3(AiAnswerTextView.this.f16253i, aiSearchTextResult, i9);
            }
        }
    }

    public AiAnswerTextView(Context context) {
        this(context, null);
    }

    private void setLLMStream(C7381j c7381j) {
        this.f16254j = true;
        this.f16247c.setExpandState(c7381j.m24753w0().isChainExpand());
        this.f16247c.setVisibility(c7381j.m24653y0() ? 0 : 8);
        this.f16248d.setVisibility(0);
        c7381j.m24717s().m16230l(this.f16253i);
        c7381j.m24717s().m16221c(this);
    }

    /* renamed from: t */
    private void m17771t() {
        this.f16254j = false;
        this.f16245a.setVisibility(8);
        this.f16246b.setVisibility(8);
        this.f16247c.setVisibility(8);
        this.f16248d.setVisibility(8);
        this.f16249e.setVisibility(8);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        this.f16253i = (C7391t) abstractC7384m;
        this.f16255k = interfaceC6246f;
        m17771t();
        setContentProps(this.f16253i);
        setSearchLoading(abstractC7384m);
        setRefSourceView(this.f16253i);
        if (abstractC7384m instanceof C7381j) {
            setLLM((C7381j) abstractC7384m);
        } else {
            setContent(this.f16253i);
        }
    }

    public AiAnswerTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: o */
    public static AiAnswerViewHolder m17766o(ViewParent viewParent) {
        if (!(viewParent instanceof AiMessageView)) {
            return null;
        }
        RecyclerView.ViewHolder viewHolder = ((AiMessageView) viewParent).getViewHolder();
        if (viewHolder instanceof AiAnswerViewHolder) {
            return (AiAnswerViewHolder) viewHolder;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m17769r() {
        C7391t c7391t = this.f16253i;
        if (c7391t == null) {
            return;
        }
        boolean z9 = !c7391t.m24753w0().isChainExpand();
        this.f16253i.m24753w0().setChainExpand(z9);
        this.f16247c.setExpandState(z9);
        if (MessageCenter.m16052D().m16243b(this.f16253i.m24700j())) {
            return;
        }
        MessageCenter.m16064q().m16069E(this.f16253i, new MessageSetting(false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m17770s(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
        InterfaceC6246f interfaceC6246f = this.f16255k;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17387N6(viewOnClickListenerC5549d, view, this.f16253i);
        }
    }

    private void setContent(C7391t c7391t) {
        if (c7391t instanceof C7378g) {
            this.f16246b.setText(((C7378g) c7391t).m24626x0());
        } else {
            this.f16246b.setText(c7391t.m24753w0().getAnswer());
        }
        this.f16246b.setVisibility(0);
    }

    private void setContentProps(C7391t c7391t) {
        this.f16251g.a();
        this.f16251g.c(C5922k.f18557c, c7391t.m24700j());
        this.f16251g.c(C5922k.f18555a, c7391t.m24753w0().getRealtimeSources());
        MessageExtra messageExtraM24698i = c7391t.m24698i();
        if (messageExtraM24698i != null && messageExtraM24698i.getImageInfos() != null) {
            this.f16251g.c(C5922k.f18556b, messageExtraM24698i.getImageInfos());
        }
        this.f16252h.m18296g(C5284o.m16197e(c7391t));
        this.f16252h.m18298i(C5284o.m16198f(c7391t));
        this.f16251g.c(C5922k.f18558d, this.f16252h);
        this.f16250f.h(c7391t.m24700j());
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.InterfaceC5512r
    /* renamed from: a */
    public void mo17670a() {
        C5511q.m17813a(getContext(), this.f16248d.getVisibility() == 0 ? this.f16248d.m17274d() : this.f16246b.getVisibility() == 0 ? this.f16246b.getText().toString() : "");
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: b */
    public void mo16238b(String str) {
        C7391t c7391t = this.f16253i;
        if (c7391t instanceof C7381j) {
            final C7381j c7381j = (C7381j) c7391t;
            if (!c7381j.m24653y0()) {
                this.f16248d.m17278h(str, this.f16251g);
                return;
            }
            String thoughtChain = c7381j.m24753w0().getThoughtChain();
            if (str.length() <= thoughtChain.length()) {
                this.f16247c.m18378d(str, false, this.f16251g);
                return;
            }
            this.f16248d.m17278h(str.substring(thoughtChain.length()), this.f16251g);
            if (c7381j.m24654z0()) {
                return;
            }
            c7381j.m24649C0(true);
            this.f16247c.m18378d(thoughtChain, true, this.f16251g);
            this.f16247c.post(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16329a.f16247c.setProcessEnd(c7381j.m24753w0().getThoughtChainTime());
                }
            });
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: d */
    public void mo16239d() {
        this.f16250f.i();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: e */
    public void mo16240e(String str) {
        C7391t c7391t = this.f16253i;
        if (c7391t instanceof C7381j) {
            C7381j c7381j = (C7381j) c7391t;
            if (!c7381j.m24653y0()) {
                this.f16248d.m17276f(m17765n(str, c7381j.m24684b()), this.f16251g);
                return;
            }
            String thoughtChain = c7381j.m24753w0().getThoughtChain();
            boolean z9 = str.length() > thoughtChain.length();
            c7381j.m24649C0(z9);
            if (z9) {
                this.f16247c.setProcessEnd(c7381j.m24753w0().getThoughtChainTime());
                this.f16247c.m18376b(thoughtChain, this.f16251g);
                this.f16247c.setVisibility(0);
                this.f16248d.m17276f(str.substring(thoughtChain.length()), this.f16251g);
                return;
            }
            this.f16247c.m18377c();
            this.f16247c.m18376b(str, this.f16251g);
            this.f16247c.setVisibility(0);
            this.f16248d.m17276f("", this.f16251g);
        }
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
        C7391t c7391t = this.f16253i;
        if (c7391t != null && c7391t.m24717s() != null) {
            this.f16253i.m24717s().m16236r();
        }
        this.f16250f.a();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: h */
    public void mo16241h() {
        if (this.f16253i == null) {
            return;
        }
        AiAnswerViewHolder aiAnswerViewHolderM17766o = m17766o(getParent());
        if (aiAnswerViewHolderM17766o != null) {
            aiAnswerViewHolderM17766o.m17604E(this.f16253i);
            aiAnswerViewHolderM17766o.m17612M(this.f16253i);
            aiAnswerViewHolderM17766o.m17609J(this.f16253i);
        }
        InterfaceC6246f interfaceC6246f = this.f16255k;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17425p6(this.f16253i);
        }
    }

    public AiAnswerTextView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16250f = new l();
        this.f16251g = new a();
        this.f16252h = new C5560o(1);
        this.f16256l = new C5492a();
        m17767p();
    }

    /* renamed from: n */
    public static String m17765n(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return str2 + str;
        }
        return str;
    }

    /* renamed from: p */
    private void m17767p() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_text, this);
        this.f16245a = (AiSearchTextLoading) viewInflate.findViewById(C5421R.id.view_search_loading);
        this.f16246b = (TextView) viewInflate.findViewById(C5421R.id.tv_content);
        this.f16247c = (AiThoughtChainView) viewInflate.findViewById(C5421R.id.view_thought_chain);
        this.f16248d = (AiMarkdownView) viewInflate.findViewById(C5421R.id.view_markdown);
        this.f16249e = (RefSourceView) viewInflate.findViewById(C5421R.id.view_search_result);
        this.f16247c.setDrawableScheduler(this.f16250f);
        this.f16247c.setCallback(new AiThoughtChainView.InterfaceC5573a() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.m
            @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.AiThoughtChainView.InterfaceC5573a
            /* renamed from: a */
            public final void mo17775a() {
                this.f16327a.m17769r();
            }
        });
        this.f16247c.setSelectorCallback(new C5562q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.n
            @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q.c
            /* renamed from: a */
            public final void mo17776a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
                this.f16328a.m17770s(viewOnClickListenerC5549d, view);
            }
        });
        this.f16248d.setDrawableScheduler(this.f16250f);
        this.f16248d.setSelectorCallback(new C5562q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.n
            @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q.c
            /* renamed from: a */
            public final void mo17776a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
                this.f16328a.m17770s(viewOnClickListenerC5549d, view);
            }
        });
        this.f16249e.setCallback(this.f16256l);
        C5562q.m18308m(this.f16246b, this.f16252h, new C5562q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.n
            @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q.c
            /* renamed from: a */
            public final void mo17776a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
                this.f16328a.m17770s(viewOnClickListenerC5549d, view);
            }
        });
    }

    /* renamed from: q */
    public static boolean m17768q(AbstractC7384m abstractC7384m) {
        C5303c c5303cM24717s = abstractC7384m.m24717s();
        if (c5303cM24717s != null && !c5303cM24717s.m16224f() && !abstractC7384m.m24719t().isStreamFinish()) {
            return false;
        }
        return true;
    }

    private void setLLM(C7381j c7381j) {
        if (m17768q(c7381j)) {
            setLLMContent(c7381j);
        } else {
            setLLMStream(c7381j);
        }
    }

    private void setLLMContent(C7381j c7381j) {
        if (c7381j.m24717s() != null) {
            c7381j.m24717s().m16236r();
        }
        if (!TextUtils.isEmpty(c7381j.m24753w0().getThoughtChain())) {
            this.f16247c.setExpandState(c7381j.m24753w0().isChainExpand());
            this.f16247c.setProcessEnd(c7381j.m24753w0().getThoughtChainTime());
            this.f16247c.m18376b(c7381j.m24753w0().getThoughtChain(), this.f16251g);
            this.f16247c.setVisibility(0);
        }
        this.f16248d.m17276f(m17765n(c7381j.m24753w0().getAnswer(), c7381j.m24684b()), this.f16251g);
        this.f16248d.setVisibility(0);
        AiAnswerViewHolder aiAnswerViewHolderM17766o = m17766o(getParent());
        if (aiAnswerViewHolderM17766o != null) {
            aiAnswerViewHolderM17766o.m17604E(c7381j);
            aiAnswerViewHolderM17766o.m17612M(c7381j);
        }
    }

    private void setRefSourceView(C7391t c7391t) {
        if (c7391t.m24717s() == null || c7391t.m24717s().m16224f()) {
            List<AiSearchTextResult> realtimeSources = c7391t.m24753w0().getRealtimeSources();
            if (realtimeSources != null && !realtimeSources.isEmpty()) {
                this.f16249e.m18167c("", realtimeSources, c7391t.m24753w0().isRefExpand());
                this.f16249e.setVisibility(0);
                return;
            }
            List<AiSearchTextResult> refSources = c7391t.m24753w0().getRefSources();
            if (refSources != null && !refSources.isEmpty()) {
                this.f16249e.m18167c(getContext().getString(C5421R.string.cxai_from_knowledge), refSources, c7391t.m24753w0().isRefExpand());
                this.f16249e.setVisibility(0);
            }
        }
    }

    private void setSearchLoading(AbstractC7384m abstractC7384m) {
        MessageExtra messageExtraM24698i = abstractC7384m.m24698i();
        if (messageExtraM24698i != null && messageExtraM24698i.getMsgTag() == MessageExtra.Tag.real_time_search) {
            this.f16245a.setStep(2);
            this.f16245a.setVisibility(0);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        InterfaceC6246f interfaceC6246f = this.f16255k;
        if (interfaceC6246f != null && this.f16254j && i10 > 0) {
            interfaceC6246f.mo17392R2(i10 - i12);
        }
    }
}

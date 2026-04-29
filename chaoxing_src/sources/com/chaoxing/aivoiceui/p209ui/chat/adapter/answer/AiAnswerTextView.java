package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.persistent.message.C5810o;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.stream.C5829c;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.markdown.view.AiMarkdownView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.AiAnswerViewHolder;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.AiMessageView;
import com.chaoxing.aivoiceui.p209ui.chat.refsource.RefSourceView;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6086o;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q;
import com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiSearchTextLoading;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiThoughtChainView;
import io.noties.markwon.image.C34308l;
import java.util.List;
import je.C35139a;
import p599g7.C33272k;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40454m;
import p978u5.C40448g;
import p978u5.C40451j;
import p978u5.C40461t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerTextView extends RelativeLayout implements InterfaceC6036p, InterfaceC6038r, C5829c.a {

    /* renamed from: a */
    public AiSearchTextLoading f17972a;

    /* renamed from: b */
    public TextView f17973b;

    /* renamed from: c */
    public AiThoughtChainView f17974c;

    /* renamed from: d */
    public AiMarkdownView f17975d;

    /* renamed from: e */
    public RefSourceView f17976e;

    /* renamed from: f */
    public final C34308l f17977f;

    /* renamed from: g */
    public final C35139a f17978g;

    /* renamed from: h */
    public final C6086o f17979h;

    /* renamed from: i */
    public C40461t f17980i;

    /* renamed from: j */
    public boolean f17981j;

    /* renamed from: k */
    public InterfaceC37685f f17982k;

    /* renamed from: l */
    public final RefSourceView.InterfaceC6071a f17983l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerTextView$a */
    public class C6018a implements RefSourceView.InterfaceC6071a {
        public C6018a() {
        }

        @Override // com.chaoxing.aivoiceui.p209ui.chat.refsource.RefSourceView.InterfaceC6071a
        /* renamed from: a */
        public void mo21024a() {
            if (AiAnswerTextView.this.f17980i == null) {
                return;
            }
            boolean z11 = !AiAnswerTextView.this.f17980i.m164531w0().isRefExpand();
            AiAnswerTextView.this.f17980i.m164531w0().setRefExpand(z11);
            AiAnswerTextView.this.f17976e.setExpandState(z11);
            if (MessageCenter.m19312D().m19503b(AiAnswerTextView.this.f17980i.m164478j())) {
                return;
            }
            AiAnswerTextView.this.f17980i.m164483l0(MessageStreamState.close);
            MessageCenter.m19324q().m19329E(AiAnswerTextView.this.f17980i, new MessageSetting(false));
        }

        @Override // com.chaoxing.aivoiceui.p209ui.chat.refsource.RefSourceView.InterfaceC6071a
        /* renamed from: b */
        public void mo21025b(AiSearchTextResult aiSearchTextResult, int i11) {
            if (AiAnswerTextView.this.f17982k != null) {
                AiAnswerTextView.this.f17982k.mo20676k3(AiAnswerTextView.this.f17980i, aiSearchTextResult, i11);
            }
        }
    }

    public AiAnswerTextView(Context context) {
        this(context, null);
    }

    private void setLLMStream(C40451j c40451j) {
        this.f17981j = true;
        this.f17974c.setExpandState(c40451j.m164531w0().isChainExpand());
        this.f17974c.setVisibility(c40451j.m164431y0() ? 0 : 8);
        this.f17975d.setVisibility(0);
        c40451j.m164495s().m19490l(this.f17980i);
        c40451j.m164495s().m19481c(this);
    }

    /* renamed from: t */
    private void m21023t() {
        this.f17981j = false;
        this.f17972a.setVisibility(8);
        this.f17973b.setVisibility(8);
        this.f17974c.setVisibility(8);
        this.f17975d.setVisibility(8);
        this.f17976e.setVisibility(8);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        this.f17980i = (C40461t) abstractC40454m;
        this.f17982k = interfaceC37685f;
        m21023t();
        setContentProps(this.f17980i);
        setSearchLoading(abstractC40454m);
        setRefSourceView(this.f17980i);
        if (abstractC40454m instanceof C40451j) {
            setLLM((C40451j) abstractC40454m);
        } else {
            setContent(this.f17980i);
        }
    }

    public AiAnswerTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: o */
    public static AiAnswerViewHolder m21018o(ViewParent viewParent) {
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
    public void m21021r() {
        C40461t c40461t = this.f17980i;
        if (c40461t == null) {
            return;
        }
        boolean z11 = !c40461t.m164531w0().isChainExpand();
        this.f17980i.m164531w0().setChainExpand(z11);
        this.f17974c.setExpandState(z11);
        if (MessageCenter.m19312D().m19503b(this.f17980i.m164478j())) {
            return;
        }
        MessageCenter.m19324q().m19329E(this.f17980i, new MessageSetting(false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m21022s(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
        InterfaceC37685f interfaceC37685f = this.f17982k;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20646N6(viewOnClickListenerC6075d, view, this.f17980i);
        }
    }

    private void setContent(C40461t c40461t) {
        if (c40461t instanceof C40448g) {
            this.f17973b.setText(((C40448g) c40461t).m164404x0());
        } else {
            this.f17973b.setText(c40461t.m164531w0().getAnswer());
        }
        this.f17973b.setVisibility(0);
    }

    private void setContentProps(C40461t c40461t) {
        this.f17978g.mo137818a();
        this.f17978g.mo137820c(C33272k.f127734c, c40461t.m164478j());
        this.f17978g.mo137820c(C33272k.f127732a, c40461t.m164531w0().getRealtimeSources());
        MessageExtra messageExtraM164476i = c40461t.m164476i();
        if (messageExtraM164476i != null && messageExtraM164476i.getImageInfos() != null) {
            this.f17978g.mo137820c(C33272k.f127733b, messageExtraM164476i.getImageInfos());
        }
        this.f17979h.m21545g(C5810o.m19457e(c40461t));
        this.f17979h.m21547i(C5810o.m19458f(c40461t));
        this.f17978g.mo137820c(C33272k.f127735d, this.f17979h);
        this.f17977f.m137753h(c40461t.m164478j());
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.InterfaceC6038r
    /* renamed from: a */
    public void mo20929a() {
        C6037q.m21064a(getContext(), this.f17975d.getVisibility() == 0 ? this.f17975d.m20533d() : this.f17973b.getVisibility() == 0 ? this.f17973b.getText().toString() : "");
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: b */
    public void mo19498b(String str) {
        C40461t c40461t = this.f17980i;
        if (c40461t instanceof C40451j) {
            final C40451j c40451j = (C40451j) c40461t;
            if (!c40451j.m164431y0()) {
                this.f17975d.m20537h(str, this.f17978g);
                return;
            }
            String thoughtChain = c40451j.m164531w0().getThoughtChain();
            if (str.length() <= thoughtChain.length()) {
                this.f17974c.m21627d(str, false, this.f17978g);
                return;
            }
            this.f17975d.m20537h(str.substring(thoughtChain.length()), this.f17978g);
            if (c40451j.m164432z0()) {
                return;
            }
            c40451j.m164427C0(true);
            this.f17974c.m21627d(thoughtChain, true, this.f17978g);
            this.f17974c.post(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18056a.f17974c.setProcessEnd(c40451j.m164531w0().getThoughtChainTime());
                }
            });
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: d */
    public void mo19499d() {
        this.f17977f.m137754i();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: e */
    public void mo19500e(String str) {
        C40461t c40461t = this.f17980i;
        if (c40461t instanceof C40451j) {
            C40451j c40451j = (C40451j) c40461t;
            if (!c40451j.m164431y0()) {
                this.f17975d.m20535f(m21017n(str, c40451j.m164462b()), this.f17978g);
                return;
            }
            String thoughtChain = c40451j.m164531w0().getThoughtChain();
            boolean z11 = str.length() > thoughtChain.length();
            c40451j.m164427C0(z11);
            if (z11) {
                this.f17974c.setProcessEnd(c40451j.m164531w0().getThoughtChainTime());
                this.f17974c.m21625b(thoughtChain, this.f17978g);
                this.f17974c.setVisibility(0);
                this.f17975d.m20535f(str.substring(thoughtChain.length()), this.f17978g);
                return;
            }
            this.f17974c.m21626c();
            this.f17974c.m21625b(str, this.f17978g);
            this.f17974c.setVisibility(0);
            this.f17975d.m20535f("", this.f17978g);
        }
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
        C40461t c40461t = this.f17980i;
        if (c40461t != null && c40461t.m164495s() != null) {
            this.f17980i.m164495s().m19496r();
        }
        this.f17977f.m137748a();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: h */
    public void mo19501h() {
        if (this.f17980i == null) {
            return;
        }
        AiAnswerViewHolder aiAnswerViewHolderM21018o = m21018o(getParent());
        if (aiAnswerViewHolderM21018o != null) {
            aiAnswerViewHolderM21018o.m20863E(this.f17980i);
            aiAnswerViewHolderM21018o.m20871M(this.f17980i);
            aiAnswerViewHolderM21018o.m20868J(this.f17980i);
        }
        InterfaceC37685f interfaceC37685f = this.f17982k;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20684p6(this.f17980i);
        }
    }

    public AiAnswerTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17977f = new C34308l();
        this.f17978g = new C35139a();
        this.f17979h = new C6086o(1);
        this.f17983l = new C6018a();
        m21019p();
    }

    /* renamed from: n */
    public static String m21017n(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return str2 + str;
        }
        return str;
    }

    /* renamed from: p */
    private void m21019p() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_text, this);
        this.f17972a = (AiSearchTextLoading) viewInflate.findViewById(C5947R.id.view_search_loading);
        this.f17973b = (TextView) viewInflate.findViewById(C5947R.id.tv_content);
        this.f17974c = (AiThoughtChainView) viewInflate.findViewById(C5947R.id.view_thought_chain);
        this.f17975d = (AiMarkdownView) viewInflate.findViewById(C5947R.id.view_markdown);
        this.f17976e = (RefSourceView) viewInflate.findViewById(C5947R.id.view_search_result);
        this.f17974c.setDrawableScheduler(this.f17977f);
        this.f17974c.setCallback(new AiThoughtChainView.InterfaceC6099a() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.m
            @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.AiThoughtChainView.InterfaceC6099a
            /* renamed from: a */
            public final void mo21027a() {
                this.f18054a.m21021r();
            }
        });
        this.f17974c.setSelectorCallback(new C6088q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.n
            @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q.c
            /* renamed from: a */
            public final void mo21028a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
                this.f18055a.m21022s(viewOnClickListenerC6075d, view);
            }
        });
        this.f17975d.setDrawableScheduler(this.f17977f);
        this.f17975d.setSelectorCallback(new C6088q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.n
            @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q.c
            /* renamed from: a */
            public final void mo21028a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
                this.f18055a.m21022s(viewOnClickListenerC6075d, view);
            }
        });
        this.f17976e.setCallback(this.f17983l);
        C6088q.m21557m(this.f17973b, this.f17979h, new C6088q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.n
            @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q.c
            /* renamed from: a */
            public final void mo21028a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
                this.f18055a.m21022s(viewOnClickListenerC6075d, view);
            }
        });
    }

    /* renamed from: q */
    public static boolean m21020q(AbstractC40454m abstractC40454m) {
        C5829c c5829cM164495s = abstractC40454m.m164495s();
        if (c5829cM164495s != null && !c5829cM164495s.m19484f() && !abstractC40454m.m164497t().isStreamFinish()) {
            return false;
        }
        return true;
    }

    private void setLLM(C40451j c40451j) {
        if (m21020q(c40451j)) {
            setLLMContent(c40451j);
        } else {
            setLLMStream(c40451j);
        }
    }

    private void setLLMContent(C40451j c40451j) {
        if (c40451j.m164495s() != null) {
            c40451j.m164495s().m19496r();
        }
        if (!TextUtils.isEmpty(c40451j.m164531w0().getThoughtChain())) {
            this.f17974c.setExpandState(c40451j.m164531w0().isChainExpand());
            this.f17974c.setProcessEnd(c40451j.m164531w0().getThoughtChainTime());
            this.f17974c.m21625b(c40451j.m164531w0().getThoughtChain(), this.f17978g);
            this.f17974c.setVisibility(0);
        }
        this.f17975d.m20535f(m21017n(c40451j.m164531w0().getAnswer(), c40451j.m164462b()), this.f17978g);
        this.f17975d.setVisibility(0);
        AiAnswerViewHolder aiAnswerViewHolderM21018o = m21018o(getParent());
        if (aiAnswerViewHolderM21018o != null) {
            aiAnswerViewHolderM21018o.m20863E(c40451j);
            aiAnswerViewHolderM21018o.m20871M(c40451j);
        }
    }

    private void setRefSourceView(C40461t c40461t) {
        if (c40461t.m164495s() == null || c40461t.m164495s().m19484f()) {
            List<AiSearchTextResult> realtimeSources = c40461t.m164531w0().getRealtimeSources();
            if (realtimeSources != null && !realtimeSources.isEmpty()) {
                this.f17976e.m21416c("", realtimeSources, c40461t.m164531w0().isRefExpand());
                this.f17976e.setVisibility(0);
                return;
            }
            List<AiSearchTextResult> refSources = c40461t.m164531w0().getRefSources();
            if (refSources != null && !refSources.isEmpty()) {
                this.f17976e.m21416c(getContext().getString(C5947R.string.cxai_from_knowledge), refSources, c40461t.m164531w0().isRefExpand());
                this.f17976e.setVisibility(0);
            }
        }
    }

    private void setSearchLoading(AbstractC40454m abstractC40454m) {
        MessageExtra messageExtraM164476i = abstractC40454m.m164476i();
        if (messageExtraM164476i != null && messageExtraM164476i.getMsgTag() == MessageExtra.Tag.real_time_search) {
            this.f17972a.setStep(2);
            this.f17972a.setVisibility(0);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        InterfaceC37685f interfaceC37685f = this.f17982k;
        if (interfaceC37685f != null && this.f17981j && i12 > 0) {
            interfaceC37685f.mo20651R2(i12 - i14);
        }
    }
}

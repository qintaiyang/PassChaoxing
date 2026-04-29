package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.chaoxing.aicore.persistent.message.C5810o;
import com.chaoxing.aicore.persistent.message.stream.C5829c;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.markdown.view.AiMarkdownView;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6086o;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q;
import com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d;
import io.noties.markwon.image.C34308l;
import je.C35139a;
import p599g7.C33272k;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40454m;
import p978u5.C40457p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerPPTStructureView extends RelativeLayout implements InterfaceC6036p, C5829c.a {

    /* renamed from: a */
    public AiMarkdownView f17935a;

    /* renamed from: b */
    public final C34308l f17936b;

    /* renamed from: c */
    public final C35139a f17937c;

    /* renamed from: d */
    public final C6086o f17938d;

    /* renamed from: e */
    public C40457p f17939e;

    /* renamed from: f */
    public boolean f17940f;

    /* renamed from: g */
    public InterfaceC37685f f17941g;

    public AiAnswerPPTStructureView(Context context) {
        this(context, null);
    }

    private void setLLMStream(C40457p c40457p) {
        this.f17940f = true;
        c40457p.m164495s().m19490l(c40457p);
        c40457p.m164495s().m19481c(this);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        this.f17939e = (C40457p) abstractC40454m;
        this.f17941g = interfaceC37685f;
        setContentProps(abstractC40454m);
        if (m20969j(abstractC40454m)) {
            setLLMContent(this.f17939e);
        } else {
            setLLMStream(this.f17939e);
        }
    }

    public AiAnswerPPTStructureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: g */
    public static String m20967g(String str) {
        if (str.startsWith("```")) {
            str = str.substring(3);
            if (str.startsWith("markdown")) {
                str = str.substring(8);
            }
        }
        int iIndexOf = str.indexOf("```");
        return iIndexOf >= 0 ? str.substring(0, iIndexOf) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m20970k(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
        InterfaceC37685f interfaceC37685f = this.f17941g;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20646N6(viewOnClickListenerC6075d, view, this.f17939e);
        }
    }

    private void setContentProps(AbstractC40454m abstractC40454m) {
        this.f17937c.mo137818a();
        this.f17937c.mo137820c(C33272k.f127734c, abstractC40454m.m164478j());
        this.f17938d.m21545g(C5810o.m19457e(abstractC40454m));
        this.f17938d.m21547i(C5810o.m19458f(abstractC40454m));
        this.f17937c.mo137820c(C33272k.f127735d, this.f17938d);
        this.f17936b.m137753h(abstractC40454m.m164478j());
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: b */
    public void mo19498b(String str) {
        this.f17935a.m20537h(m20967g(str), this.f17937c);
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: d */
    public void mo19499d() {
        this.f17936b.m137754i();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: e */
    public void mo19500e(String str) {
        this.f17935a.m20535f(m20967g(str), this.f17937c);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
        C40457p c40457p = this.f17939e;
        if (c40457p != null && c40457p.m164495s() != null) {
            this.f17939e.m164495s().m19496r();
        }
        this.f17936b.m137748a();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: h */
    public void mo19501h() {
        InterfaceC37685f interfaceC37685f;
        C40457p c40457p = this.f17939e;
        if (c40457p == null || (interfaceC37685f = this.f17941g) == null) {
            return;
        }
        interfaceC37685f.mo20684p6(c40457p);
    }

    public AiAnswerPPTStructureView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17936b = new C34308l();
        this.f17937c = new C35139a();
        this.f17938d = new C6086o(1);
        m20968i();
    }

    /* renamed from: i */
    private void m20968i() {
        AiMarkdownView aiMarkdownView = (AiMarkdownView) View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_ppt_structure, this).findViewById(C5947R.id.view_ppt_struct);
        this.f17935a = aiMarkdownView;
        aiMarkdownView.setDrawableScheduler(this.f17936b);
        this.f17935a.setSelectorCallback(new C6088q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.i
            @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q.c
            /* renamed from: a */
            public final void mo21028a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
                this.f17996a.m20970k(viewOnClickListenerC6075d, view);
            }
        });
    }

    /* renamed from: j */
    public static boolean m20969j(AbstractC40454m abstractC40454m) {
        C5829c c5829cM164495s = abstractC40454m.m164495s();
        if (c5829cM164495s != null && !c5829cM164495s.m19484f() && !abstractC40454m.m164497t().isStreamFinish()) {
            return false;
        }
        return true;
    }

    private void setLLMContent(C40457p c40457p) {
        if (c40457p.m164495s() != null) {
            c40457p.m164495s().m19496r();
        }
        this.f17935a.m20535f(m20967g(c40457p.m164509A0().getStructure()), this.f17937c);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        InterfaceC37685f interfaceC37685f = this.f17941g;
        if (interfaceC37685f != null && this.f17940f && i12 > 0) {
            interfaceC37685f.mo20651R2(i12 - i14);
        }
    }
}

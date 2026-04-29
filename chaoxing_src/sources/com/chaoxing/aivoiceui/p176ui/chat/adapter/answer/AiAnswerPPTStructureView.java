package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.chaoxing.aicore.persistent.message.C5284o;
import com.chaoxing.aicore.persistent.message.stream.C5303c;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.markdown.view.AiMarkdownView;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5560o;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q;
import com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d;
import io.noties.markwon.image.l;
import je.a;
import p219g7.C5922k;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7384m;
import p363u5.C7387p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerPPTStructureView extends RelativeLayout implements InterfaceC5510p, C5303c.a {

    /* renamed from: a */
    public AiMarkdownView f16208a;

    /* renamed from: b */
    public final l f16209b;

    /* renamed from: c */
    public final a f16210c;

    /* renamed from: d */
    public final C5560o f16211d;

    /* renamed from: e */
    public C7387p f16212e;

    /* renamed from: f */
    public boolean f16213f;

    /* renamed from: g */
    public InterfaceC6246f f16214g;

    public AiAnswerPPTStructureView(Context context) {
        this(context, null);
    }

    private void setLLMStream(C7387p c7387p) {
        this.f16213f = true;
        c7387p.m24717s().m16230l(c7387p);
        c7387p.m24717s().m16221c(this);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        this.f16212e = (C7387p) abstractC7384m;
        this.f16214g = interfaceC6246f;
        setContentProps(abstractC7384m);
        if (m17715j(abstractC7384m)) {
            setLLMContent(this.f16212e);
        } else {
            setLLMStream(this.f16212e);
        }
    }

    public AiAnswerPPTStructureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: g */
    public static String m17713g(String str) {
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
    public void m17716k(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
        InterfaceC6246f interfaceC6246f = this.f16214g;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17387N6(viewOnClickListenerC5549d, view, this.f16212e);
        }
    }

    private void setContentProps(AbstractC7384m abstractC7384m) {
        this.f16210c.a();
        this.f16210c.c(C5922k.f18557c, abstractC7384m.m24700j());
        this.f16211d.m18296g(C5284o.m16197e(abstractC7384m));
        this.f16211d.m18298i(C5284o.m16198f(abstractC7384m));
        this.f16210c.c(C5922k.f18558d, this.f16211d);
        this.f16209b.h(abstractC7384m.m24700j());
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: b */
    public void mo16238b(String str) {
        this.f16208a.m17278h(m17713g(str), this.f16210c);
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: d */
    public void mo16239d() {
        this.f16209b.i();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: e */
    public void mo16240e(String str) {
        this.f16208a.m17276f(m17713g(str), this.f16210c);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
        C7387p c7387p = this.f16212e;
        if (c7387p != null && c7387p.m24717s() != null) {
            this.f16212e.m24717s().m16236r();
        }
        this.f16209b.a();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: h */
    public void mo16241h() {
        InterfaceC6246f interfaceC6246f;
        C7387p c7387p = this.f16212e;
        if (c7387p == null || (interfaceC6246f = this.f16214g) == null) {
            return;
        }
        interfaceC6246f.mo17425p6(c7387p);
    }

    public AiAnswerPPTStructureView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16209b = new l();
        this.f16210c = new a();
        this.f16211d = new C5560o(1);
        m17714i();
    }

    /* renamed from: i */
    private void m17714i() {
        AiMarkdownView aiMarkdownView = (AiMarkdownView) View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_ppt_structure, this).findViewById(C5421R.id.view_ppt_struct);
        this.f16208a = aiMarkdownView;
        aiMarkdownView.setDrawableScheduler(this.f16209b);
        this.f16208a.setSelectorCallback(new C5562q.c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.i
            @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q.c
            /* renamed from: a */
            public final void mo17776a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
                this.f16269a.m17716k(viewOnClickListenerC5549d, view);
            }
        });
    }

    /* renamed from: j */
    public static boolean m17715j(AbstractC7384m abstractC7384m) {
        C5303c c5303cM24717s = abstractC7384m.m24717s();
        if (c5303cM24717s != null && !c5303cM24717s.m16224f() && !abstractC7384m.m24719t().isStreamFinish()) {
            return false;
        }
        return true;
    }

    private void setLLMContent(C7387p c7387p) {
        if (c7387p.m24717s() != null) {
            c7387p.m24717s().m16236r();
        }
        this.f16208a.m17276f(m17713g(c7387p.m24731A0().getStructure()), this.f16210c);
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        InterfaceC6246f interfaceC6246f = this.f16214g;
        if (interfaceC6246f != null && this.f16213f && i10 > 0) {
            interfaceC6246f.mo17392R2(i10 - i12);
        }
    }
}

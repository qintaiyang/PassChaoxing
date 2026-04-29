package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.markdown.view.AiMarkdownView;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.noties.markwon.image.C34308l;
import je.C35139a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiThoughtChainView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f18507a;

    /* renamed from: b */
    public ImageView f18508b;

    /* renamed from: c */
    public AiMarkdownView f18509c;

    /* renamed from: d */
    public InterfaceC6099a f18510d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiThoughtChainView$a */
    public interface InterfaceC6099a {
        /* renamed from: a */
        void mo21027a();
    }

    public AiThoughtChainView(Context context) {
        this(context, null);
    }

    public AiThoughtChainView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @MainThread
    /* renamed from: b */
    public void m21625b(String str, C35139a c35139a) {
        this.f18509c.m20536g(str, true, c35139a);
    }

    /* renamed from: c */
    public void m21626c() {
        this.f18507a.setText(C5947R.string.cxai_thinking);
    }

    @WorkerThread
    /* renamed from: d */
    public void m21627d(String str, boolean z11, C35139a c35139a) {
        this.f18509c.m20538i(str, true, c35139a);
    }

    public void setCallback(InterfaceC6099a interfaceC6099a) {
        this.f18510d = interfaceC6099a;
    }

    public void setDrawableScheduler(C34308l c34308l) {
        this.f18509c.setDrawableScheduler(c34308l);
    }

    public void setExpandState(boolean z11) {
        this.f18508b.setImageResource(C5947R.drawable.cxai_ic_chain_expand);
        if (z11) {
            this.f18508b.setRotation(180.0f);
            this.f18509c.setVisibility(0);
        } else {
            this.f18508b.setRotation(0.0f);
            this.f18509c.setVisibility(8);
        }
    }

    public void setProcessEnd(long j11) {
        if (j11 <= 0) {
            this.f18507a.setText(C5947R.string.cxai_deep_think);
        } else {
            this.f18507a.setText(String.format(getContext().getString(C5947R.string.cxai_deep_think_time), Integer.valueOf(Math.round(j11 / 1000.0f))));
        }
    }

    public void setSelectorCallback(C6088q.c cVar) {
        this.f18509c.setSelectorCallback(cVar);
    }

    public AiThoughtChainView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21624a();
    }

    /* renamed from: a */
    public final void m21624a() {
        View.inflate(getContext(), C5947R.layout.cxai_view_markdown_chain, this);
        this.f18507a = (TextView) findViewById(C5947R.id.tv_chain_process);
        this.f18508b = (ImageView) findViewById(C5947R.id.iv_chain_expand);
        this.f18509c = (AiMarkdownView) findViewById(C5947R.id.view_chain_markdown);
        this.f18508b.setOnClickListener(this);
        this.f18507a.getPaint().setFakeBoldText(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC6099a interfaceC6099a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18508b && (interfaceC6099a = this.f18510d) != null) {
            interfaceC6099a.mo21027a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

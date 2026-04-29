package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.markdown.view.AiMarkdownView;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.noties.markwon.image.l;
import je.a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiThoughtChainView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f16780a;

    /* renamed from: b */
    public ImageView f16781b;

    /* renamed from: c */
    public AiMarkdownView f16782c;

    /* renamed from: d */
    public InterfaceC5573a f16783d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiThoughtChainView$a */
    public interface InterfaceC5573a {
        /* renamed from: a */
        void mo17775a();
    }

    public AiThoughtChainView(Context context) {
        this(context, null);
    }

    public AiThoughtChainView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @MainThread
    /* renamed from: b */
    public void m18376b(String str, a aVar) {
        this.f16782c.m17277g(str, true, aVar);
    }

    /* renamed from: c */
    public void m18377c() {
        this.f16780a.setText(C5421R.string.cxai_thinking);
    }

    @WorkerThread
    /* renamed from: d */
    public void m18378d(String str, boolean z9, a aVar) {
        this.f16782c.m17279i(str, true, aVar);
    }

    public void setCallback(InterfaceC5573a interfaceC5573a) {
        this.f16783d = interfaceC5573a;
    }

    public void setDrawableScheduler(l lVar) {
        this.f16782c.setDrawableScheduler(lVar);
    }

    public void setExpandState(boolean z9) {
        this.f16781b.setImageResource(C5421R.drawable.cxai_ic_chain_expand);
        if (z9) {
            this.f16781b.setRotation(180.0f);
            this.f16782c.setVisibility(0);
        } else {
            this.f16781b.setRotation(0.0f);
            this.f16782c.setVisibility(8);
        }
    }

    public void setProcessEnd(long j9) {
        if (j9 <= 0) {
            this.f16780a.setText(C5421R.string.cxai_deep_think);
        } else {
            this.f16780a.setText(String.format(getContext().getString(C5421R.string.cxai_deep_think_time), Integer.valueOf(Math.round(j9 / 1000.0f))));
        }
    }

    public void setSelectorCallback(C5562q.c cVar) {
        this.f16782c.setSelectorCallback(cVar);
    }

    public AiThoughtChainView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18375a();
    }

    /* renamed from: a */
    public final void m18375a() {
        View.inflate(getContext(), C5421R.layout.cxai_view_markdown_chain, this);
        this.f16780a = (TextView) findViewById(C5421R.id.tv_chain_process);
        this.f16781b = (ImageView) findViewById(C5421R.id.iv_chain_expand);
        this.f16782c = (AiMarkdownView) findViewById(C5421R.id.view_chain_markdown);
        this.f16781b.setOnClickListener(this);
        this.f16780a.getPaint().setFakeBoldText(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC5573a interfaceC5573a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16781b && (interfaceC5573a = this.f16783d) != null) {
            interfaceC5573a.mo17775a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

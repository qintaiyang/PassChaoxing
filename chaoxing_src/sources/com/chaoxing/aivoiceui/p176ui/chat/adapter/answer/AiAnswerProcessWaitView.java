package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.request.C5354a;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.view.ProgressStepView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7384m;
import p363u5.C7388q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerProcessWaitView extends FrameLayout implements InterfaceC5510p, View.OnClickListener {

    /* renamed from: a */
    public ProgressStepView f16228a;

    /* renamed from: b */
    public ShimmerFrameLayout f16229b;

    /* renamed from: c */
    public TextView f16230c;

    public AiAnswerProcessWaitView(@NonNull Context context) {
        this(context, null);
    }

    public AiAnswerProcessWaitView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setStep(C7388q c7388q) {
        this.f16228a.setStep(c7388q.m24746y0());
        if (c7388q.m24746y0() > c7388q.m24745x0()) {
            this.f16229b.stopShimmer();
        } else {
            this.f16229b.startShimmer();
        }
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        C7388q c7388q = (C7388q) abstractC7384m;
        if (c7388q.m24747z0()) {
            setStep(c7388q);
        } else {
            m17744b(c7388q);
        }
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
        this.f16228a.m18881i();
        this.f16229b.stopShimmer();
    }

    public AiAnswerProcessWaitView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17743a();
    }

    /* renamed from: a */
    private void m17743a() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_process_wait, this);
        this.f16230c = (TextView) viewInflate.findViewById(C5421R.id.tv_stop_recommend);
        this.f16228a = (ProgressStepView) viewInflate.findViewById(C5421R.id.step_view);
        this.f16229b = viewInflate.findViewById(C5421R.id.shimmerLayout);
        this.f16230c.setOnClickListener(this);
    }

    /* renamed from: b */
    public final void m17744b(C7388q c7388q) {
        if (c7388q.m24744w0() <= 0) {
            this.f16228a.m18882j();
            this.f16229b.startShimmer();
        } else if (c7388q.m24744w0() == 1) {
            this.f16228a.m18877e();
            this.f16229b.stopShimmer();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16230c) {
            C5354a.m16533q().mo16519a(Boolean.TRUE);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

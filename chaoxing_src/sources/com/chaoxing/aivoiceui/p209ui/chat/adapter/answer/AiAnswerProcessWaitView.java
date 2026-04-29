package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.request.C5880a;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.view.ProgressStepView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40454m;
import p978u5.C40458q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerProcessWaitView extends FrameLayout implements InterfaceC6036p, View.OnClickListener {

    /* renamed from: a */
    public ProgressStepView f17955a;

    /* renamed from: b */
    public ShimmerFrameLayout f17956b;

    /* renamed from: c */
    public TextView f17957c;

    public AiAnswerProcessWaitView(@NonNull Context context) {
        this(context, null);
    }

    public AiAnswerProcessWaitView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setStep(C40458q c40458q) {
        this.f17955a.setStep(c40458q.m164524y0());
        if (c40458q.m164524y0() > c40458q.m164523x0()) {
            this.f17956b.stopShimmer();
        } else {
            this.f17956b.startShimmer();
        }
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        C40458q c40458q = (C40458q) abstractC40454m;
        if (c40458q.m164525z0()) {
            setStep(c40458q);
        } else {
            m20998b(c40458q);
        }
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
        this.f17955a.m22120i();
        this.f17956b.stopShimmer();
    }

    public AiAnswerProcessWaitView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20997a();
    }

    /* renamed from: a */
    private void m20997a() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_process_wait, this);
        this.f17957c = (TextView) viewInflate.findViewById(C5947R.id.tv_stop_recommend);
        this.f17955a = (ProgressStepView) viewInflate.findViewById(C5947R.id.step_view);
        this.f17956b = (ShimmerFrameLayout) viewInflate.findViewById(C5947R.id.shimmerLayout);
        this.f17957c.setOnClickListener(this);
    }

    /* renamed from: b */
    public final void m20998b(C40458q c40458q) {
        if (c40458q.m164522w0() <= 0) {
            this.f17955a.m22121j();
            this.f17956b.startShimmer();
        } else if (c40458q.m164522w0() == 1) {
            this.f17955a.m22116e();
            this.f17956b.stopShimmer();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f17957c) {
            C5880a.m19792q().mo19779a(Boolean.TRUE);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

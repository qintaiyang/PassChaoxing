package com.chaoxing.aivoiceui.p176ui.chat.panel.question.category;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p277m5.C6233a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DeepThinkView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f16453a;

    public DeepThinkView(Context context) {
        this(context, null);
    }

    public DeepThinkView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setDeepSeekState(boolean z9) {
        this.f16453a.setSelected(z9);
        this.f16453a.setTextColor(z9 ? -16737793 : -12103847);
    }

    public DeepThinkView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        setOrientation(0);
        m17977a();
    }

    /* renamed from: a */
    public final void m17977a() {
        TextView textView = (TextView) View.inflate(getContext(), C5421R.layout.cxai_view_deep_think, this).findViewById(C5421R.id.tv_deepseek);
        this.f16453a = textView;
        textView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        TextView textView = this.f16453a;
        if (view == textView) {
            boolean z9 = !textView.isSelected();
            setDeepSeekState(z9);
            C6233a.m20729f(z9);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

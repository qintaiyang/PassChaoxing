package com.chaoxing.aivoiceui.p209ui.chat.panel.question.category;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p760m5.C37656a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DeepThinkView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f18180a;

    public DeepThinkView(Context context) {
        this(context, null);
    }

    public DeepThinkView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setDeepSeekState(boolean z11) {
        this.f18180a.setSelected(z11);
        this.f18180a.setTextColor(z11 ? -16737793 : -12103847);
    }

    public DeepThinkView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setOrientation(0);
        m21228a();
    }

    /* renamed from: a */
    public final void m21228a() {
        TextView textView = (TextView) View.inflate(getContext(), C5947R.layout.cxai_view_deep_think, this).findViewById(C5947R.id.tv_deepseek);
        this.f18180a = textView;
        textView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        TextView textView = this.f18180a;
        if (view == textView) {
            boolean z11 = !textView.isSelected();
            setDeepSeekState(z11);
            C37656a.m154722f(z11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

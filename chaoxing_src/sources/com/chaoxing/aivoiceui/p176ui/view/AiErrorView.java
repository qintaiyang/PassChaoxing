package com.chaoxing.aivoiceui.p176ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiErrorView extends ConstraintLayout implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f17092a;

    /* renamed from: b */
    public TextView f17093b;

    /* renamed from: c */
    public int f17094c;

    /* renamed from: d */
    public InterfaceC5614a f17095d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.AiErrorView$a */
    public interface InterfaceC5614a {
        /* renamed from: a */
        void mo18857a(int i9);
    }

    public AiErrorView(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m18854c(String str) {
        m18856e(str, 0, true);
    }

    /* renamed from: d */
    public void m18855d(String str, int i9) {
        m18856e(str, i9, true);
    }

    public AiErrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public void m18853a() {
        setVisibility(8);
    }

    /* renamed from: e */
    public void m18856e(String str, int i9, boolean z9) {
        this.f17094c = i9;
        this.f17093b.setText(str);
        this.f17092a.setEnabled(z9);
        setVisibility(0);
    }

    public void setCallback(InterfaceC5614a interfaceC5614a) {
        this.f17095d = interfaceC5614a;
    }

    public AiErrorView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18852b();
    }

    /* renamed from: b */
    private void m18852b() {
        View.inflate(getContext(), C5421R.layout.cxai_view_load_error, this);
        this.f17092a = (ImageView) findViewById(C5421R.id.iv_reload);
        this.f17093b = (TextView) findViewById(C5421R.id.tv_error);
        this.f17092a.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC5614a interfaceC5614a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f17092a && (interfaceC5614a = this.f17095d) != null) {
            interfaceC5614a.mo18857a(this.f17094c);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

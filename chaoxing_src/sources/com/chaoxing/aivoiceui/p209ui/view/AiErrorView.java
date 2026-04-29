package com.chaoxing.aivoiceui.p209ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiErrorView extends ConstraintLayout implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f18819a;

    /* renamed from: b */
    public TextView f18820b;

    /* renamed from: c */
    public int f18821c;

    /* renamed from: d */
    public InterfaceC6140a f18822d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.AiErrorView$a */
    public interface InterfaceC6140a {
        /* renamed from: a */
        void mo22096a(int i11);
    }

    public AiErrorView(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m22093c(String str) {
        m22095e(str, 0, true);
    }

    /* renamed from: d */
    public void m22094d(String str, int i11) {
        m22095e(str, i11, true);
    }

    public AiErrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public void m22092a() {
        setVisibility(8);
    }

    /* renamed from: e */
    public void m22095e(String str, int i11, boolean z11) {
        this.f18821c = i11;
        this.f18820b.setText(str);
        this.f18819a.setEnabled(z11);
        setVisibility(0);
    }

    public void setCallback(InterfaceC6140a interfaceC6140a) {
        this.f18822d = interfaceC6140a;
    }

    public AiErrorView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m22091b();
    }

    /* renamed from: b */
    private void m22091b() {
        View.inflate(getContext(), C5947R.layout.cxai_view_load_error, this);
        this.f18819a = (ImageView) findViewById(C5947R.id.iv_reload);
        this.f18820b = (TextView) findViewById(C5947R.id.tv_error);
        this.f18819a.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC6140a interfaceC6140a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18819a && (interfaceC6140a = this.f18822d) != null) {
            interfaceC6140a.mo22096a(this.f18821c);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

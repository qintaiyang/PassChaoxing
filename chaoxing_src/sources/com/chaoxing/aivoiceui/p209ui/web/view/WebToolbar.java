package com.chaoxing.aivoiceui.p209ui.web.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WebToolbar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f18902a;

    /* renamed from: b */
    public TextView f18903b;

    /* renamed from: c */
    public InterfaceC6152a f18904c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.web.view.WebToolbar$a */
    public interface InterfaceC6152a {
        /* renamed from: j */
        void mo22173j();
    }

    public WebToolbar(Context context) {
        this(context, null);
    }

    public WebToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setTitle(String str) {
        this.f18903b.setText(str);
    }

    public void setWebToolbarCallback(InterfaceC6152a interfaceC6152a) {
        this.f18904c = interfaceC6152a;
    }

    public WebToolbar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m22174a();
    }

    /* renamed from: a */
    public final void m22174a() {
        View.inflate(getContext(), C5947R.layout.cxai_view_web_toolbar, this);
        this.f18902a = (ImageView) findViewById(C5947R.id.iv_back);
        this.f18903b = (TextView) findViewById(C5947R.id.tv_title);
        this.f18902a.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC6152a interfaceC6152a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18902a && (interfaceC6152a = this.f18904c) != null) {
            interfaceC6152a.mo22173j();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

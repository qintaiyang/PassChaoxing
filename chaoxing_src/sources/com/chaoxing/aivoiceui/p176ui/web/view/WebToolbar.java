package com.chaoxing.aivoiceui.p176ui.web.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WebToolbar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f17175a;

    /* renamed from: b */
    public TextView f17176b;

    /* renamed from: c */
    public InterfaceC5626a f17177c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.web.view.WebToolbar$a */
    public interface InterfaceC5626a {
        /* renamed from: j */
        void mo18934j();
    }

    public WebToolbar(Context context) {
        this(context, null);
    }

    public WebToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setTitle(String str) {
        this.f17176b.setText(str);
    }

    public void setWebToolbarCallback(InterfaceC5626a interfaceC5626a) {
        this.f17177c = interfaceC5626a;
    }

    public WebToolbar(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18935a();
    }

    /* renamed from: a */
    public final void m18935a() {
        View.inflate(getContext(), C5421R.layout.cxai_view_web_toolbar, this);
        this.f17175a = (ImageView) findViewById(C5421R.id.iv_back);
        this.f17176b = (TextView) findViewById(C5421R.id.tv_title);
        this.f17175a.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC5626a interfaceC5626a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f17175a && (interfaceC5626a = this.f17177c) != null) {
            interfaceC5626a.mo18934j();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

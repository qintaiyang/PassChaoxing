package com.chaoxing.aivoiceui.p176ui.view;

import android.content.Context;
import android.graphics.Typeface;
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
public class AiTabBar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public RelativeLayout f17097a;

    /* renamed from: b */
    public TextView f17098b;

    /* renamed from: c */
    public ImageView f17099c;

    /* renamed from: d */
    public ImageView f17100d;

    /* renamed from: e */
    public TextView f17101e;

    /* renamed from: f */
    public InterfaceC5616a f17102f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.AiTabBar$a */
    public interface InterfaceC5616a {
        /* renamed from: a */
        void mo18863a(View view);
    }

    public AiTabBar(Context context) {
        this(context, null);
    }

    public AiTabBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m18860a() {
        this.f17101e.setText("");
    }

    /* renamed from: c */
    public View m18862c() {
        return this.f17100d;
    }

    public String getTitle() {
        return this.f17101e.getText().toString();
    }

    public void setCallback(InterfaceC5616a interfaceC5616a) {
        this.f17102f = interfaceC5616a;
    }

    public void setTitle(String str) {
        this.f17101e.setText(str);
    }

    public AiTabBar(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18861b();
        m18860a();
    }

    /* renamed from: b */
    public final void m18861b() {
        View.inflate(getContext(), C5421R.layout.cxai_view_tab_bar, this);
        this.f17097a = (RelativeLayout) findViewById(C5421R.id.rl_star);
        this.f17098b = (TextView) findViewById(C5421R.id.tv_star);
        this.f17099c = (ImageView) findViewById(C5421R.id.iv_star);
        this.f17100d = (ImageView) findViewById(C5421R.id.iv_setting);
        this.f17101e = (TextView) findViewById(C5421R.id.tv_title);
        this.f17097a.setOnClickListener(this);
        this.f17100d.setOnClickListener(this);
        this.f17098b.setTextColor(-14999770);
        this.f17098b.setTypeface(Typeface.defaultFromStyle(1));
        this.f17099c.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC5616a interfaceC5616a = this.f17102f;
        if (interfaceC5616a != null) {
            interfaceC5616a.mo18863a(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

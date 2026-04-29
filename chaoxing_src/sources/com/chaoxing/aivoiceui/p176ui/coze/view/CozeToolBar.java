package com.chaoxing.aivoiceui.p176ui.coze.view;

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
public class CozeToolBar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f16830a;

    /* renamed from: b */
    public ImageView f16831b;

    /* renamed from: c */
    public ImageView f16832c;

    /* renamed from: d */
    public ImageView f16833d;

    /* renamed from: e */
    public ImageView f16834e;

    /* renamed from: f */
    public View f16835f;

    /* renamed from: g */
    public InterfaceC5583a f16836g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.coze.view.CozeToolBar$a */
    public interface InterfaceC5583a {
        /* renamed from: a */
        void mo18417a(View view);
    }

    public CozeToolBar(Context context) {
        this(context, null);
    }

    public CozeToolBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setCallback(InterfaceC5583a interfaceC5583a) {
        this.f16836g = interfaceC5583a;
    }

    public void setEnableReadMsg(boolean z9) {
        this.f16833d.setImageResource(z9 ? C5421R.drawable.cxai_ic_coze_voice_enable : C5421R.drawable.cxai_ic_coze_voice_disable);
        this.f16833d.setVisibility(0);
    }

    public void setMenuVisible(boolean z9) {
        this.f16831b.setVisibility(z9 ? 0 : 8);
    }

    public void setNewConVisible(boolean z9) {
        this.f16834e.setVisibility(z9 ? 0 : 8);
    }

    public void setSpeakVisible(boolean z9) {
        this.f16833d.setVisibility(z9 ? 0 : 8);
    }

    public void setTitle(String str) {
        this.f16830a.setText(str);
    }

    public void setTopTagVisible(boolean z9) {
        this.f16835f.setVisibility(z9 ? 0 : 8);
    }

    public CozeToolBar(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18416a();
    }

    /* renamed from: a */
    public final void m18416a() {
        View.inflate(getContext(), C5421R.layout.cxai_coze_view_toolbar, this);
        this.f16835f = findViewById(C5421R.id.view_tag);
        this.f16830a = (TextView) findViewById(C5421R.id.tv_title);
        this.f16831b = (ImageView) findViewById(C5421R.id.iv_menu);
        this.f16832c = (ImageView) findViewById(C5421R.id.iv_call);
        this.f16833d = (ImageView) findViewById(C5421R.id.iv_voice_enable);
        this.f16834e = (ImageView) findViewById(C5421R.id.iv_new_conversation);
        this.f16831b.setOnClickListener(this);
        this.f16832c.setOnClickListener(this);
        this.f16833d.setOnClickListener(this);
        this.f16834e.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC5583a interfaceC5583a = this.f16836g;
        if (interfaceC5583a != null) {
            interfaceC5583a.mo18417a(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

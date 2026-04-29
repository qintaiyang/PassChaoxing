package com.chaoxing.aivoiceui.p209ui.coze.view;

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
public class CozeToolBar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f18557a;

    /* renamed from: b */
    public ImageView f18558b;

    /* renamed from: c */
    public ImageView f18559c;

    /* renamed from: d */
    public ImageView f18560d;

    /* renamed from: e */
    public ImageView f18561e;

    /* renamed from: f */
    public View f18562f;

    /* renamed from: g */
    public InterfaceC6109a f18563g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.coze.view.CozeToolBar$a */
    public interface InterfaceC6109a {
        /* renamed from: a */
        void mo21666a(View view);
    }

    public CozeToolBar(Context context) {
        this(context, null);
    }

    public CozeToolBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setCallback(InterfaceC6109a interfaceC6109a) {
        this.f18563g = interfaceC6109a;
    }

    public void setEnableReadMsg(boolean z11) {
        this.f18560d.setImageResource(z11 ? C5947R.drawable.cxai_ic_coze_voice_enable : C5947R.drawable.cxai_ic_coze_voice_disable);
        this.f18560d.setVisibility(0);
    }

    public void setMenuVisible(boolean z11) {
        this.f18558b.setVisibility(z11 ? 0 : 8);
    }

    public void setNewConVisible(boolean z11) {
        this.f18561e.setVisibility(z11 ? 0 : 8);
    }

    public void setSpeakVisible(boolean z11) {
        this.f18560d.setVisibility(z11 ? 0 : 8);
    }

    public void setTitle(String str) {
        this.f18557a.setText(str);
    }

    public void setTopTagVisible(boolean z11) {
        this.f18562f.setVisibility(z11 ? 0 : 8);
    }

    public CozeToolBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21665a();
    }

    /* renamed from: a */
    public final void m21665a() {
        View.inflate(getContext(), C5947R.layout.cxai_coze_view_toolbar, this);
        this.f18562f = findViewById(C5947R.id.view_tag);
        this.f18557a = (TextView) findViewById(C5947R.id.tv_title);
        this.f18558b = (ImageView) findViewById(C5947R.id.iv_menu);
        this.f18559c = (ImageView) findViewById(C5947R.id.iv_call);
        this.f18560d = (ImageView) findViewById(C5947R.id.iv_voice_enable);
        this.f18561e = (ImageView) findViewById(C5947R.id.iv_new_conversation);
        this.f18558b.setOnClickListener(this);
        this.f18559c.setOnClickListener(this);
        this.f18560d.setOnClickListener(this);
        this.f18561e.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6109a interfaceC6109a = this.f18563g;
        if (interfaceC6109a != null) {
            interfaceC6109a.mo21666a(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

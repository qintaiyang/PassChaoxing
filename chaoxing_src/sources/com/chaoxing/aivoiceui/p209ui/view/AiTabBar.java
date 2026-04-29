package com.chaoxing.aivoiceui.p209ui.view;

import android.content.Context;
import android.graphics.Typeface;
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
public class AiTabBar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public RelativeLayout f18824a;

    /* renamed from: b */
    public TextView f18825b;

    /* renamed from: c */
    public ImageView f18826c;

    /* renamed from: d */
    public ImageView f18827d;

    /* renamed from: e */
    public TextView f18828e;

    /* renamed from: f */
    public InterfaceC6142a f18829f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.AiTabBar$a */
    public interface InterfaceC6142a {
        /* renamed from: a */
        void mo22102a(View view);
    }

    public AiTabBar(Context context) {
        this(context, null);
    }

    public AiTabBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m22099a() {
        this.f18828e.setText("");
    }

    /* renamed from: c */
    public View m22101c() {
        return this.f18827d;
    }

    public String getTitle() {
        return this.f18828e.getText().toString();
    }

    public void setCallback(InterfaceC6142a interfaceC6142a) {
        this.f18829f = interfaceC6142a;
    }

    public void setTitle(String str) {
        this.f18828e.setText(str);
    }

    public AiTabBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m22100b();
        m22099a();
    }

    /* renamed from: b */
    public final void m22100b() {
        View.inflate(getContext(), C5947R.layout.cxai_view_tab_bar, this);
        this.f18824a = (RelativeLayout) findViewById(C5947R.id.rl_star);
        this.f18825b = (TextView) findViewById(C5947R.id.tv_star);
        this.f18826c = (ImageView) findViewById(C5947R.id.iv_star);
        this.f18827d = (ImageView) findViewById(C5947R.id.iv_setting);
        this.f18828e = (TextView) findViewById(C5947R.id.tv_title);
        this.f18824a.setOnClickListener(this);
        this.f18827d.setOnClickListener(this);
        this.f18825b.setTextColor(-14999770);
        this.f18825b.setTypeface(Typeface.defaultFromStyle(1));
        this.f18826c.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6142a interfaceC6142a = this.f18829f;
        if (interfaceC6142a != null) {
            interfaceC6142a.mo22102a(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

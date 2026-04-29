package com.chaoxing.aivoiceui.p176ui.chat.panel.tool;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.aivoiceui.C5421R;
import p324q7.InterfaceC6707l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToolSwitchButton extends RelativeLayout implements InterfaceC6707l {

    /* renamed from: a */
    public ImageView f16486a;

    /* renamed from: b */
    public boolean f16487b;

    public AiToolSwitchButton(Context context) {
        this(context, null);
    }

    @Override // p324q7.InterfaceC6707l
    public void close() {
        this.f16487b = false;
    }

    @Override // p324q7.InterfaceC6707l
    public void open() {
        this.f16487b = true;
    }

    public AiToolSwitchButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    private void m18029a() {
        this.f16486a = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        addView(this.f16486a, layoutParams);
        this.f16486a.setImageResource(C5421R.drawable.cxai_ic_tool_panel_open);
    }

    /* renamed from: b */
    public boolean m18030b() {
        return this.f16487b;
    }

    public AiToolSwitchButton(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18029a();
    }
}

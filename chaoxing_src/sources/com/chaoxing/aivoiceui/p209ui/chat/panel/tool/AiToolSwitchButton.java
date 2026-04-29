package com.chaoxing.aivoiceui.p209ui.chat.panel.tool;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.aivoiceui.C5947R;
import p876q7.InterfaceC39238l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToolSwitchButton extends RelativeLayout implements InterfaceC39238l {

    /* renamed from: a */
    public ImageView f18213a;

    /* renamed from: b */
    public boolean f18214b;

    public AiToolSwitchButton(Context context) {
        this(context, null);
    }

    @Override // p876q7.InterfaceC39238l
    public void close() {
        this.f18214b = false;
    }

    @Override // p876q7.InterfaceC39238l
    public void open() {
        this.f18214b = true;
    }

    public AiToolSwitchButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    private void m21279a() {
        this.f18213a = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        addView(this.f18213a, layoutParams);
        this.f18213a.setImageResource(C5947R.drawable.cxai_ic_tool_panel_open);
    }

    /* renamed from: b */
    public boolean m21280b() {
        return this.f18214b;
    }

    public AiToolSwitchButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21279a();
    }
}

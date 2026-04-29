package com.chaoxing.input.ime.keyboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.input.C7611R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1152zc.C41923d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MenuView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f24642a;

    /* renamed from: b */
    public InterfaceC7626a f24643b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.keyboard.MenuView$a */
    public interface InterfaceC7626a {
        /* renamed from: b */
        void mo28707b(View view);
    }

    public MenuView(Context context) {
        this(context, null);
    }

    public MenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setOnMenuClickListener(InterfaceC7626a interfaceC7626a) {
        this.f24643b = interfaceC7626a;
    }

    public MenuView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m28706a();
    }

    /* renamed from: a */
    public void m28706a() {
        View.inflate(getContext(), C7611R.layout.cinput_view_keyboard_menu, this);
        ImageView imageView = (ImageView) findViewById(C7611R.id.iv_right);
        this.f24642a = imageView;
        imageView.setImageDrawable(C41923d.m169614b("ic_arrow_down.png"));
        this.f24642a.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC7626a interfaceC7626a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f24642a && (interfaceC7626a = this.f24643b) != null) {
            interfaceC7626a.mo28707b(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}

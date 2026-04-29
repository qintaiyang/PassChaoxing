package com.chaoxing.aivoiceui.p176ui.chat.adapter.ask;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p279m7.InterfaceC6246f;
import p289n7.InterfaceC6294b;
import p342s4.C7182d;
import p363u5.AbstractC7384m;
import p363u5.C7373b;
import p416z8.C7921a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAskFileView extends FrameLayout implements InterfaceC6294b, View.OnClickListener {

    /* renamed from: a */
    public ImageView f16331a;

    /* renamed from: b */
    public TextView f16332b;

    /* renamed from: c */
    public TextView f16333c;

    /* renamed from: d */
    public C7373b f16334d;

    public AiAskFileView(Context context) {
        this(context, null);
    }

    public AiAskFileView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        C7373b c7373b = (C7373b) abstractC7384m;
        this.f16334d = c7373b;
        AiAgentFile aiAgentFileM24606C0 = c7373b.m24606C0();
        this.f16331a.setImageResource(C7921a.m26257b(C7182d.m24082c(aiAgentFileM24606C0.getName())));
        this.f16332b.setText(aiAgentFileM24606C0.getName());
        this.f16333c.setText(C7921a.m26256a(aiAgentFileM24606C0.getLength()));
    }

    public AiAskFileView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17814a();
    }

    /* renamed from: a */
    private void m17814a() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_ask_file, this);
        this.f16331a = (ImageView) viewInflate.findViewById(C5421R.id.iv_ask_file);
        this.f16332b = (TextView) viewInflate.findViewById(C5421R.id.tv_ask_file_name);
        this.f16333c = (TextView) viewInflate.findViewById(C5421R.id.tv_ask_file_desc);
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C7373b c7373b = this.f16334d;
        if (c7373b != null && c7373b.m24606C0() != null) {
            C5467c.m17329a().mo1977f(view.getContext(), this.f16334d.m24606C0());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}

package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatLoadMoreFooter extends RelativeLayout implements AiChatRecyclerView.InterfaceC5566d, View.OnClickListener {

    /* renamed from: e */
    public static final int f16722e = 0;

    /* renamed from: f */
    public static final int f16723f = 1;

    /* renamed from: a */
    public int f16724a;

    /* renamed from: b */
    public boolean f16725b;

    /* renamed from: c */
    public View f16726c;

    /* renamed from: d */
    public AiChatRecyclerView.InterfaceC5565c f16727d;

    public AiChatLoadMoreFooter(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public void m18324b() {
        this.f16724a = 0;
        this.f16725b = true;
        this.f16726c.setVisibility(8);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView.InterfaceC5566d
    /* renamed from: f */
    public void mo18325f() {
        this.f16724a = 1;
        this.f16726c.setVisibility(0);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView.InterfaceC5566d
    /* renamed from: g */
    public void mo18326g(boolean z9, boolean z10) {
        this.f16724a = 0;
        this.f16725b = z10;
        this.f16726c.setVisibility(8);
    }

    public AiChatLoadMoreFooter(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public boolean m18323a() {
        return this.f16725b;
    }

    public int getStatus() {
        return this.f16724a;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView.InterfaceC5566d
    /* renamed from: i */
    public void mo18328i(AiChatRecyclerView.InterfaceC5565c interfaceC5565c) {
        this.f16727d = interfaceC5565c;
        this.f16726c.setVisibility(8);
    }

    public AiChatLoadMoreFooter(Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        View.inflate(getContext(), C5421R.layout.cxai_view_footer_load_more, this);
        View viewFindViewById = findViewById(C5421R.id.view_loading);
        this.f16726c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (this.f16727d != null && m18323a()) {
            this.f16727d.mo18350b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView.InterfaceC5566d
    /* renamed from: h */
    public void mo18327h(int i9, String str) {
    }
}

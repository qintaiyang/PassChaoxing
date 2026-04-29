package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatLoadMoreFooter extends RelativeLayout implements AiChatRecyclerView.InterfaceC6092d, View.OnClickListener {

    /* renamed from: e */
    public static final int f18449e = 0;

    /* renamed from: f */
    public static final int f18450f = 1;

    /* renamed from: a */
    public int f18451a;

    /* renamed from: b */
    public boolean f18452b;

    /* renamed from: c */
    public View f18453c;

    /* renamed from: d */
    public AiChatRecyclerView.InterfaceC6091c f18454d;

    public AiChatLoadMoreFooter(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public void m21573b() {
        this.f18451a = 0;
        this.f18452b = true;
        this.f18453c.setVisibility(8);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView.InterfaceC6092d
    /* renamed from: f */
    public void mo21574f() {
        this.f18451a = 1;
        this.f18453c.setVisibility(0);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView.InterfaceC6092d
    /* renamed from: g */
    public void mo21575g(boolean z11, boolean z12) {
        this.f18451a = 0;
        this.f18452b = z12;
        this.f18453c.setVisibility(8);
    }

    public AiChatLoadMoreFooter(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public boolean m21572a() {
        return this.f18452b;
    }

    public int getStatus() {
        return this.f18451a;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView.InterfaceC6092d
    /* renamed from: i */
    public void mo21577i(AiChatRecyclerView.InterfaceC6091c interfaceC6091c) {
        this.f18454d = interfaceC6091c;
        this.f18453c.setVisibility(8);
    }

    public AiChatLoadMoreFooter(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        View.inflate(getContext(), C5947R.layout.cxai_view_footer_load_more, this);
        View viewFindViewById = findViewById(C5947R.id.view_loading);
        this.f18453c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (this.f18454d != null && m21572a()) {
            this.f18454d.mo21599b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView.InterfaceC6092d
    /* renamed from: h */
    public void mo21576h(int i11, String str) {
    }
}
